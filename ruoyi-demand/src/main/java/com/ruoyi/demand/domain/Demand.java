package com.ruoyi.demand.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 需求表对象 tb_demand
 * 
 * @author shangwenxue
 * @date 2025-12-24
 */
public class Demand extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 需求日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "需求日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date demandDate;

    /** 需求编号 */
    @Excel(name = "需求编号")
    private String demandNo;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 联系人姓名 */
    @Excel(name = "联系人姓名")
    private String contactName;

    /** 联系人电话 */
    @Excel(name = "联系人电话")
    private String contactPhone;

    /** 收货地址 */
    @Excel(name = "收货地址")
    private String deliveryAddress;

    /** 计划发货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "计划发货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date planDeliveryDate;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setDemandDate(Date demandDate) 
    {
        this.demandDate = demandDate;
    }

    public Date getDemandDate() 
    {
        return demandDate;
    }

    public void setDemandNo(String demandNo) 
    {
        this.demandNo = demandNo;
    }

    public String getDemandNo() 
    {
        return demandNo;
    }

    public void setCustomerName(String customerName) 
    {
        this.customerName = customerName;
    }

    public String getCustomerName() 
    {
        return customerName;
    }

    public void setContactName(String contactName) 
    {
        this.contactName = contactName;
    }

    public String getContactName() 
    {
        return contactName;
    }

    public void setContactPhone(String contactPhone) 
    {
        this.contactPhone = contactPhone;
    }

    public String getContactPhone() 
    {
        return contactPhone;
    }

    public void setDeliveryAddress(String deliveryAddress) 
    {
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryAddress() 
    {
        return deliveryAddress;
    }

    public void setPlanDeliveryDate(Date planDeliveryDate) 
    {
        this.planDeliveryDate = planDeliveryDate;
    }

    public Date getPlanDeliveryDate() 
    {
        return planDeliveryDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("demandDate", getDemandDate())
            .append("demandNo", getDemandNo())
            .append("customerName", getCustomerName())
            .append("contactName", getContactName())
            .append("contactPhone", getContactPhone())
            .append("deliveryAddress", getDeliveryAddress())
            .append("planDeliveryDate", getPlanDeliveryDate())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
