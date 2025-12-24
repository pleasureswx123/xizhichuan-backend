package com.ruoyi.demand.service;

import java.util.List;
import com.ruoyi.demand.domain.Demand;
import com.ruoyi.demand.domain.vo.DemandWithProductsVO;

/**
 * 需求表Service接口
 * 
 * @author shangwenxue
 * @date 2025-12-24
 */
public interface IDemandService 
{
    /**
     * 查询需求表
     * 
     * @param id 需求表主键
     * @return 需求表
     */
    public Demand selectDemandById(Long id);

    /**
     * 查询需求表列表
     * 
     * @param demand 需求表
     * @return 需求表集合
     */
    public List<Demand> selectDemandList(Demand demand);

    /**
     * 新增需求表
     * 
     * @param demand 需求表
     * @return 结果
     */
    public int insertDemand(Demand demand);

    /**
     * 修改需求表
     * 
     * @param demand 需求表
     * @return 结果
     */
    public int updateDemand(Demand demand);

    /**
     * 批量删除需求表
     * 
     * @param ids 需要删除的需求表主键集合
     * @return 结果
     */
    public int deleteDemandByIds(Long[] ids);

    /**
     * 删除需求表信息
     *
     * @param id 需求表主键
     * @return 结果
     */
    public int deleteDemandById(Long id);

    /**
     * 查询需求及商品信息列表
     *
     * @param demand 需求表
     * @return 需求及商品信息集合
     */
    public List<DemandWithProductsVO> selectDemandWithProductsList(Demand demand);
}
