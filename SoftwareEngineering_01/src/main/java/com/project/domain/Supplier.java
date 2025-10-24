package com.project.domain;

import java.util.List;

public class Supplier {
    private Integer supplier_id;
    private String supplier_name;
    private String supplier_pwd;

    private List<Applirecord> applirecordList;

    public Integer getSupplier_id() {
        return supplier_id;
    }

    public void setSupplier_id(Integer supplier_id) {
        this.supplier_id = supplier_id;
    }

    public String getSupplier_name() {
        return supplier_name;
    }

    public void setSupplier_name(String supplier_name) {
        this.supplier_name = supplier_name;
    }

    public String getSupplier_pwd() {
        return supplier_pwd;
    }

    public void setSupplier_pwd(String supplier_pwd) {
        this.supplier_pwd = supplier_pwd;
    }

    public Supplier(Integer supplier_id, String supplier_name, String supplier_pwd) {
        this.supplier_id = supplier_id;
        this.supplier_name = supplier_name;
        this.supplier_pwd = supplier_pwd;
    }
    public Supplier() {
    }

    @Override
    public String toString() {
        return "Supplier{" +
                "supplier_id=" + supplier_id +
                ", supplier_name='" + supplier_name + '\'' +
                ", supplier_pwd='" + supplier_pwd + '\'' +
                '}';
    }
}
