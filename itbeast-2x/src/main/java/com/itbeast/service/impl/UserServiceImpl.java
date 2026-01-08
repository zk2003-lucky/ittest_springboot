package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.constants.SystemConstant;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.enums.GeneralStatusEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.config.cache.RedisCache;
import com.itbeast.config.cache.RedisKeys;
import com.itbeast.config.properties.ItBeastProperties;
import com.itbeast.config.properties.JwtProperties;
import com.itbeast.converter.RoleConverter;
import com.itbeast.converter.UserConverter;
import com.itbeast.dao.UserDao;
import com.itbeast.entity.Dept;
import com.itbeast.entity.Role;
import com.itbeast.entity.User;
import com.itbeast.service.*;
import com.itbeast.utils.*;
import com.itbeast.web.admin.model.dto.*;
import com.itbeast.web.admin.model.vo.LoginVO;
import com.itbeast.web.admin.model.vo.ProfileVO;
import com.itbeast.web.admin.model.vo.UserDetailVO;
import com.itbeast.web.admin.model.vo.UserVO;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 用户信息表(User)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-01-17 23:01:50
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserDao, User> implements UserService {
    @Resource
    private CommonService commonService;
    @Resource
    private JwtTokenUtil jwtTokenUtil;
    @Resource
    private RedisCache redisCache;
    @Resource
    private JwtProperties jwtProperties;
    @Resource
    private DeptService deptService;
    @Resource
    private UserRoleService userRoleService;
    @Resource
    private RoleService roleService;
    @Resource
    private ItBeastProperties itBeastProperties;

    @Resource
    private PostService postService;

    @Override
    public String refreshToken(RefreshTokenDTO dto) {
        if (jwtTokenUtil.isInvalidRefreshToken(dto.getRefreshToken())) {
            throw new BizException(ResponseCode.AUTHENTICATION_ERROR);
        }
        String uid = jwtTokenUtil.getSubject(dto.getRefreshToken());
        if (!redisCache.hasKey(RedisKeys.getAdminOnlinePrefix(uid))) {
            throw new BizException(ResponseCode.AUTHENTICATION_ERROR);
        }
        return jwtTokenUtil.createAccessTokenByAdmin(uid);
    }

    @Override
    public void logout(RefreshTokenDTO dto) {
        //1.验证刷新token
        if (jwtTokenUtil.isInvalidRefreshToken(dto.getRefreshToken())) {
            throw new BizException(ResponseCode.AUTHENTICATION_ERROR);
        }
        //2.通过token获取uid
        String uid = jwtTokenUtil.getSubject(dto.getRefreshToken());
        //3.删除缓存的用户信息
        redisCache.delete(RedisKeys.getAdminOnlinePrefix(uid));
    }

    @Override
    public LoginVO accountLogin(AccountLoginDTO dto) {
        //账号登录前添加图文验证码校验
        commonService.verifyCaptchaCode(dto.getCaptchaToken(), dto.getCaptcha());
        User user = getOne(new LambdaQueryWrapper<User>()
                .select(User::getAvatar, User::getId, User::getNickName, User::getRealName,User::getStatus, User::getPassword, User::getSalt, User::getEmail, User::getPhone, User::getUsername)
                .or(username -> username.eq(User::getUsername, dto.getAccount()).or(email -> email.eq(User::getEmail, dto.getAccount())).or(phone -> phone.eq(User::getPhone, dto.getAccount())))
                        .and(j -> j.eq(User::getIsDeleted, DeletedEnum.NO.getValue()))

                .last("limit 1"));
        if (user == null) {
            throw new BizException(ResponseCode.ACCOUNT_DOES_NOT_EXIST);
        }
        if (GeneralStatusEnum.disable.getValue().equals(user.getStatus())) {
            throw new BizException(ResponseCode.ACCOUNT_DOES_DISABLE);
        }
        try {
            if (!EncryptUtil.matches(user.getPassword(), RSAUtils.decrypt(itBeastProperties.getPrivateKey(),dto.getPassword()), user.getSalt())) {
                throw new BizException(ResponseCode.ACCOUNT_OR_PASSWORD_ERROR);
            }
        } catch (Exception e) {
            log.error("accountLogin error:{0}",e);
            throw new BizException(ResponseCode.ACCOUNT_OR_PASSWORD_ERROR);
        }
        //调用统一的登录处理
        return extractedLoginResult(user);
    }

    /**
     * 封装公共登录处理响应
     */
    public LoginVO extractedLoginResult(User user) {
        LoginVO result = UserConverter.instance.userToLoginVo(user);
        String uuid = UUID.randomUUID().toString();
        result.setAccessToken(jwtTokenUtil.createAccessTokenByAdmin(uuid));
        result.setRefreshToken(jwtTokenUtil.createRefreshTokenByAdmin(uuid));
        redisCache.setCacheObject(RedisKeys.getAdminOnlinePrefix(uuid), user, jwtProperties.getAdminRefreshExp(), TimeUnit.DAYS);
        //清空用户权限编码缓存
        return result;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public LoginVO extractedRegister(RegisterDTO dto) {
        //用户存在直接登录返回LoginVo
        User user = UserConverter.instance.registerConverter(dto);
        //直接手机登录注册是没有设置密码的
        try {
            if (StringUtils.hasLength(dto.getPassword())) {
                user.setSalt(EncryptUtil.getSalt());
                String encode = EncryptUtil.encode(RSAUtils.decrypt(itBeastProperties.getPrivateKey(),dto.getPassword()), user.getSalt());
                user.setPassword(encode);
            }
        } catch (Exception e) {
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
        if(!save(user)){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
        //关联默认角色
        roleService.authDefaultRole(user.getId());
        return extractedLoginResult(user);
    }

    @Override
    public PageResult<UserVO> pageQuery(PageUserDTO dto) {
        List<Long> deptIds = new ArrayList<>();
        if (dto.getDeptId() != null) {
            deptService.selectChildListById(dto.getDeptId(), deptIds);
            deptIds.add(dto.getDeptId());
            dto.setDeptIds(deptIds);
        }
        Integer offset = (dto.getCurrent() - 1) * dto.getSize();
        List<UserVO> list = getBaseMapper().pageUser(dto, offset, dto.getSize());
        List<Dept> allList = deptService.list(new LambdaQueryWrapper<Dept>().select(Dept::getId, Dept::getParentId, Dept::getName).eq(Dept::getIsDeleted, DeletedEnum.NO.getValue()));
        return PageResult.getPage(list.stream().filter(user -> {
            user.setDeptName(TreeUtil.getDeptHierarchicalNameById(allList, user.getDeptId()));
            user.setPostName(postService.getPostName(user.getPostId()));
            return true;
        }).collect(Collectors.toList()), getBaseMapper().getPageUserTotal(dto));
    }

    /**
     * 校验手机号
     *
     * @param dto
     */
    private void checkUsername(UserDTO dto) {
        if (getOne(new LambdaQueryWrapper<User>().select(User::getId).ne(dto.getId() != null, User::getId, dto.getId()).eq(User::getUsername, dto.getUsername()).eq(User::getIsDeleted, DeletedEnum.NO.getValue())) != null) {
            throw new BizException(ResponseCode.USER_NAME_EXIST);
        }
    }

    /**
     * 校验手机号
     *
     * @param dto
     */
    private void checkPhone(UserDTO dto) {
        if (StringUtils.hasLength(dto.getPhone()) && !RegexUtil.mobileInvalid(dto.getPhone())) {
            throw new BizException(ResponseCode.PHONE_VALID_ERROR);
        }
        if (StringUtils.hasLength(dto.getPhone()) && getOne(new LambdaQueryWrapper<User>().select(User::getId).ne(dto.getId() != null, User::getId, dto.getId()).eq(User::getPhone, dto.getPhone()).eq(User::getIsDeleted, DeletedEnum.NO.getValue())) != null) {
            throw new BizException(ResponseCode.USER_PHONE_EXIST);
        }
    }

    /**
     * 校验邮箱
     *
     * @param dto
     */
    private void checkEmail(UserDTO dto) {
        if (!StringUtils.hasLength(dto.getPhone()) && !StringUtils.hasLength(dto.getEmail())) {
            throw new BizException(ResponseCode.PHONE_OR_EMAIL_EXIST);
        }
        if (StringUtils.hasLength(dto.getEmail()) && !RegexUtil.emailInvalid(dto.getEmail())) {
            throw new BizException(ResponseCode.EMAIL_VALID_ERROR);
        }
        if (StringUtils.hasLength(dto.getEmail()) && getOne(new LambdaQueryWrapper<User>().select(User::getId).ne(dto.getId() != null, User::getId, dto.getId()).eq(User::getEmail, dto.getEmail()).eq(User::getIsDeleted, DeletedEnum.NO.getValue())) != null) {
            throw new BizException(ResponseCode.USER_EMAIL_EXIST);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(UserDTO dto) {
        checkUsername(dto);
        //校验手机号
        checkPhone(dto);
        checkEmail(dto);
        User user = UserConverter.instance.userDtoToUser(dto);
        user.setSalt(EncryptUtil.getSalt());
        user.setPassword(EncryptUtil.encode(SystemConstant.DEFAULT_PASSWORD, user.getSalt()));
        if (!save(user)) {
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
        //保存用户角色关联表数据
        if (dto.getRoleIds() != null && !dto.getRoleIds().isEmpty()) {
            userRoleService.batchInsertUserRole(user.getId(), dto.getRoleIds());
        }

    }

    @Override
    public UserDetailVO detail(Long userId) {
        User user = getById(userId);
        List<Long> roleIds = userRoleService.getRoleIdsByUserId(userId);
        UserDetailVO result = UserConverter.instance.userToUserDetailVo(user);
        if (roleIds != null && !roleIds.isEmpty()) {
            result.setRoleIds(roleIds);
            result.setRoles(RoleConverter.instance.roleToRoleOptionVo(roleService.list(new LambdaQueryWrapper<Role>().select(Role::getId, Role::getName).in(Role::getId, roleIds))));
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(UserDTO dto) {
        checkUsername(dto);
        //校验手机号
        checkPhone(dto);
        checkEmail(dto);
        User user = UserConverter.instance.userDtoToUser(dto);
        if (!updateById(user)) {
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }

        //删除旧的用户角色关联表数据
        userRoleService.removeUserRoleByUserId(dto.getId());
        //保存用户角色关联表数据
        if (dto.getRoleIds() != null && !dto.getRoleIds().isEmpty()) {
            userRoleService.batchInsertUserRole(user.getId(), dto.getRoleIds());
        }
    }

    @Override
    public void remove(List<Long> ids) {
        User user = new User();
        user.setIsDeleted(DeletedEnum.YES.getValue());
        if (!update(user, new LambdaQueryWrapper<User>().in(User::getId, ids))) {
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public void resetPwd(Long userId) {
        User user = new User();
        user.setId(userId);
        user.setSalt(EncryptUtil.getSalt());
        user.setPassword(EncryptUtil.encode(SystemConstant.DEFAULT_PASSWORD, user.getSalt()));
        if (!updateById(user)) {
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public ProfileVO getProfile(Long userId) {
        User user = getById(userId);
        if (user == null) {
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        ProfileVO result = UserConverter.instance.userToProfileVo(user);
        List<Dept> list = deptService.list(new LambdaQueryWrapper<Dept>().select(Dept::getId, Dept::getParentId, Dept::getName).eq(Dept::getIsDeleted, DeletedEnum.NO.getValue()));
        result.setDeptName(TreeUtil.getDeptHierarchicalNameById(list, user.getDeptId()));
        result.setRoleName(userRoleService.getRoleNameByUserId(userId));
        return result;
    }

    @Override
    public String getUserName(Long id) {
        User user = getById(id);
        return user==null?null:user.getUsername();
    }

    @Override
    public String getRealName(Long id) {
        User user = getById(id);
        return user==null?null:user.getRealName();
    }
}

