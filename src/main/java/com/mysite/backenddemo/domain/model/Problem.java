package com.mysite.backenddemo.domain.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Problem {
    private Integer id;
    private String content;
    private String title;
    private String sorted;
    private String solution;
    private boolean solved;
}
