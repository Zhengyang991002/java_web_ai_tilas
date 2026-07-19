package com.zzy.mapper;

import com.zzy.pojo.Clazz;
import com.zzy.pojo.ClazzQueryParam;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ClazzMapper {

  List<Clazz> pageFind(ClazzQueryParam clazzQueryParam);

  void add(Clazz clazz);

  Clazz findById(Integer id);

  void update(Clazz clazz);

  void deleteById(Integer id);

  List<Clazz> findAll();
}
