package com.project.service.impl;

import com.project.dao.ApplirecordDAO;
import com.project.domain.Applirecord;
import com.project.service.ApplirecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service("applirecordservice")
public class ApplirecordServiceImpl implements ApplirecordService {
    @Autowired
    private ApplirecordDAO applirecordDAO;
    @Override
    public int CountfindReviewApplirecord() {
        return applirecordDAO.CountfindReviewApplirecord();
    }

    @Override
    public List<Applirecord> findReviewAppliresord(int charge_id) {
        return applirecordDAO.FindReviewAppliresord(charge_id);
    }

    @Override
    public List<Applirecord> findPassApplirecord(int charge_id) {
        return applirecordDAO.findPassApplirecord(charge_id);
    }

    @Override
    public void addApplirecord(Applirecord applirecord) {
        applirecordDAO.addApplirecord(applirecord);
    }
}
