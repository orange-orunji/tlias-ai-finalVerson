package org.example.tliaspojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StuCountReport {
    private List<String> clazzList;
    private List<Object> dataList;
}
