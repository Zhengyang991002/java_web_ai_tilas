package com.zzy.controller;

import com.zzy.anno.Log;
import com.zzy.pojo.PageResult;
import com.zzy.pojo.Result;
import com.zzy.pojo.Student;
import com.zzy.pojo.StudentQueryParam;
import com.zzy.service.StudentService;
import com.zzy.service.impl.StudentServiceImpl;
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
@RequestMapping("/students")
public class StudentController {

  private final StudentService studentService;
  @Autowired
  public StudentController(StudentService studentService) {
    this.studentService = studentService;
  }

  /**
   * student pagination search
   */
  @GetMapping
  public Result pageFind(StudentQueryParam studentQueryParam) {
    log.info("Start pagination inquiry with parameters: {}", studentQueryParam);
    PageResult pageResult = studentService.pageFind(studentQueryParam);
    return Result.success(pageResult);
  }

  /**
   *
   * add student
   */
  @PostMapping
  @Log
  public Result addStudent(@RequestBody Student student) {
    log.info("Start adding student: {}", student);
    studentService.addStudent(student);
    return Result.success();
  }

  /**
   * search student by id (Query output)
   * @param id
   * @return
   */
  @GetMapping("/{id}")
  public Result findById(@PathVariable Integer id) {
    log.info("Start finding student by id: {}", id);
    Student student = studentService.findById(id);
    return Result.success(student);
  }

  /**
   * update student info
   */
  @PutMapping
  @Log
  public Result updateStudent(@RequestBody Student student) {
    log.info("Start updating student by id: {}", student);
    studentService.updateById(student);
    return Result.success();
  }

  /**
   * delete student by id
   */
  @DeleteMapping("/{ids}")
  @Log
  public Result deleteByIds(@PathVariable List<Integer> ids) {
    log.info("Start deleting student by id: {}", ids);
    studentService.deleteByIds(ids);
    return Result.success();
  }

  /**
   * violation count
   */
  @PutMapping("/violation/{id}/{score}")
  @Log
  public Result violation(@PathVariable Integer id, @PathVariable Integer score) {
    log.info("Start updating student by id: {}, score: {}", id, score);
    studentService.violationCommitted(id, score);
    return Result.success();
  }


}
