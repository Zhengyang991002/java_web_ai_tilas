package com.zzy.mapper;

import com.zzy.pojo.OperateLog;
import java.util.List;
import lombok.Setter;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface LogMapper {
  @Select("select o.*, e.name operate_emp_name from operate_log o left join emp e on o.operate_emp_id = e.id")
  public List<OperateLog> findAll();
}
