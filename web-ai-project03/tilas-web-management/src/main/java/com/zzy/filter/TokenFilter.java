package com.zzy.filter;

import com.zzy.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestParam;

@Slf4j
//@WebFilter("/*")
public class TokenFilter implements Filter {


  @Override
  public void init(FilterConfig filterConfig) throws ServletException {
    log.info("TokenFilter init");
  }

  @Override
  public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
                       FilterChain filterChain) throws IOException, ServletException {
    log.info("DemoFilter doFilter start");
    HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
    HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;
    String requestURI = httpServletRequest.getRequestURI();
    if (requestURI.equals("/login")) {
      log.info("It is a login request! Continue.");
      filterChain.doFilter(servletRequest, servletResponse);
      return;
    }
    String token = httpServletRequest.getHeader("token");
    if (token == null || token.isEmpty()) {
      log.info("token does not exist!");
      ((HttpServletResponse) servletResponse).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
      return;
    }
    log.info("token exists!");
    try  {
      JwtUtils.parseJwt(token);
    } catch (Exception e) {
      log.info("invalid token!");
      ((HttpServletResponse) servletResponse).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
      return;
    }
    log.info("token is valid!");
    filterChain.doFilter(servletRequest, servletResponse);
    return;
  }

  @Override
  public void destroy() {
    log.info("TokenFilter destroy");
  }
}
