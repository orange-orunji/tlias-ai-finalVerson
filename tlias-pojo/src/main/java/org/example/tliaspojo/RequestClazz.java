package org.example.tliaspojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RequestClazz {
    private String name;
    private String room;
    private String beginDate;
    private String endDate;
    private Integer masterId;
    private Integer subject;
}
