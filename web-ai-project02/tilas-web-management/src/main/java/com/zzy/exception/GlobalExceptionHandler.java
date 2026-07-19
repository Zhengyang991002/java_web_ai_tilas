package com.zzy.exception;

import com.zzy.pojo.Result;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler
  public Result handleException(Exception e) {
    log.error("Exception caught in GlobalExceptionHandler: ", e);
    return Result.error("Exception caught in GlobalExceptionHandler");
  }

  @ExceptionHandler
  public Result handleDuplicateKeyException(DuplicateKeyException e) {
    log.error("Exception caught in GlobalExceptionHandler: ", e);
    String message = e.getMessage();
    int i = message.indexOf("Duplicate entry");
    String errorMessage = message.substring(i);
    String[] arr = errorMessage.split(" ");
    return Result.error("Duplicate Key found: " + arr[2]);
  }

  @ExceptionHandler(BusinessException.class)
  public Result handleBusinessException(BusinessException e) {
    log.error("Business Exception caught: ", e);
    return Result.error(e.getMessage());
  }
}
