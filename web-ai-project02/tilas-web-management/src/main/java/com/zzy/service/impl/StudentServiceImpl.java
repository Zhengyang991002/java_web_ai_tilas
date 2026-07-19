package com.zzy.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zzy.mapper.StudentMapper;
import com.zzy.pojo.PageResult;
import com.zzy.pojo.Student;
import com.zzy.pojo.StudentQueryParam;
import com.zzy.service.StudentService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {
  @Autowired
  private StudentMapper studentMapper;

  @Override
  public PageResult pageFind(StudentQueryParam studentQueryParam) {
    PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());
    List<Student> list = studentMapper.pageFind(studentQueryParam);
    Page<Student> pageResult = (Page<Student>) list;
    return new PageResult(pageResult.getTotal(), pageResult.getResult());
  }

  @Override
  public void addStudent(Student student) {
    student.setCreateTime(LocalDateTime.now());
    student.setUpdateTime(LocalDateTime.now());
    Short violationCount = 0;
    Short violationScore = 0;
    student.setViolationCount(violationCount);
    student.setViolationScore(violationScore);
    studentMapper.addStudent(student);
  }

  @Override
  public Student findById(Integer id) {
    return studentMapper.findById(id);
  }

  @Override
  public void updateById(Student student) {
    student.setUpdateTime(LocalDateTime.now());
    studentMapper.updateById(student);
  }

  @Override
  public void deleteByIds(List<Integer> ids) {
    studentMapper.deleteByIds(ids);
  }

  @Override
  public void violationCommitted(Integer id, Integer score) {
    studentMapper.violationCommitted(id, score);
  }
}
