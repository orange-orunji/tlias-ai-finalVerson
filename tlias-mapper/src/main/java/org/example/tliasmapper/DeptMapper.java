package org.example.tliasmapper;

import org.apache.ibatis.annotations.*;
import org.example.tliaspojo.Dept;

import java.util.List;

@Mapper
public interface DeptMapper {
    @Select("select * from dept")
    List<Dept> find();

    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    @Insert("insert into dept(id,name,create_time,update_time) values(null,#{name},#{createTime},#{updateTime})")
    void add(Dept dept);

    @Select("select d.id,d.name,d.create_time,d.update_time from dept d where id = #{id}")
    Dept findById(Integer id);

    @Update("update dept set name = #{name},update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);
}
