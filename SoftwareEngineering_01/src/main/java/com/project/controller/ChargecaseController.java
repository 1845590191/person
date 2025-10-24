package com.project.controller;

import com.project.domain.*;
import com.project.service.ApplirecordService;
import com.project.service.BatteryService;
import com.project.service.ChargecaseService;
import com.project.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/case")
public class ChargecaseController {

    @Autowired
    private ChargecaseService chargecaseService;
    @Autowired
    private BatteryService batteryService;
    @Autowired
    private ApplirecordService applirecordService;

    @Autowired
    private UsersService usersService;

    @RequestMapping("/chargemaininfo")
    public ModelAndView ChargeMainInfo(ModelAndView mv){
        int countUnusedBattery = batteryService.countUnusedBattery();
        mv.addObject("countUnusedBattery",countUnusedBattery);

        List<Chargecase> Avacase = chargecaseService.findAvaChargecase();
        mv.addObject("Avacase",Avacase);

        int CountfindDamagecase = chargecaseService.CountfindDamagecase();
        mv.addObject("CountfindDamagecase",CountfindDamagecase);

        int CountfindReviewApplirecord = applirecordService.CountfindReviewApplirecord();
        mv.addObject("CountfindReviewApplirecord",CountfindReviewApplirecord);

        mv.setViewName("charge_info_allinfo");
        return mv;
    }
    //待维修的充电箱
    @RequestMapping("/damagecase")
    public ModelAndView allDamageCase(ModelAndView mv){
        List<Chargecase> DamagecasesList = chargecaseService.findDamagecase();
        mv.addObject("DamagecasesList",DamagecasesList);
        mv.setViewName("charge_case_damagecase");
        return mv;
    }

    //待维修的充电宝
    @RequestMapping("/findUnusedBattery")
    public ModelAndView findUnusedBattery(ModelAndView mv){
        List<Battery> UnusedBatteryList = batteryService.findUnusedBattery();
        mv.addObject("UnusedBatteryList",UnusedBatteryList);
        mv.setViewName("charge_battery_damagebattery");
        return mv;
    }

    //所有可用的充电箱
    @RequestMapping("/allavacase")
    public ModelAndView findAvaChCase(ModelAndView mv){
        List<Chargecase> AllcasesList = chargecaseService.findAvaChargecase();
        mv.addObject("AllcasesList",AllcasesList);
        mv.setViewName("charge_case_allcase");
        return mv;
    }
    //所有可用的充电宝
    @RequestMapping("/allavabattery")
    public ModelAndView findAllBattery(ModelAndView mv){
        List<Battery> AllBatteryList = batteryService.findAllBattery();
        mv.addObject("AllBatteryList",AllBatteryList);
        int countAvailableBattery = batteryService.countAvailableBattery();
        int countUsingBattery = batteryService.countUsingBattery();
        int countUnusedBattery = batteryService.countUnusedBattery();
        mv.addObject("countAvailableBattery",countAvailableBattery);
        mv.addObject("countUsingBattery",countUsingBattery);
        mv.addObject("countUnusedBattery",countUnusedBattery);
        mv.setViewName("charge_battery_allbattery");
        return mv;
    }

    //去创建新申请
    @RequestMapping("/toaddapplirecord")
    public ModelAndView toAddApplirecord(ModelAndView mv, HttpServletRequest request){
        HttpSession session = request.getSession();
        Charge charge = (Charge) session.getAttribute("charge");
        List<Supplier> allSupplier = usersService.findAllSupplier();

        mv.addObject("allSupplier",allSupplier);
        mv.addObject("charge",charge);
        mv.setViewName("charge_appli_addapplirecord");
        return mv;
    }

    //报修充电宝
    @RequestMapping("/setBatteryUnused")
    public ModelAndView UpdateDamageBattery(ModelAndView mv,int battery_id){
        batteryService.setBatteryUnused(battery_id);
        List<Battery> UnusedBatteryList = batteryService.findUnusedBattery();
        mv.addObject("UnusedBatteryList",UnusedBatteryList);
        mv.setViewName("charge_battery_damagebattery");
        return mv;
    }

    //报修充电箱
    @RequestMapping("/setChargecaseDamage")
    public ModelAndView UpdateDamageChcase(ModelAndView mv,int chargecase_id){
        chargecaseService.setChargecaseDamage(chargecase_id);
        List<Chargecase> DamagecasesList = chargecaseService.findDamagecase();
        mv.addObject("DamagecasesList",DamagecasesList);
        mv.setViewName("charge_case_damagecase");
        return mv;
    }

    //修好充电箱
    @RequestMapping("/setChargecaseNormal")
    public ModelAndView UpdateAvaCase(ModelAndView mv,int chargecase_id){
        chargecaseService.setChargecaseNormal(chargecase_id);
        List<Chargecase> AllcasesList = chargecaseService.findAvaChargecase();
        mv.addObject("AllcasesList",AllcasesList);
        mv.setViewName("charge_case_allcase");
        return mv;
    }
    //修好充电宝
    @RequestMapping("/setBatteryAvailable")
    public ModelAndView UpdateAvaBattery(ModelAndView mv,int battery_id){
        batteryService.setBatteryAvailable(battery_id);
        List<Battery> AllBatteryList = batteryService.findAllBattery();
        mv.addObject("AllBatteryList",AllBatteryList);
        int countAvailableBattery = batteryService.countAvailableBattery();
        int countUsingBattery = batteryService.countUsingBattery();
        int countUnusedBattery = batteryService.countUnusedBattery();
        mv.addObject("countAvailableBattery",countAvailableBattery);
        mv.addObject("countUsingBattery",countUsingBattery);
        mv.addObject("countUnusedBattery",countUnusedBattery);
        mv.setViewName("charge_battery_allbattery");
        return mv;
    }

}
