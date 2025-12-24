package com.ruoyi.order.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 购物车订单商品明细（订单下商品列）对象 cart_order_product_item
 * 
 * @author shangwenxue
 * @date 2025-12-24
 */
public class CartOrderProductItem extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 购物车订单商品明细主键ID */
    private String id;

    /** 关联购物车主表主键ID */
    @Excel(name = "关联购物车主表主键ID")
    private String orderId;

    /** 商品行号（如1、2、3） */
    @Excel(name = "商品行号", readConverterExp = "如=1、2、3")
    private Long lineNumber;

    /** 商品名称 */
    @Excel(name = "商品名称")
    private String productName;

    /** 商品规格 */
    @Excel(name = "商品规格")
    private String specification;

    /** 商品单位（如箱） */
    @Excel(name = "商品单位", readConverterExp = "如=箱")
    private String unit;

    /** 商品数量 */
    @Excel(name = "商品数量")
    private Long quantity;

    /** 商品单价 */
    @Excel(name = "商品单价")
    private BigDecimal unitPrice;

    /** 商品金额（数量*单价） */
    @Excel(name = "商品金额", readConverterExp = "数=量*单价")
    private BigDecimal amount;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setOrderId(String orderId) 
    {
        this.orderId = orderId;
    }

    public String getOrderId() 
    {
        return orderId;
    }

    public void setLineNumber(Long lineNumber) 
    {
        this.lineNumber = lineNumber;
    }

    public Long getLineNumber() 
    {
        return lineNumber;
    }

    public void setProductName(String productName) 
    {
        this.productName = productName;
    }

    public String getProductName() 
    {
        return productName;
    }

    public void setSpecification(String specification) 
    {
        this.specification = specification;
    }

    public String getSpecification() 
    {
        return specification;
    }

    public void setUnit(String unit) 
    {
        this.unit = unit;
    }

    public String getUnit() 
    {
        return unit;
    }

    public void setQuantity(Long quantity) 
    {
        this.quantity = quantity;
    }

    public Long getQuantity() 
    {
        return quantity;
    }

    public void setUnitPrice(BigDecimal unitPrice) 
    {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getUnitPrice() 
    {
        return unitPrice;
    }

    public void setAmount(BigDecimal amount) 
    {
        this.amount = amount;
    }

    public BigDecimal getAmount() 
    {
        return amount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("lineNumber", getLineNumber())
            .append("productName", getProductName())
            .append("specification", getSpecification())
            .append("unit", getUnit())
            .append("quantity", getQuantity())
            .append("unitPrice", getUnitPrice())
            .append("amount", getAmount())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
