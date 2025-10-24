package com.project.dao;

import com.project.domain.Manarecord;
import org.apache.ibatis.annotations.*;
import org.apache.ibatis.mapping.FetchType;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ManarecordDAO {
    //查询充电箱日志
    @Select("select * from se_manarecord where manarecord_type ='充电箱' and  charge_id = #{charge_id}")
    @Results(id = "AllCaseManacordMap",value = {
            @Result(column = "manarecord_id",property = "manarecord_id"),
            @Result(column = "manarecord_info",property = "manarecord_info"),
            @Result(column = "manarecord_begintime",property = "manarecord_begintime"),
            @Result(column = "charge_id",property = "charge_id"),
            @Result(column = "repair_id",property = "repair_id"),
            @Result(column = "case_id",property = "case_id"),
            @Result(column = "manarecord_type",property = "manarecord_type"),
            @Result(column = "case_id",property = "chargecase",
                    one = @One(select = "com.project.dao.ChargecaseDAO.findChargecaseByid",fetchType = FetchType.EAGER)),
            @Result(column = "repair_id",property = "repair",
                    one = @One(select = "com.project.dao.UsersDAO.findRepairByid",fetchType = FetchType.EAGER))
    })
    List<Manarecord> findAllCaseManacord(@Param("charge_id") int charge_id);

    //查询充电宝日志
    @Select("select * from se_manarecord where manarecord_type ='充电宝' and  charge_id = #{charge_id}")
    @Results(id = "AllBatteryManacordMap",value = {
            @Result(column = "manarecord_id",property = "manarecord_id"),
            @Result(column = "manarecord_info",property = "manarecord_info"),
            @Result(column = "manarecord_begintime",property = "manarecord_begintime"),
            @Result(column = "charge_id",property = "charge_id"),
            @Result(column = "repair_id",property = "repair_id"),
            @Result(column = "battery_id",property = "battery_id"),
            @Result(column = "manarecord_type",property = "manarecord_type"),
            @Result(column = "repair_id",property = "repair",
                    one = @One(select = "com.project.dao.UsersDAO.findRepairByid",fetchType = FetchType.EAGER))
    })
    List<Manarecord> findAllBatteryManacord(@Param("charge_id") int charge_id);

    //添加我的日志
    @Insert("insert into se_manarecord(manarecord_id,manarecord_info,manarecord_begintime,repair_id,case_id,manarecord_type,charge_id,battery_id)" +
            " values(  #{manarecord_id},  #{manarecord_info},  #{manarecord_begintime}," +
            " #{repair_id},#{case_id},  #{manarecord_type}, #{charge_id},  #{battery_id})")
    void addManarecord(Manarecord manarecord);

}
