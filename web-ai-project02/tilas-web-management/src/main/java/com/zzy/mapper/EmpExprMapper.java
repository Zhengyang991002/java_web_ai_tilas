package com.zzy.mapper;

import com.zzy.pojo.EmpExpr;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EmpExprMapper {
  void insertBatch(List<EmpExpr> exprList);

  void deleteByEmpIds(List<Integer> empIds);
}
