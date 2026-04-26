package org.example.tliasservice;

import org.example.tliaspojo.PageStuRequest;
import org.example.tliaspojo.Student;

import java.util.List;

public interface StudentService {
    Object list(PageStuRequest pageRequest);

    void deleteById(List<Integer> ids);

    void add(Student student);

    Object getById(Integer id);

    void update(Student student);

    void updateStatus(Integer id, short status);

    Object getStuDegree();

    Object getStuCount();
}
