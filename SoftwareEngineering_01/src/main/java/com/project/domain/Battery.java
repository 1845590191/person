package com.project.domain;

import java.io.Serializable;
/**
 * 声明充电宝领域对象<br>
 *（充电宝类）
 *
 */
public class Battery implements Serializable {
    private Integer battery_id; //充电宝编号
    private String battery_state; //充电宝状态(available表示可用，unuse表示不可用，using表示已借出）
    private String battery_capacity; //电池容量
    private String battery_ratecapacity; //额定容量
    private Integer battery_port; //充电接口最大数


    public Battery() {

    }
    public Battery(Integer battery_id, String battery_state, String battery_capacity, String battery_ratecapacity, Integer battery_port) {
        this.battery_id = battery_id;
        this.battery_state = battery_state;
        this.battery_capacity = battery_capacity;
        this.battery_ratecapacity = battery_ratecapacity;
        this.battery_port = battery_port;
    }

    public Integer getBattery_id() {
        return battery_id;
    }

    public void setBattery_id(Integer battery_id) {
        this.battery_id = battery_id;
    }

    public String getBattery_state() {
        return battery_state;
    }

    public void setBattery_state(String battery_state) {
        this.battery_state = battery_state;
    }

    public String getBattery_capacity() {
        return battery_capacity;
    }

    public void setBattery_capacity(String battery_capacity) {
        this.battery_capacity = battery_capacity;
    }

    public String getBattery_ratecapacity() {
        return battery_ratecapacity;
    }

    public void setBattery_ratecapacity(String battery_ratecapacity) {
        this.battery_ratecapacity = battery_ratecapacity;
    }

    public Integer getBattery_port() {
        return battery_port;
    }

    public void setBattery_port(Integer battery_port) {
        this.battery_port = battery_port;
    }

    @Override
    public String toString() {
        return "Battery{" +
                "battery_id=" + battery_id +
                ", battery_status='" + battery_state + '\'' +
                ", battery_capacity='" + battery_capacity + '\'' +
                ", battery_ratecapacity='" + battery_ratecapacity + '\'' +
                ", battery_port=" + battery_port +
                '}';
    }
}
