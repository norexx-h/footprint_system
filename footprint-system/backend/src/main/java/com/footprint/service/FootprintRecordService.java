package com.footprint.service;

import com.footprint.model.FootprintRecord;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * 足迹采集记录服务接口
 */
public interface FootprintRecordService {
    /**
     * 新增足迹采集记录
     * @param record 足迹采集记录对象
     * @param leftFootFile 左脚足迹图片文件
     * @param rightFootFile 右脚足迹图片文件
     * @return 记录ID
     */
    Integer addFootprintRecord(FootprintRecord record, MultipartFile leftFootFile, MultipartFile rightFootFile);

    /**
     * 根据ID查询足迹采集记录
     * @param id 记录ID
     * @return 足迹采集记录对象
     */
    FootprintRecord getFootprintRecordById(Integer id);

    /**
     * 更新足迹采集记录
     * @param record 足迹采集记录对象
     * @param leftFootFile 左脚足迹图片文件
     * @param rightFootFile 右脚足迹图片文件
     * @return 是否成功
     */
    boolean updateFootprintRecord(FootprintRecord record, MultipartFile leftFootFile, MultipartFile rightFootFile);

    /**
     * 删除足迹采集记录
     * @param id 记录ID
     * @return 是否成功
     */
    boolean deleteFootprintRecord(Integer id);

    /**
     * 批量删除足迹采集记录
     * @param ids 记录ID列表
     * @return 删除数量
     */
    int batchDeleteFootprintRecord(List<Integer> ids);

    /**
     * 分页查询足迹采集记录
     * @param params 查询参数
     * @return 足迹采集记录列表
     */
    List<FootprintRecord> getFootprintRecordList(Map<String, Object> params);

    /**
     * 查询足迹采集记录总数
     * @param params 查询参数
     * @return 总数
     */
    int getFootprintRecordCount(Map<String, Object> params);

    /**
     * 根据人员ID查询足迹采集记录
     * @param personnelId 人员ID
     * @return 足迹采集记录列表
     */
    List<FootprintRecord> getFootprintRecordsByPersonnelId(Integer personnelId);

    /**
     * 获取时间范围内的采集统计数据
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 统计数据
     */
    List<Map<String, Object>> getStatisticsByTimeRange(String startTime, String endTime);

    /**
     * 获取各地区的采集统计数据
     * @return 统计数据
     */
    List<Map<String, Object>> getStatisticsByLocation();

    /**
     * 导出足迹记录为Excel
     * @param params 查询参数
     * @return Excel文件路径
     */
    String exportFootprintRecordsToExcel(Map<String, Object> params);
}