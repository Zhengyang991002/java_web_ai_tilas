package com.zzy.service;

import com.zzy.pojo.Clazz;
import com.zzy.pojo.ClazzQueryParam;
import com.zzy.pojo.PageResult;
import java.util.List;

public interface ClazzService{

  // 分页查询班级
  PageResult pageFind(ClazzQueryParam clazzQueryParam);

  // 添加班级
  void save(Clazz clazz);

  Clazz findById(Integer id);

  void update(Clazz clazz);

  void deleteById(Integer id);

  List<Clazz> findAll();
}
