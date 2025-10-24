package com.project.controller;

import com.project.domain.*;
import com.project.domain.Record;
import com.project.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import static com.project.controller.OrderController.getRandomNum;

/**
     *  记录控制器类<br>
     * 〈充电宝控制层〉
     *
     */
    @Controller
    @RequestMapping("/record")
    public class RecordController {

        @Autowired
        private UsersService usersService;

        @Autowired
        private RecordService recordService;

        @Autowired
        private ApplirecordService applirecordService;

        @Autowired
        private ManarecordService manarecordService;

        @Autowired
        private BatteryService batteryService;

        @Autowired
        private ChargecaseService chargecaseService;

        @RequestMapping("/allRecord")
        public ModelAndView AllRecord(ModelAndView mv){
            List<Record> RecordList = recordService.SelectAllRecord();
            mv.addObject("RecordList",RecordList);
            mv.setViewName("admin_record_RecordList");
            return mv;
        }

        @RequestMapping("/recordResult")
        public ModelAndView recordResult(ModelAndView mv, @RequestParam(value = "record_id") String record_id){

            Integer user_id = recordService.selectUserID(record_id);
            String user_name = usersService.selectUserName(user_id);
            recordService.BannedUserRecord(record_id,user_name);

            List<Record> RecordList = recordService.SelectAllRecord();
            mv.addObject("RecordList",RecordList);
            mv.setViewName("admin_record_RecordList");
            return mv;
        }

        @RequestMapping("/deleteRecord")
        public ModelAndView deleteRecord(ModelAndView mv, @RequestParam(value = "record_id") String record_id){

            recordService.deleteRecord(record_id);
            Integer user_id = recordService.selectUserID(record_id);
            usersService.reUserType(user_id);


            List<Record> RecordList = recordService.SelectAllRecord();
            mv.addObject("RecordList",RecordList);
            mv.setViewName("admin_record_RecordList");
            return mv;
        }
        //所有待审核的申请
        @RequestMapping("/reviewrecord")
        public ModelAndView ReviewApplirecord(ModelAndView mv, HttpServletRequest request){
            HttpSession session = request.getSession();
            Charge charge = (Charge) session.getAttribute("charge");
            String charge_name = charge.getCharge_name();
            Integer charge_id = usersService.selectChargeId(charge_name);
            List<Applirecord> ReviewApplireword = applirecordService.findReviewAppliresord(charge_id);
            mv.addObject("ReviewApplireword",ReviewApplireword);
            mv.setViewName("charge_appli_reviewapplirecord");
                return mv;
        }

        //负责人的所有申请
        @RequestMapping("/passapplireword")
        public ModelAndView AllApplirecord(ModelAndView mv,HttpServletRequest request){
            HttpSession session = request.getSession();
            Charge charge = (Charge) session.getAttribute("charge");
            String charge_name = charge.getCharge_name();
            Integer charge_id = usersService.selectChargeId(charge_name);

            List<Applirecord> ReviewApplireword = applirecordService.findPassApplirecord(charge_id);
            mv.addObject("ReviewApplireword",ReviewApplireword);
            mv.setViewName("charge_appli_allapplirecord");
            return mv;
        }
        //创建新申请
        @RequestMapping("/addapplirecord")
        public ModelAndView addApplirecord(ModelAndView mv, HttpServletRequest request,
                                           String supplier_name,String applirecord_info){
            SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date applirecord_begantime = new Date();
            //Timestamp timestamp = new Timestamp(applirecord_begantime.getTime());
            String applirecord_id = sdfTime.format(applirecord_begantime).replaceAll("[[\\s-:punct:]]", "")
                    + getRandomNum();//生成申请编号
            HttpSession session = request.getSession();
            Charge charge = (Charge) session.getAttribute("charge");
            String charge_name = charge.getCharge_name();
            Integer charge_id = usersService.selectChargeId(charge_name);

            Applirecord applirecord = new Applirecord();
            applirecord.setApplirecord_id(applirecord_id);
            applirecord.setApplirecord_info(applirecord_info);
            applirecord.setApplirecord_begantime(applirecord_begantime);
            applirecord.setApplirecord_result("review");
            applirecord.setCharge_id(usersService.selectChargeId(charge_name));
            applirecord.setSupplier_id(usersService.finfSupplierByname(supplier_name));
            applirecordService.addApplirecord(applirecord);

            List<Applirecord> ReviewApplireword = applirecordService.findReviewAppliresord(charge_id);
            mv.addObject("ReviewApplireword",ReviewApplireword);
            mv.setViewName("charge_appli_reviewapplirecord");
            return mv;
        }
        //查看自己的所有充电箱日志
        @RequestMapping("/findAllCaseManacord")
        public ModelAndView findAllCaseManacord(ModelAndView mv,HttpServletRequest request){
            HttpSession session = request.getSession();
            Charge charge = (Charge) session.getAttribute("charge");
            String charge_name = charge.getCharge_name();
            int charge_id = usersService.selectChargeId(charge_name);
            List<Manarecord> ManarecordList = manarecordService.findAllCaseManacord(charge_id);
            mv.addObject("ManarecordList",ManarecordList);
            mv.setViewName("charge_mana_casemanarecord");
            return mv;
        }
        //查看自己的所有充电宝日志
        @RequestMapping("/findAllBatteryManacord")
        public ModelAndView findAllBatteryManacord(ModelAndView mv,HttpServletRequest request){
            HttpSession session = request.getSession();
            Charge charge = (Charge) session.getAttribute("charge");
            String charge_name = charge.getCharge_name();
            int charge_id = usersService.selectChargeId(charge_name);
            List<Manarecord> ManarecordList = manarecordService.findAllBatteryManacord(charge_id);
            mv.addObject("ManarecordList",ManarecordList);
            mv.setViewName("charge_mana_batterymanarecord");
            return mv;
        }

        //去添加我的充电宝日志
        @RequestMapping("/toAddBatteryManarecord")
        public ModelAndView toAddBatteryManarecord(ModelAndView mv){
            List<Battery> allBatteryList = batteryService.findUnusedBattery();
            List<Repair> allFreeRepair = usersService.findAllRepairBystate("free");

            mv.addObject("allFreeRepair",allFreeRepair);
            mv.addObject("allBatteryList",allBatteryList);
            mv.setViewName("charge_mana_addbatterymanarecord");
            return mv;
        }

        //去添加我的充电箱日志
        @RequestMapping("/toAddCaseManarecord")
        public ModelAndView toAddCaseManarecord(ModelAndView mv){
            List<Chargecase> allCaseList = chargecaseService.findDamagecase();
            List<Repair> allFreeRepair = usersService.findAllRepairBystate("free");

            mv.addObject("allFreeRepair",allFreeRepair);
            mv.addObject("allCaseList",allCaseList);
            mv.setViewName("charge_mana_addcasemanarecord");
            return mv;
        }

        //添加我的充电宝日志
        @RequestMapping("/addBatteryManarecord")
        public ModelAndView addBatteryManarecord(ModelAndView mv,String manarecord_info,
                                                 String repair_name,int battery_id,HttpServletRequest request){

            SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date manarecord_begantime = new Date();
            String manarecord_id = sdfTime.format(manarecord_begantime).replaceAll("[[\\s-:punct:]]", "")
                    + getRandomNum();//生成编号
            HttpSession session = request.getSession();
            Charge charge = (Charge) session.getAttribute("charge");
            String charge_name = charge.getCharge_name();
            int charge_id = usersService.selectChargeId(charge_name);

            Manarecord manarecord = new Manarecord();
            manarecord.setManarecord_id(manarecord_id);
            manarecord.setManarecord_info(manarecord_info);
            manarecord.setManarecord_begintime(manarecord_begantime);
            manarecord.setRepair_id(usersService.findRepairByname(repair_name).getRepair_id());
            manarecord.setManarecord_type("充电宝");
            manarecord.setCharge_id(charge_id);
            manarecord.setBattery_id(battery_id);

            manarecordService.addManarecord(manarecord);
            List<Manarecord> ManarecordList = manarecordService.findAllBatteryManacord(charge_id);
            mv.addObject("ManarecordList",ManarecordList);
            mv.setViewName("charge_mana_batterymanarecord");
            return mv;
        }
        //添加我的充电箱日志
        @RequestMapping("/addCaseManarecord")
        public ModelAndView addCaseManarecord(ModelAndView mv,String manarecord_info,
                                                 String repair_name,int case_id,HttpServletRequest request){

            SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date manarecord_begantime = new Date();
            String manarecord_id = sdfTime.format(manarecord_begantime).replaceAll("[[\\s-:punct:]]", "")
                    + getRandomNum();//生成编号
            HttpSession session = request.getSession();
            Charge charge = (Charge) session.getAttribute("charge");
            String charge_name = charge.getCharge_name();
            int charge_id = usersService.selectChargeId(charge_name);

            Manarecord manarecord = new Manarecord();
            manarecord.setManarecord_id(manarecord_id);
            manarecord.setManarecord_info(manarecord_info);
            manarecord.setManarecord_begintime(manarecord_begantime);
            manarecord.setRepair_id(usersService.findRepairByname(repair_name).getRepair_id());
            manarecord.setManarecord_type("充电箱");
            manarecord.setCharge_id(charge_id);
            manarecord.setCase_id(case_id);

            manarecordService.addManarecord(manarecord);
            List<Manarecord> ManarecordList = manarecordService.findAllCaseManacord(charge_id);
            mv.addObject("ManarecordList",ManarecordList);
            mv.setViewName("charge_mana_casemanarecord");
            return mv;
        }

}
