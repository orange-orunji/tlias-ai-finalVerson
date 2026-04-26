package org.example.tliaspojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OperateLog {

    private Integer id; // 日志ID
    private Integer operateEmpId; // 操作人ID
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime operateTime; // 操作时间

    private String className; // 操作类名
    private String methodName; // 操作方法名
    private String methodParams; // 方法参数
    private String returnValue; // 返回值
    private Long costTime; // 耗时(ms)
    private String operateEmpName; // 操作人姓名
}