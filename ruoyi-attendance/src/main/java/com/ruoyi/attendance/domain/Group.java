package com.ruoyi.attendance.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 班组配置对象 tb_group
 * 
 * @author shangwenxue
 * @date 2025-12-27
 */
public class Group extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 班组ID */
    private Long groupId;

    /** 班组名称（唯一） */
    @Excel(name = "班组名称", readConverterExp = "唯=一")
    private String groupName;

    /** 班长姓名 */
    @Excel(name = "班长姓名")
    private String leaderName;

    /** 班组固定编制 */
    @Excel(name = "班组固定编制")
    private Long quota;

    /** 状态（0正常 1停用，RuoYi状态字典） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=停用，RuoYi状态字典")
    private String status;

    public void setGroupId(Long groupId) 
    {
        this.groupId = groupId;
    }

    public Long getGroupId() 
    {
        return groupId;
    }

    public void setGroupName(String groupName) 
    {
        this.groupName = groupName;
    }

    public String getGroupName() 
    {
        return groupName;
    }

    public void setLeaderName(String leaderName) 
    {
        this.leaderName = leaderName;
    }

    public String getLeaderName() 
    {
        return leaderName;
    }

    public void setQuota(Long quota) 
    {
        this.quota = quota;
    }

    public Long getQuota() 
    {
        return quota;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("groupId", getGroupId())
            .append("groupName", getGroupName())
            .append("leaderName", getLeaderName())
            .append("quota", getQuota())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
