package com.project.dao;
import com.project.domain.Order;
import com.project.domain.Users;
import org.apache.ibatis.annotations.*;
import org.apache.ibatis.mapping.FetchType;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;
/**
 *  订单类持久化操作方法<br>
 * 〈数据访问层 OrderDao 接口〉
 *
 */


@Repository
public interface OrderDAO {


    //查询所有待确认订单
    @Select("select * from se_order where order_state = 'reserved'")
    @Results(id = "reservedordersMap",value = {
            @Result(id = true,column = "order_id",property = "order_id"),
            @Result(column = "order_reserve",property = "order_reserve"),
            @Result(column = "order_begin",property = "order_begin"),
            @Result(column = "order_return",property = "order_return"),
            @Result(column = "order_finish",property = "order_finish"),
            @Result(column = "order_price",property = "order_price"),
            @Result(column = "order_state",property = "order_state"),
            @Result(column = "user_id",property = "user_id"),
            @Result(column = "battery_id",property = "battery_id"),
            //        @One注解用于一对一查询使用
            //        @Many注解用于一对多或多对多查询使用
            //        fetchType属性指定内容:指定延时查询FetchType.LAZY或立即查询FetchType.EAGER
            @Result(property = "user_name",column = "user_id",
                    one = @One(select = "com.project.dao.UsersDAO.findUserName",
                            fetchType = FetchType.EAGER))
    })
    public List<Order> findReservedOrders();


    //查询待确认订单数量
    @Select("select COUNT(*) from se_order where order_state = 'reserved'")
    public int countReservedOrders();

    //查询所有待归还订单
    @Select("select * from se_order where order_state = 'began'")
    @Results(id = "beganordersMap",value = {
            @Result(id = true,column = "order_id",property = "order_id"),
            @Result(column = "order_reserve",property = "order_reserve"),
            @Result(column = "order_begin",property = "order_begin"),
            @Result(column = "order_return",property = "order_return"),
            @Result(column = "order_finish",property = "order_finish"),
            @Result(column = "order_price",property = "order_price"),
            @Result(column = "order_state",property = "order_state"),
            @Result(column = "user_id",property = "user_id"),
            @Result(column = "battery_id",property = "battery_id"),
            //        @One注解用于一对一查询使用
            //        @Many注解用于一对多或多对多查询使用
            //        fetchType属性指定内容:指定延时查询FetchType.LAZY或立即查询FetchType.EAGER
            @Result(property = "user_name",column = "user_id",
                    one = @One(select = "com.project.dao.UsersDAO.findUserName",fetchType = FetchType.EAGER))
    })
    public List<Order> findBeganOrders();

    //查询待归还订单数量
    @Select("select COUNT(*) from se_order where order_state = 'began'")
    public int findBegin();

    //查询所有待归还订单
    @Select("select * from se_order where order_state = 'returned'")
    @Results(id = "returnedordersMap",value = {
            @Result(id = true,column = "order_id",property = "order_id"),
            @Result(column = "order_reserve",property = "order_reserve"),
            @Result(column = "order_begin",property = "order_begin"),
            @Result(column = "order_return",property = "order_return"),
            @Result(column = "order_finish",property = "order_finish"),
            @Result(column = "order_price",property = "order_price"),
            @Result(column = "order_state",property = "order_state"),
            @Result(column = "user_id",property = "user_id"),
            @Result(column = "battery_id",property = "battery_id"),
            //        @One注解用于一对一查询使用
            //        @Many注解用于一对多或多对多查询使用
            //        fetchType属性指定内容:指定延时查询FetchType.LAZY或立即查询FetchType.EAGER
            @Result(property = "user_name",column = "user_id",
                    one = @One(select = "com.project.dao.UsersDAO.findUserName",fetchType = FetchType.EAGER))
    })
    public List<Order> findReturnedOrders();

    //查询待支付订单数量
    @Select("select COUNT(*) from se_order where order_state = 'returned'")
    public int findReturn();

