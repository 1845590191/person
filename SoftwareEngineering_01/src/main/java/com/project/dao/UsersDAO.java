package com.project.dao;

import com.project.domain.*;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;
/**
 *  用户类持久化操作方法<br>
 * 〈数据访问层 UsersDao 接口〉
 *
 */


@Repository
public interface UsersDAO {
    //查询所有用户
    @Select("select * from se_users")
    public List<Users> findAllUsers();

    //用户注册
    @Insert("INSERT INTO se_users (user_name,user_pwd) VALUES(#{user_name},#{user_pwd})")
    public void insertUsers(Users users);

    //用户登录
    @Select("select * from se_users where user_name=#{user_name} and user_pwd=#{user_pwd}")
    public Users login(Users users);

    //查询单个用户
    @Select("Select user_name from se_users where user_name=#{user_name}")
    public String findOneUser(String user_name);

    //根据用户id查询用户账号
    @Select("Select user_name from se_users where user_id=#{user_id}")
    public String findUserName(Integer user_id);

    //查询该用户学号是否存在
    @Select("Select number from se_number where number=#{number}")
    public String findNumber(String number);

    //查询用户对应的type
    @Select("Select user_type from se_users where user_name=#{user_name}")
    public Integer findType(String user_name);

    //查询用户状态
    @Select("Select user_state from se_users where user_name=#{user_name}")
    public String findState(String user_name);

    //查询用户是否为管理员
    @Select("Select * from se_admin where admin_name=#{admin_name} and admin_pwd=#{admin_pwd}")
    public Admin findAdmin(Admin admin);

    //查询正常状态用户
    @Select("select * from se_users where user_type=0 AND user_state='normal'")
    public List<Users> findNormalUsers();

    //查询正常状态用户数量
    @Select("select COUNT(*) from se_users where user_type=0 AND user_state='normal'")
    public int countNormalUsers();

    //查询违规行为待处理用户
    @Select("select * from se_users where user_type=1 AND user_state='normal'")
    public List<Users> findRecordUsers();

    //查询违规行为待处理用户数量
    @Select("select COUNT(*) from se_users where user_type=1 AND user_state='normal'")
    public int countRecordUsers();

    //查询封禁状态用户
    @Select("select * from se_users where user_type=0 AND user_state='banned'")
    public List<Users> findBannedUsers();

    //查询已封禁用户数量
    @Select("select COUNT(*) from se_users where user_type=0 AND user_state='banned'")
    public int countBannedUsers();

    //根据用户账号查询用户id
    @Select("select user_id from se_users where user_name=#{user_name}")
    public Integer selectUserID(String user_name);

    //根据用户id查询用户账号
    @Select("select user_name from se_users where user_id=#{user_id}")
    public String selectUserName(Integer user_id);

    //修改用户type(0为正常，1置入违规名单）
    @Update("update se_users set user_type=1 where user_id=#{user_id}")
    public void updateUserType(Integer user_id);

    //修改用户状态为已封禁（banned）
    @Update("update se_users set user_state='banned' where user_name=#{user_name}")
    public void setUserBanned(String user_name);

    //还原用户type为0(0为正常，1置入违规名单）
    @Update("update se_users set user_type=0 where user_id=#{user_id}")
    public void reUserType(Integer user_id);

    //修改用户状态为正常（normal）
    @Update("update se_users set user_state='normal' where user_name=#{user_name}")
    public void setUserNormal(String user_name);

    //删除正常状态用户
    @Delete("delete from se_users where user_name = #{user_name}")
    public void deleteNormalUser(String user_name);

    //查询用户是否为负责人
    @Select("Select * from se_charge where charge_name=#{charge_name} and charge_pwd=#{charge_pwd}")
    public Charge findCharge(Charge charge);

    //根据负责人id查询负责人
    @Select("select * from se_charge where charge_id=#{charge_id}")
    public Charge selectCharge(Integer charge_id);

    //根据负责人账号查询负责人id
    @Select("select charge_id from se_charge where charge_name=#{charge_name}")
    public int selectChargeId(String charge_name);

    //查询用户是否为供应商
    @Select("Select * from se_supplier where supplier_name=#{supplier_name} and supplier_pwd=#{supplier_pwd}")
    public Supplier findSupplier(Supplier supplier);

    //根据供应商ID查询供应商
    @Select("select * from se_supplier where supplier_id = #{supplier_id}")
    @Results(id = "supplierMap",value = {
            @Result(column = "supplier_id",property = "supplier_id"),
            @Result(column = "supplier_name",property = "supplier_name"),
            @Result(column = "supplier_pwd",property = "supplier_pwd")
    })
    Supplier findSupplierById(int supplier_id);

    //查询所有供应商
    @Select("select * from se_supplier")
    List<Supplier> findAllSupplier();

    //根据name查询供应商id
    @Select("select supplier_id from se_supplier where supplier_name = #{supplier_name}")
    int finfSupplierByname(String  supplier_name);

    //根据维修人id查维修人
    @Select("select * from se_repair where repair_id = #{repair_id}")
    @Results(id = "RepairByidMap",value = {
            @Result(column = "repair_id",property = "repair_id"),
            @Result(column = "repair_state",property = "repair_state"),
            @Result(column = "supplier_id",property = "supplier_id"),
            @Result(column = "repair_name",property = "repair_name")
    })
    Repair findRepairByid(int repair_id);

    //根据状态查询所有维修人员
    @Select("select * from se_repair where repair_state = #{repair_state} ")
    List<Repair> findAllRepairBystate(String repair_state);

    //根据姓名查供应商
    @Select("select * from se_repair where repair_name = #{repair_name}")
    Repair findRepairByname(String repair_name);

}