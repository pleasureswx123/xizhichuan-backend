package com.ruoyi.attendance.service;

import java.util.List;
import com.ruoyi.attendance.domain.AttendanceMain;

/**
 * 每日考勤主Service接口
 * 
 * @author shangwenxue
 * @date 2025-12-27
 */
public interface IAttendanceMainService 
{
    /**
     * 查询每日考勤主
     * 
     * @param mainId 每日考勤主主键
     * @return 每日考勤主
     */
    public AttendanceMain selectAttendanceMainByMainId(Long mainId);

    /**
     * 查询每日考勤主列表
     * 
     * @param attendanceMain 每日考勤主
     * @return 每日考勤主集合
     */
    public List<AttendanceMain> selectAttendanceMainList(AttendanceMain attendanceMain);

    /**
     * 新增每日考勤主
     * 
     * @param attendanceMain 每日考勤主
     * @return 结果
     */
    public int insertAttendanceMain(AttendanceMain attendanceMain);

    /**
     * 修改每日考勤主
     * 
     * @param attendanceMain 每日考勤主
     * @return 结果
     */
    public int updateAttendanceMain(AttendanceMain attendanceMain);

    /**
     * 批量删除每日考勤主
     * 
     * @param mainIds 需要删除的每日考勤主主键集合
     * @return 结果
     */
    public int deleteAttendanceMainByMainIds(Long[] mainIds);

    /**
     * 删除每日考勤主信息
     * 
     * @param mainId 每日考勤主主键
     * @return 结果
     */
    public int deleteAttendanceMainByMainId(Long mainId);
}
