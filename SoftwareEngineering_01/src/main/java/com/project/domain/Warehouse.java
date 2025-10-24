package com.project.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Warehouse {
    private Integer warehouse_id;
    private Integer warehouse_inventory;
    private String warehouse_address;
    private String warehouse_callnum;
}
