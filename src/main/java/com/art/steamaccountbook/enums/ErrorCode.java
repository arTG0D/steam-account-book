package com.art.steamaccountbook.enums;

import lombok.Getter;

/**
 * 自定义错误码
 */
@Getter
public enum ErrorCode {

    SUCCESS(0, "success"),
    PARAMS_ERROR(40000, "请求参数错误"),
    NOT_LOGIN_ERROR(40100, "未登录"),
    NOT_AUTH_ERROR(40101, "无权限"),
    PASSWORD_ERROR(40102, "密码错误"),
    USER_NOT_EXIST_ERROR(40103, "用户不存在"),
    USER_FORBIDDEN_ERROR(40104, "用户被禁用"),
    NOT_TOKEN_MESSAGE(40105, "未能读取到有效 token"),
    INVALID_TOKEN_MESSAGE(40106, "无效 token"),
    TOKEN_TIMEOUT_MESSAGE(40107, "token 已过期"),
    BE_REPLACED_MESSAGE(40108, "账号已被顶下线"),
    KICK_OUT_MESSAGE(40109, "账号已被踢下线"),
    NOT_FOUND_ERROR(40400, "请求数据不存在"),
    FORBIDDEN_ERROR(40300, "禁止访问"),
    SYSTEM_ERROR(50000, "系统异常"),
    OPERATION_ERROR(50001, "操作失败"),
    TSF_ERROR(50100, "TSF服务调用失败"),
    ES_ERROR(50101, "ES服务调用失败"),
    HEALTHCHECK_APP_ERROR(50102, "HealthCheck服务调用失败"),
    IPTABLES_ERROR(50103, "iptables 操作失败"),
    TOO_MANY_REQUEST_ERROR(42900, "请求频繁");

    /**
     * 状态码
     */
    private final int code;

    /**
     * 信息
     */
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

}
