package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class RecordTimeAspect {

  @Around("execution(* com.itheima.service.impl.*.*(..))")
  public Object RecordTime(ProceedingJoinPoint joinPoint) throws Throwable {
    // time before start
    Long beginTime = System.currentTimeMillis();
    // running target method
    Object result = joinPoint.proceed();
    // time after the end
    Long endTime = System.currentTimeMillis();
    log.info("Execution time for method: {} is {}ms:", joinPoint.getSignature(), endTime - beginTime);
    return result;
  }
}
