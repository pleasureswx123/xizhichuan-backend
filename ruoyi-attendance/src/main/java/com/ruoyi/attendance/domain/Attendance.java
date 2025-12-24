package com.ruoyi.attendance.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 考勤管理对象 tb_attendance
 * 
 * @author shangwenxue
 * @date 2025-12-22
 */
public class Attendance extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 出勤日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出勤日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date attendanceDate;

    /** 组长姓名 */
    @Excel(name = "组长姓名")
    private String teamLeader;

    /** 产线编制 */
    @Excel(name = "产线编制")
    private Long plannedStaffCount;

    /** 应出勤 */
    @Excel(name = "应出勤")
    private Long expectedAttendanceCount;

    /** 请假 */
    @Excel(name = "请假")
    private Long leaveCount;

    /** 工伤 */
    @Excel(name = "工伤")
    private Long injuryCount;

    /** 实出勤 */
    @Excel(name = "实出勤")
    private Long actualAttendanceCount;

    /** 出勤率（百分比） */
    @Excel(name = "出勤率", readConverterExp = "百=分比")
    private BigDecimal attendanceRate;

    /** 出勤排名 */
    @Excel(name = "出勤排名")
    private Long attendanceRank;

    /** 人员缺口 */
    @Excel(name = "人员缺口")
    private Long staffShortageCount;

    /** 紧急程度（1-5星级别，1星最低，5星最高） */
    @Excel(name = "紧急程度", readConverterExp = "1=-5星级别，1星最低，5星最高")
    private Integer urgencyLevel;

    /** 班次 */
    @Excel(name = "班次")
    private String shiftType;

    /** 班组ID，关联tb_attendance_team表 */
    @Excel(name = "班组ID，关联tb_attendance_team表")
    private Long teamId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setAttendanceDate(Date attendanceDate) 
    {
        this.attendanceDate = attendanceDate;
    }

    public Date getAttendanceDate() 
    {
        return attendanceDate;
    }

    public void setTeamLeader(String teamLeader) 
    {
        this.teamLeader = teamLeader;
    }

    public String getTeamLeader() 
    {
        return teamLeader;
    }

    public void setPlannedStaffCount(Long plannedStaffCount) 
    {
        this.plannedStaffCount = plannedStaffCount;
    }

    public Long getPlannedStaffCount() 
    {
        return plannedStaffCount;
    }

    public void setExpectedAttendanceCount(Long expectedAttendanceCount) 
    {
        this.expectedAttendanceCount = expectedAttendanceCount;
    }

    public Long getExpectedAttendanceCount() 
    {
        return expectedAttendanceCount;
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

    public void setActualAttendanceCount(Long actualAttendanceCount) 
    {
        this.actualAttendanceCount = actualAttendanceCount;
    }

    public Long getActualAttendanceCount() 
    {
        return actualAttendanceCount;
    }

    public void setAttendanceRate(BigDecimal attendanceRate) 
    {
        this.attendanceRate = attendanceRate;
    }

    public BigDecimal getAttendanceRate() 
    {
        return attendanceRate;
    }

    public void setAttendanceRank(Long attendanceRank) 
    {
        this.attendanceRank = attendanceRank;
    }

    public Long getAttendanceRank() 
    {
        return attendanceRank;
    }

    public void setStaffShortageCount(Long staffShortageCount) 
    {
        this.staffShortageCount = staffShortageCount;
    }

    public Long getStaffShortageCount() 
    {
        return staffShortageCount;
    }

    public void setUrgencyLevel(Integer urgencyLevel) 
    {
        this.urgencyLevel = urgencyLevel;
    }

    public Integer getUrgencyLevel() 
    {
        return urgencyLevel;
    }

    public void setShiftType(String shiftType) 
    {
        this.shiftType = shiftType;
    }

    public String getShiftType() 
    {
        return shiftType;
    }

    public void setTeamId(Long teamId) 
    {
        this.teamId = teamId;
    }

    public Long getTeamId() 
    {
        return teamId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("attendanceDate", getAttendanceDate())
            .append("teamLeader", getTeamLeader())
            .append("plannedStaffCount", getPlannedStaffCount())
            .append("expectedAttendanceCount", getExpectedAttendanceCount())
            .append("leaveCount", getLeaveCount())
            .append("injuryCount", getInjuryCount())
            .append("actualAttendanceCount", getActualAttendanceCount())
            .append("attendanceRate", getAttendanceRate())
            .append("attendanceRank", getAttendanceRank())
            .append("staffShortageCount", getStaffShortageCount())
            .append("urgencyLevel", getUrgencyLevel())
            .append("shiftType", getShiftType())
            .append("teamId", getTeamId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
