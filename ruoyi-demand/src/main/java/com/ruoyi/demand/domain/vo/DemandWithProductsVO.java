package com.ruoyi.demand.domain.vo;

import java.util.List;
import com.ruoyi.demand.domain.Demand;
import com.ruoyi.demand.domain.Product;

/**
 * 需求及商品信息VO
 *
 * @author shangwenxue
 * @date 2025-12-24
 */
public class DemandWithProductsVO extends Demand
{
    private static final long serialVersionUID = 1L;

    /** 商品数量 */
    private Integer productCount;

    /** 商品列表 */
    private List<Product> productList;

    public Integer getProductCount() {
        return productCount;
    }

    public void setProductCount(Integer productCount) {
        this.productCount = productCount;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }
}

