package com.zzy.pojo;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpQueryParam {
  private String name;
  private Integer gender;
  @DateTimeFormat(pattern = "yyyy-MM-dd")
  private LocalDate begin;
  @DateTimeFormat(pattern = "yyyy-MM-dd")
  private LocalDate end;
  private Integer page = 1;
  private Integer pageSize = 10;
}
