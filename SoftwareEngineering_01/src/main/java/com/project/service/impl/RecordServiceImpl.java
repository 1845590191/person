package com.project.service.impl;

import com.project.dao.BatteryDAO;
import com.project.dao.OrderDAO;
import com.project.dao.RecordDAO;
import com.project.dao.UsersDAO;
import com.project.domain.Record;
import com.project.service.BatteryService;
import com.project.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service("RecordService")
public class RecordServiceImpl implements RecordService {

    @Autowired
    private UsersDAO usersDAO;

    @Autowired
    private OrderDAO orderDAO;

    @Autowired
    private RecordDAO recordDAO;

    @Autowired
    private BatteryDAO batteryDAO;

    @Override
    public List<Record> SelectAllRecord() {
        return recordDAO.SelectAllRecord();
    }

    @Override
    public boolean findRecord(String record_id) {
        if(recordDAO.SelectRecord(record_id).equals(record_id))
            return true;
        else
            return false;
    }

    @Override
    public void BannedUserRecord(String record_id, String user_name) {
        Integer user_id = usersDAO.selectUserID(user_name);
        Timestamp record_starttime = getNowTimeStamp();
        Timestamp record_endtime = getBannedTimeStamp();

        System.out.println(record_id);
        System.out.println(user_id);
        System.out.println(user_name);

        usersDAO.reUserType(user_id);
        usersDAO.setUserBanned(user_name);
        //recordDAO.deleteRecord(record_id);
        recordDAO.setRecordStartTime(record_starttime,record_id);
        recordDAO.setRecordEndTime(record_endtime,record_id);
        recordDAO.setRecordHandingResult(record_id);

    }

    @Override
    public Integer selectUserID(String record_id) {
        return recordDAO.selectUserID(record_id);
    }

    @Override
    public Timestamp selectRecordEndTime(Integer user_id) {
        return recordDAO.selectRecordEndTime(user_id);
    }

    @Override
    public void deleteRecord(String record_id) {
        recordDAO.deleteRecord(record_id);
    }


    /**
     * 生成当前时间时间戳格式
     *
     * @return Timestamp
     * @author Twilight
     */
    public Timestamp getNowTimeStamp() {
        Date Now = new Date();
        Timestamp timestamp = new Timestamp(Now.getTime());
        return timestamp;
    }

    /**
     * 生成解封时间（7天）时间戳格式
     *
     * @return Timestamp
     * @author Twilight
     */
    public Timestamp getBannedTimeStamp() {
        SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date Now = new Date();
        Timestamp Nowtimestamp = new Timestamp(Now.getTime());
        long BanTime = Now.getTime() + 604800000;

        Timestamp BanTimestamp = Timestamp.valueOf(sdfTime.format(BanTime));

        return BanTimestamp;
    }
}
