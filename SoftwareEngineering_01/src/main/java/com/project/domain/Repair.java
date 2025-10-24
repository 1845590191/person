package com.project.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Repair {
    private Integer repair_id;
    private String repair_state;
    private String repair_name;
    private Integer supplier_id;
    private Supplier supplier;//外键
}
