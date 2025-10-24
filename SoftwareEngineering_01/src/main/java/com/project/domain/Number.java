package com.project.domain;

import java.io.Serializable;
/**
 * 声明学号领域对象<br>
 *（学号类）
 *
 */
public class Number implements Serializable {
    private Integer id; //学号id
    private String number; //学号

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "Number{" +
                "id=" + id +
                ", number='" + number + '\'' +
                '}';
    }

    public Number(Integer id, String number) {
        this.id = id;
        this.number = number;
    }
}
