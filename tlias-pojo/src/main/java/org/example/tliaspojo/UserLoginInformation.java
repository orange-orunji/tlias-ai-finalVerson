package org.example.tliaspojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginInformation {
    private Integer id;
    private String username;
    private String password;
    private String token;
}
