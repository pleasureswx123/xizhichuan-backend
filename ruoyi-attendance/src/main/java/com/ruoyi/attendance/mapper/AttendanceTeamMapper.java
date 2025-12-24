package com.ruoyi.attendance.mapper;

import java.util.List;
import com.ruoyi.attendance.domain.AttendanceTeam;

/**
 * 班组管理Mapper接口
 * 
 * @author shangwenxue
 * @date 2025-12-22
 */
public interface AttendanceTeamMapper 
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
     * 删除班组管理
     * 
     * @param id 班组管理主键
     * @return 结果
     */
    public int deleteAttendanceTeamById(Long id);

    /**
     * 批量删除班组管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAttendanceTeamByIds(Long[] ids);
}
