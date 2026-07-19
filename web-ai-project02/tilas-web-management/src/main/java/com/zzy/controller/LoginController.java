package com.zzy.controller;

import com.zzy.pojo.Emp;
import com.zzy.pojo.LoginInfo;
import com.zzy.pojo.Result;
import com.zzy.service.EmpService;
import com.zzy.utils.JwtUtils;
import java.util.HashMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/login")
public class LoginController {
  private final EmpService empService;

  public LoginController(EmpService empService) {
    this.empService = empService;
  }

  @PostMapping
  public Result login(@RequestBody Emp emp) {
    log.info("Start logging in account: {}", emp.getUsername());
    LoginInfo loginInfo = empService.login(emp);
    if (loginInfo != null) {
      return Result.success(loginInfo);
    }
    return Result.error("wrong username or password");
  }
}