    //查询所有未完成
    @Select("select * from se_order where order_state = 'reserved' or order_state = 'began' or order_state='returned'")
    @Results(id = "ordersMap",value = {
            @Result(id = true,column = "order_id",property = "order_id"),
            @Result(column = "order_reserve",property = "order_reserve"),
            @Result(column = "order_begin",property = "order_begin"),
            @Result(column = "order_return",property = "order_return"),
            @Result(column = "order_finish",property = "order_finish"),
            @Result(column = "order_price",property = "order_price"),
            @Result(column = "order_state",property = "order_state"),
            @Result(column = "user_id",property = "user_id"),
            @Result(column = "battery_id",property = "battery_id"),
            //        @One注解用于一对一查询使用
            //        @Many注解用于一对多或多对多查询使用
            //        fetchType属性指定内容:指定延时查询FetchType.LAZY或立即查询FetchType.EAGER
            @Result(property = "user_name",column = "user_id",
                    one = @One(select = "com.project.dao.UsersDAO.findUserName",fetchType = FetchType.EAGER))
    })
    public List<Order> findOrders();

    //查询所有已经结束的订单
    @Select("select * from se_order where order_state = 'finished'")
    @Results(id = "finishedordersMap",value = {
            @Result(id = true,column = "order_id",property = "order_id"),
            @Result(column = "order_reserve",property = "order_reserve"),
            @Result(column = "order_begin",property = "order_begin"),
            @Result(column = "order_return",property = "order_return"),
            @Result(column = "order_finish",property = "order_finish"),
            @Result(column = "order_price",property = "order_price"),
            @Result(column = "order_state",property = "order_state"),
            @Result(column = "user_id",property = "user_id"),
            @Result(column = "battery_id",property = "battery_id"),
            //        @One注解用于一对一查询使用
            //        @Many注解用于一对多或多对多查询使用
            //        fetchType属性指定内容:指定延时查询FetchType.LAZY或立即查询FetchType.EAGER
            @Result(property = "user_name",column = "user_id",
                    one = @One(select = "com.project.dao.UsersDAO.findUserName",fetchType = FetchType.EAGER))
    })
    public List<Order> findFinishOrders();

    //查询用户所有正在进行的订单
    @Select("select * from se_order where (user_id=#{user_id}) and (order_state != 'finished')")
    @Results(id = "userOrdersMap",value = {
            @Result(id = true,column = "order_id",property = "order_id"),
            @Result(column = "order_reserve",property = "order_reserve"),
            @Result(column = "order_begin",property = "order_begin"),
            @Result(column = "order_return",property = "order_return"),
            @Result(column = "order_finish",property = "order_finish"),
            @Result(column = "order_price",property = "order_price"),
            @Result(column = "order_state",property = "order_state"),
            @Result(column = "user_id",property = "user_id"),
            @Result(column = "battery_id",property = "battery_id"),
    })
    public List<Order> findUserOrders(Integer user_id);

    //根据订单ID查询订单状态
    @Select("select order_state from se_order where order_id=#{order_id}")
    public String selectOrderState(String order_id);

    //查询用户待确认的订单
    @Select("select * from se_order where (user_id=#{user_id}) and (order_state = 'reserved')")
    @Results(id = "userReservedOrdersMap",value = {
            @Result(id = true,column = "order_id",property = "order_id"),
            @Result(column = "order_reserve",property = "order_reserve"),
            @Result(column = "order_begin",property = "order_begin"),
            @Result(column = "order_return",property = "order_return"),
            @Result(column = "order_finish",property = "order_finish"),
            @Result(column = "order_price",property = "order_price"),
            @Result(column = "order_state",property = "order_state"),
            @Result(column = "user_id",property = "user_id"),
            @Result(column = "battery_id",property = "battery_id"),
    })
    public List<Order> findUserReservedOrders(Integer user_id);

    //查询用户待确认的订单数量
    @Select("select COUNT(*) from se_order where (user_id=#{user_id}) and (order_state = 'reserved')")
    public int countUserReservedOrders(Integer user_id);

    //查询用户待归还的订单
    @Select("select * from se_order where (user_id=#{user_id}) and (order_state = 'began')")
    @Results(id = "userBeganOrdersMap",value = {
            @Result(id = true,column = "order_id",property = "order_id"),
            @Result(column = "order_reserve",property = "order_reserve"),
            @Result(column = "order_begin",property = "order_begin"),
            @Result(column = "order_return",property = "order_return"),
            @Result(column = "order_finish",property = "order_finish"),
            @Result(column = "order_price",property = "order_price"),
            @Result(column = "order_state",property = "order_state"),
            @Result(column = "user_id",property = "user_id"),
            @Result(column = "battery_id",property = "battery_id"),
    })
    public List<Order> findUserBeganOrders(Integer user_id);

