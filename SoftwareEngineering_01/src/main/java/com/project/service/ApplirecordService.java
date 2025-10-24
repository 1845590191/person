package com.project.service;

import com.project.domain.Applirecord;
import org.apache.ibatis.annotations.Insert;

import java.util.List;

public interface ApplirecordService {
    //查所有审核中申请的数量
    public int CountfindReviewApplirecord();

    //查所有审核中的申请
    public List<Applirecord> findReviewAppliresord(int charge_id);

    //查询已完成的申请
    public List<Applirecord> findPassApplirecord(int charge_id);

    //添加申请
    void addApplirecord(Applirecord applirecord);
}
