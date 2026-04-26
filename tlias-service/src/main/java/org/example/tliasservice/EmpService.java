package org.example.tliasservice;

import org.example.tliaspojo.Emp;
import org.example.tliaspojo.PageRequest;
import org.example.tliaspojo.PageResult;
import org.example.tliaspojo.UserLoginInformation;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.List;

public interface EmpService {
    PageResult list(PageRequest pageRequest);

    void deleteById(List<Integer> ids);

    void add(Emp emp) throws IOException;

    Emp getById(Integer id);

    void update(Emp emp);

    List<Emp> findAll();

    Object getData();

    Object getJobData();

    Object login(UserLoginInformation use) throws UnsupportedEncodingException;
}
