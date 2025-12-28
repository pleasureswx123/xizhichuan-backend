package com.ruoyi.attendance.service;

import java.util.List;
import com.ruoyi.attendance.domain.Group;

/**
 * 班组配置Service接口
 * 
 * @author shangwenxue
 * @date 2025-12-27
 */
public interface IGroupService 
{
    /**
     * 查询班组配置
     * 
     * @param groupId 班组配置主键
     * @return 班组配置
     */
    public Group selectGroupByGroupId(Long groupId);

    /**
     * 查询班组配置列表
     * 
     * @param group 班组配置
     * @return 班组配置集合
     */
    public List<Group> selectGroupList(Group group);

    /**
     * 新增班组配置
     * 
     * @param group 班组配置
     * @return 结果
     */
    public int insertGroup(Group group);

    /**
     * 修改班组配置
     * 
     * @param group 班组配置
     * @return 结果
     */
    public int updateGroup(Group group);

    /**
     * 批量删除班组配置
     * 
     * @param groupIds 需要删除的班组配置主键集合
     * @return 结果
     */
    public int deleteGroupByGroupIds(Long[] groupIds);

    /**
     * 删除班组配置信息
     * 
     * @param groupId 班组配置主键
     * @return 结果
     */
    public int deleteGroupByGroupId(Long groupId);
}
