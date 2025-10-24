package com.project.service;


import com.project.domain.Chargecase;
import com.project.domain.Manarecord;

import java.util.List;

public interface ChargecaseService {
    //查看所有的充电箱
    public List<Chargecase> findAvaChargecase();
    //查看所有损坏的充电箱
    public List<Chargecase> findDamagecase();
    //查损坏充电箱的数量
    public int CountfindDamagecase();
    //修改充电箱为损坏
    void setChargecaseDamage(int chargecase_id);
    //修改充电箱为正常
    void setChargecaseNormal(int chargecase_id);

}
