package com.art.steamaccountbook.controller;

import com.art.steamaccountbook.common.BaseResponse;
import com.art.steamaccountbook.common.ResultUtils;
import com.art.steamaccountbook.entity.dto.UserLoginDTO;
import com.art.steamaccountbook.entity.vo.LoginVO;
import com.art.steamaccountbook.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 */
@Slf4j
@RestController
@RequestMapping("/auth")
@Tag(name = "认证管理", description = "认证相关接口")
public class AuthController {
    
    @Resource
    private AuthService authService;
    
    /**
     * 用户登录
     * @param userLoginDTO 登录信息
     * @return token
     */
    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "用户登录接口")
    public BaseResponse<LoginVO> login(@RequestBody UserLoginDTO userLoginDTO) {
        String token = authService.login(userLoginDTO);
        LoginVO loginVO = new LoginVO();
        loginVO.setAccessToken(token);
        return ResultUtils.success(loginVO);
    }
    
    /**
     * 用户登出
     * @return 是否成功
     */
    @PostMapping("/logout")
    @Operation(summary = "用户登出", description = "用户登出接口")
    public BaseResponse<String> logout(HttpServletRequest request) {
        return ResultUtils.success(authService.logout(request));
    }

}