package com.ruoyi.attendance.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.attendance.mapper.GroupMapper;
import com.ruoyi.attendance.domain.Group;
import com.ruoyi.attendance.service.IGroupService;

/**
 * 班组配置Service业务层处理
 * 
 * @author shangwenxue
 * @date 2025-12-27
 */
@Service
public class GroupServiceImpl implements IGroupService 
{
    @Autowired
    private GroupMapper groupMapper;

    /**
     * 查询班组配置
     * 
     * @param groupId 班组配置主键
     * @return 班组配置
     */
    @Override
    public Group selectGroupByGroupId(Long groupId)
    {
        return groupMapper.selectGroupByGroupId(groupId);
    }

    /**
     * 查询班组配置列表
     * 
     * @param group 班组配置
     * @return 班组配置
     */
    @Override
    public List<Group> selectGroupList(Group group)
    {
        return groupMapper.selectGroupList(group);
    }

    /**
     * 新增班组配置
     * 
     * @param group 班组配置
     * @return 结果
     */
    @Override
    public int insertGroup(Group group)
    {
        group.setCreateTime(DateUtils.getNowDate());
        return groupMapper.insertGroup(group);
    }

    /**
     * 修改班组配置
     * 
     * @param group 班组配置
     * @return 结果
     */
    @Override
    public int updateGroup(Group group)
    {
        group.setUpdateTime(DateUtils.getNowDate());
        return groupMapper.updateGroup(group);
    }

    /**
     * 批量删除班组配置
     * 
     * @param groupIds 需要删除的班组配置主键
     * @return 结果
     */
    @Override
    public int deleteGroupByGroupIds(Long[] groupIds)
    {
        return groupMapper.deleteGroupByGroupIds(groupIds);
    }

    /**
     * 删除班组配置信息
     * 
     * @param groupId 班组配置主键
     * @return 结果
     */
    @Override
    public int deleteGroupByGroupId(Long groupId)
    {
        return groupMapper.deleteGroupByGroupId(groupId);
    }
}
