package com.project.dao;

import com.project.domain.Chargecase;
import com.project.domain.Manarecord;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChargecaseDAO {
    //查看可用的充电设备
    @Select("Select * From se_chargecase where chargecase_state = 'normal'")
    public List<Chargecase> findAvaChargecase();

    //查所有损坏的充电箱的数量
    @Select("Select COUNT(*) From se_chargecase where chargecase_state = 'damage' ")
    public int CountfindDamagecase();

    //查所有损坏的充电箱
    @Select("Select * From se_chargecase where chargecase_state = 'damage'")
    public List<Chargecase> findAllDamageCase();

    //修改充电箱状态为damage
    @Update("update se_chargecase set chargecase_state = 'damage' where chargecase_id = #{chargecase_id}")
    void setChargecaseDamage(int chargecase_id);

    //修改充电箱状态为damage
    @Update("update se_chargecase set chargecase_state = 'normal' where chargecase_id = #{chargecase_id}")
    void setChargecaseNormal(int chargecase_id);

    //根据充电箱id查询充电箱
    @Select("select * from se_chargecase where chargecase_id = #{chargecase_id}")
    @Results(id = "ChargecaseByidMap",value = {
            @Result(column = "chargecase_id",property = "chargecase_id"),
            @Result(column = "chargecase_state",property = "chargecase_state"),
            @Result(column = "chargecase_postate",property = "chargecase_postate"),
            @Result(column = "chargecase_position",property = "chargecase_position")
    })
    Chargecase findChargecaseByid(int chargecase_id);
}
