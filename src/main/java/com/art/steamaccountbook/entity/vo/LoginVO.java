package com.art.steamaccountbook.entity.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 登录VO
 */
@Data
public class LoginVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 访问令牌
     */
    private String accessToken;
}