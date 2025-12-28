package com.ruoyi.attendance.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 每日考勤详情对象 tb_attendance_detail
 * 
 * @author shangwenxue
 * @date 2025-12-27
 */
public class AttendanceDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 考勤详情ID */
    private Long detailId;

    /** 关联考勤主记录ID（物理外键） */
    @Excel(name = "关联考勤主记录ID", readConverterExp = "物=理外键")
    private Long mainId;

    /** 关联班组ID（物理外键） */
    @Excel(name = "关联班组ID", readConverterExp = "物=理外键")
    private Long groupId;

    /** 当日班组编制快照（同步班组配置表的当日值） */
    @Excel(name = "当日班组编制快照", readConverterExp = "同=步班组配置表的当日值")
    private Long quota;

    /** 应出勤人数（手动统计） */
    @Excel(name = "应出勤人数", readConverterExp = "手=动统计")
    private Long actualCount;

    /** 请假人数（手动统计） */
    @Excel(name = "请假人数", readConverterExp = "手=动统计")
    private Long leaveCount;

    /** 工伤人数（手动统计） */
    @Excel(name = "工伤人数", readConverterExp = "手=动统计")
    private Long injuryCount;

    /** 实出勤人数（自动计算：actual_count - leave_count - injury_count） */
    @Excel(name = "实出勤人数", readConverterExp = "自=动计算：actual_count,-=,l=eave_count,-=,i=njury_count")
    private Long actualAttendCount;

    /** 出勤率（自动计算：实出勤/应出勤*100，保留2位小数） */
    @Excel(name = "出勤率", readConverterExp = "自=动计算：实出勤/应出勤*100，保留2位小数")
    private BigDecimal attendanceRate;

    /** 人员缺口（自动计算：当日编制 - 应出勤人数） */
    @Excel(name = "人员缺口", readConverterExp = "自=动计算：当日编制,-=,应=出勤人数")
    private Long lackQuotaCount;

    /** 紧急程度（0-5星，RuoYi字典配置） */
    @Excel(name = "紧急程度", readConverterExp = "0=-5星，RuoYi字典配置")
    private String urgencyLevel;

    /** 班次（0=白班 1=夜班，RuoYi字典配置） */
    @Excel(name = "班次", readConverterExp = "0==白班,1==夜班，RuoYi字典配置")
    private String attendanceShift;

    public void setDetailId(Long detailId) 
    {
        this.detailId = detailId;
    }

    public Long getDetailId() 
    {
        return detailId;
    }
    public void setMainId(Long mainId) 
    {
        this.mainId = mainId;
    }

    public Long getMainId() 
    {
        return mainId;
    }
    public void setGroupId(Long groupId) 
    {
        this.groupId = groupId;
    }

    public Long getGroupId() 
    {
        return groupId;
    }
    public void setQuota(Long quota) 
    {
        this.quota = quota;
    }

    public Long getQuota() 
    {
        return quota;
    }
    public void setActualCount(Long actualCount) 
    {
        this.actualCount = actualCount;
    }

    public Long getActualCount() 
    {
        return actualCount;
    }
    public void setLeaveCount(Long leaveCount) 
    {
        this.leaveCount = leaveCount;
    }

    public Long getLeaveCount() 
    {
        return leaveCount;
    }
    public void setInjuryCount(Long injuryCount) 
    {
        this.injuryCount = injuryCount;
    }

    public Long getInjuryCount() 
    {
        return injuryCount;
    }
    public void setActualAttendCount(Long actualAttendCount) 
    {
        this.actualAttendCount = actualAttendCount;
    }

    public Long getActualAttendCount() 
    {
        return actualAttendCount;
    }
    public void setAttendanceRate(BigDecimal attendanceRate) 
    {
        this.attendanceRate = attendanceRate;
    }

    public BigDecimal getAttendanceRate() 
    {
        return attendanceRate;
    }
    public void setLackQuotaCount(Long lackQuotaCount) 
    {
        this.lackQuotaCount = lackQuotaCount;
    }

    public Long getLackQuotaCount() 
    {
        return lackQuotaCount;
    }
    public void setUrgencyLevel(String urgencyLevel) 
    {
        this.urgencyLevel = urgencyLevel;
    }

    public String getUrgencyLevel() 
    {
        return urgencyLevel;
    }
    public void setAttendanceShift(String attendanceShift) 
    {
        this.attendanceShift = attendanceShift;
    }

    public String getAttendanceShift() 
    {
        return attendanceShift;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("detailId", getDetailId())
            .append("mainId", getMainId())
            .append("groupId", getGroupId())
            .append("quota", getQuota())
            .append("actualCount", getActualCount())
            .append("leaveCount", getLeaveCount())
            .append("injuryCount", getInjuryCount())
            .append("actualAttendCount", getActualAttendCount())
            .append("attendanceRate", getAttendanceRate())
            .append("lackQuotaCount", getLackQuotaCount())
            .append("urgencyLevel", getUrgencyLevel())
            .append("attendanceShift", getAttendanceShift())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
