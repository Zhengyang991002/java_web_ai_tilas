package com.zzy.service;

import com.zzy.pojo.PageResult;
import com.zzy.pojo.Student;
import com.zzy.pojo.StudentQueryParam;
import java.util.List;

public interface StudentService {
  PageResult pageFind(StudentQueryParam studentQueryParam);

  void addStudent(Student student);

  Student findById(Integer id);

  void updateById(Student student);

  void deleteByIds(List<Integer> ids);

  void violationCommitted(Integer id, Integer score);
}
