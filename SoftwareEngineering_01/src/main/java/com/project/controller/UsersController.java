package com.project.controller;

import com.project.domain.*;
import com.project.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
/**
 * 用户控制器类<br>
 * 〈用户控制层〉
 *
 */
@Controller

@RequestMapping("/users")
public class UsersController {
    @Autowired
    private UsersService usersService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private BatteryService batteryService;

    @Autowired
    private RecordService recordService;
    @Autowired
    private ChargecaseService chargecaseService;
    @Autowired
    private ApplirecordService applirecordService;

    /**
     * 查询所有正常状态用户
     * @param mv
     * @return
     */
    @RequestMapping("/findNormalUsers")
    public ModelAndView findNormalUsers(ModelAndView mv) {
        int countNormalUsers = usersService.countNormalUsers();
        int countRecordUsers = usersService.countRecordUsers();
        int countBannedUsers = usersService.countBannedUsers();
        List<Users> NormalUsersList = usersService.findNormalUsers();
        mv.addObject("countNormalUsers",countNormalUsers);
        mv.addObject("countRecordUsers",countRecordUsers);
        mv.addObject("countBannedUsers",countBannedUsers);
        mv.addObject("NormalUsersList",NormalUsersList);
        mv.setViewName("admin_users_findNormalUsers");
        return mv;
    }
    /**
     * 查询所有被封禁的用户
     * @param mv
     * @return
     */
    @RequestMapping("/findBannedUsers")
    public ModelAndView findBannedUsers(ModelAndView mv) {
        List<Users> BannedUsersList = usersService.findBannedUsers();
        mv.addObject("BannedUsersList",BannedUsersList);
        mv.setViewName("admin_users_bannedUsers");
        return mv;
    }

    /**
     * 转到注册页面
     * @return
     */
    @GetMapping("/register")
    public String register() {
        return "register";
    }

    /**
     * 用户注册
     * @param mv
     * @return
     */
    @PostMapping("/register")
    public ModelAndView insert(
            String user_name,String user_pwd,Integer user_type,String user_state,
            ModelAndView mv) {
        Users user = new Users();
        user.setUser_name(user_name);
        user.setUser_pwd(user_pwd);
        user.setUser_type(user_type);
        user.setUser_state(user_state);
        if (!usersService.selectNumber(user_name)){
            //学号不存在，注册失败，设置失败提示信息，并跳转到注册页面
            mv.addObject("message", "该学号不存在");
            mv.setViewName("register");
        }
        else if(usersService.selectUsername(user_name)){
            // 用户名重复，注册失败，设置失败提示信息，并跳转到注册页面
            mv.addObject("message", "该学号已被注册");
            mv.setViewName("register");
        }
        else{
            // 注册成功
            usersService.insertUsers(user);
            mv.setViewName("success");
        }
        return mv;
    }

