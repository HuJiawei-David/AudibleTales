package org.example.springboot_1.common;

import cn.hutool.core.util.StrUtil;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.example.springboot_1.entity.User;
import org.example.springboot_1.exception.ServiceException;
import org.example.springboot_1.service.UserService;
import org.example.springboot_1.utils.TokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class JwtInterceptor implements HandlerInterceptor {

    @Autowired
    private TokenUtils tokenUtils;

    @Autowired
    private UserService userService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 如果请求的目标是方法
        if (handler instanceof HandlerMethod) {
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            // 检查方法上是否有 @AuthAccess 注解
            AuthAccess authAccess = handlerMethod.getMethodAnnotation(AuthAccess.class);
            if (authAccess != null) {
                // 如果有 @AuthAccess 注解，则直接放行
                return true;
            }
        }

        String token = request.getHeader("token");

        // 执行认证
        if (StrUtil.isBlank(token)) {
            throw new ServiceException("401", "请登录");
        }

        // 验证 Token
        DecodedJWT decodedJWT;
        try {
            decodedJWT = tokenUtils.verifyToken(token);
        } catch (ServiceException e) {
            throw e;
        }

        // 获取用户ID和角色
        String userId = decodedJWT.getSubject();
        String role = decodedJWT.getClaim("role").asString();

        // 根据用户ID查询数据库
        User user = userService.selectId(userId);
        if (user == null) {
            throw new ServiceException("401", "用户不存在");
        }

        // 检查 Token 是否匹配
        if (!token.equals(user.getToken())) {
            throw new ServiceException("401", "无效的Token");
        }

        // 将当前用户信息设置到请求属性中，以便后续使用
        request.setAttribute("currentUser", user);

        return true;
    }
}
