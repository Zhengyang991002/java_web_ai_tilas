package com.zzy.controller;

import com.zzy.pojo.JobStat;
import com.zzy.pojo.Result;
import com.zzy.pojo.StudentClazzStat;
import com.zzy.service.ReportService;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {
  @Autowired
  private ReportService reportService;

  @GetMapping("/empJobData")
  public Result getEmpJobStat() {
    log.info("Start getEmpJobStat");
    JobStat jobStat = reportService.getEmpJobStat();
    return Result.success(jobStat);
  }

  @GetMapping("/empGenderData")
  public Result getEmpGenderStat() {
    log.info("Start getEmpGenderStat");
    List<Map<String, Object>> list = reportService.getEmpGenderStat();
    return Result.success(list);
  }

  @GetMapping("/studentCountData")
  public Result getStudentCountStat() {
    log.info("Start getStudentCountStat");
    StudentClazzStat studentClazzStat = reportService.getStudentClazzStat();
    return Result.success(studentClazzStat);
  }

  @GetMapping("/studentDegreeData")
  public Result getStudentDegreeStat() {
    log.info("Start getStudentDegreeStat");
    List<Map<String, Object>> list = reportService.getStudentDegreeStat();
    return Result.success(list);
  }
}
