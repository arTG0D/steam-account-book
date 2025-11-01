package com.art.steamaccountbook.service;


import cn.dev33.satoken.stp.StpUtil;
import com.art.steamaccountbook.entity.domain.User;
import com.art.steamaccountbook.entity.dto.UserLoginDTO;
import com.art.steamaccountbook.enums.ErrorCode;
import com.art.steamaccountbook.exception.BusinessException;
import com.art.steamaccountbook.exception.ThrowUtils;
import com.art.steamaccountbook.mapper.UserMapper;
import com.art.steamaccountbook.utils.BCryptUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AuthService {

    @Resource
    private UserMapper userMapper;

    /**
     * 用户登录
     * @param userLoginDTO 用户登录信息
     * @return token
     */
    public String login(UserLoginDTO userLoginDTO) {
        String username = userLoginDTO.getUsername();
        try {
            // 根据用户名查询用户
            User user = userMapper.selectByUsername(username);

            // 检查用户是否存在
            ThrowUtils.throwIf(user == null, ErrorCode.USER_NOT_EXIST_ERROR);

            // 检查密码是否正确
            ThrowUtils.throwIf(!BCryptUtils.checkPassword(userLoginDTO.getPassword(), user.getPassword()), 
                             ErrorCode.PASSWORD_ERROR);

            // 检查用户状态
            ThrowUtils.throwIf(user.getStatus() == 0, ErrorCode.USER_FORBIDDEN_ERROR);

            // 使用Sa-Token进行登录认证
            StpUtil.login(user.getId());
            StpUtil.getSession().set("username", username);

            // 返回Token
            return StpUtil.getTokenValue();

        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            log.error("用户登录异常: {}", e.getMessage(), e);
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "登录失败");
        }
    }

    /**
     * 用户登出
     * @param request HTTP请求
     * @return 登出结果
     */
    public String logout(HttpServletRequest request) {
        try {
            // 执行登出
            StpUtil.logout();
        } catch (Exception e) {
            log.error("用户登出异常: {}", e.getMessage(), e);
            try {
                StpUtil.logout();
            } catch (Exception ex) {
                log.error("强制登出失败: {}", ex.getMessage(), ex);
            }
        }

        return "登出成功";
    }
}