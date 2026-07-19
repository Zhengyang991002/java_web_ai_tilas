package com.zzy.controller;

import com.zzy.anno.Log;
import com.zzy.pojo.Emp;
import com.zzy.pojo.EmpQueryParam;
import com.zzy.pojo.PageResult;
import com.zzy.pojo.Result;
import com.zzy.service.EmpService;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
  private final EmpService empService;
  @Autowired
  public EmpController(EmpService empService) {
    this.empService = empService;
  }

  @GetMapping
  //  public Result PageFind(String name, Integer gender,
  //                         @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
  //                         @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end,
  //                         @RequestParam(defaultValue = "1") Integer page,
  //                         @RequestParam(defaultValue = "10") Integer pageSize) {
  //    log.info("Start Pagination with parameters: {}, {}, {}, {}, {}, {}",
  //        name, gender, begin, end, page, pageSize);
  //    PageResult pageResult = empService.pageFind(name, gender, begin, end, page, pageSize);
  //    return Result.success(pageResult);
  //  }
  public Result PageFind(EmpQueryParam empQueryParam) {
    log.info("Start Pagination with parameters: {}", empQueryParam);
    PageResult pageResult = empService.pageFind(empQueryParam);
    return Result.success(pageResult);
  }

  //Id is needed for adding EmpExpr;
  @PostMapping
  @Log
  public Result add(@RequestBody Emp emp) throws Exception {
    log.info("Start add emp: {}", emp);
    empService.add(emp);
    return Result.success();
  }

  // Method 1: Integer list
  //  @DeleteMapping
  //  public Result delete(Integer[] ids) {
  //    log.info("Start delete emps: {}", Arrays.toString(ids));
  //    empService.delete();
  //    return Result.success();
  //  }

  // Method 2: Array
  @DeleteMapping
  @Log
  public Result delete(@RequestParam List<Integer> ids) {
    log.info("Start delete emps: {}", ids);
    empService.delete(ids);
    return Result.success();
  }

  // Get Info by id

  @GetMapping("/{id}")
  public Result findById(@PathVariable Integer id) {
    log.info("Start find emp by id: {}", id);
    Emp emp = empService.fingById(id);
    return Result.success(emp);
  }

  // update employee information by id
  @PutMapping
  @Log
  public Result updateById(@RequestBody Emp emp) {
    log.info("Start update emp: {}", emp);
    empService.updateById(emp);
    return Result.success();
  }

  // Find all employees

  @GetMapping("/list")
  public Result findAll() {
    log.info("Start find all emps");
    List<Emp> list = empService.findAll();
    return Result.success(list);
  }

}
