package com.ruoyi.order.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.order.mapper.CartOrderProductItemMapper;
import com.ruoyi.order.domain.CartOrderProductItem;
import com.ruoyi.order.service.ICartOrderProductItemService;

/**
 * 购物车订单商品明细（订单下商品列）Service业务层处理
 * 
 * @author shangwenxue
 * @date 2025-12-24
 */
@Service
public class CartOrderProductItemServiceImpl implements ICartOrderProductItemService 
{
    @Autowired
    private CartOrderProductItemMapper cartOrderProductItemMapper;

    /**
     * 查询购物车订单商品明细（订单下商品列）
     * 
     * @param id 购物车订单商品明细（订单下商品列）主键
     * @return 购物车订单商品明细（订单下商品列）
     */
    @Override
    public CartOrderProductItem selectCartOrderProductItemById(String id)
    {
        return cartOrderProductItemMapper.selectCartOrderProductItemById(id);
    }

    /**
     * 查询购物车订单商品明细（订单下商品列）列表
     * 
     * @param cartOrderProductItem 购物车订单商品明细（订单下商品列）
     * @return 购物车订单商品明细（订单下商品列）
     */
    @Override
    public List<CartOrderProductItem> selectCartOrderProductItemList(CartOrderProductItem cartOrderProductItem)
    {
        return cartOrderProductItemMapper.selectCartOrderProductItemList(cartOrderProductItem);
    }

    /**
     * 新增购物车订单商品明细（订单下商品列）
     * 
     * @param cartOrderProductItem 购物车订单商品明细（订单下商品列）
     * @return 结果
     */
    @Override
    public int insertCartOrderProductItem(CartOrderProductItem cartOrderProductItem)
    {
        cartOrderProductItem.setCreateTime(DateUtils.getNowDate());
        return cartOrderProductItemMapper.insertCartOrderProductItem(cartOrderProductItem);
    }

    /**
     * 修改购物车订单商品明细（订单下商品列）
     * 
     * @param cartOrderProductItem 购物车订单商品明细（订单下商品列）
     * @return 结果
     */
    @Override
    public int updateCartOrderProductItem(CartOrderProductItem cartOrderProductItem)
    {
        cartOrderProductItem.setUpdateTime(DateUtils.getNowDate());
        return cartOrderProductItemMapper.updateCartOrderProductItem(cartOrderProductItem);
    }

    /**
     * 批量删除购物车订单商品明细（订单下商品列）
     * 
     * @param ids 需要删除的购物车订单商品明细（订单下商品列）主键
     * @return 结果
     */
    @Override
    public int deleteCartOrderProductItemByIds(String[] ids)
    {
        return cartOrderProductItemMapper.deleteCartOrderProductItemByIds(ids);
    }

    /**
     * 删除购物车订单商品明细（订单下商品列）信息
     * 
     * @param id 购物车订单商品明细（订单下商品列）主键
     * @return 结果
     */
    @Override
    public int deleteCartOrderProductItemById(String id)
    {
        return cartOrderProductItemMapper.deleteCartOrderProductItemById(id);
    }
}
