package org.example.tliasmapper;

import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;
import org.example.tliaspojo.PageStuRequest;
import org.example.tliaspojo.ReportResult;
import org.example.tliaspojo.Student;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    List<Student> PageFind(PageStuRequest pageRequest);

    void deleteById(List<Integer> ids);

    void add(Student student);

    Student getById(Integer id);

    void update(Student student);

    List<ReportResult> getStuDegree();

    @MapKey("name")
    List<Map<String,Object>> getStudentCount();
}
