package com.project.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Applirecord {
    private String applirecord_id;
    private String applirecord_info;
    private Date applirecord_begantime;
    private Date applirecord_endtime;
    private String applirecord_result;
    private Integer supplier_id;
    private Integer charge_id;
    private Supplier supplier;
    private Charge charge;
}
