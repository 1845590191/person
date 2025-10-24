package com.project.service;

import com.project.domain.Battery;
import com.project.domain.Chargecase;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 *  充电宝业务层接口<br>
 * 〈业务层接口〉
 *
 */
public interface BatteryService {

    //查询全部可用充电宝（不包括不可用）
    public List<Battery> findAllBattery();

    //查询全部空闲充电宝
    public List<Battery> findAvailableBattery();

    //查询剩余可用充电宝数量
    public int countAvailableBattery();

    //查询全部借出充电宝
    public List<Battery> findUsingBattery();

    //查询借出充电宝数量
    public int countUsingBattery();

    //查询全部不可使用充电宝
    public List<Battery> findUnusedBattery();

    //查询不可使用充电宝数量
    public int countUnusedBattery();

    //修改充电宝为空闲
    public void setBatteryAvailable(Integer battery_id);

    //修改充电宝为正在使用中
    public void setBatteryUsing(Integer battery_id);

    //修改充电宝为不可用
    public void setBatteryUnused(Integer battery_id);

    //删除不可用充电宝
    public void deleteBattery(Integer battery_id);

    //添加新充电宝
    public void addNewBattery(Battery battery);


}
