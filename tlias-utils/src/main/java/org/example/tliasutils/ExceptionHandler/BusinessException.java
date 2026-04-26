package org.example.tliasutils.ExceptionHandler;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;

// 自定义业务异常
@EqualsAndHashCode(callSuper = true)
@Data
public class BusinessException extends RuntimeException {
    private Integer code;
    private String msg;

    public BusinessException(Integer code, String msg) {
        super(msg);
        this.code = code;
        this.msg = msg;
    }

}
