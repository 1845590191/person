package com.project.controller;


import com.project.domain.Order;
import com.project.domain.Users;
import com.project.service.BatteryService;
import com.project.service.OrderService;
import com.project.service.UsersService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 *  订单控制器类<br>
 * 〈订单控制层〉
 *
 */
@Controller
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private UsersService usersService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private BatteryService batteryService;

    /**
     * 查询所有正在进行的订单
     * @param mv
     * @return
     */
    @RequestMapping("/ProcessOrders")
    public ModelAndView ProcessOrders(ModelAndView mv, HttpServletRequest request){



        List<Order> ProcessOrdersList = orderService.findOrders();
        mv.addObject("ProcessOrdersList",ProcessOrdersList);
        int ReserveOrders = orderService.countReservedOrders();
        int BeginOrders = orderService.countBeganOrders();
        int ReturnOrders = orderService.countReturnedOrders();
        int AvailableBattery = batteryService.countAvailableBattery();
        mv.addObject("ReserveOrders",ReserveOrders);
        mv.addObject("BeginOrders",BeginOrders);
        mv.addObject("ReturnOrders",ReturnOrders);
        mv.addObject("AvailableBattery",AvailableBattery);
        mv.setViewName("admin_orders_processOrders");
        return mv;
    }


    /**
     * 查询所有待确认订单
     * @param mv
     * @return
     */
    @RequestMapping("/reservedOrders")
    public ModelAndView ReservedOrders(ModelAndView mv){
        List<Order> reservedOrdersList = orderService.findReservedOrders();
        mv.addObject("reservedOrdersList",reservedOrdersList);

        mv.setViewName("admin_orders_reservedOrders");
        return mv;
    }

    /**
     * 查询所有待归还订单
     * @param mv
     * @return
     */
    @RequestMapping("/beganOrders")
    public ModelAndView BeganOrders(ModelAndView mv){
        List<Order> beganOrdersList = orderService.findBeganOrders();
        mv.addObject("beganOrdersList",beganOrdersList);

        mv.setViewName("admin_orders_beganOrders");
        return mv;
    }

    /**
     * 查询所有待缴费订单
     * @param mv
     * @return
     */
    @RequestMapping("/returnedOrders")
    public ModelAndView ReturnedOrders(ModelAndView mv){
        List<Order> returnedOrdersList = orderService.findReturnedOrders();
        mv.addObject("returnedOrdersList",returnedOrdersList);

        mv.setViewName("admin_orders_returnedOrders");
        return mv;
    }

    /**
     * 查询所有已结束订单
     * @param mv
     * @return
     */
    @RequestMapping("/finishedOrders")
    public ModelAndView FinishedOrders(ModelAndView mv){
        List<Order> finishedOrdersList = orderService.findFinishedOrders();
        mv.addObject("finishedOrdersList",finishedOrdersList);

        mv.setViewName("admin_orders_finishedOrders");
        return mv;
    }

    /**
     * 查询用户正在进行的订单
     * @param mv String
     * @return
     */
    @RequestMapping("/userProcessOrders")
    public ModelAndView UserProcessOrders(ModelAndView mv, HttpServletRequest request){
        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        String user_name = user.getUser_name();
        Integer user_id = usersService.selectUserID(user_name);

        int ReservedOrders = orderService.countUserReservedOrders(user_id);
        int BeganOrders = orderService.countUserBeganOrders(user_id);
        int ReturnedOrders = orderService.countUserReturnOrders(user_id);
        List<Order> UserOrders = orderService.findUserOrders(user_id);

        mv.addObject("ReservedOrders",ReservedOrders);
        mv.addObject("BeganOrders",BeganOrders);
        mv.addObject("ReturnedOrders",ReturnedOrders);

        mv.addObject("UserOrders",UserOrders);
        // 转发到users请求
        mv.setViewName("user_orders_processOrders");
        return mv;
    }

    /**
     * 查询用户待确认的订单
     * @param mv String
     * @return
     */
    @RequestMapping("/userReservedOrders")
    public ModelAndView UserReservedOrders(ModelAndView mv,HttpServletRequest request){

        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        String user_name = user.getUser_name();
        Integer user_id = usersService.selectUserID(user_name);

        List<Order> UserReservedOrders = orderService.findUserReservedOrders(user_id);
        mv.addObject("UserReservedOrders",UserReservedOrders);
        mv.setViewName("user_orders_reservedOrders");
        return mv;
    }


    /**
     * 查询用户待归还的订单
     * @param mv String
     * @return
     */
    @RequestMapping("/userBeganOrders")
    public ModelAndView UserBeganOrders(ModelAndView mv,HttpServletRequest request){

        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        String user_name = user.getUser_name();
        Integer user_id = usersService.selectUserID(user_name);

        List<Order> UserBeganOrders = orderService.findUserBeganOrders(user_id);
        mv.addObject("UserBeganOrders",UserBeganOrders);
        mv.setViewName("user_orders_beganOrders");
        return mv;
    }

    /**
     * 查询用户已结束的订单
     * @param mv String
     * @return
     */
    @RequestMapping("/userFinishedOrders")
    public ModelAndView UserFinishedOrders(ModelAndView mv,HttpServletRequest request){

        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        String user_name = user.getUser_name();
        Integer user_id = usersService.selectUserID(user_name);

        List<Order> UserFinishedOrders = orderService.findUserFinishedOrders(user_id);
        mv.addObject("UserFinishedOrders",UserFinishedOrders);
        mv.setViewName("user_orders_finishedOrders");
        return mv;
    }

    /**
     * 跳转新建订单页面
     * @param mv
     * @return
     */
    @RequestMapping("/createNewOrders")
    public ModelAndView CreateNewOrders(ModelAndView mv, HttpServletRequest request){
        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        mv.addObject("user",user);
        mv.addObject("AvailableBatteryList",batteryService.findAvailableBattery());
        mv.setViewName("user_order_newOrder");
        return mv;
    }

    /**
     * 创建新订单
     * @param mv
     * @return
     */
    @RequestMapping("/newOrder")
    public ModelAndView newOrder(ModelAndView mv,String user_name,Integer battery_id,HttpServletRequest request){
        Integer user_id = usersService.selectUserID(user_name);
        String user_state = usersService.selectStates(user_name);
        if(user_state.equals("normal")) {

            SimpleDateFormat sdfTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date order_reserve = new Date();
            Timestamp timestamp = new Timestamp(order_reserve.getTime());

            //生成订单号
            String order_id = sdfTime.format(order_reserve).replaceAll("[[\\s-:punct:]]", "") + getRandomNum();

            Order order = new Order();
            order.setOrder_id(order_id);
            order.setOrder_reserve(timestamp);
            order.setUser_id(user_id);
            order.setBattery_id(battery_id);
            order.setOrder_state("reserved");

            mv.addObject("order", order);
            orderService.createNewOrder(order);
            batteryService.setBatteryUsing(battery_id);

            int ReservedOrders = orderService.countUserReservedOrders(user_id);
            int BeganOrders = orderService.countUserBeganOrders(user_id);
            int ReturnedOrders = orderService.countUserReturnOrders(user_id);
            List<Order> UserOrders = orderService.findUserOrders(user_id);

            mv.addObject("ReservedOrders",ReservedOrders);
            mv.addObject("BeganOrders",BeganOrders);
            mv.addObject("ReturnedOrders",ReturnedOrders);

            mv.addObject("UserOrders",UserOrders);
            mv.setViewName("user_orders_processOrders");
        }
        else{
            mv.addObject("message", "您已被封禁，无法使用租赁功能！详情请询问管理员。");
            mv.setViewName("user_order_newOrder");
        }
            return mv;

    }

    /**
     * 确认订单开始
     * @param mv
     * @return
     */
    @RequestMapping("/orderBegin")
    public ModelAndView OrderBegin(ModelAndView mv,@RequestParam(value = "order_id")String order_id,HttpServletRequest request){

        Timestamp timestamp = getNowTimeStamp();

        orderService.SetOrderBeginDate(timestamp,order_id);
        orderService.OrderBegin(order_id);
        List<Order> beganOrdersList = orderService.findBeganOrders();
        mv.addObject("beganOrdersList",beganOrdersList);
        mv.setViewName("admin_orders_beganOrders");
        return mv ;
    }

    /**
     * 确认订单归还
     * @param mv
     * @return
     */
    @RequestMapping("/orderReturn")
    public ModelAndView OrderReturn(ModelAndView mv,@RequestParam(value = "order_id")String order_id,HttpServletRequest request){

        Timestamp timestamp = getNowTimeStamp();

        orderService.SetOrderReturnDate(timestamp,order_id);
        orderService.OrderReturn(timestamp,order_id);

        List<Order> returnedOrdersList = orderService.findReturnedOrders();
        mv.addObject("returnedOrdersList",returnedOrdersList);
        mv.setViewName("admin_orders_returnedOrders");
        return mv ;
    }

    /**
     * 用户已归还订单
     * @param mv
     * @return
     */
    @RequestMapping("/userReturnedOrders")
    public ModelAndView userReturnedOrders(ModelAndView mv,HttpServletRequest request){

        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        String user_name = user.getUser_name();
        Integer user_id = usersService.selectUserID(user_name);
        List<Order> UserReturnedOrders = orderService.findUserReturnedOrders(user_id);
        mv.addObject("UserReturnedOrders",UserReturnedOrders);
        // 转发到users请求
        mv.setViewName("user_orders_returnedOrders");
        return mv;
    }

    /**
     * 用户支付订单
     * @param mv
     * @return
     */
    @RequestMapping("/userPayforOrders")
    public ModelAndView userPayforOrders(ModelAndView mv,@RequestParam(value = "order_id") String order_id , HttpServletRequest request){

        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        String user_name = user.getUser_name();
        Integer user_id = usersService.selectUserID(user_name);
        Timestamp timestamp = getNowTimeStamp();
        Integer battery_id = orderService.SelectBatteryID(order_id);

        orderService.OrderFinish(timestamp,order_id,battery_id);

        List<Order> UserFinishedOrders = orderService.findUserFinishedOrders(user_id);
        mv.addObject("UserFinishedOrders",UserFinishedOrders);
        // 转发到users请求
        mv.setViewName("user_orders_finishedOrders");
        return mv;
    }

    /**
     * 用户取消已预约订单
     * @param mv
     * @return
     */
    @RequestMapping("/userCancelOrders")
    public ModelAndView userCancelOrders(ModelAndView mv,@RequestParam(value = "order_id") String order_id,HttpServletRequest request){

        Integer battery_id = orderService.SelectBatteryID(order_id);
        batteryService.setBatteryAvailable(battery_id);
        orderService.deleteOrders(order_id);

        HttpSession session = request.getSession();
        Users user = (Users) session.getAttribute("user");
        String user_name = user.getUser_name();
        Integer user_id = usersService.selectUserID(user_name);
        List<Order> UserReservedOrders = orderService.findUserReservedOrders(user_id);
        mv.addObject("UserReservedOrders",UserReservedOrders);
        mv.setViewName("user_orders_reservedOrders");
        return mv;
    }

    /**
     * 删除已结束订单
     * @param mv
     * @return
     */
    @RequestMapping("/deleteFinishedOrder")
    public ModelAndView deleteFinishedOrder(ModelAndView mv,@RequestParam(value = "order_id") String order_id){

        orderService.deleteOrders(order_id);


        List<Order> finishedOrdersList = orderService.findFinishedOrders();
        mv.addObject("finishedOrdersList",finishedOrdersList);

        mv.setViewName("admin_orders_finishedOrders");
        return mv;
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

    /**
     * 随机生成六位数验证码
     */
    public static int getRandomNum() {
        Random r = new Random();
        return r.nextInt(900000) + 100000;
    }
}
