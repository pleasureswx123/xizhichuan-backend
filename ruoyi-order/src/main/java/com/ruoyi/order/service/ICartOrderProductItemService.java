package com.ruoyi.order.service;

import java.util.List;
import com.ruoyi.order.domain.CartOrderProductItem;

/**
 * 购物车订单商品明细（订单下商品列）Service接口
 * 
 * @author shangwenxue
 * @date 2025-12-24
 */
public interface ICartOrderProductItemService 
{
    /**
     * 查询购物车订单商品明细（订单下商品列）
     * 
     * @param id 购物车订单商品明细（订单下商品列）主键
     * @return 购物车订单商品明细（订单下商品列）
     */
    public CartOrderProductItem selectCartOrderProductItemById(String id);

    /**
     * 查询购物车订单商品明细（订单下商品列）列表
     * 
     * @param cartOrderProductItem 购物车订单商品明细（订单下商品列）
     * @return 购物车订单商品明细（订单下商品列）集合
     */
    public List<CartOrderProductItem> selectCartOrderProductItemList(CartOrderProductItem cartOrderProductItem);

    /**
     * 新增购物车订单商品明细（订单下商品列）
     * 
     * @param cartOrderProductItem 购物车订单商品明细（订单下商品列）
     * @return 结果
     */
    public int insertCartOrderProductItem(CartOrderProductItem cartOrderProductItem);

    /**
     * 修改购物车订单商品明细（订单下商品列）
     * 
     * @param cartOrderProductItem 购物车订单商品明细（订单下商品列）
     * @return 结果
     */
    public int updateCartOrderProductItem(CartOrderProductItem cartOrderProductItem);

    /**
     * 批量删除购物车订单商品明细（订单下商品列）
     * 
     * @param ids 需要删除的购物车订单商品明细（订单下商品列）主键集合
     * @return 结果
     */
    public int deleteCartOrderProductItemByIds(String[] ids);

    /**
     * 删除购物车订单商品明细（订单下商品列）信息
     * 
     * @param id 购物车订单商品明细（订单下商品列）主键
     * @return 结果
     */
    public int deleteCartOrderProductItemById(String id);
}
