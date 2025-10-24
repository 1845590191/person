package com.project.domain;

import java.awt.*;
import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;
/**
 * 声明违规记录领域对象<br>
 *（记录类）
 */
public class Record implements Serializable {
    private String record_id; //记录编号
    private String record_information; //违规信息
    private String record_handing_result; //处理结果
    private Date record_starttime; //封禁开始时间
    private Date record_endtime; //封禁结束时间
    private Users users; //外键，用户ID连接
    private Integer user_id;
    private String user_name;

    public Record() {
    }

    public Record(String record_id, String record_information, String record_handing_result, Date record_starttime, Date record_endtime, Users users, Integer user_id, String user_name) {
        this.record_id = record_id;
        this.record_information = record_information;
        this.record_handing_result = record_handing_result;
        this.record_starttime = record_starttime;
        this.record_endtime = record_endtime;
        this.users = users;
        this.user_id = user_id;
        this.user_name = user_name;
    }

    public String getRecord_id() {
        return record_id;
    }

    public void setRecord_id(String record_id) {
        this.record_id = record_id;
    }

    public String getRecord_information() {
        return record_information;
    }

    public void setRecord_information(String record_information) {
        this.record_information = record_information;
    }

    public String getRecord_handing_result() {
        return record_handing_result;
    }

    public void setRecord_handing_result(String record_handing_result) {
        this.record_handing_result = record_handing_result;
    }

    public Date getRecord_starttime() {
        return record_starttime;
    }

    public void setRecord_starttime(Date record_starttime) {
        this.record_starttime = record_starttime;
    }

    public Date getRecord_endtime() {
        return record_endtime;
    }

    public void setRecord_endtime(Date record_endtime) {
        this.record_endtime = record_endtime;
    }

    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }

    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    @Override
    public String toString() {
        return "Record{" +
                "record_id='" + record_id + '\'' +
                ", record_information='" + record_information + '\'' +
                ", record_handing_result='" + record_handing_result + '\'' +
                ", record_starttime=" + record_starttime +
                ", record_endtime=" + record_endtime +
                ", users=" + users +
                ", user_id=" + user_id +
                ", user_name='" + user_name + '\'' +
                '}';
    }
}
