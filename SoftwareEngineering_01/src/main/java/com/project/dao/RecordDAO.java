package com.project.dao;

import com.project.domain.Applirecord;
import com.project.domain.Record;
import org.apache.ibatis.annotations.*;
import org.apache.ibatis.mapping.FetchType;

import java.sql.Timestamp;
import java.util.List;

public interface RecordDAO {

    //查询所有违规记录
    @Select("select * from se_record where record_handing_result is NULL")
    @Results(id = "userOrdersMap", value = {
            @Result(id = true, column = "record_id", property = "record_id"),
            @Result(column = "record_information", property = "record_information"),
            @Result(column = "record_handing_result", property = "record_handing_result"),
            @Result(column = "record_starttime", property = "record_starttime"),
            @Result(column = "record_endtime", property = "record_endtime"),
            @Result(column = "user_id", property = "user_id"),
            @Result(property = "user_name", column = "user_id", one = @One(select = "com.project.dao.UsersDAO.findUserName", fetchType = FetchType.EAGER)),
    })
    public List<Record> SelectAllRecord();

    //插入一条违规记录
    @Insert("Insert into se_record (record_id,record_information,user_id) Values(#{record_id},#{record_information},#{user_id})")
    public void InsertNewRecord(@Param("record_id") String record_id, @Param("record_information") String record_information, @Param("user_id") Integer user_id);

    //查询某一条违规记录
    @Select("select record_id from se_record where record_id=#{record_id}")
    public String SelectRecord(String record_id);

    //封禁完毕，移除违规记录
    @Delete("delete from se_record where record_id=#{record_id}")
    public void deleteRecord(String record_id);

    //更新违规记录处理结果
    @Update("update se_record set record_handing_result='用户已经被封禁' where record_id=#{record_id}")
    public void setRecordHandingResult(String record_id);

    //记录封禁开始时间
    @Update("update se_record set record_starttime=#{record_starttime} where record_id=#{record_id}")
    public void setRecordStartTime(@Param("record_starttime")Timestamp record_starttime,@Param("record_id") String record_id);

    //记录封禁结束时间
    @Update("update se_record set record_endtime=#{record_endtime} where record_id=#{record_id}")
    public void setRecordEndTime(@Param("record_endtime")Timestamp record_endtime,@Param("record_id") String record_id);

    //根据记录号查询用户账号
    @Select("select user_id from se_record where record_id=#{record_id}")
    public Integer selectUserID(String record_id);

    //查询用户解封时间
    @Select("select record_endtime from se_record where user_id=#{user_id}")
    public Timestamp selectRecordEndTime(Integer user_id);


}