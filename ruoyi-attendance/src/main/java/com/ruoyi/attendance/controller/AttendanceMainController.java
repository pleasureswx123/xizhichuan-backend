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
import com.ruoyi.attendance.domain.AttendanceMain;
import com.ruoyi.attendance.service.IAttendanceMainService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 每日考勤主Controller
 * 
 * @author shangwenxue
 * @date 2025-12-27
 */
@RestController
@RequestMapping("/attendance/main")
public class AttendanceMainController extends BaseController
{
    @Autowired
    private IAttendanceMainService attendanceMainService;

    /**
     * 查询每日考勤主列表
     */
    @PreAuthorize("@ss.hasPermi('attendance:main:list')")
    @GetMapping("/list")
    public TableDataInfo list(AttendanceMain attendanceMain)
    {
        startPage();
        List<AttendanceMain> list = attendanceMainService.selectAttendanceMainList(attendanceMain);
        return getDataTable(list);
    }

    /**
     * 导出每日考勤主列表
     */
    @PreAuthorize("@ss.hasPermi('attendance:main:export')")
    @Log(title = "每日考勤主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AttendanceMain attendanceMain)
    {
        List<AttendanceMain> list = attendanceMainService.selectAttendanceMainList(attendanceMain);
        ExcelUtil<AttendanceMain> util = new ExcelUtil<AttendanceMain>(AttendanceMain.class);
        util.exportExcel(response, list, "每日考勤主数据");
    }

    /**
     * 获取每日考勤主详细信息
     */
    @PreAuthorize("@ss.hasPermi('attendance:main:query')")
    @GetMapping(value = "/{mainId}")
    public AjaxResult getInfo(@PathVariable("mainId") Long mainId)
    {
        return success(attendanceMainService.selectAttendanceMainByMainId(mainId));
    }

    /**
     * 新增每日考勤主
     */
    @PreAuthorize("@ss.hasPermi('attendance:main:add')")
    @Log(title = "每日考勤主", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AttendanceMain attendanceMain)
    {
        return toAjax(attendanceMainService.insertAttendanceMain(attendanceMain));
    }

    /**
     * 修改每日考勤主
     */
    @PreAuthorize("@ss.hasPermi('attendance:main:edit')")
    @Log(title = "每日考勤主", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AttendanceMain attendanceMain)
    {
        return toAjax(attendanceMainService.updateAttendanceMain(attendanceMain));
    }

    /**
     * 删除每日考勤主
     */
    @PreAuthorize("@ss.hasPermi('attendance:main:remove')")
    @Log(title = "每日考勤主", businessType = BusinessType.DELETE)
	@DeleteMapping("/{mainIds}")
    public AjaxResult remove(@PathVariable Long[] mainIds)
    {
        return toAjax(attendanceMainService.deleteAttendanceMainByMainIds(mainIds));
    }
}
