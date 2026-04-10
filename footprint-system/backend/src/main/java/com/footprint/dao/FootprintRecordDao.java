package com.footprint.dao;

import com.footprint.model.FootprintRecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 足迹采集记录DAO接口
 */
public interface FootprintRecordDao {
    /**
     * 新增足迹采集记录
     * @param record 足迹采集记录对象
     * @return 影响行数
     */
    int insert(FootprintRecord record);

    /**
     * 根据ID查询足迹采集记录
     * @param id 记录ID
     * @return 足迹采集记录对象
     */
    FootprintRecord selectById(Integer id);

    /**
     * 更新足迹采集记录
     * @param record 足迹采集记录对象
     * @return 影响行数
     */
    int update(FootprintRecord record);

    /**
     * 根据ID删除足迹采集记录
     * @param id 记录ID
     * @return 影响行数
     */
    int deleteById(Integer id);

    /**
     * 批量删除足迹采集记录
     * @param ids 记录ID列表
     * @return 影响行数
     */
    int batchDelete(@Param("ids") List<Integer> ids);

    /**
     * 分页查询足迹采集记录
     * @param params 查询参数
     * @return 足迹采集记录列表
     */
    List<FootprintRecord> selectByPage(Map<String, Object> params);

    /**
     * 查询足迹采集记录总数
     * @param params 查询参数
     * @return 总数
     */
    int count(Map<String, Object> params);

    /**
     * 根据人员ID查询足迹采集记录
     * @param personnelId 人员ID
     * @return 足迹采集记录列表
     */
    List<FootprintRecord> selectByPersonnelId(Integer personnelId);

    /**
     * 统计指定时间范围内的采集数量
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计结果
     */
    List<Map<String, Object>> countByTimeRange(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 统计各地区的采集数量
     * @return 统计结果
     */
    List<Map<String, Object>> countByLocation();
}