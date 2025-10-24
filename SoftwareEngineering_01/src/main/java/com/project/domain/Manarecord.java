package com.project.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Manarecord {
    private String manarecord_id;
    private String manarecord_info;
    private Date manarecord_begintime;
    private String manarecord_type;
    private Integer repair_id;
    private Integer case_id;
    private Integer charge_id;
    private Integer battery_id;
    private Repair repair;
    private Chargecase chargecase;
    private Charge charge;
}
