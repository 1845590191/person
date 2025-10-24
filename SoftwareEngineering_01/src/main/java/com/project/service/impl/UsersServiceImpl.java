package com.project.service.impl;


import com.project.dao.UsersDAO;
import com.project.domain.*;
import com.project.service.UsersService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
/**
 *  用户服务层接口方法实现<br>
 * 〈Service 实现类〉
 *
 */
@Service("usersService")
public class UsersServiceImpl implements UsersService {
    @Autowired
    private UsersDAO usersDao;

    @Override
    public List<Users> findAllUsers() {
        //System.out.println("业务层：查询用户");
        return usersDao.findAllUsers();
    }

    @Override
    public List<Users> findNormalUsers() {
        return usersDao.findNormalUsers();
    }

    @Override
    public int countNormalUsers() {
        return usersDao.countNormalUsers();
    }

    @Override
    public List<Users> findRecordUsers() {
        return usersDao.findRecordUsers();
    }

    @Override
    public int countRecordUsers() {
        return usersDao.countRecordUsers();
    }

    @Override
    public List<Users> findBannedUsers() {
        return usersDao.findBannedUsers();
    }

    @Override
    public int countBannedUsers() {
        return usersDao.countBannedUsers();
    }

    @Override
    public void insertUsers(Users users) {
        //System.out.println("业务层：用户注册");
        usersDao.insertUsers(users);
    }

    @Override
    public boolean login(Users users) {
        //System.out.println("业务层：用户登录");
        if (usersDao.login(users) == null) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public Boolean selectUsername(String user_name) {
        if (usersDao.findOneUser(user_name) == null || usersDao.findOneUser(user_name).length() == 0) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public Boolean selectNumber(String number) {
        if (usersDao.findNumber(number) == null || usersDao.findNumber(number).length() == 0) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public Integer selectType(String user_name) {
        return usersDao.findType(user_name);
    }

    @Override
    public String selectStates(String user_name) {
        return usersDao.findState(user_name);
    }

    @Override
    public Boolean findAdmin(Admin admin) {
        if(usersDao.findAdmin(admin)==null){
            return false;
        }
        else{
            return true;
        }
    }

    @Override
    public Integer selectUserID(String user_name) {
        return usersDao.selectUserID(user_name);
    }

    @Override
    public String selectUserName(Integer user_id) {
        return usersDao.selectUserName(user_id);
    }

    @Override
    public void setUserNormal(String user_name) {
        usersDao.setUserNormal(user_name);
    }

    @Override
    public void deleteNormalUser(String user_name) {
        usersDao.deleteNormalUser(user_name);
    }

    @Override
    public void reUserType(Integer user_id) {
        usersDao.reUserType(user_id);
    }

    @Override
    public Boolean findCharge(Charge charge) {
        if (usersDao.findCharge(charge) == null){
            return false;
        } else {
            return true;
        }

    }

    @Override
    public Boolean findSupplier(Supplier supplier) {
        if (usersDao.findSupplier(supplier) == null){
            return false;
        } else {
            return true;
        }
    }

    @Override
    public int selectChargeId(String charge_name) {
        return usersDao.selectChargeId(charge_name);
    }

    @Override
    public List<Supplier> findAllSupplier() {
        return usersDao.findAllSupplier();
    }

    @Override
    public int finfSupplierByname(String supplier_name) {
        return usersDao.finfSupplierByname(supplier_name);
    }

    @Override
    public List<Repair> findAllRepairBystate(String repair_state) {
        return usersDao.findAllRepairBystate(repair_state);
    }

    @Override
    public Repair findRepairByname(String repair_name) {
        return usersDao.findRepairByname(repair_name);
    }
}


