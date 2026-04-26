package org.example.tliasmapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.example.tliaspojo.Clazz;
import org.example.tliaspojo.ClazzResult;
import org.example.tliaspojo.PageRequest;

import java.util.List;

@Mapper
public interface ClazzMapper {
    List<ClazzResult> pageFind(PageRequest pageRequest);

    @Delete("delete from clazz where id = #{id}")
    void deleteById(Integer id);

    void add(Clazz clazz);

    ClazzResult getById(Integer id);

    void update(Clazz clazz);

    List<ClazzResult> list();
}
