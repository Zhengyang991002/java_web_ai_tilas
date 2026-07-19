package com.zzy.controller;

import com.zzy.anno.Log;
import com.zzy.mapper.StudentMapper;
import com.zzy.pojo.Clazz;
import com.zzy.pojo.ClazzQueryParam;
import com.zzy.pojo.PageResult;
import com.zzy.pojo.Result;
import com.zzy.service.ClazzService;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {

  @Autowired
  private ClazzService clazzService;
  // 分页查询

  @GetMapping
  public Result pageFind(ClazzQueryParam clazzQueryParam) {
    log.info("Pagination inquiry with parameters: {} ", clazzQueryParam);
    PageResult pageResult = clazzService.pageFind(clazzQueryParam);
    return Result.success(pageResult);
  }

  // 添加班级

  @PostMapping
  @Log
  public Result save(@RequestBody Clazz clazz) {
    log.info("Save class: {}", clazz);
    clazzService.save(clazz);
    return Result.success();
  }

  // inquiry class by Id
  @GetMapping("/{id}")
  public Result findById(@PathVariable Integer id) {
    log.info("Find class with id: {}", id);
    Clazz clazz = clazzService.findById(id);
    return Result.success(clazz);

  }

  // update class

  @PutMapping
  @Log
  public Result update(@RequestBody Clazz clazz) {
    Integer id =  clazz.getId();
    log.info("Update class with id: {}", id);
    clazzService.update(clazz);
    return Result.success();

  }

  // delete class by id
  @DeleteMapping("/{id}")
  @Log
  public Result delete(@PathVariable Integer id) {
    log.info("Delete class with id: {}", id);
    clazzService.deleteById(id);
    return Result.success();
  }

  @GetMapping("/list")
  public Result findAll() {
    log.info("Find all clazz: ");
    List<Clazz> list = clazzService.findAll();
    return Result.success(list);
  }





}
