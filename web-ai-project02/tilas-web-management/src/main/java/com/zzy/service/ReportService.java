package com.zzy.service;

import com.zzy.pojo.JobStat;
import com.zzy.pojo.StudentClazzStat;
import java.util.List;
import java.util.Map;

public interface ReportService {

  JobStat getEmpJobStat();

  List<Map<String, Object>> getEmpGenderStat();

  StudentClazzStat getStudentClazzStat();

  List<Map<String, Object>> getStudentDegreeStat();
}
