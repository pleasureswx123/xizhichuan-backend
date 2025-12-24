package com.ruoyi.attendance.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.attendance.mapper.AttendanceTeamMapper;
import com.ruoyi.attendance.domain.AttendanceTeam;
import com.ruoyi.attendance.service.IAttendanceTeamService;

/**
 * 班组管理Service业务层处理
 * 
 * @author shangwenxue
 * @date 2025-12-22
 */
@Service
public class AttendanceTeamServiceImpl implements IAttendanceTeamService 
{
    @Autowired
    private AttendanceTeamMapper attendanceTeamMapper;

    /**
     * 查询班组管理
     * 
     * @param id 班组管理主键
     * @return 班组管理
     */
    @Override
    public AttendanceTeam selectAttendanceTeamById(Long id)
    {
        return attendanceTeamMapper.selectAttendanceTeamById(id);
    }

    /**
     * 查询班组管理列表
     * 
     * @param attendanceTeam 班组管理
     * @return 班组管理
     */
    @Override
    public List<AttendanceTeam> selectAttendanceTeamList(AttendanceTeam attendanceTeam)
    {
        return attendanceTeamMapper.selectAttendanceTeamList(attendanceTeam);
    }

    /**
     * 新增班组管理
     * 
     * @param attendanceTeam 班组管理
     * @return 结果
     */
    @Override
    public int insertAttendanceTeam(AttendanceTeam attendanceTeam)
    {
        attendanceTeam.setCreateTime(DateUtils.getNowDate());
        return attendanceTeamMapper.insertAttendanceTeam(attendanceTeam);
    }

    /**
     * 修改班组管理
     * 
     * @param attendanceTeam 班组管理
     * @return 结果
     */
    @Override
    public int updateAttendanceTeam(AttendanceTeam attendanceTeam)
    {
        attendanceTeam.setUpdateTime(DateUtils.getNowDate());
        return attendanceTeamMapper.updateAttendanceTeam(attendanceTeam);
    }

    /**
     * 批量删除班组管理
     * 
     * @param ids 需要删除的班组管理主键
     * @return 结果
     */
    @Override
    public int deleteAttendanceTeamByIds(Long[] ids)
    {
        return attendanceTeamMapper.deleteAttendanceTeamByIds(ids);
    }

    /**
     * 删除班组管理信息
     * 
     * @param id 班组管理主键
     * @return 结果
     */
    @Override
    public int deleteAttendanceTeamById(Long id)
    {
        return attendanceTeamMapper.deleteAttendanceTeamById(id);
    }
}
