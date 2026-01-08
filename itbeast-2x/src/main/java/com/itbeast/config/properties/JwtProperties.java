package com.itbeast.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@ConfigurationProperties(prefix = "jwt")
@Configuration
@Data
public class JwtProperties {
    private String secretKey;
    private String tokenHeader;
    private Long adminAccessExp;
    private Long adminRefreshExp;
    private Long frontAccessExp;
    private Long frontRefreshExp;
    private String issuer;

}