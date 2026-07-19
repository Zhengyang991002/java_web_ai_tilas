package com.zzy.aop;

import com.alibaba.fastjson2.JSON; // 或者使用 Jackson 的 ObjectMapper
import com.zzy.pojo.OperateLog;
import com.zzy.mapper.OperateLogMapper;
import com.zzy.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LogAspect {

  @Autowired
  private OperateLogMapper operateLogMapper;

  // 切入点：拦截 com.zzy.controller 包及其子包下所有带有 @Log 注解的方法
  @Pointcut("@annotation(com.zzy.anno.Log)")
  public void logPointcut() {}

  // 环绕通知
  @Around("logPointcut()")
  public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {
    // 1. 记录开始时间
    long beginTime = System.currentTimeMillis();

    // 2. 执行原始方法
    Object result = null;
    try {
      result = joinPoint.proceed();
    } catch (Throwable e) {
      // 如果方法抛出异常，可以视业务决定是否记录日志，这里选择继续向上抛出
      throw e;
    }

    // 3. 记录结束时间并计算耗时
    long endTime = System.currentTimeMillis();
    long costTime = endTime - beginTime;

    try {
      // 4. 组装日志对象
      OperateLog operateLog = new OperateLog();

      // 操作人 ID（暂时写死，后续可通过 JWT/ThreadLocal 获取）
      Integer operateEmpId = CurrentHolder.getCurrentId();
      operateLog.setOperateEmpId(operateEmpId);

      // 操作时间
      operateLog.setOperateTime(LocalDateTime.now());

      // 目标类的全类名
      String className = joinPoint.getTarget().getClass().getName();
      operateLog.setClassName(className);

      // 目标方法名
      String methodName = joinPoint.getSignature().getName();
      operateLog.setMethodName(methodName);

      // 方法运行参数（转为 JSON 字符串存储）
      Object[] args = joinPoint.getArgs();
      String methodParams = JSON.toJSONString(args);
      // 考虑数据库长度限制，做个截取保护
      if (methodParams.length() > 2000) {
        methodParams = methodParams.substring(0, 1990) + "...";
      }
      operateLog.setMethodParams(methodParams);

      // 返回值（转为 JSON 字符串存储）
      String returnValue = JSON.toJSONString(result);
      if (returnValue != null && returnValue.length() > 2000) {
        returnValue = returnValue.substring(0, 1990) + "...";
      }
      operateLog.setReturnValue(returnValue);

      // 执行耗时
      operateLog.setCostTime(costTime);

      // 5. 异步或同步保存日志（直接调用 mapper 插入）
      operateLogMapper.insert(operateLog);

    } catch (Exception e) {
      // 防止日志记录本身的异常导致主业务回滚
      log.error("日志记录生成失败: ", e);
    }

    // 6. 返回原始方法的执行结果
    return result;
  }
}