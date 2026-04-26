package org.example.tliasmapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;
import org.example.tliaspojo.EmpExpr;

import java.util.List;

@Mapper
public interface ExprMapper {
    void add(Integer id, List<EmpExpr> exprList);


    void deleteById(Integer id);
}
