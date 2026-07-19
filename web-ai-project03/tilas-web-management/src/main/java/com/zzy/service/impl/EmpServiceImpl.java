package com.zzy.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zzy.mapper.EmpExprMapper;
import com.zzy.mapper.EmpMapper;
import com.zzy.pojo.Emp;
import com.zzy.pojo.EmpExpr;
import com.zzy.pojo.EmpLog;
import com.zzy.pojo.EmpQueryParam;
import com.zzy.pojo.LoginInfo;
import com.zzy.pojo.PageResult;
import com.zzy.service.EmpLogService;
import com.zzy.service.EmpService;
import com.zzy.utils.JwtUtils;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

@Service
public class EmpServiceImpl implements EmpService {
  private final EmpMapper empMapper;
  private final EmpExprMapper empExprMapper;
  private final EmpLogService empLogService;

  public EmpServiceImpl(EmpMapper empMapper, EmpExprMapper empExprMapper, EmpLogService empLogService) {
    this.empMapper = empMapper;
    this.empExprMapper = empExprMapper;
    this.empLogService = empLogService;
  }

  //  // Pagination Query Without PageHelper
  //  @Override
  //  public PageResult<Emp> pageFind(Integer page, Integer pageSize) {
  //    long total = empMapper.count();
  //    Integer start = (page - 1) * pageSize;
  //    List<Emp> empList = empMapper.pageFind(start, pageSize);
  //    return new PageResult<Emp>(total, empList);
  //  }
  // Pagination Query With PageHelper
  //  @Override
  //  public PageResult<Emp> pageFind(Integer page, Integer pageSize) {
  //    PageHelper.startPage(page, pageSize);
  //    List<Emp> empList = empMapper.pageFind();
  //    Page<Emp> p = (Page<Emp>) empList;
  //    return new PageResult<Emp> (p.getTotal(), p.getResult());
  //  }

  // Conditional Pagination Query
  //  @Override
  //  public PageResult<Emp> pageFind(String name, Integer gender,
  //                                  LocalDate begin, LocalDate end,
  //                                  Integer page, Integer pageSize) {
  //    PageHelper.startPage(page, pageSize);
  //    List<Emp> empList = empMapper.pageFind(name, gender, begin, end);
  //    Page<Emp> p = (Page<Emp>) empList;
  //    return new PageResult<Emp> (p.getTotal(), p.getResult());
  //  }


  @Override
  public PageResult<Emp> pageFind(EmpQueryParam empQueryParam) {
    PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
    List<Emp> empList = empMapper.pageFind(empQueryParam);
    Page<Emp> p = (Page<Emp>) empList;
    return new PageResult<Emp> (p.getTotal(), p.getResult());
  }

  //if no rollbackFor, only rolls back when runtime error occurs
  @Transactional(rollbackFor = {Exception.class})
  @Override
  public void add(Emp emp) throws Exception {
    try {
      emp.setCreateTime(LocalDateTime.now());
      emp.setUpdateTime(LocalDateTime.now());
      empMapper.add(emp);
      Integer empId = emp.getId();
      List<EmpExpr> exprList = emp.getExprList();
      if (!CollectionUtils.isEmpty(exprList)) {
        exprList.forEach(empExpr -> {
          empExpr.setEmpId(empId);
        });
        empExprMapper.insertBatch(exprList);
      }
    } finally {
      EmpLog empLog = new EmpLog(null, LocalDateTime.now(), emp.toString());
      empLogService.insertLog(empLog);
    }
  }

  @Override
  @Transactional(rollbackFor = {Exception.class})
  public void delete(List<Integer> ids) {
    // Delete employees by ids
    empMapper.deleteByIds(ids);
    // Delete employee experience by empIds
    empExprMapper.deleteByEmpIds(ids);
  }

  @Override
  public Emp fingById(Integer id) {
    return empMapper.findById(id);
  }

  @Transactional(rollbackFor = {Exception.class})
  @Override
  public void updateById(Emp emp) {
    // update emp basic information by id
    emp.setUpdateTime(LocalDateTime.now());
    empMapper.updateById(emp);
    // delete emp experience information by id
    Integer empId = emp.getId();
    empExprMapper.deleteByEmpIds(Arrays.asList(empId));
    // add emp experience information by id
    List<EmpExpr> exprList = emp.getExprList();
    if (!CollectionUtils.isEmpty(exprList)) {
      exprList.forEach(empExpr -> {
        empExpr.setEmpId(empId);
      });
      empExprMapper.insertBatch(exprList);
    }

  }

  @Override
  public List<Emp> findAll() {
    List<Emp> list = empMapper.findAll();
    return list;
  }

  @Override
  public LoginInfo login(Emp emp) {
    Emp empLogin = empMapper.selectByUsernameAndPassword(emp);
    if (empLogin != null) {
      Map<String, Object> dataMap = new HashMap<>();
      dataMap.put("id", empLogin.getId());
      dataMap.put("username", empLogin.getUsername());
      String jwt = JwtUtils.generateJwt(dataMap);
      return new LoginInfo(empLogin.getId(), empLogin.getUsername(), empLogin.getName(), jwt);
    }
    return null;
  }
}
