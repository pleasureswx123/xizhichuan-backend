package com.ruoyi.attendance.service;

import java.util.List;
import com.ruoyi.attendance.domain.AttendanceTeam;

/**
 * 班组管理Service接口
 * 
 * @author shangwenxue
 * @date 2025-12-22
 */
public interface IAttendanceTeamService 
{
    /**
     * 查询班组管理
     * 
     * @param id 班组管理主键
     * @return 班组管理
     */
    public AttendanceTeam selectAttendanceTeamById(Long id);

    /**
     * 查询班组管理列表
     * 
     * @param attendanceTeam 班组管理
     * @return 班组管理集合
     */
    public List<AttendanceTeam> selectAttendanceTeamList(AttendanceTeam attendanceTeam);

    /**
     * 新增班组管理
     * 
     * @param attendanceTeam 班组管理
     * @return 结果
     */
    public int insertAttendanceTeam(AttendanceTeam attendanceTeam);

    /**
     * 修改班组管理
     * 
     * @param attendanceTeam 班组管理
     * @return 结果
     */
    public int updateAttendanceTeam(AttendanceTeam attendanceTeam);

    /**
     * 批量删除班组管理
     * 
     * @param ids 需要删除的班组管理主键集合
     * @return 结果
     */
    public int deleteAttendanceTeamByIds(Long[] ids);

    /**
     * 删除班组管理信息
     * 
     * @param id 班组管理主键
     * @return 结果
     */
    public int deleteAttendanceTeamById(Long id);
}
