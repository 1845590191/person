package com.project.service.impl;

import com.project.dao.ManarecordDAO;
import com.project.domain.Manarecord;
import com.project.service.ManarecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author 18455
 * @ClassName ManarecordServiceImpl
 * @DATE 2022/11/30 17:21
 * @Description: 类的功能描述
 */
@Service("ManarecordService")
public class ManarecordServiceImpl implements ManarecordService {
    @Autowired
    private ManarecordDAO manarecordDAO;

    @Override
    public List<Manarecord> findAllBatteryManacord(int charge_id) {
        return manarecordDAO.findAllBatteryManacord(charge_id);
    }

    @Override
    public List<Manarecord> findAllCaseManacord( int charge_id) {
        return manarecordDAO.findAllCaseManacord(charge_id);
    }

    @Override
    public void addManarecord(Manarecord manarecord) {
        manarecordDAO.addManarecord(manarecord);
    }

}
