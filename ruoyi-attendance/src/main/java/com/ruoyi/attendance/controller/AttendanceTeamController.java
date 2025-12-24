package com.ruoyi.attendance.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.attendance.domain.AttendanceTeam;
import com.ruoyi.attendance.service.IAttendanceTeamService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 班组管理Controller
 * 
 * @author shangwenxue
 * @date 2025-12-22
 */
@RestController
@RequestMapping("/attendance/team")
public class AttendanceTeamController extends BaseController
{
    @Autowired
    private IAttendanceTeamService attendanceTeamService;

    /**
     * 查询班组管理列表
     */
    @PreAuthorize("@ss.hasPermi('attendance:team:list')")
    @GetMapping("/list")
    public TableDataInfo list(AttendanceTeam attendanceTeam)
    {
        startPage();
        List<AttendanceTeam> list = attendanceTeamService.selectAttendanceTeamList(attendanceTeam);
        return getDataTable(list);
    }

    /**
     * 导出班组管理列表
     */
    @PreAuthorize("@ss.hasPermi('attendance:team:export')")
    @Log(title = "班组管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AttendanceTeam attendanceTeam)
    {
        List<AttendanceTeam> list = attendanceTeamService.selectAttendanceTeamList(attendanceTeam);
        ExcelUtil<AttendanceTeam> util = new ExcelUtil<AttendanceTeam>(AttendanceTeam.class);
        util.exportExcel(response, list, "班组管理数据");
    }

    /**
     * 获取班组管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('attendance:team:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(attendanceTeamService.selectAttendanceTeamById(id));
    }

    /**
     * 新增班组管理
     */
    @PreAuthorize("@ss.hasPermi('attendance:team:add')")
    @Log(title = "班组管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AttendanceTeam attendanceTeam)
    {
        return toAjax(attendanceTeamService.insertAttendanceTeam(attendanceTeam));
    }

    /**
     * 修改班组管理
     */
    @PreAuthorize("@ss.hasPermi('attendance:team:edit')")
    @Log(title = "班组管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AttendanceTeam attendanceTeam)
    {
        return toAjax(attendanceTeamService.updateAttendanceTeam(attendanceTeam));
    }

    /**
     * 删除班组管理
     */
    @PreAuthorize("@ss.hasPermi('attendance:team:remove')")
    @Log(title = "班组管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(attendanceTeamService.deleteAttendanceTeamByIds(ids));
    }
}
