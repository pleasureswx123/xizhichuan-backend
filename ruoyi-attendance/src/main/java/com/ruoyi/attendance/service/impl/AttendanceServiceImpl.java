package com.ruoyi.attendance.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.attendance.mapper.AttendanceMapper;
import com.ruoyi.attendance.domain.Attendance;
import com.ruoyi.attendance.service.IAttendanceService;

/**
 * 考勤管理Service业务层处理
 * 
 * @author shangwenxue
 * @date 2025-12-22
 */
@Service
public class AttendanceServiceImpl implements IAttendanceService 
{
    @Autowired
    private AttendanceMapper attendanceMapper;

    /**
     * 查询考勤管理
     * 
     * @param id 考勤管理主键
     * @return 考勤管理
     */
    @Override
    public Attendance selectAttendanceById(Long id)
    {
        return attendanceMapper.selectAttendanceById(id);
    }

    /**
     * 查询考勤管理列表
     * 
     * @param attendance 考勤管理
     * @return 考勤管理
     */
    @Override
    public List<Attendance> selectAttendanceList(Attendance attendance)
    {
        return attendanceMapper.selectAttendanceList(attendance);
    }

    /**
     * 新增考勤管理
     * 
     * @param attendance 考勤管理
     * @return 结果
     */
    @Override
    public int insertAttendance(Attendance attendance)
    {
        attendance.setCreateTime(DateUtils.getNowDate());
        return attendanceMapper.insertAttendance(attendance);
    }

    /**
     * 修改考勤管理
     * 
     * @param attendance 考勤管理
     * @return 结果
     */
    @Override
    public int updateAttendance(Attendance attendance)
    {
        attendance.setUpdateTime(DateUtils.getNowDate());
        return attendanceMapper.updateAttendance(attendance);
    }

    /**
     * 批量删除考勤管理
     * 
     * @param ids 需要删除的考勤管理主键
     * @return 结果
     */
    @Override
    public int deleteAttendanceByIds(Long[] ids)
    {
        return attendanceMapper.deleteAttendanceByIds(ids);
    }

    /**
     * 删除考勤管理信息
     * 
     * @param id 考勤管理主键
     * @return 结果
     */
    @Override
    public int deleteAttendanceById(Long id)
    {
        return attendanceMapper.deleteAttendanceById(id);
    }
}
