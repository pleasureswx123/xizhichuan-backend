package com.ruoyi.order.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 购物车订单主对象 cart_order_main
 * 
 * @author shangwenxue
 * @date 2025-12-24
 */
public class CartOrderMain extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 购物车订单主键ID */
    private String id;

    /** 单据日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "单据日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date documentDate;

    /** 订单编号（唯一标识，如XSD02025122300012） */
    @Excel(name = "订单编号", readConverterExp = "唯=一标识，如XSD02025122300012")
    private String orderNumber;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 联系人姓名 */
    @Excel(name = "联系人姓名")
    private String contactPerson;

    /** 联系人电话 */
    @Excel(name = "联系人电话")
    private String contactPhone;

    /** 收货地址 */
    @Excel(name = "收货地址")
    private String shippingAddress;

    /** 计划发货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "计划发货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date plannedShipDate;

    /** 其他费用 */
    @Excel(name = "其他费用")
    private BigDecimal otherFees;

    /** 折扣金额 */
    @Excel(name = "折扣金额")
    private BigDecimal discountAmount;

    /** 订单总金额 */
    @Excel(name = "订单总金额")
    private BigDecimal orderAmount;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setDocumentDate(Date documentDate) 
    {
        this.documentDate = documentDate;
    }

    public Date getDocumentDate() 
    {
        return documentDate;
    }

    public void setOrderNumber(String orderNumber) 
    {
        this.orderNumber = orderNumber;
    }

    public String getOrderNumber() 
    {
        return orderNumber;
    }

    public void setCustomerName(String customerName) 
    {
        this.customerName = customerName;
    }

    public String getCustomerName() 
    {
        return customerName;
    }

    public void setContactPerson(String contactPerson) 
    {
        this.contactPerson = contactPerson;
    }

    public String getContactPerson() 
    {
        return contactPerson;
    }

    public void setContactPhone(String contactPhone) 
    {
        this.contactPhone = contactPhone;
    }

    public String getContactPhone() 
    {
        return contactPhone;
    }

    public void setShippingAddress(String shippingAddress) 
    {
        this.shippingAddress = shippingAddress;
    }

    public String getShippingAddress() 
    {
        return shippingAddress;
    }

    public void setPlannedShipDate(Date plannedShipDate) 
    {
        this.plannedShipDate = plannedShipDate;
    }

    public Date getPlannedShipDate() 
    {
        return plannedShipDate;
    }

    public void setOtherFees(BigDecimal otherFees) 
    {
        this.otherFees = otherFees;
    }

    public BigDecimal getOtherFees() 
    {
        return otherFees;
    }

    public void setDiscountAmount(BigDecimal discountAmount) 
    {
        this.discountAmount = discountAmount;
    }

    public BigDecimal getDiscountAmount() 
    {
        return discountAmount;
    }

    public void setOrderAmount(BigDecimal orderAmount) 
    {
        this.orderAmount = orderAmount;
    }

    public BigDecimal getOrderAmount() 
    {
        return orderAmount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("documentDate", getDocumentDate())
            .append("orderNumber", getOrderNumber())
            .append("customerName", getCustomerName())
            .append("contactPerson", getContactPerson())
            .append("contactPhone", getContactPhone())
            .append("shippingAddress", getShippingAddress())
            .append("plannedShipDate", getPlannedShipDate())
            .append("otherFees", getOtherFees())
            .append("discountAmount", getDiscountAmount())
            .append("orderAmount", getOrderAmount())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
