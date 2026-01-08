package com.itbeast.config;

import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.itbeast.common.enums.DateFormatterEnum;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class JacksonConfiguration {

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer jackson2ObjectMapperBuilderCustomizer() {
        
        return builder -> {
            // 设置 LocalDate 和 LocalDateTime 反序列化器
            builder.deserializerByType(LocalDate.class,new LocalDateDeserializer(DateFormatterEnum.YMD.getFormatter()));
            builder.deserializerByType(LocalDateTime.class,new LocalDateTimeDeserializer(DateFormatterEnum.YMD_HM.getFormatter()));
            
            // 设置 LocalDate 和 LocalDateTime 序列化器
            builder.serializerByType(LocalDate.class,new LocalDateSerializer(DateFormatterEnum.YMD.getFormatter()));
            builder.serializerByType(LocalDateTime.class,new LocalDateTimeSerializer(DateFormatterEnum.YMD_HM.getFormatter()));
        };
    }
}