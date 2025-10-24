package com.project.service;

import com.project.domain.Battery;
import com.project.domain.Manarecord;

import java.util.List;

public interface ManarecordService {
    //查看自己的充电箱日志
    List<Manarecord> findAllCaseManacord(int charge_id);
    //查看自己的充电宝日志
    List<Manarecord> findAllBatteryManacord(int charge_id);
    //添加自己的充电宝日志
    void addManarecord(Manarecord manarecord);

}
