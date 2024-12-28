package com.sky.service;

import com.sky.dto.OrdersPageQueryDTO;
import com.sky.dto.OrdersPaymentDTO;
import com.sky.dto.OrdersSubmitDTO;
import com.sky.result.PageResult;
import com.sky.vo.*;
import org.springframework.stereotype.Service;

@Service
public interface OrderService {

    /**
     * submit order
     * @param ordersSubmitDTO
     * @return
     */
    OrderSubmitVO submitOrder(OrdersSubmitDTO ordersSubmitDTO);

    /**
     * 订单支付
     * @param ordersPaymentDTO
     * @return
     */
    OrderPaymentVO payment(OrdersPaymentDTO ordersPaymentDTO) throws Exception;

    /**
     * 支付成功，修改订单状态
     * @param outTradeNo
     */
    void paySuccess(String outTradeNo);

    /**
     * 获取历史订单
     * (page query for user)
     * @param page
     * @param pageSize
     * @param status
     * @return
     */
    PageResult getHistoryOrders(Integer page, Integer pageSize, Integer status);

    /**
     * get order detail by order id
     * @param id
     * @return
     */
    OrderVO getOrderDetailById(Long id);

    /**
     * cancel order
     * @param id
     */
    void cancel(Long id);

    /**
     * repeat order by order id
     * @param id
     */
    void repetition(Long id);

    /**
     * page query for admin
     * @param ordersPageQueryDTO
     * @return
     */
    PageResult pageQuery(OrdersPageQueryDTO ordersPageQueryDTO);

    /**
     * order overview
     *
     * @return
     */
    OrderStatisticsVO statistics();

    /**
     * check order details
     * @param id
     * @return
     */
    OrderVO details(Long id);
}
