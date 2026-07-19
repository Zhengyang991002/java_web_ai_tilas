package com.itheima.aop;

import java.util.Arrays;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class DemoAspect {
  //  @Pointcut("execution(* com.itheima.service.impl.*.*(..))")
  //  @Pointcut("execution(public void com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer)))")
  //  @Pointcut("execution(void com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer)))")
  //  @Pointcut("execution(* com.itheima.service.impl.DeptServiceImpl.delete(..)))")
  //  @Pointcut("execution(* com.itheima.service.*.*(java.lang.Integer)))")
  //  @Pointcut("execution(* com.itheima.service.*.*.*(..))")
  //  @Pointcut("execution(* com.itheima.service.DeptService.list(..)) || execution(* com.itheima.service.DeptService.delete(..))")
  //  @Pointcut("execution(* com.itheima.service.DeptService.*(*))") // by interface
  @Pointcut("@annotation(com.itheima.anno.LogOperation)")
  private void ptc() {
  }
  @Before("ptc()")
  public void before(JoinPoint joinPoint) {
    log.info("before");
    // Target Object
    Object target = joinPoint.getTarget();
    log.info("target object is {}", target);
    // Method Name
    String methodName  =  joinPoint.getSignature().getName();
    log.info("methodName is {}", methodName);
    // Class Name
    String className = joinPoint.getTarget().getClass().getName();
    log.info("className is {}", className);
    // Method Parameters
    Object[] args = joinPoint.getArgs();
    log.info("args is {}", Arrays.toString(args));
  }
  @After("ptc()")
  public void after() {
    log.info("after");
  }
  @Around("ptc()")
  public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
    log.info("around: before");
    Object result = joinPoint.proceed();
    log.info("around: after");
    return result;
  }
  @AfterReturning("ptc()")
  public void afterReturning() {
    log.info("afterReturning");
  }
  @AfterThrowing("ptc()")
  public void afterThrowing() {
    log.info("afterThrowing");
  }
}
