package com.project.service;

import com.project.domain.Order;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;
/**
 *  订单业务层接口<br>
 * 〈业务层接口〉
 *
 */
public interface OrderService {


    //查询所有未完成的订单
    public List<Order> findOrders();

    //查询所有待确认订单
    public List<Order> findReservedOrders();

    //查询待确认订单数量
    public int countReservedOrders();

    //查询所有待确认订单
    public List<Order> findBeganOrders();

    //查询待归还订单数量
    public int countBeganOrders();

    //查询所有待确认订单
    public List<Order> findReturnedOrders();

    //查询待支付订单数量
    public int countReturnedOrders();

    //查询所有已结束的订单
    public List<Order> findFinishedOrders();

    //查询用户所有正在进行的订单
    public List<Order> findUserOrders(Integer user_id);

    //根据订单ID查询订单状态
    public String selectOrderState(String order_id);

    //查询用户待确认的订单
    public List<Order> findUserReservedOrders(Integer user_id);

    //查询用户待确认的订单数量
    public int countUserReservedOrders(Integer user_id);

    //查询用户待归还的订单
    public List<Order> findUserBeganOrders(Integer user_id);

    //查询用户待归还的订单数量
    public int countUserBeganOrders(Integer user_id);

    //查询用户待支付的订单
    public List<Order> findUserReturnedOrders(Integer user_id);

    //查询用户待支付的订单数量
    public int countUserReturnOrders(Integer user_id);

    //查询用户所有已结束的订单
    public List<Order> findUserFinishedOrders(Integer user_id);

    //查询用户已结束的订单数量
    public int countUserFinishOrders(Integer user_id);

    //插入一个新的订单
    public void createNewOrder(Order order);

    //订单长时间未开始，超时结束
    public void NoBeganFinished(String order_id, Integer battery_id,Date order_reserve);

    //订单长时间未归还，超时，置入违规名单
    public void NoReturnedRecord(String order_id,Integer user_id,Date order_begin);

    //订单长时间未支付，超时，置入违规名单
    public void NoFinishedRecord(String order_id,Integer user_id,Date order_return);

    //确认订单已开始
    public void OrderBegin(String order_id);

    //更新订单开始时间
    public void SetOrderBeginDate(@Param("order_begin") Timestamp order_begin, @Param("order_id") String order_id);

    //确认订单已归还
    public void OrderReturn(Timestamp timestamp,String order_id);

    //更新订单开始时间
    public void SetOrderReturnDate(Timestamp order_return,String order_id);

    //设置订单已结束
    public void OrderFinish(@Param("order_finish") Timestamp order_finish,@Param("order_id") String order_id,@Param("battery_id") Integer battery_id);

    //根据订单号查询充电宝编号
    public Integer SelectBatteryID(String order_id);

    //删除一个已预约的订单
    public void deleteOrders(String order_id);

}
