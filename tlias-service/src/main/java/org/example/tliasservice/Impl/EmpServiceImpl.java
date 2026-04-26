package org.example.tliasservice.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import jakarta.annotation.Resource;
import org.example.tliasmapper.EmpMapper;
import org.example.tliasmapper.ExprMapper;
import org.example.tliaspojo.*;
import org.example.tliasservice.EmpService;
import org.example.tliasutils.util.JWTUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {

    @Resource
    private EmpMapper empMapper;
    @Resource
    private ExprMapper exprMapper;

    @Override
    public PageResult<Emp> list(PageRequest pageRequest) {
        PageHelper.startPage(pageRequest.getPage(), pageRequest.getPageSize());
        Page<Emp> page  = (Page<Emp>) empMapper.list(pageRequest);
        return new PageResult<>((int) page.getTotal(), page.getResult());
    }

    @Override
    public void deleteById(List<Integer> ids) {
        empMapper.deleteById(ids);
    }

    @Transactional
    @Override
    public void add(Emp emp) throws IOException {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.add(emp);
        if(emp.getExprList() != null){
            exprMapper.add(emp.getId(), emp.getExprList());
        }

    }

    @Override
    public Emp getById(Integer id) {
        return empMapper.findById(id);
    }

    @Override
    public void update(Emp emp) {
        exprMapper.deleteById(emp.getId());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
        if(emp.getExprList() != null){
            exprMapper.add(emp.getId(),emp.getExprList());
        }
    }

    @Override
    public List<Emp> findAll() {
        return empMapper.findAll();
    }

    @Override
    public Object getData() {
        return empMapper.getData();
    }

    @Override
    public Object getJobData() {
        List<Map<String, Object>> jobData = empMapper.getJobData();
        List<String> jobList = jobData.stream().map(map -> map.get("name").toString()).toList();
        List<Object> dataList = jobData.stream().map(map -> map.get("value")).toList();

        return new EmpJobReport(jobList,dataList);
    }

    @Transactional
    @Override
    public Object login(UserLoginInformation user) throws UnsupportedEncodingException {
        UserLoginInformation newUser = empMapper.login(user);
        if (newUser == null){
            throw new RuntimeException("用户名或密码错误");
        }
        Map<String,Object> claims = new HashMap<>();
        claims.put("id",newUser.getId());
        claims.put("username",newUser.getUsername());
        claims.put("password",newUser.getPassword());
        newUser.setToken(JWTUtil.generateJWTToken(claims));
        return newUser;
    }
}
