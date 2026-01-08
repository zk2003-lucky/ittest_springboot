package com.itbeast.config;


import com.itbeast.config.secure.AdminTokenFilter;
import com.itbeast.config.secure.FrontTokenFilter;
import javax.servlet.Filter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {
    @Bean
    public AdminTokenFilter adminTokenFilter(){
        return new AdminTokenFilter();
    }
    @Bean
    public FrontTokenFilter frontTokenFilter(){
        return new FrontTokenFilter();
    }
    @Bean
    public FilterRegistrationBean<Filter> adminFilterBean(AdminTokenFilter adminTokenFilter){
        FilterRegistrationBean<Filter> filterRegistrationBean=new FilterRegistrationBean<>();
        filterRegistrationBean.setFilter(adminTokenFilter);
        filterRegistrationBean.setName("adminTokenFilter");
        filterRegistrationBean.addUrlPatterns("/admin/*");
        return filterRegistrationBean;
    }
    @Bean
    public FilterRegistrationBean<Filter> frontFilterBean(FrontTokenFilter frontTokenFilter){
        FilterRegistrationBean<Filter> filterRegistrationBean=new FilterRegistrationBean<>();
        filterRegistrationBean.setFilter(frontTokenFilter);
        filterRegistrationBean.setName("frontTokenFilter");
        filterRegistrationBean.addUrlPatterns("/front/*");
        return filterRegistrationBean;
    }
}
