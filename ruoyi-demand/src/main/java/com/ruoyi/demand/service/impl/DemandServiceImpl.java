package com.ruoyi.demand.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.demand.mapper.DemandMapper;
import com.ruoyi.demand.domain.Demand;
import com.ruoyi.demand.domain.vo.DemandWithProductsVO;
import com.ruoyi.demand.service.IDemandService;

/**
 * 需求表Service业务层处理
 * 
 * @author shangwenxue
 * @date 2025-12-24
 */
@Service
public class DemandServiceImpl implements IDemandService 
{
    @Autowired
    private DemandMapper demandMapper;

    /**
     * 查询需求表
     * 
     * @param id 需求表主键
     * @return 需求表
     */
    @Override
    public Demand selectDemandById(Long id)
    {
        return demandMapper.selectDemandById(id);
    }

    /**
     * 查询需求表列表
     * 
     * @param demand 需求表
     * @return 需求表
     */
    @Override
    public List<Demand> selectDemandList(Demand demand)
    {
        return demandMapper.selectDemandList(demand);
    }

    /**
     * 新增需求表
     * 
     * @param demand 需求表
     * @return 结果
     */
    @Override
    public int insertDemand(Demand demand)
    {
        demand.setCreateTime(DateUtils.getNowDate());
        return demandMapper.insertDemand(demand);
    }

    /**
     * 修改需求表
     * 
     * @param demand 需求表
     * @return 结果
     */
    @Override
    public int updateDemand(Demand demand)
    {
        demand.setUpdateTime(DateUtils.getNowDate());
        return demandMapper.updateDemand(demand);
    }

    /**
     * 批量删除需求表
     * 
     * @param ids 需要删除的需求表主键
     * @return 结果
     */
    @Override
    public int deleteDemandByIds(Long[] ids)
    {
        return demandMapper.deleteDemandByIds(ids);
    }

    /**
     * 删除需求表信息
     *
     * @param id 需求表主键
     * @return 结果
     */
    @Override
    public int deleteDemandById(Long id)
    {
        return demandMapper.deleteDemandById(id);
    }

    /**
     * 查询需求及商品信息列表
     *
     * @param demand 需求表
     * @return 需求及商品信息集合
     */
    @Override
    public List<DemandWithProductsVO> selectDemandWithProductsList(Demand demand)
    {
        return demandMapper.selectDemandWithProductsList(demand);
    }
}
