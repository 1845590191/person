package com.project.service.impl;
import com.project.dao.BatteryDAO;
import com.project.dao.OrderDAO;
import com.project.dao.RecordDAO;
import com.project.dao.UsersDAO;
import com.project.domain.Order;
import com.project.service.OrderService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
/**
 *  订单服务层接口方法实现<br>
 * 〈Service 实现类〉
 */
@Service("orderService")
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderDAO OrderDao;

    @Autowired
    private BatteryDAO batteryDAO;

    @Autowired
    private UsersDAO usersDAO;

    @Autowired
    private RecordDAO recordDAO;


    @Override
    public List<Order> findOrders() {
        return OrderDao.findOrders();
    }

    @Override
    public List<Order> findReservedOrders() {
        return OrderDao.findReservedOrders();
    }

    @Override
    public int countReservedOrders() {
        return OrderDao.countReservedOrders();
    }

    @Override
    public List<Order> findBeganOrders() {
        return OrderDao.findBeganOrders();
    }

    @Override
    public int countBeganOrders() {
        return OrderDao.findBegin();
    }

    @Override
    public List<Order> findReturnedOrders() {
        return OrderDao.findReturnedOrders();
    }

    @Override
    public int countReturnedOrders() {
        return OrderDao.findReturn();
    }

    @Override
    public List<Order> findFinishedOrders() {
        return OrderDao.findFinishOrders();
    }

    @Override
    public List<Order> findUserOrders(Integer user_id) {
        return OrderDao.findUserOrders(user_id);
    }

    @Override
    public String selectOrderState(String order_id) {
        return OrderDao.selectOrderState(order_id);
    }

    @Override
    public List<Order> findUserReservedOrders(Integer user_id) {
        return OrderDao.findUserReservedOrders(user_id);
    }

    @Override
    public int countUserReservedOrders(Integer user_id) {
        return OrderDao.countUserReservedOrders(user_id);
    }

    @Override
    public List<Order> findUserBeganOrders(Integer user_id) {
        return OrderDao.findUserBeganOrders(user_id);
    }

    @Override
    public int countUserBeganOrders(Integer user_id) {
        return OrderDao.countUserBeganOrders(user_id);
    }

    @Override
    public List<Order> findUserReturnedOrders(Integer user_id) {
        return OrderDao.findUserReturnedOrders(user_id);
    }

    @Override
    public int countUserReturnOrders(Integer user_id) {
        return OrderDao.countUserReturnOrders(user_id);
    }

    @Override
    public List<Order> findUserFinishedOrders(Integer user_id) {
        return OrderDao.findUserFinishedOrders(user_id);
    }

    @Override
    public int countUserFinishOrders(Integer user_id) {
        return OrderDao.countUserFinishOrders(user_id);
    }

    @Override
    public void createNewOrder(Order order) {
        OrderDao.insertNewOrder(order);
    }

    @Override
    public void NoBeganFinished(String order_id, Integer battery_id,Date order_reserve) {

        long reserve_time = order_reserve.getTime();
        long now = System.currentTimeMillis();
        long reservedTime = now - reserve_time;
        String order_state = OrderDao.selectOrderState(order_id);


        if(reservedTime > 1800000 && order_state.equals("reserved")){
            OrderDao.SetOrderFinished(order_id);
            batteryDAO.setBatteryStateAvailable(battery_id);

        }
    }

    @Override
    public void NoReturnedRecord(@Param("order_id") String order_id, @Param("user_id")  Integer user_id, @Param("order_begin") Date order_begin) {
        long begin_time = order_begin.getTime();
        long now = System.currentTimeMillis();
        long beganTime = now - begin_time;
        String order_state = OrderDao.selectOrderState(order_id);


        if(beganTime > 259200000 && order_state.equals("began")){
            String record_id =  "R"+ order_id;
            String record_information = "超时未归还";
            if(recordDAO.SelectRecord(record_id) == null) {
                recordDAO.InsertNewRecord(record_id, record_information, user_id);
                usersDAO.updateUserType(user_id);
            }
        }
    }

    @Override
    public void NoFinishedRecord(String order_id, Integer user_id, Date order_return) {
        long begin_time = order_return.getTime();
        long now = System.currentTimeMillis();
        long returnTime = now - begin_time;
        String order_state = OrderDao.selectOrderState(order_id);

        if(returnTime > 86400000 && order_state.equals("returned")){
            String record_id =  "R"+ order_id;
            String record_information = "超时未支付";
            if(recordDAO.SelectRecord(record_id) == null) {
                recordDAO.InsertNewRecord(record_id, record_information, user_id);
                usersDAO.updateUserType(user_id);
            }
        }
    }

    @Override
    public void OrderBegin(String order_id) {
        OrderDao.SetOrderBegan(order_id);
    }

    @Override
    public void SetOrderBeginDate(@Param("order_begin") Timestamp order_begin, @Param("order_id") String order_id) {
        OrderDao.SetOrderBeganDate(order_begin,order_id);
    }

    @Override
    public void OrderReturn(Timestamp timestamp,String order_id) {

        OrderDao.SetOrderReturned(order_id);
        Timestamp Order_beginTimestamp = OrderDao.SelectOrderBeginDate(order_id);

        long Order_time = timestamp.getTime() - Order_beginTimestamp.getTime();
        double order_price = Order_time * 0.000001 ;
        OrderDao.SetOrderPrice(order_price,order_id);
    }

    @Override
    public void SetOrderReturnDate(@Param("order_return") Timestamp order_return,@Param("order_id") String order_id) {
        OrderDao.SetOrderReturnedDate(order_return,order_id);
    }

    @Override
    public void OrderFinish(@Param("order_finish") Timestamp order_finish,@Param("order_id") String order_id, @Param("battery_id") Integer battery_id) {
        OrderDao.SetOrderFinished(order_id);
        batteryDAO.setBatteryStateAvailable(battery_id);
        OrderDao.SetOrderFinishDate(order_finish,order_id);
    }

    @Override
    public Integer SelectBatteryID(String order_id) {
        return OrderDao.SelectBatteryID(order_id);
    }

    @Override
    public void deleteOrders(String order_id) {
        OrderDao.deleteOrders(order_id);
    }


}
