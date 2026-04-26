package org.example.tliasmapper;

import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.example.tliaspojo.Emp;
import org.example.tliaspojo.ReportResult;
import org.example.tliaspojo.PageRequest;
import org.example.tliaspojo.UserLoginInformation;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    List<Emp> list(PageRequest pageRequest);

    void deleteById(List<Integer> ids);

    @Options(useGeneratedKeys = true, keyProperty = "id")
    void add(Emp emp);

    @Select("select * from emp where id = #{id}")
    Emp findById(Integer id);


    void update(Emp emp);


    List<Emp> findAll();

    @Select("select case gender when 1 then '男性员工' when 2 then '女性员工' end name ,count(gender) value from emp group by gender")
    List<ReportResult> getData();

    @MapKey("name")
    List<Map<String,Object>> getJobData();

    @Select("select id,username,password from emp where username = #{username} and password = #{password}")
    UserLoginInformation login(UserLoginInformation user);
}
