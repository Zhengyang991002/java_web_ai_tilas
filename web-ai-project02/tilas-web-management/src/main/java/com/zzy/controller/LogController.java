package com.zzy.controller;

import com.zzy.pojo.OperateLog;
import com.zzy.pojo.PageResult;
import com.zzy.pojo.Result;
import com.zzy.service.LogService;
import com.zzy.service.impl.LogServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/log/page")
public class LogController {
  @Autowired
  private LogService logService;

  @GetMapping
  public Result findLog(@RequestParam(name = "page", defaultValue = "1") Integer page,
                        @RequestParam(name ="pageSize", defaultValue = "10") Integer pageSize) {
    log.info("Start log pagination query with page={}, pageSize={}", page, pageSize);
    PageResult<OperateLog> logResult = logService.findAll(page, pageSize);
    return Result.success(logResult);
  }

}
