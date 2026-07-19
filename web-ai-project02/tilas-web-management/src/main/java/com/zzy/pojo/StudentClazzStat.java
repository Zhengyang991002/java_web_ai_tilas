package com.zzy.pojo;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentClazzStat {
  private List<String> clazzList;
  private List<Integer> dataList;
}
