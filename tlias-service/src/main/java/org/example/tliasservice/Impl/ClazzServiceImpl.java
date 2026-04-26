package org.example.tliasservice.Impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.example.tliasmapper.ClazzMapper;
import org.example.tliaspojo.*;
import org.example.tliasservice.ClazzService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Resource
    private  ClazzMapper clazzMapper;

    @Override
    public PageResult<ClazzResult> pageFind(PageRequest pageRequest) {
        PageHelper.startPage(pageRequest.getPage(),pageRequest.getPageSize());
        List<ClazzResult> clazzes = clazzMapper.pageFind(pageRequest);
        PageInfo<ClazzResult> clazzPageInfo = new PageInfo<>(clazzes);
        return new PageResult<>((int)clazzPageInfo.getTotal(),clazzes);
    }

    @Override
    public void deleteById(Integer id) {
        clazzMapper.deleteById(id);
    }

    @Override
    public void add(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.add(clazz);
    }

    @Override
    public Object getById(Integer id) {
        return clazzMapper.getById(id);
    }

    @Override
    public void update(ClazzQuray clazzQuray) {
        Clazz clazz = new Clazz();
        if(clazzQuray.getBeginDate() != null){
            clazz.setBegin(LocalDate. parse(clazzQuray.getBeginDate()));
        }
        if(clazzQuray.getEndDate() != null){
            clazz.setEnd(LocalDate.parse(clazzQuray.getEndDate()));
        }
        clazz.setId(clazzQuray.getId());
        clazz.setMasterId(clazzQuray.getMasterId());
        clazz.setRoom(clazzQuray.getRoom());
        clazz.setSubject(clazzQuray.getSubject());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(clazz);
    }

    @Override
    public Object list() {
        return clazzMapper.list();
    }

}
