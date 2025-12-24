package com.ruoyi.attendance.service;

import java.util.List;
import com.ruoyi.attendance.domain.Attendance;

/**
 * 考勤管理Service接口
 * 
 * @author shangwenxue
 * @date 2025-12-22
 */
public interface IAttendanceService 
{
    /**
     * 查询考勤管理
     * 
     * @param id 考勤管理主键
     * @return 考勤管理
     */
    public Attendance selectAttendanceById(Long id);

    /**
     * 查询考勤管理列表
     * 
     * @param attendance 考勤管理
     * @return 考勤管理集合
     */
    public List<Attendance> selectAttendanceList(Attendance attendance);

    /**
     * 新增考勤管理
     * 
     * @param attendance 考勤管理
     * @return 结果
     */
    public int insertAttendance(Attendance attendance);

    /**
     * 修改考勤管理
     * 
     * @param attendance 考勤管理
     * @return 结果
     */
    public int updateAttendance(Attendance attendance);

    /**
     * 批量删除考勤管理
     * 
     * @param ids 需要删除的考勤管理主键集合
     * @return 结果
     */
    public int deleteAttendanceByIds(Long[] ids);

    /**
     * 删除考勤管理信息
     * 
     * @param id 考勤管理主键
     * @return 结果
     */
    public int deleteAttendanceById(Long id);
}
