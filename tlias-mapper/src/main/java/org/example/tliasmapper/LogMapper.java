package org.example.tliasmapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.example.tliaspojo.OperateLog;

import java.util.List;

@Mapper
public interface LogMapper {

    @Select("select o.id,o.operate_emp_id operateEmpId," +
            "o.operate_time operateTime,o.class_name className," +
            "o.method_name methodName,o.method_params methodParams," +
            "o.return_value returnValue,o.cost_time costTime," +
            "e.name operateEmpName " +
            "from operate_log o left join emp e on o.operate_emp_id = e.id")
    List<OperateLog> find();
}
