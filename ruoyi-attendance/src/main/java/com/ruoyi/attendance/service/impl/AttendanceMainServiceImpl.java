package com.ruoyi.attendance.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.attendance.domain.AttendanceDetail;
import com.ruoyi.attendance.mapper.AttendanceMainMapper;
import com.ruoyi.attendance.domain.AttendanceMain;
import com.ruoyi.attendance.service.IAttendanceMainService;

/**
 * 每日考勤主Service业务层处理
 * 
 * @author shangwenxue
 * @date 2025-12-27
 */
@Service
public class AttendanceMainServiceImpl implements IAttendanceMainService 
{
    @Autowired
    private AttendanceMainMapper attendanceMainMapper;

    /**
     * 查询每日考勤主
     * 
     * @param mainId 每日考勤主主键
     * @return 每日考勤主
     */
    @Override
    public AttendanceMain selectAttendanceMainByMainId(Long mainId)
    {
        return attendanceMainMapper.selectAttendanceMainByMainId(mainId);
    }

    /**
     * 查询每日考勤主列表
     * 
     * @param attendanceMain 每日考勤主
     * @return 每日考勤主
     */
    @Override
    public List<AttendanceMain> selectAttendanceMainList(AttendanceMain attendanceMain)
    {
        return attendanceMainMapper.selectAttendanceMainList(attendanceMain);
    }

    /**
     * 新增每日考勤主
     * 
     * @param attendanceMain 每日考勤主
     * @return 结果
     */
    @Transactional
    @Override
    public int insertAttendanceMain(AttendanceMain attendanceMain)
    {
        attendanceMain.setCreateTime(DateUtils.getNowDate());
        int rows = attendanceMainMapper.insertAttendanceMain(attendanceMain);
        insertAttendanceDetail(attendanceMain);
        return rows;
    }

    /**
     * 修改每日考勤主
     * 
     * @param attendanceMain 每日考勤主
     * @return 结果
     */
    @Transactional
    @Override
    public int updateAttendanceMain(AttendanceMain attendanceMain)
    {
        attendanceMain.setUpdateTime(DateUtils.getNowDate());
        attendanceMainMapper.deleteAttendanceDetailByMainId(attendanceMain.getMainId());
        insertAttendanceDetail(attendanceMain);
        return attendanceMainMapper.updateAttendanceMain(attendanceMain);
    }

    /**
     * 批量删除每日考勤主
     * 
     * @param mainIds 需要删除的每日考勤主主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteAttendanceMainByMainIds(Long[] mainIds)
    {
        attendanceMainMapper.deleteAttendanceDetailByMainIds(mainIds);
        return attendanceMainMapper.deleteAttendanceMainByMainIds(mainIds);
    }

    /**
     * 删除每日考勤主信息
     * 
     * @param mainId 每日考勤主主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteAttendanceMainByMainId(Long mainId)
    {
        attendanceMainMapper.deleteAttendanceDetailByMainId(mainId);
        return attendanceMainMapper.deleteAttendanceMainByMainId(mainId);
    }

    /**
     * 新增每日考勤详情信息
     * 
     * @param attendanceMain 每日考勤主对象
     */
    public void insertAttendanceDetail(AttendanceMain attendanceMain)
    {
        List<AttendanceDetail> attendanceDetailList = attendanceMain.getAttendanceDetailList();
        Long mainId = attendanceMain.getMainId();
        if (StringUtils.isNotNull(attendanceDetailList))
        {
            List<AttendanceDetail> list = new ArrayList<AttendanceDetail>();
            for (AttendanceDetail attendanceDetail : attendanceDetailList)
            {
                attendanceDetail.setMainId(mainId);
                list.add(attendanceDetail);
            }
            if (list.size() > 0)
            {
                attendanceMainMapper.batchAttendanceDetail(list);
            }
        }
    }
}
