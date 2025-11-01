package com.art.steamaccountbook.config;

import cn.dev33.satoken.SaManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Sa-Token注解配置类
 */
@Configuration
public class SaTokenAnnotationConfig {
    
    /**
     * 获取SaManager实例
     * @return SaManager
     */
    @Bean
    public SaManager saManager() {
        return new SaManager();
    }
}