    //查询用户待归还的订单数量
    @Select("select COUNT(*) from se_order where (user_id=#{user_id}) and (order_state = 'began')")
    public int countUserBeganOrders(Integer user_id);

    //查询用户待支付的订单
    @Select("select * from se_order where (user_id=#{user_id}) and (order_state = 'returned')")
    @Results(id = "userReturnedOrdersMap",value = {
            @Result(id = true,column = "order_id",property = "order_id"),
            @Result(column = "order_reserve",property = "order_reserve"),
            @Result(column = "order_begin",property = "order_begin"),
            @Result(column = "order_return",property = "order_return"),
            @Result(column = "order_finish",property = "order_finish"),
            @Result(column = "order_price",property = "order_price"),
            @Result(column = "order_state",property = "order_state"),
            @Result(column = "user_id",property = "user_id"),
            @Result(column = "battery_id",property = "battery_id"),
    })
    public List<Order> findUserReturnedOrders(Integer user_id);

    //查询用户待支付的订单数量
    @Select("select COUNT(*) from se_order where (user_id=#{user_id}) and (order_state = 'returned')")
    public int countUserReturnOrders(Integer user_id);

    //查询用户所有已结束的订单
    @Select("select * from se_order where (user_id=#{user_id}) and (order_state = 'finished')")
    @Results(id = "userFinishedOrdersMap",value = {
            @Result(id = true,column = "order_id",property = "order_id"),
            @Result(column = "order_reserve",property = "order_reserve"),
            @Result(column = "order_begin",property = "order_begin"),
            @Result(column = "order_return",property = "order_return"),
            @Result(column = "order_finish",property = "order_finish"),
            @Result(column = "order_price",property = "order_price"),
            @Result(column = "order_state",property = "order_state"),
            @Result(column = "user_id",property = "user_id"),
            @Result(column = "battery_id",property = "battery_id"),
    })
    public List<Order> findUserFinishedOrders(Integer user_id);

    //查询用户已结束的订单数量
    @Select("select COUNT(*) from se_order where (user_id=#{user_id}) and (order_state = 'finished')")
    public int countUserFinishOrders(Integer user_id);

    //插入一个新的订单
    @Insert("INSERT INTO se_order (order_id,order_reserve,order_state,user_id,battery_id) VALUES(#{order_id},#{order_reserve},#{order_state},#{user_id},#{battery_id})")
    public void insertNewOrder(Order order);

    //将订单状态设置为结束
    @Update("update se_order set order_state = 'finished' where order_id = #{order_id}")
    public void SetOrderFinished(String order_id);

    //修改订单状态为已开始（充电宝借出）
    @Update("update se_order set order_state = 'began' where order_id = #{order_id}")
    public void SetOrderBegan(String order_id);

    //更新订单开始日期
    @Update("update se_order set order_begin = #{order_begin} where order_id = #{order_id}")
    public void SetOrderBeganDate(@Param("order_begin") Timestamp order_begin,@Param("order_id") String order_id);

    //修改订单状态为已归还（充电宝归还）
    @Update("update se_order set order_state = 'returned' where order_id = #{order_id}")
    public void SetOrderReturned(String order_id);

    //更新订单归还日期
    @Update("update se_order set order_return = #{order_return} where order_id = #{order_id}")
    public void SetOrderReturnedDate(@Param("order_return") Timestamp order_return,@Param("order_id") String order_id);

    //计算订单价格
    @Insert("update se_order set order_price = #{order_price} where order_id = #{order_id}")
    public void SetOrderPrice(@Param("order_price") double order_price,@Param("order_id") String order_id);

    //查询订单开始日期
    @Select("select order_begin from se_order where order_id=#{order_id}")
    public Timestamp SelectOrderBeginDate(String order_id);

    //更新订单结束日期
    @Update("update se_order set order_finish=#{order_finish} where order_id=#{order_id}")
    public void SetOrderFinishDate(@Param("order_finish")Timestamp order_finish,@Param("order_id") String order_id);

    //根据订单号查询充电宝编号
    @Select("select battery_id from se_order where order_id=#{order_id}")
    public Integer SelectBatteryID(String order_id);

    //删除一个已预约的订单
    @Delete("delete from se_order where order_id=#{order_id}")
    public void deleteOrders(String order_id);

}
