package com.itbeast.config.properties;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2025/1/16
 */
@ConfigurationProperties(prefix = "it-beast")
@Configuration
@Data
public class ItBeastProperties {
    private List<String> excludeUrls;
    private List<Long> superAccount;
    private Storage storage;
    private String privateKey;
    @Getter
    @Setter
    public static class Storage{
        private Local local;
        @Getter
        @Setter
        public static class Local{
            private String storagePath;
            private String address;

            private String mappingPath;
        }
    }
}
