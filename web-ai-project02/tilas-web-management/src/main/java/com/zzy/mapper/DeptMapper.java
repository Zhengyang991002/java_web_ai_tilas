package com.zzy.mapper;

import com.zzy.pojo.Dept;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface DeptMapper {
  // Method 1:
  //  @Results({
  //      @Result(property = "createTime", column = "create_time"),
  //      @Result(property = "updateTime", column = "update_time")
  //  })
  // Method 2:
  //  @Select("SELECT id, name, create_time creatTime, update_time updateTime FROM dept order by update_time desc ")
  // Method 3: .yml configuration
  @Select("SELECT id, name, create_time, update_time FROM dept order by update_time desc ")
  public List<Dept> findAll();

  @Delete("delete from dept where id = #{id}")
  void deleteById(Integer id);

  @Insert("insert into dept ( name, create_time, update_time) values (#{name}, #{createTime}, #{updateTime})")
  void add(Dept dept);

  @Select("select id, name, create_time, update_time from dept where id = #{id}")
  Dept getById(Integer id);

  @Update("update dept set name = #{name}, update_time = #{updateTime} where id = #{id}")
  void update(Dept dept);
}
