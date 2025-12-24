package com.ruoyi.order.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.order.domain.CartOrderProductItem;
import com.ruoyi.order.service.ICartOrderProductItemService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 购物车订单商品明细（订单下商品列）Controller
 * 
 * @author shangwenxue
 * @date 2025-12-24
 */
@RestController
@RequestMapping("/order/item")
public class CartOrderProductItemController extends BaseController
{
    @Autowired
    private ICartOrderProductItemService cartOrderProductItemService;

    /**
     * 查询购物车订单商品明细（订单下商品列）列表
     */
    @PreAuthorize("@ss.hasPermi('order:item:list')")
    @GetMapping("/list")
    public TableDataInfo list(CartOrderProductItem cartOrderProductItem)
    {
        startPage();
        List<CartOrderProductItem> list = cartOrderProductItemService.selectCartOrderProductItemList(cartOrderProductItem);
        return getDataTable(list);
    }

    /**
     * 导出购物车订单商品明细（订单下商品列）列表
     */
    @PreAuthorize("@ss.hasPermi('order:item:export')")
    @Log(title = "购物车订单商品明细（订单下商品列）", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CartOrderProductItem cartOrderProductItem)
    {
        List<CartOrderProductItem> list = cartOrderProductItemService.selectCartOrderProductItemList(cartOrderProductItem);
        ExcelUtil<CartOrderProductItem> util = new ExcelUtil<CartOrderProductItem>(CartOrderProductItem.class);
        util.exportExcel(response, list, "购物车订单商品明细（订单下商品列）数据");
    }

    /**
     * 获取购物车订单商品明细（订单下商品列）详细信息
     */
    @PreAuthorize("@ss.hasPermi('order:item:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(cartOrderProductItemService.selectCartOrderProductItemById(id));
    }

    /**
     * 新增购物车订单商品明细（订单下商品列）
     */
    @PreAuthorize("@ss.hasPermi('order:item:add')")
    @Log(title = "购物车订单商品明细（订单下商品列）", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CartOrderProductItem cartOrderProductItem)
    {
        return toAjax(cartOrderProductItemService.insertCartOrderProductItem(cartOrderProductItem));
    }

    /**
     * 修改购物车订单商品明细（订单下商品列）
     */
    @PreAuthorize("@ss.hasPermi('order:item:edit')")
    @Log(title = "购物车订单商品明细（订单下商品列）", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CartOrderProductItem cartOrderProductItem)
    {
        return toAjax(cartOrderProductItemService.updateCartOrderProductItem(cartOrderProductItem));
    }

    /**
     * 删除购物车订单商品明细（订单下商品列）
     */
    @PreAuthorize("@ss.hasPermi('order:item:remove')")
    @Log(title = "购物车订单商品明细（订单下商品列）", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(cartOrderProductItemService.deleteCartOrderProductItemByIds(ids));
    }
}
