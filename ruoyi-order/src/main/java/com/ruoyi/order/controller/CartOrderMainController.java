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
import com.ruoyi.order.domain.CartOrderMain;
import com.ruoyi.order.service.ICartOrderMainService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 购物车订单主Controller
 * 
 * @author shangwenxue
 * @date 2025-12-24
 */
@RestController
@RequestMapping("/order/main")
public class CartOrderMainController extends BaseController
{
    @Autowired
    private ICartOrderMainService cartOrderMainService;

    /**
     * 查询购物车订单主列表
     */
    @PreAuthorize("@ss.hasPermi('order:main:list')")
    @GetMapping("/list")
    public TableDataInfo list(CartOrderMain cartOrderMain)
    {
        startPage();
        List<CartOrderMain> list = cartOrderMainService.selectCartOrderMainList(cartOrderMain);
        return getDataTable(list);
    }

    /**
     * 导出购物车订单主列表
     */
    @PreAuthorize("@ss.hasPermi('order:main:export')")
    @Log(title = "购物车订单主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CartOrderMain cartOrderMain)
    {
        List<CartOrderMain> list = cartOrderMainService.selectCartOrderMainList(cartOrderMain);
        ExcelUtil<CartOrderMain> util = new ExcelUtil<CartOrderMain>(CartOrderMain.class);
        util.exportExcel(response, list, "购物车订单主数据");
    }

    /**
     * 获取购物车订单主详细信息
     */
    @PreAuthorize("@ss.hasPermi('order:main:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(cartOrderMainService.selectCartOrderMainById(id));
    }

    /**
     * 新增购物车订单主
     */
    @PreAuthorize("@ss.hasPermi('order:main:add')")
    @Log(title = "购物车订单主", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CartOrderMain cartOrderMain)
    {
        return toAjax(cartOrderMainService.insertCartOrderMain(cartOrderMain));
    }

    /**
     * 修改购物车订单主
     */
    @PreAuthorize("@ss.hasPermi('order:main:edit')")
    @Log(title = "购物车订单主", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CartOrderMain cartOrderMain)
    {
        return toAjax(cartOrderMainService.updateCartOrderMain(cartOrderMain));
    }

    /**
     * 删除购物车订单主
     */
    @PreAuthorize("@ss.hasPermi('order:main:remove')")
    @Log(title = "购物车订单主", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(cartOrderMainService.deleteCartOrderMainByIds(ids));
    }
}
