package com.sky.mapper;

import com.sky.entity.OrderDetail;
import com.sky.entity.Orders;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OrderMapper {
    /**
     * 插入订单表
     * @param orders
     */
    void insert(Orders orders);


    /**
     * 批量插入订单详细表
     * @param orderDetails
     */
    void insertBatch(List<OrderDetail> orderDetails);
}
