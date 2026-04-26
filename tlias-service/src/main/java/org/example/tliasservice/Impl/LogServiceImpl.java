package org.example.tliasservice.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import jakarta.annotation.Resource;
import org.example.tliasmapper.LogMapper;
import org.example.tliaspojo.OperateLog;
import org.example.tliaspojo.PageResult;
import org.example.tliasservice.LogService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogServiceImpl implements LogService {

    @Resource
    private LogMapper logMapper ;
    @Override
    public Object pageFind(Integer page,Integer pageSize) {

        PageHelper.startPage(page, pageSize);
        List<OperateLog> list = logMapper.find();
        Page<OperateLog>   operateLogs = (Page<OperateLog>) list;
        return new PageResult<>((int) operateLogs.getTotal(),list);
    }
}
