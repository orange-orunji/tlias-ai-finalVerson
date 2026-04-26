package org.example.tliasservice.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import jakarta.annotation.Resource;
import org.example.tliasmapper.StudentMapper;
import org.example.tliaspojo.*;
import org.example.tliasservice.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class StudentServiceImpl  implements StudentService {

    @Resource
    private StudentMapper studentMapper;

    @Override
    public Object list(PageStuRequest pageRequest) {
        PageHelper.startPage(pageRequest.getPage(), pageRequest.getPageSize());
        List<Student> list = studentMapper.PageFind(pageRequest);
        Page< Student> page = (Page< Student>) list;
        return new PageResult<>((int)page.getTotal(),list);
    }

    @Override
    public void deleteById(List<Integer> ids) {
        studentMapper.deleteById(ids);
    }

    @Override
    public void add(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        student.setCreateTime(LocalDateTime.now());
        studentMapper.add(student);
    }

    @Override
    public Object getById(Integer id) {
        return studentMapper.getById(id);
    }

    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }

    @Transactional
    @Override
    public void updateStatus(Integer id, short status) {
        Student byId = studentMapper.getById(id);
        byId.setViolationScore((short) (byId.getViolationScore() + status));
        byId.setViolationCount((short) (byId.getViolationCount() + 1));
        studentMapper.update(byId);

    }

    @Override
    public Object getStuDegree() {
        return studentMapper.getStuDegree();
    }

    @Override
    public Object getStuCount() {
        List<Map<String, Object>> list = studentMapper.getStudentCount();
        List<String> clazzList = list.stream().map(map -> map.get("name").toString()).toList();
        List<Object> dataList = list.stream().map(map -> map.get("value")).toList();
        return new StuCountReport(clazzList,dataList);
    }
}
