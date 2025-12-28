package com.ruoyi.attendance.mapper;

import java.util.List;
import com.ruoyi.attendance.domain.AttendanceMain;
import com.ruoyi.attendance.domain.AttendanceDetail;

/**
 * 每日考勤主Mapper接口
 * 
 * @author shangwenxue
 * @date 2025-12-27
 */
public interface AttendanceMainMapper 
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
     * 删除每日考勤主
     * 
     * @param mainId 每日考勤主主键
     * @return 结果
     */
    public int deleteAttendanceMainByMainId(Long mainId);

    /**
     * 批量删除每日考勤主
     * 
     * @param mainIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAttendanceMainByMainIds(Long[] mainIds);

    /**
     * 批量删除每日考勤详情
     * 
     * @param mainIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAttendanceDetailByMainIds(Long[] mainIds);
    
    /**
     * 批量新增每日考勤详情
     * 
     * @param attendanceDetailList 每日考勤详情列表
     * @return 结果
     */
    public int batchAttendanceDetail(List<AttendanceDetail> attendanceDetailList);
    

    /**
     * 通过每日考勤主主键删除每日考勤详情信息
     * 
     * @param mainId 每日考勤主ID
     * @return 结果
     */
    public int deleteAttendanceDetailByMainId(Long mainId);
}
