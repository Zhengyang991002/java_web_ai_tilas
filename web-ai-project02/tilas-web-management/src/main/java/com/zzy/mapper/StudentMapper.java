package com.zzy.mapper;

import com.zzy.pojo.Student;
import com.zzy.pojo.StudentClazzStat;
import com.zzy.pojo.StudentQueryParam;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface StudentMapper {
  @Select("select count(*) from student where clazz_id = #{clazzId}")
  Integer countByClazzId(Integer clazzId);

  List<Student> pageFind(StudentQueryParam studentQueryParam);

  void addStudent(Student student);

  Student findById(Integer id);

  void updateById(Student student);

  void deleteByIds(List<Integer> ids);

  void violationCommitted(Integer id, Integer score);

  List<Map<String, Object>> studentByClazzStat();

  List<Map<String, Object>> StudentDegreeStat();
}
