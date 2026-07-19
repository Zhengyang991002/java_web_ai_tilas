package com.zzy.service.impl;

import com.zzy.exception.BusinessException;
import com.zzy.mapper.DeptMapper;
import com.zzy.mapper.EmpMapper;
import com.zzy.pojo.Dept;
import com.zzy.service.DeptService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeptServiceImpl implements DeptService {
  private final DeptMapper deptMapper;
  private final EmpMapper empMapper;
  @Autowired
  public DeptServiceImpl(DeptMapper deptMapper, EmpMapper empMapper) {
    this.deptMapper = deptMapper;
    this.empMapper = empMapper;
  }
  @Override
  public List<Dept> findAll() {
    return deptMapper.findAll();
  }

  @Override
  public void deleteById(Integer id) {
    Integer count = empMapper.countByDeptId(id);
    if (count > 0) {
      throw new BusinessException("对不起，当前部门下有员工，不能直接删除！");
    }
    deptMapper.deleteById(id);
  }

  @Override
  public void add(Dept dept) {
    dept.setCreateTime(LocalDateTime.now());
    dept.setUpdateTime(LocalDateTime.now());
    deptMapper.add(dept);
  }

  @Override
  public Dept getById(Integer id) {
    return deptMapper.getById(id);
  }

  @Override
  public void update(Dept dept) {
    dept.setUpdateTime(LocalDateTime.now());
    deptMapper.update(dept);
  }
}
