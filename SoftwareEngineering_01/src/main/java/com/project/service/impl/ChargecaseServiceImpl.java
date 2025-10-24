package com.project.service.impl;

import com.project.dao.ChargecaseDAO;
import com.project.domain.Chargecase;
import com.project.domain.Manarecord;
import com.project.service.ChargecaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service("chargecaseservice")
public class ChargecaseServiceImpl implements ChargecaseService {
    @Autowired
    private ChargecaseDAO chargecaseDAO;

    @Override
    public List<Chargecase> findAvaChargecase() {
        return chargecaseDAO.findAvaChargecase();
    }


    @Override
    public List<Chargecase> findDamagecase() {return chargecaseDAO.findAllDamageCase();}

    @Override
    public int CountfindDamagecase() {return chargecaseDAO.CountfindDamagecase();}

    @Override
    public void setChargecaseDamage(int chargecase_id) {
        chargecaseDAO.setChargecaseDamage(chargecase_id);
    }

    @Override
    public void setChargecaseNormal(int chargecase_id) {
        chargecaseDAO.setChargecaseNormal(chargecase_id);
    }
}
