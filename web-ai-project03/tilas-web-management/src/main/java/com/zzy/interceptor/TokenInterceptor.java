package com.zzy.interceptor;

import com.zzy.utils.CurrentHolder;
import com.zzy.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {
  @Override
  public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                              Object handler, @Nullable Exception ex) throws Exception {
    log.info("afterCompletion...");
    CurrentHolder.remove();
  }

  @Override
  public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
      throws Exception {
    log.info("Token Interceptor start");
    //    String requestURI = request.getRequestURI();
    //    if (requestURI.equals("/login")) {
    //      log.info("It is a login request! Continue.");
    //      return true;
    //    }
    String token = request.getHeader("token");
    if (token == null || token.isEmpty()) {
      log.info("token does not exist!");
      response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
      return false;
    }
    log.info("token exists!");
    try {
      Claims claims = JwtUtils.parseJwt(token);

      // 核心修改：直接通过键名 "id" 获取
      Object idObj = claims.get("id");
      if (idObj == null) {
        log.warn("Token有效，但荷载中缺失 id 字段！");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        return false;
      }

      // 转换为 Integer 并存入 ThreadLocal
      Integer empId = Integer.valueOf(idObj.toString());
      CurrentHolder.setCurrentId(empId);

      log.info("Current operating employee ID is {}", empId);
    } catch (Exception e) {
      // 打印具体堆栈，方便以后排查非预期错误（如Token过期等）
      log.error("Token解析或处理失败: ", e);
      log.info("invalid token!");
      response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
      return false;
    }
    log.info("token is valid!");
    return true;
  }

  @Override
  public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
                         @Nullable ModelAndView modelAndView) throws Exception {
    log.info("postHandle...");
  }
}
