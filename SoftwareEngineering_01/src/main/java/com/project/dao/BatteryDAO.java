package com.project.dao;

import com.project.domain.Battery;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 *  充电宝业务层接口<br>
 * 〈业务层接口〉
 *
 */
@Repository
public interface BatteryDAO {

    //查询全部使用的充电宝（不包括不可用）
    @Select("Select * From se_battery Where battery_state='available' or battery_state='using'")
    public List<Battery> findAllBattery();

    //查询全部空闲充电宝
    @Select("Select * From se_battery Where battery_state='available'")
    public List<Battery> findAvailableBattery();

    //查询剩余空闲充电宝数量
    @Select("Select COUNT(*) From se_battery where battery_state = 'available'")
    public int countAvailableBattery();

    //查询全部借出充电宝
    @Select("Select * From se_battery Where battery_state='using'")
    public List<Battery> findUsingBattery();

    //查询借出充电宝的数量
    @Select("Select COUNT(*) From se_battery where battery_state = 'using'")
    public int countUsingBattery();

    //查询全部不可使用充电宝
    @Select("Select * From se_battery Where battery_state='unused'")
    public List<Battery> findUnusedBattery();

    //查询不可使用充电宝数量
    @Select("Select COUNT(*) From se_battery where battery_state = 'unused'")
    public int countUnusedBattery();

    //修改充电宝状态为正在使用
    @Update("Update se_battery set battery_state = 'using' where battery_id = #{battery_id}")
    public void setBatteryStateUsing(Integer battery_id);

    //修改充电宝状态为空闲
    @Update("Update se_battery set battery_state = 'available' where battery_id = #{battery_id}")
    public void setBatteryStateAvailable(Integer battery_id);

    //修改充电宝状态为不可用
    @Update("Update se_battery set battery_state = 'unused' where battery_id = #{battery_id}")
    public void setBatteryStateUnused(Integer battery_id);

    //删除不可用充电宝
    @Delete("delete from se_battery where battery_id = #{battery_id}")
    public void deleteBattery(Integer battery_id);

    //添加新充电宝
    @Insert("Insert into se_battery (battery_state,battery_capacity,battery_ratecapacity,battery_port) Values(#{battery_state},#{battery_capacity},#{battery_ratecapacity},#{battery_port})")
    public void addNewBattery(Battery battery);


}
