package com.zzy.config;

import com.zzy.interceptor.DemoInterceptor;
import com.zzy.interceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
//  //  @Autowired
//  //  private DemoInterceptor demoInterceptor;
  @Autowired
  private TokenInterceptor tokenInterceptor;

  public void addInterceptors(InterceptorRegistry registry) {
    // intercept all requests
    registry.addInterceptor(tokenInterceptor).addPathPatterns("/**").excludePathPatterns("/login");
  }
}
