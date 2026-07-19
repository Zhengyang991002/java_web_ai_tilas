package com.zzy.service.impl;

import com.zzy.mapper.EmpMapper;
import com.zzy.mapper.StudentMapper;
import com.zzy.pojo.JobStat;
import com.zzy.pojo.StudentClazzStat;
import com.zzy.service.ReportService;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ReportServiceImpl implements ReportService{


  private final EmpMapper empMapper;
  private final StudentMapper studentMapper;

  public ReportServiceImpl(EmpMapper empMapper, StudentMapper studentMapper) {
    this.empMapper = empMapper;
    this.studentMapper = studentMapper;
  }

  @Override
  public JobStat getEmpJobStat() {
    List<Map<String, Object>> list = empMapper.jobStat();
    List<String> jobList = list.stream()
        .map(dataMap -> (String) dataMap.get("pos"))
        .toList();

    // 转换为 List<Integer>（处理 count(*) 带来的 Long 类型问题）
    List<Integer> dataList = list.stream()
        .map(dataMap -> {
          Number num = (Number) dataMap.get("num");
          return num != null ? num.intValue() : 0; // 安全转换为 Integer
        })
        .toList();
    return new JobStat(jobList, dataList);
  }

  @Override
  public List<Map<String, Object>> getEmpGenderStat() {

    return empMapper.genderStat();
  }

  @Override
  public StudentClazzStat getStudentClazzStat() {
    List<Map<String, Object>> mapList = studentMapper.studentByClazzStat();
    List<String> classList = mapList.stream()
        .map(dataMap -> (String) dataMap.get("clazz"))
        .toList();
    List<Integer> dataList = mapList.stream()
        .map(dataMap -> {
          Number num = (Number) dataMap.get("num");
          return num != null ? num.intValue() : 0;
        })
        .toList();
    return new StudentClazzStat(classList, dataList);
  }

  @Override
  public List<Map<String, Object>> getStudentDegreeStat() {
    return studentMapper.StudentDegreeStat();
  }
}

