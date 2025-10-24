package com.project.dao;

import com.project.domain.Applirecord;
import com.project.domain.Charge;
import com.project.domain.Manarecord;
import org.apache.ibatis.annotations.*;
import org.apache.ibatis.mapping.FetchType;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ApplirecordDAO {
    //查所有审核中申请的数量
    @Select("Select COUNT(*) From se_applirecord where applirecord_result = 'review' ")
    public int CountfindReviewApplirecord();

    //查询所有审核中的申请
    @Select("select * from se_applirecord where (charge_id=#{charge_id}) and (applirecord_result = 'review')")
    @Results(id = "ReviewAppliresordMap" ,value = {
            @Result(column = "applirecord_id",property = "applirecord_id"),
            @Result(column = "applirecord_info",property = "applirecord_info"),
            @Result(column = "applirecord_begantime",property = "applirecord_begantime"),
            @Result(column = "applirecord_endtime",property = "applirecord_endtime"),
            @Result(column = "applirecord_result",property = "applirecord_result"),
            @Result(column = "supplier_id",property = "supplier_id"),
            @Result(column = "supplier_id",property = "supplier",one = @One(
                    select = "com.project.dao.UsersDAO.findSupplierById",fetchType = FetchType.EAGER
            ))
    })
    public List<Applirecord> FindReviewAppliresord(int charge_id);

    //查询所有已完成的申请
    @Select("select * from se_applirecord where (charge_id=#{charge_id}) and (applirecord_result = 'pass')")
    @Results(id = "PassAppliresordMap" ,value = {
            @Result(column = "applirecord_id",property = "applirecord_id"),
            @Result(column = "applirecord_info",property = "applirecord_info"),
            @Result(column = "applirecord_begantime",property = "applirecord_begantime"),
            @Result(column = "applirecord_endtime",property = "applirecord_endtime"),
            @Result(column = "applirecord_result",property = "applirecord_result"),
            @Result(column = "supplier_id",property = "supplier_id"),
            @Result(column = "supplier_id",property = "supplier",one = @One(
                    select = "com.project.dao.UsersDAO.findSupplierById",fetchType = FetchType.EAGER
            ))
    })
    public List<Applirecord> findPassApplirecord(int charge_id);

    //添加申请
    @Insert("insert into se_applirecord (applirecord_id,applirecord_info,applirecord_begantime,applirecord_result,supplier_id,charge_id)" +
            " values(#{applirecord_id},#{applirecord_info},#{applirecord_begantime},#{applirecord_result},#{supplier_id},#{charge_id}) ")
    void addApplirecord(Applirecord applirecord);


}
