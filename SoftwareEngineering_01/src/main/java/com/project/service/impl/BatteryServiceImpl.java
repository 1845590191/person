package com.project.service.impl;

import com.project.dao.BatteryDAO;
import com.project.domain.Battery;
import com.project.domain.Chargecase;
import com.project.service.BatteryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *  充电宝服务层接口方法实现<br>
 * 〈Service 实现类〉
 *
 */
@Service("batteryService")
public class BatteryServiceImpl implements BatteryService {
    @Autowired
    private BatteryDAO BatteryDao ;

    @Override
    public List<Battery> findAllBattery() {
        return BatteryDao.findAllBattery();
    }

    @Override
    public List<Battery> findAvailableBattery() {
        return BatteryDao.findAvailableBattery();
    }

    @Override
    public int countAvailableBattery() {
        return BatteryDao.countAvailableBattery();
    }

    @Override
    public List<Battery> findUsingBattery() {
        return BatteryDao.findUsingBattery();
    }

    @Override
    public int countUsingBattery() {
        return BatteryDao.countUsingBattery();
    }

    @Override
    public List<Battery> findUnusedBattery() {
        return BatteryDao.findUnusedBattery();
    }

    @Override
    public int countUnusedBattery() {
        return BatteryDao.countUnusedBattery();
    }

    @Override
    public void setBatteryAvailable(Integer battery_id) {
        BatteryDao.setBatteryStateAvailable(battery_id);
    }

    @Override
    public void setBatteryUsing(Integer battery_id) {
        BatteryDao.setBatteryStateUsing(battery_id);
    }

    @Override
    public void setBatteryUnused(Integer battery_id) {
        BatteryDao.setBatteryStateUnused(battery_id);
    }

    @Override
    public void deleteBattery(Integer battery_id) {
        BatteryDao.deleteBattery(battery_id);
    }

    @Override
    public void addNewBattery(Battery battery) {
        BatteryDao.addNewBattery(battery);
    }


}
