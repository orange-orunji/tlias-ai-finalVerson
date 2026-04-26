package org.example.tliaspojo;

import lombok.Data;

@Data
public class PageStuRequest {
    private Integer page = 1;
    private Integer pageSize = 10;
    private String name;
    private String clazzId;
    private String degree;

}