    /**
     * 用户登录
     * @param mv
     * @return
     */
    @RequestMapping("/login")
    public ModelAndView login(String user_name,String user_pwd, ModelAndView mv, HttpSession session) {
        //用户
        Users user = new Users();
        user.setUser_name(user_name);
        user.setUser_pwd(user_pwd);
        Integer user_type = usersService.selectType(user_name);
        String user_state = usersService.selectStates(user_name);
        user.setUser_type(user_type);
        user.setUser_state(user_state);
        //管理员
        Admin admin = new Admin();
        admin.setAdmin_name(user_name);
        admin.setAdmin_pwd(user_pwd);
        //负责人
        Charge charge = new Charge();
        charge.setCharge_name(user_name);
        charge.setCharge_pwd(user_pwd);
        //供应商
        Supplier supplier = new Supplier();
        supplier.setSupplier_name(user_name);
        supplier.setSupplier_pwd(user_pwd);
        // 数据库根据登录名和密码查找用户，判断用户登录
        if(usersService.login(user)) {
                // 用户登录成功，将user对象设置到HttpSession作用范围域
                session.setAttribute("user", user);
                Integer user_id = usersService.selectUserID(user_name);
                List<Order> UserOrders = orderService.findUserOrders(user_id);
                List<Order> ProcessOrdersList = orderService.findOrders();
                if(usersService.selectStates(user_name).equals("banned") && getNowTimeStamp().getTime() >= recordService.selectRecordEndTime(user_id).getTime()){
                    usersService.setUserNormal(user_name);
                }
                for(Order order : ProcessOrdersList) {
                    orderService.NoBeganFinished(order.getOrder_id(),order.getBattery_id(),order.getOrder_reserve());
                    if(order.getOrder_begin()!=null) {
                        orderService.NoReturnedRecord(order.getOrder_id(), order.getUser_id(), order.getOrder_begin());
                    }
                    if(order.getOrder_return()!=null){
                        orderService.NoFinishedRecord(order.getOrder_id(),order.getUser_id(),order.getOrder_return());
                    }
                }
                List<Order> UserOrders1 = orderService.findUserOrders(user_id);
                int userReservedOrders = orderService.countUserReservedOrders(user_id);
                int userBeganOrders = orderService.countUserBeganOrders(user_id);
                int userReturnedOrders = orderService.countUserReturnOrders(user_id);
                mv.addObject("userReservedOrders",userReservedOrders);
                mv.addObject("userBeganOrders",userBeganOrders);
                mv.addObject("userReturnedOrders",userReturnedOrders);
                mv.addObject("UserOrders",UserOrders1);
                // 转发到users请求
                mv.setViewName("user_orders_allOrders");
        }
        else if (usersService.findAdmin(admin)) {

//            int countNormalUsers = usersService.countNormalUsers();
//            int countRecordUsers = usersService.countRecordUsers();
//            int countBannedUsers = usersService.countBannedUsers();
//            List<Users> NormalUsersList = usersService.findNormalUsers();
//            mv.addObject("countNormalUsers",countNormalUsers);
//            mv.addObject("countRecordUsers",countRecordUsers);
//            mv.addObject("countBannedUsers",countBannedUsers);
//            mv.addObject("NormalUsersList",NormalUsersList);
            List<Order> ProcessOrdersList = orderService.findOrders();
            for(Order order : ProcessOrdersList) {
                orderService.NoBeganFinished(order.getOrder_id(),order.getBattery_id(),order.getOrder_reserve());
                if(order.getOrder_begin()!=null) {
                    orderService.NoReturnedRecord(order.getOrder_id(), order.getUser_id(), order.getOrder_begin());
                }
                if(order.getOrder_return()!=null){
                    orderService.NoFinishedRecord(order.getOrder_id(),order.getUser_id(),order.getOrder_return());
                }
            }
            List<Order> ProcessOrdersList1 = orderService.findOrders();
            int ReserveOrders = orderService.countReservedOrders();
            int BeginOrders = orderService.countBeganOrders();
            int ReturnOrders = orderService.countReturnedOrders();
            int AvailableBattery = batteryService.countAvailableBattery();
            mv.addObject("ReserveOrders",ReserveOrders);
            mv.addObject("BeginOrders",BeginOrders);
            mv.addObject("ReturnOrders",ReturnOrders);
            mv.addObject("ProcessOrdersList", ProcessOrdersList1);
            mv.addObject("AvailableBattery",AvailableBattery);
            // 管理员登录成功，将user对象设置到HttpSession作用范围域
            session.setAttribute("admin", admin);
            // 转发到admin请求
            mv.setViewName("admin_orders_processOrders");
        }
        else if (usersService.findCharge(charge)){
            session.setAttribute("charge", charge);

            int countUnusedBattery = batteryService.countUnusedBattery();
            mv.addObject("countUnusedBattery",countUnusedBattery);

            List<Chargecase> Avacase = chargecaseService.findAvaChargecase();
            mv.addObject("Avacase",Avacase);

            int CountfindDamagecase = chargecaseService.CountfindDamagecase();
            mv.addObject("CountfindDamagecase",CountfindDamagecase);

            int CountfindReviewApplirecord = applirecordService.CountfindReviewApplirecord();
            mv.addObject("CountfindReviewApplirecord",CountfindReviewApplirecord);

            mv.setViewName("charge_info_allinfo");
        }
        else if(usersService.findSupplier(supplier)){
            mv.setViewName("suppliers_users_AllUsers");
        }
        else{
            // 学号密码错误，登录失败，设置失败提示信息，并跳转到登录页面
            mv.addObject("message", "登录名或密码错误，请重新输入!");
            mv.setViewName("login");
            }
        return mv;
    }

    /**
     * 解封用户
     * @param mv
     * @return
     */
    @RequestMapping("/setUserNormal")
    public ModelAndView setUserNormal(ModelAndView mv, @RequestParam(value = "user_name") String user_name) {

        usersService.setUserNormal(user_name);
        List<Users> NormalUsersList = usersService.findNormalUsers();
        mv.addObject("NormalUsersList",NormalUsersList);
        mv.setViewName("admin_users_findNormalUsers");
        return mv;
    }

    /**
     * 删除正常用户
     * @param mv
     * @return
     */
    @RequestMapping("/deleteNormalUser")
    public ModelAndView deleteNormalUser(ModelAndView mv, @RequestParam(value = "user_name") String user_name) {

        usersService.deleteNormalUser(user_name);

        List<Users> NormalUsersList = usersService.findNormalUsers();
        mv.addObject("NormalUsersList",NormalUsersList);
        mv.setViewName("admin_users_findNormalUsers");
        return mv;
    }

    /**
     * 登出
     *
     */
    @RequestMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "login";
    }

    /**
     * 生成当前时间时间戳格式
     *
     */
    public Timestamp getNowTimeStamp() {
        SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date Now = new Date();
        Timestamp timestamp = new Timestamp(Now.getTime());
        return timestamp;
    }


}