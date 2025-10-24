package com.project.domain;

import java.util.List;

public class Charge {
    private Integer charge_id;
    private String charge_name;
    private String charge_pwd;

    private List<Applirecord> applirecordList;

    public Integer getCharge_id() {
        return charge_id;
    }

    public void setCharge_id(Integer charge_id) {
        this.charge_id = charge_id;
    }

    public String getCharge_name() {
        return charge_name;
    }

    public void setCharge_name(String charge_name) {
        this.charge_name = charge_name;
    }

    public String getCharge_pwd() {
        return charge_pwd;
    }

    public void setCharge_pwd(String charge_pwd) {
        this.charge_pwd = charge_pwd;
    }

    public Charge(Integer charge_id, String charge_name, String charge_pwd) {
        this.charge_id = charge_id;
        this.charge_name = charge_name;
        this.charge_pwd = charge_pwd;
    }
    public Charge() {
    }

    @Override
    public String toString() {
        return "Charge{" +
                "charge_id=" + charge_id +
                ", charge_name='" + charge_name + '\'' +
                ", charge_pwd='" + charge_pwd + '\'' +
                '}';
    }
}
