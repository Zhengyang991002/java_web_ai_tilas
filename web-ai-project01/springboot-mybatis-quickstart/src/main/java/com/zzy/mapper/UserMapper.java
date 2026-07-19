package com.zzy.mapper;

import com.zzy.pojo.User;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper //Automatically create a implemental class while application starts,
// and register it as a bean in the Spring IOC container.
public interface UserMapper {
  //  @Select("SELECT id, username, password, name, age FROM user")
  // This annotation is used to specify the SQL query
  // that should be executed when the method is called.
  //  // In this case, it will execute a SELECT statement to retrieve all
  // records from the "user" table in the database.
  public List<User> findAll();

  @Delete("delete from user where id = #{id}")
  public Integer deleteById(Integer id);

  @Insert("insert into user (username, password, name, age) values (#{username}, #{password}, #{name}, #{age})")
  public Integer insert(User user);

  @Update("update user set username = #{username}, password = #{password}, name = #{name}, age = #{age} where id = #{id}")
  public Integer update(User user);
  @Select("select * from user where username = #{username} and password = #{password}")
  //  public User selectByUsernamePassword(@Param("username") String username,
  //                                       @Param("password") String password);
  public User selectByUsernamePassword(String username,
                                       String password);
  // @Param is used to specify the parameter names that will be used in the SQL query.
  // In this case, it allows us to use #{username} and #{password} in the SQL query to refer to the method parameters.
  // It can be omitted if springboot is configured to use the actual parameter names, but it is generally recommended to use @Param for clarity and to avoid potential issues with parameter name resolution.
}


