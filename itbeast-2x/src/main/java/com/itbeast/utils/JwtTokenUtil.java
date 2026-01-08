package com.itbeast.utils;

import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.exception.BizException;
import com.itbeast.config.properties.JwtProperties;
import io.jsonwebtoken.ClaimJwtException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
@Slf4j
public class JwtTokenUtil {
    @Resource
    private JwtProperties jwtProperties;
    /**
     * 验证accessToken
     * @param accessToken 业务token
     * @return true/抛出异常:无效；false:有效
     */
    public boolean isInvalidAccessToken(String accessToken){
        Claims claims = getClaimsFromToken(accessToken);
        if(claims==null){
            return true;
        }
        if(isTokenExpired(claims)){
            throw new BizException(ResponseCode.TOKEN_EXP);
        }
        if(!claims.get("type").equals(JwtTypeEnum.ASSESS.name())){
            throw new BizException(ResponseCode.AUTHENTICATION_ERROR);
        }
        return false;
    }
    /**
     * 验证refreshToken
     * @param refreshToken 刷新token
     * @return true/抛出异常:无效；false:有效
     */
    public boolean isInvalidRefreshToken(String refreshToken){
        Claims claims = getClaimsFromToken(refreshToken);
        if(claims==null){
            return true;
        }
        if(isTokenExpired(claims)){
            return true;
        }
        return !claims.get("type").equals(JwtTypeEnum.REFRESH.name());
    }

    private boolean isTokenExpired(Claims claims) {
        return claims.getExpiration().before(new Date());
    }




    /**
     * 获取jwt 负载信息
     * @param token
     * @return
     */
    public Claims getClaimsFromToken(String token) {
        //密钥实例
        SecretKey key = Keys.hmacShaKeyFor(jwtProperties.getSecretKey().getBytes());
        try {
            return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
        } catch (Throwable e) {
            log.error("getClaimsFromToken:",e);
            if(e instanceof ClaimJwtException){
                return ((ClaimJwtException) e).getClaims();
            }
            return null;
        }
    }


    /**
     * 获取subject
     * @param token
     * @return
     */
    public String getSubject(String token){
        String subject;
        try {
            Claims claims = getClaimsFromToken(token);
            subject=claims.getSubject();
        } catch (Throwable e) {
            throw new BizException(ResponseCode.AUTHENTICATION_ERROR);
        }
        return subject;
    }

    /**
     * 前台用户业务token
     * 生成Access Token
     * @param uid jwt 唯一id
     * @return
     */
    public String createAccessTokenByFront(String uid){
        return createJwt(uid,JwtTypeEnum.ASSESS.getValue(), jwtProperties.getFrontAccessExp());
    }
    /**
     * 管理后台用户业务token
     * 生成Access Token
     * @param uid jwt 唯一id
     * @return
     */
    public String createAccessTokenByAdmin(String uid){
        return createJwt(uid,JwtTypeEnum.ASSESS.getValue(), jwtProperties.getAdminAccessExp());
    }
    /**
     * 前台用户刷新token
     * 生成Refresh Token
     * @param uid jwt 唯一id
     * @return
     */
    public String createRefreshTokenByFront(String uid){
        return createJwt(uid,JwtTypeEnum.REFRESH.getValue(), jwtProperties.getFrontRefreshExp());
    }
    /**
     * 管理后台用户刷新token
     * 生成Refresh Token
     * @param uid jwt 唯一id
     * @return
     */
    public String createRefreshTokenByAdmin(String uid){
        return createJwt(uid,JwtTypeEnum.REFRESH.getValue(), jwtProperties.getAdminRefreshExp());
    }



    private String createJwt(String uid,String type,Long exp){
        Map<String, Object> claims = new HashMap<>();
        claims.put("type", type);
        return Jwts.builder()
                .header().add("typ","JWT")
                .and()
                .signWith(Keys.hmacShaKeyFor(jwtProperties.getSecretKey().getBytes()), Jwts.SIG.HS256) //设置签名使用的签名算法和签名使用的秘钥
                //如果有私有声明，一点要先设置这个自己创建的私有的声明，这个是给builder的claims赋值，一旦卸载标准的声明赋值之后，就是覆盖了那些标准的声明的
                .subject(uid)
                .issuer(jwtProperties.getIssuer())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + Duration.ofDays(exp).toMillis()))
                .claims(claims) //设置自定义负载信息
                .compact();
    }


}