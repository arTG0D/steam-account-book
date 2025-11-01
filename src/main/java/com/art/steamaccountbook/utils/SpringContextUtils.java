package com.art.steamaccountbook.utils;

import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

/**
 * Spring 上下文获取工具
 */
@Slf4j
@Component
public class SpringContextUtils implements ApplicationContextAware {

    private static ApplicationContext applicationContext;
    private static ConfigurableListableBeanFactory beanFactory;

    @Override
    public void setApplicationContext(@NotNull ApplicationContext applicationContext) throws BeansException {
        SpringContextUtils.applicationContext = applicationContext;
        log.info("SpringContextUtils initialized with ApplicationContext");
    }

    /**
     * 获取 ApplicationContext
     *
     * @return ApplicationContext
     */
    public static ApplicationContext getApplicationContext() {
        return applicationContext;
    }

    /**
     * 获取 BeanFactory
     *
     * @return ConfigurableListableBeanFactory
     */
    public static ConfigurableListableBeanFactory getBeanFactory() {
        if (beanFactory == null && applicationContext instanceof ConfigurableApplicationContext) {
            beanFactory = ((ConfigurableApplicationContext) applicationContext).getBeanFactory();
        }
        return beanFactory;
    }

    /**
     * 发布事件
     *
     * @param event ApplicationEvent
     */
    public static void publishEvent(ApplicationEvent event) {
        applicationContext.publishEvent(event);
    }

    /**
     * 发布事件
     *
     * @param event 事件对象
     */
    public static void publishEvent(Object event) {
        applicationContext.publishEvent(event);
    }

    /**
     * 通过名称获取 Bean
     *
     * @param beanName Bean名称
     * @return Bean实例
     */
    public static Object getBean(String beanName) {
        return applicationContext.getBean(beanName);
    }

    /**
     * 通过 class 获取 Bean
     *
     * @param beanClass Bean类型
     * @param <T>       泛型
     * @return Bean实例
     */
    public static <T> T getBean(Class<T> beanClass) {
        return applicationContext.getBean(beanClass);
    }

    /**
     * 通过名称和类型获取 Bean
     *
     * @param beanName  Bean名称
     * @param beanClass Bean类型
     * @param <T>       泛型
     * @return Bean实例
     */
    public static <T> T getBean(String beanName, Class<T> beanClass) {
        return applicationContext.getBean(beanName, beanClass);
    }

    /**
     * 检查是否包含指定名称的Bean
     *
     * @param beanName Bean名称
     * @return 是否存在
     */
    public static boolean containsBean(String beanName) {
        return applicationContext.containsBean(beanName);
    }

    /**
     * 检查指定Bean是否为单例
     *
     * @param beanName Bean名称
     * @return 是否为单例
     */
    public static boolean isSingleton(String beanName) {
        return applicationContext.isSingleton(beanName);
    }

    /**
     * 获取Bean的类型
     *
     * @param beanName Bean名称
     * @return Bean类型
     */
    public static Class<?> getType(String beanName) {
        return applicationContext.getType(beanName);
    }

    /**
     * 检查Bean类型是否匹配
     *
     * @param beanName Bean名称
     * @param type     目标类型
     * @return 是否匹配
     */
    public static boolean isTypeMatch(String beanName, Class<?> type) {
        return applicationContext.isTypeMatch(beanName, type);
    }

    /**
     * 获取Bean的别名
     *
     * @param beanName Bean名称
     * @return 别名数组
     */
    public static String[] getAliases(String beanName) {
        return applicationContext.getAliases(beanName);
    }

    /**
     * 关闭应用上下文
     */
    public static void close() {
        if (applicationContext instanceof ConfigurableApplicationContext) {
            ((ConfigurableApplicationContext) applicationContext).close();
        }
    }
}
