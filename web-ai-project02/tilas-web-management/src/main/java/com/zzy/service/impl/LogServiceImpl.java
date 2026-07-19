package com.zzy.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zzy.mapper.LogMapper;
import com.zzy.pojo.OperateLog;
import com.zzy.pojo.PageResult;
import com.zzy.pojo.Result;
import com.zzy.service.LogService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogServiceImpl implements LogService{
  private final LogMapper logMapper;
  @Autowired
  public LogServiceImpl(LogMapper logMapper) {
    this.logMapper = logMapper;
  }
  @Override
  public PageResult<OperateLog> findAll(Integer page, Integer pageSize) {
    PageHelper.startPage(page, pageSize);
    List<OperateLog> logList = logMapper.findAll();
    Page<OperateLog> pageList = (Page<OperateLog>) logList;
    return new PageResult<>(pageList.getTotal(), pageList.getResult());
  }
}
