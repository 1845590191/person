package com.project.controller;

import com.project.domain.Battery;
import com.project.service.BatteryService;
import com.project.service.OrderService;
import com.project.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

/**
 *  充电宝控制器类<br>
 * 〈充电宝控制层〉
 *
 */
@Controller
@RequestMapping("/battery")
public class BatteryController {

    @Autowired
    private BatteryService batteryService;


    /**
     * 查询所有可用充电宝
     * @param mv
     * @return
     */
    @RequestMapping("/findAllBattery")
    public ModelAndView findAllBattery(ModelAndView mv){
        List<Battery> AllBatteryList = batteryService.findAllBattery();
        mv.addObject("AllBatteryList",AllBatteryList);
        int countAvailableBattery = batteryService.countAvailableBattery();
        int countUsingBattery = batteryService.countUsingBattery();
        int countUnusedBattery = batteryService.countUnusedBattery();
        mv.addObject("countAvailableBattery",countAvailableBattery);
        mv.addObject("countUsingBattery",countUsingBattery);
        mv.addObject("countUnusedBattery",countUnusedBattery);
        mv.setViewName("admin_battery_allBattery");
        return mv;
    }

    /**
     * 查询所有空闲充电宝
     * @param mv
     * @return
     */
    @RequestMapping("/findAvailableBattery")
    public ModelAndView findAvailableBattery(ModelAndView mv){
        List<Battery> AvailableBatteryList = batteryService.findAvailableBattery();
        mv.addObject("AvailableBatteryList",AvailableBatteryList);
        mv.setViewName("admin_battery_availableBattery");
        return mv;
    }

    /**
     * 查询所有借出充电宝
     * @param mv
     * @return
     */
    @RequestMapping("/findUsingBattery")
    public ModelAndView findUsingBattery(ModelAndView mv){
        List<Battery> UsingBatteryList = batteryService.findUsingBattery();
        mv.addObject("UsingBatteryList",UsingBatteryList);
        mv.setViewName("admin_battery_usingBattery");
        return mv;
    }

    /**
     * 查询所有不可用充电宝
     * @param mv
     * @return
     */
    @RequestMapping("/findUnusedBattery")
    public ModelAndView findUnusedBattery(ModelAndView mv){
        List<Battery> UnusedBatteryList = batteryService.findUnusedBattery();
        mv.addObject("UnusedBatteryList",UnusedBatteryList);
        mv.setViewName("admin_battery_unusedBattery");
        return mv;
    }

    /**
     * 设置充电宝不可用
     * @param mv
     * @return
     */
    @RequestMapping("/setBatteryUnused")
    public ModelAndView setBatteryUnused(ModelAndView mv,@RequestParam(value = "battery_id")Integer battery_id){

        batteryService.setBatteryUnused(battery_id);
        List<Battery> AvailableBatteryList = batteryService.findAvailableBattery();
        mv.addObject("AvailableBatteryList",AvailableBatteryList);
        mv.setViewName("admin_battery_availableBattery");
        return mv;
    }

    /**
     * 设置充电宝空闲
     * @param mv
     * @return
     */
    @RequestMapping("/setBatteryAvailable")
    public ModelAndView setBatteryAvailable(ModelAndView mv,@RequestParam(value = "battery_id")Integer battery_id){

        batteryService.setBatteryAvailable(battery_id);

        List<Battery> UnusedBatteryList = batteryService.findUnusedBattery();
        mv.addObject("UnusedBatteryList",UnusedBatteryList);
        mv.setViewName("admin_battery_unusedBattery");
        return mv;
    }

    /**
     * 删除不可用充电宝
     * @param mv
     * @return
     */
    @RequestMapping("/deleteBattery")
    public ModelAndView deleteBattery(ModelAndView mv,@RequestParam(value = "battery_id")Integer battery_id){

        batteryService.deleteBattery(battery_id);
        List<Battery> UnusedBatteryList = batteryService.findUnusedBattery();
        mv.addObject("UnusedBatteryList",UnusedBatteryList);
        mv.setViewName("admin_battery_unusedBattery");
        return mv;
    }

    /**
     * 添加新充电宝
     * @param mv
     * @return
     */
    @RequestMapping("/addBattery")
    public ModelAndView addBattery(ModelAndView mv){

        mv.setViewName("admin_battery_addNewBattery");
        return mv;
    }

    /**
     * 新建充电宝
     * @param mv
     * @return
     */
    @PostMapping("/newBattery")
    public ModelAndView newBattery(ModelAndView mv,String battery_capacity,String battery_ratecapacity,Integer battery_port){
        Battery battery = new Battery();
        battery.setBattery_state("unused");
        battery.setBattery_capacity(battery_capacity);
        battery.setBattery_ratecapacity(battery_ratecapacity);
        battery.setBattery_port(battery_port);
        batteryService.addNewBattery(battery);
        List<Battery> UnusedBatteryList = batteryService.findUnusedBattery();
        mv.addObject("UnusedBatteryList",UnusedBatteryList);
        mv.setViewName("admin_battery_unusedBattery");
        return mv;
    }

}