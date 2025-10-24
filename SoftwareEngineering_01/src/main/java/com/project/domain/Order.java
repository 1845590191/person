package com.project.domain;

import java.io.Serializable;
import java.util.Date;
/**
 * 声明订单领域对象<br>
 *（订单类）
 */
public class Order implements Serializable {
    private String order_id; //订单编号
    private Date order_reserve; //预定开始时间
    private Date order_begin; //订单开始时间
    private Date order_return; //归还时间
    private Date order_finish; //订单结束时间
    private double order_price; //缴费金额
    private String order_state; //订单状态(reserved表示已预订，began表示已开始，returned表示已归还，finished表示已缴费、订单结束）
    private Integer user_id;
    private Integer battery_id;
    private String user_name;
    private Users users; //外键，用户id连接
    private Battery battery;//外键，充电宝编号连接

    public Order() {
    }

    public Order(String order_id, Date order_reserve, Date order_begin, Date order_return, Date order_finish, double order_price, String order_state, Integer user_id, Integer battery_id, Users users, Battery battery) {
        this.order_id = order_id;
        this.order_reserve = order_reserve;
        this.order_begin = order_begin;
        this.order_return = order_return;
        this.order_finish = order_finish;
        this.order_price = order_price;
        this.order_state = order_state;
        this.user_id = user_id;
        this.battery_id = battery_id;
        this.users = users;
        this.battery = battery;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public Date getOrder_reserve() {
        return order_reserve;
    }

    public void setOrder_reserve(Date order_reserve) {
        this.order_reserve = order_reserve;
    }

    public Date getOrder_begin() {
        return order_begin;
    }

    public void setOrder_begin(Date order_begin) {
        this.order_begin = order_begin;
    }

    public Date getOrder_return() {
        return order_return;
    }

    public void setOrder_return(Date order_return) {
        this.order_return = order_return;
    }

    public Date getOrder_finish() {
        return order_finish;
    }

    public void setOrder_finish(Date order_finish) {
        this.order_finish = order_finish;
    }

    public double getOrder_price() {
        return order_price;
    }

    public void setOrder_price(double order_price) {
        this.order_price = order_price;
    }

    public String getOrder_state() {
        return order_state;
    }

    public void setOrder_state(String order_state) {
        this.order_state = order_state;
    }

    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public Integer getBattery_id() {
        return battery_id;
    }

    public void setBattery_id(Integer battery_id) {
        this.battery_id = battery_id;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public Users getUsers() {
        return users;
    }

    public void setUsers(Users users) {
        this.users = users;
    }

    public Battery getBattery() {
        return battery;
    }

    public void setBattery(Battery battery) {
        this.battery = battery;
    }

    @Override
    public String toString() {
        return "Order{" +
                "order_id='" + order_id + '\'' +
                ", order_reserve=" + order_reserve +
                ", order_begin=" + order_begin +
                ", order_return=" + order_return +
                ", order_finish=" + order_finish +
                ", order_price=" + order_price +
                ", order_state='" + order_state + '\'' +
                ", user_id=" + user_id +
                ", battery_id=" + battery_id +
                ", user_name='" + user_name + '\'' +
                ", users=" + users +
                ", battery=" + battery +
                '}';
    }
}
