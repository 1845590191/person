package com.project.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Chargecase {
    private Integer chargecase_id;
    private String chargecase_state;
    private String chargecase_postate;
    private String chargecase_position;

}
