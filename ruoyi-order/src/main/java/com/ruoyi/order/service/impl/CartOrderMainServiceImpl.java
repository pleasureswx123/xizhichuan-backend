package com.ruoyi.order.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.order.mapper.CartOrderMainMapper;
import com.ruoyi.order.domain.CartOrderMain;
import com.ruoyi.order.service.ICartOrderMainService;

/**
 * 购物车订单主Service业务层处理
 * 
 * @author shangwenxue
 * @date 2025-12-24
 */
@Service
public class CartOrderMainServiceImpl implements ICartOrderMainService 
{
    @Autowired
    private CartOrderMainMapper cartOrderMainMapper;

    /**
     * 查询购物车订单主
     * 
     * @param id 购物车订单主主键
     * @return 购物车订单主
     */
    @Override
    public CartOrderMain selectCartOrderMainById(String id)
    {
        return cartOrderMainMapper.selectCartOrderMainById(id);
    }

    /**
     * 查询购物车订单主列表
     * 
     * @param cartOrderMain 购物车订单主
     * @return 购物车订单主
     */
    @Override
    public List<CartOrderMain> selectCartOrderMainList(CartOrderMain cartOrderMain)
    {
        return cartOrderMainMapper.selectCartOrderMainList(cartOrderMain);
    }

    /**
     * 新增购物车订单主
     * 
     * @param cartOrderMain 购物车订单主
     * @return 结果
     */
    @Override
    public int insertCartOrderMain(CartOrderMain cartOrderMain)
    {
        cartOrderMain.setCreateTime(DateUtils.getNowDate());
        return cartOrderMainMapper.insertCartOrderMain(cartOrderMain);
    }

    /**
     * 修改购物车订单主
     * 
     * @param cartOrderMain 购物车订单主
     * @return 结果
     */
    @Override
    public int updateCartOrderMain(CartOrderMain cartOrderMain)
    {
        cartOrderMain.setUpdateTime(DateUtils.getNowDate());
        return cartOrderMainMapper.updateCartOrderMain(cartOrderMain);
    }

    /**
     * 批量删除购物车订单主
     * 
     * @param ids 需要删除的购物车订单主主键
     * @return 结果
     */
    @Override
    public int deleteCartOrderMainByIds(String[] ids)
    {
        return cartOrderMainMapper.deleteCartOrderMainByIds(ids);
    }

    /**
     * 删除购物车订单主信息
     * 
     * @param id 购物车订单主主键
     * @return 结果
     */
    @Override
    public int deleteCartOrderMainById(String id)
    {
        return cartOrderMainMapper.deleteCartOrderMainById(id);
    }
}
