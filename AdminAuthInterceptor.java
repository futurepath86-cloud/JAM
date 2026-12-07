
package com.futurepath.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AdminAuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        HttpSession session = request.getSession(false);

        Boolean authenticated = session == null
                ? null
                : (Boolean) session.getAttribute("adminAuthenticated");

        if (authenticated == null || !authenticated) {
            response.sendRedirect(
                    request.getContextPath() + "/admin/login"
            );

            return false;
        }

        return true;
    }
}
