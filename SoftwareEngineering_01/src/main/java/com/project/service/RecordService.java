package com.project.service;

import com.project.domain.Record;

import java.sql.Timestamp;
import java.util.List;

/**
 *  违规记录业务层接口<br>
 * 〈业务层接口〉
 *
 */
public interface RecordService {
    //查询所有违规记录
    public List<Record> SelectAllRecord();

    //查询某一条违规记录是否存在
    public boolean findRecord(String record_id);

    //对用户进行封禁
    public void BannedUserRecord(String record_id, String user_name);

    //根据记录编号查找用户账号
    public Integer selectUserID(String record_id);

    //查询用户解封时间
    public Timestamp selectRecordEndTime(Integer user_id);

    //删除违规记录
    public void deleteRecord(String record_id);
}
