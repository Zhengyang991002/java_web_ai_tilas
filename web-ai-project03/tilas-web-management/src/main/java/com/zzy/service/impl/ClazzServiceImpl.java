package com.zzy.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zzy.exception.BusinessException;
import com.zzy.mapper.ClazzMapper;
import com.zzy.mapper.StudentMapper;
import com.zzy.pojo.Clazz;
import com.zzy.pojo.ClazzQueryParam;
import com.zzy.pojo.PageResult;
import com.zzy.service.ClazzService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClazzServiceImpl implements ClazzService {
  private final ClazzMapper clazzMapper;
  private final StudentMapper studentMapper;
  @Autowired
  public ClazzServiceImpl(ClazzMapper clazzMapper, StudentMapper studentMapper) {
    this.clazzMapper = clazzMapper;
    this.studentMapper = studentMapper;
  }
  @Override
  public PageResult<Clazz> pageFind(ClazzQueryParam clazzQueryParam) {
    PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
    List<Clazz> empList = clazzMapper.pageFind(clazzQueryParam);
    Page<Clazz> p = (Page<Clazz>) empList;
    return new PageResult<Clazz> (p.getTotal(), p.getResult());
  }

  @Override
  public void save(Clazz clazz) {
    clazz.setCreateTime(LocalDateTime.now());
    clazz.setUpdateTime(LocalDateTime.now());
    clazzMapper.add(clazz);
  }

  @Override
  public Clazz findById(Integer id) {
    return clazzMapper.findById(id);
  }

  @Override
  public void update(Clazz clazz) {
    clazz.setUpdateTime(LocalDateTime.now());
    clazzMapper.update(clazz);
  }

  @Override
  public void deleteById(Integer id) {
    Integer count = studentMapper.countByClazzId(id);
    if (count > 0) {
      throw new BusinessException("对不起,该班级下有学生,不能直接删除");
    }
    clazzMapper.deleteById(id);

  }

  @Override
  public List<Clazz> findAll() {
    return clazzMapper.findAll();
  }
}
