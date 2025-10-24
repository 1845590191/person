package com.project.domain;

import java.io.Serializable;
/**
 * 声明用户领域对象<br>
 *（用户类）
 *
 */
public class Users implements Serializable {
    private Integer user_id; //用户id
    private String user_name; //用户学号
    private String user_pwd; //用户密码
    private Integer user_type; //用户类型
    private String user_state; //用户状态，normal为正常，banned为已封禁

    public Users() {
    }

    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getUser_pwd() {
        return user_pwd;
    }

    public void setUser_pwd(String user_pwd) {
        this.user_pwd = user_pwd;
    }

    public Integer getUser_type() {
        return user_type;
    }

    public void setUser_type(Integer user_type) {
        this.user_type = user_type;
    }

    public String getUser_state() {
        return user_state;
    }

    public void setUser_state(String user_state) {
        this.user_state = user_state;
    }

    @Override
    public String toString() {
        return "Users{" +
                "user_id=" + user_id +
                ", user_name='" + user_name + '\'' +
                ", user_pwd='" + user_pwd + '\'' +
                ", user_type=" + user_type +
                ", user_state='" + user_state + '\'' +
                '}';
    }

    public Users(Integer user_id, String user_name, String user_pwd, Integer user_type, String user_state) {
        this.user_id = user_id;
        this.user_name = user_name;
        this.user_pwd = user_pwd;
        this.user_type = user_type;
        this.user_state = user_state;
    }
}
