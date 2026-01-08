package com.itbeast.config;

import com.itbeast.config.properties.ItBeastProperties;
import javax.annotation.Resource;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.text.MessageFormat;

/**
 * @ClassName: WebAppConfig
 * TODO:类文件简单描述
 * @Author: 小霍
 * @UpdateUser: 小霍
 * @Version: 0.0.1
 */
@Configuration
public class WebAppConfig implements WebMvcConfigurer {
    @Resource
    private ItBeastProperties itBeastProperties;
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler(itBeastProperties.getStorage().getLocal().getMappingPath()).addResourceLocations(MessageFormat.format("{0}:{1}{2}","file",itBeastProperties.getStorage().getLocal().getStoragePath(),"/"));
    }

}