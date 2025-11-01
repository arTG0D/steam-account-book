package com.art.steamaccountbook.utils;

import cn.dev33.satoken.secure.SaSecureUtil;

/**
 * 密码加密工具类(使用Sa-Token提供的加密方法)
 */
public class BCryptUtils {
    
    /**
     * 加密密码
     * @param password 原始密码
     * @return 加密后的密码
     */
    public static String hashPassword(String password) {
        return SaSecureUtil.sha256(password);
    }
    
    /**
     * 验证密码
     * @param rawPassword 原始密码
     * @param encodedPassword 加密后的密码
     * @return 是否匹配
     */
    public static boolean checkPassword(String rawPassword, String encodedPassword) {
        return encodedPassword.equals(SaSecureUtil.sha256(rawPassword));
    }
}