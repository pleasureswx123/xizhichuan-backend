package com.ruoyi.attendance.domain;

import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 每日考勤主对象 tb_attendance_main
 * 
 * @author shangwenxue
 * @date 2025-12-27
 */
public class AttendanceMain extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 考勤主记录ID */
    private Long mainId;

    /** 考勤日期（唯一） */
    @Excel(name = "考勤日期", readConverterExp = "唯=一")
    private Date date;

    /** 每日考勤详情信息 */
    private List<AttendanceDetail> attendanceDetailList;

    public void setMainId(Long mainId) 
    {
        this.mainId = mainId;
    }

    public Long getMainId() 
    {
        return mainId;
    }

    public void setDate(Date date) 
    {
        this.date = date;
    }

    public Date getDate() 
    {
        return date;
    }

    public List<AttendanceDetail> getAttendanceDetailList()
    {
        return attendanceDetailList;
    }

    public void setAttendanceDetailList(List<AttendanceDetail> attendanceDetailList)
    {
        this.attendanceDetailList = attendanceDetailList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("mainId", getMainId())
            .append("date", getDate())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("attendanceDetailList", getAttendanceDetailList())
            .toString();
    }
}
