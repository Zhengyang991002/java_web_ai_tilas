package com.zzy.mapper;

import com.zzy.pojo.Emp;
import com.zzy.pojo.EmpQueryParam;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EmpMapper {
  //  // Pagination Query Without PageHelper
  //  /**
  //   * count number of rows
  //   */
  //  @Select("select count(*) from emp e left outer join dept d on e.dept_id = d.id")
  //  public long count();
  //
  //  /**
  //   * pagination query
  //   */
  //  @Select("select e.*, d.name dept_name from emp e left outer join dept d on e.dept_id = d.id " +
  //      "order by e.update_time desc limit #{start}, #{pageSize}")
  //  public List<Emp> pageFind(Integer start, Integer pageSize);
  // Pagination Query with Page Helper
  //  @Select("select e.*, d.name dept_name from emp e left outer join dept d on e.dept_id = d.id " +
  //      "order by e.update_time desc")
  //  List<Emp> pageFind();

  // Conditional Pagination Query with
  //@Select("select e.*, d.name dept_name from emp e left outer join dept d on e.dept_id = d.id " +
  //    "order by e.update_time desc")
  //  List<Emp> pageFind(String name, Integer gender, LocalDate begin, LocalDate end);
  List<Emp> pageFind(EmpQueryParam empQueryParam);

  /**
   * 新增员工数据
   */
  //  @Options(useGeneratedKeys = true, keyProperty = "id")
  //  @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
  //      "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
  void add(Emp emp);

  void deleteByIds(List<Integer> ids);

  Emp findById(Integer id);

  void updateById(Emp emp);

  List<Map<String, Object>> jobStat();
  
  List<Map<String, Object>> genderStat();

  List<Emp> findAll();

  @Select("select count(*) num from emp where dept_id = #{deptId}")
  Integer countByDeptId(Integer deptId);

  @Select("select id, username, name from emp where username = #{username} and password = #{password}")
  Emp selectByUsernameAndPassword(Emp emp);
}
