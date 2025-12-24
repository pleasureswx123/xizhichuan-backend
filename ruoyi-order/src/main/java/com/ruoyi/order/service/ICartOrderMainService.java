package com.ruoyi.order.service;

import java.util.List;
import com.ruoyi.order.domain.CartOrderMain;

/**
 * 购物车订单主Service接口
 * 
 * @author shangwenxue
 * @date 2025-12-24
 */
public interface ICartOrderMainService 
{
    /**
     * 查询购物车订单主
     * 
     * @param id 购物车订单主主键
     * @return 购物车订单主
     */
    public CartOrderMain selectCartOrderMainById(String id);

    /**
     * 查询购物车订单主列表
     * 
     * @param cartOrderMain 购物车订单主
     * @return 购物车订单主集合
     */
    public List<CartOrderMain> selectCartOrderMainList(CartOrderMain cartOrderMain);

    /**
     * 新增购物车订单主
     * 
     * @param cartOrderMain 购物车订单主
     * @return 结果
     */
    public int insertCartOrderMain(CartOrderMain cartOrderMain);

    /**
     * 修改购物车订单主
     * 
     * @param cartOrderMain 购物车订单主
     * @return 结果
     */
    public int updateCartOrderMain(CartOrderMain cartOrderMain);

    /**
     * 批量删除购物车订单主
     * 
     * @param ids 需要删除的购物车订单主主键集合
     * @return 结果
     */
    public int deleteCartOrderMainByIds(String[] ids);

    /**
     * 删除购物车订单主信息
     * 
     * @param id 购物车订单主主键
     * @return 结果
     */
    public int deleteCartOrderMainById(String id);
}
