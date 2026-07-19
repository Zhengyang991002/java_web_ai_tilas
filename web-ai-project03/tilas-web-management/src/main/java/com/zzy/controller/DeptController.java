package com.zzy.controller;

import com.zzy.anno.Log;
import com.zzy.pojo.Dept;
import com.zzy.pojo.Result;
import com.zzy.service.DeptService;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {
  private final DeptService deptService;
  // Method 1:
  //private static final Logger log = LoggerFactory.getLogger(DeptController.class);
  @Autowired
  public DeptController(DeptService deptService) {
    this.deptService = deptService;
  }

  //  @RequestMapping(value = "/depts", method = RequestMethod.GET)
  @GetMapping
  public Result list() {
    log.info("List all departments: ");
    List<Dept> deptList = deptService.findAll();
    return Result.success(deptList);
  }

  //  @DeleteMapping("/depts")
  //  public Result delete(@RequestParam(value = "id", required = false) Integer deptId) {
  //    System.out.println("Deleting dept with ID: " + deptId);
  //    return Result.success();
  //  }

  @DeleteMapping
  @Log
  public Result delete(Integer id) {
    log.info("Deleting dept with ID {}: ", id);
    deptService.deleteById(id);
    return Result.success();
  }

  @PostMapping
  @Log
  public Result add(@RequestBody Dept dept) {
    log.info("Saving dept with name: {}", dept.getName());
    deptService.add(dept);
    return Result.success();
  }

  //  @GetMapping("/depts/{id}")
  //  public Result get(@PathVariable("id") Integer deptId) {
  //    System.out.println("Getting dept with id: " + deptId);
  //    Dept dept = deptService.getByID(deptId);
  //    return Result.success(dept);
  //  }

  @GetMapping("/{id}")
  public Result get(@PathVariable Integer id) {
    log.info("Getting dept with id: {}", id);
    Dept dept = deptService.getById(id);
    return Result.success(dept);
  }

  @PutMapping
  @Log
  public Result update(@RequestBody Dept dept) {
    log.info("Updating dept: {}", dept);
    deptService.update(dept);
    return Result.success();
  }




}
