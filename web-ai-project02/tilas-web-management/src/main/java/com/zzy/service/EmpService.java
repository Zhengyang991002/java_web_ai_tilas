package com.zzy.service;

import com.zzy.pojo.Emp;
import com.zzy.pojo.EmpQueryParam;
import com.zzy.pojo.LoginInfo;
import com.zzy.pojo.PageResult;
import java.util.List;

public interface EmpService {
  //  PageResult pageFind(String name, Integer gender,
  //                      LocalDate begin, LocalDate end,
  //                      Integer pageSize, Integer page);

  PageResult pageFind(EmpQueryParam empQueryParam);

  void add(Emp emp) throws Exception;

  void delete(List<Integer> ids);

  Emp fingById(Integer id);

  void updateById(Emp emp);

  List<Emp> findAll();

  LoginInfo login(Emp emp);
}
