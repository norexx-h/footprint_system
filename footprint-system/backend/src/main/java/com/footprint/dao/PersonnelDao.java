package com.footprint.dao;

import com.footprint.model.Personnel;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 人员信息DAO接口
 */
public interface PersonnelDao {
    /**
     * 新增人员信息
     * @param personnel 人员信息对象
     * @return 影响行数
     */
    int insert(Personnel personnel);

    /**
     * 根据ID查询人员信息
     * @param id 人员ID
     * @return 人员信息对象
     */
    Personnel selectById(Integer id);

    /**
     * 根据身份证号查询人员信息
     * @param idNumber 身份证号
     * @return 人员信息对象
     */
    Personnel selectByIdNumber(String idNumber);

    /**
     * 更新人员信息
     * @param personnel 人员信息对象
     * @return 影响行数
     */
    int update(Personnel personnel);

    /**
     * 根据ID删除人员信息
     * @param id 人员ID
     * @return 影响行数
     */
    int deleteById(Integer id);

    /**
     * 批量删除人员信息
     * @param ids 人员ID列表
     * @return 影响行数
     */
    int batchDelete(@Param("ids") List<Integer> ids);

    /**
     * 分页查询人员信息
     * @param params 查询参数
     * @return 人员信息列表
     */
    List<Personnel> selectByPage(Map<String, Object> params);

    /**
     * 查询人员信息总数
     * @param params 查询参数
     * @return 总数
     */
    int count(Map<String, Object> params);

    /**
     * 批量导入人员信息
     * @param personnelList 人员信息列表
     * @return 影响行数
     */
    int batchInsert(@Param("list") List<Personnel> personnelList);
}