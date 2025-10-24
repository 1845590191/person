package com.project.service;


import com.project.domain.*;
import org.apache.ibatis.annotations.*;

import java.util.List;
/**
 *  用户业务层接口<br>
 * 〈业务层接口〉
 *
 */
public interface UsersService {
    //查询所有用户
    public List<Users> findAllUsers();

    //查询正常状态用户
    public List<Users> findNormalUsers();

    //查询正常状态用户数量
    public int countNormalUsers();

    //查询违规行为待处理用户
    public List<Users> findRecordUsers();

    //查询违规行为待处理用户数量
    public int countRecordUsers();

    //查询封禁状态用户
    public List<Users> findBannedUsers();

    //查询封禁状态用户数量
    public int countBannedUsers();

    //用户注册
    public void insertUsers(Users users);

    //用户登录
    public boolean login(Users users);

    //查找用户名是否存在
    public Boolean selectUsername(String user_name);

    //查找学号是否存在
    public Boolean selectNumber(String number);

    //查询用户对应的type
    public Integer selectType(String user_name);

    //查询用户的封禁状态
    public String selectStates(String user_name);

    //查询用户是否为管理员
    public Boolean findAdmin(Admin admin);

    //根据用户账号查询用户id
    public Integer selectUserID(String user_name);

    //根据用户id查找用户账号
    public String selectUserName(Integer user_id);

    //修改用户状态为正常（normal）
    public void setUserNormal(String user_name);

    //删除正常状态的用户
    public void deleteNormalUser(String user_name);

    //将用户Type归为0
    public void reUserType(Integer user_id);

    //查询用户是否为负责人
    public Boolean findCharge(Charge charge);

    //查询用户是否为供应商
    public Boolean findSupplier(Supplier supplier);

    //根据负责人id查询负责人名字
    public int selectChargeId(String charge_name);

    //查所有供应商
    List<Supplier> findAllSupplier();

    //根据name查询供应商id
    int finfSupplierByname(String  supplier_name);

    //根据状态查询维修人员
    List<Repair> findAllRepairBystate(String repair_state);

    //根据id查询维修人员
    Repair findRepairByname(String repair_name);
}