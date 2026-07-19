package com.zzy.service;

import com.zzy.pojo.OperateLog;
import com.zzy.pojo.PageResult;

public interface LogService {
  PageResult<OperateLog> findAll(Integer page, Integer pageSize);
}
