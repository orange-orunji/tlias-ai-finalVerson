package org.example.tliaspojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpJobReport {
    private List<String> jobList;
    private List<Object> dataList;
}
