package com.footprint.service;

import com.footprint.model.Personnel;

import java.util.List;
import java.util.Map;

/**
 * 人员信息服务接口
 */
public interface PersonnelService {
    /**
     * 新增人员信息
     * @param personnel 人员信息对象
     * @return 人员ID
     */
    Integer addPersonnel(Personnel personnel);

    /**
     * 根据ID查询人员信息
     * @param id 人员ID
     * @return 人员信息对象
     */
    Personnel getPersonnelById(Integer id);

    /**
     * 根据身份证号查询人员信息
     * @param idNumber 身份证号
     * @return 人员信息对象
     */
    Personnel getPersonnelByIdNumber(String idNumber);

    /**
     * 更新人员信息
     * @param personnel 人员信息对象
     * @return 是否成功
     */
    boolean updatePersonnel(Personnel personnel);

    /**
     * 删除人员信息
     * @param id 人员ID
     * @return 是否成功
     */
    boolean deletePersonnel(Integer id);

    /**
     * 批量删除人员信息
     * @param ids 人员ID列表
     * @return 删除数量
     */
    int batchDeletePersonnel(List<Integer> ids);

    /**
     * 分页查询人员信息
     * @param params 查询参数
     * @return 人员信息列表
     */
    List<Personnel> getPersonnelList(Map<String, Object> params);

    /**
     * 查询人员信息总数
     * @param params 查询参数
     * @return 总数
     */
    int getPersonnelCount(Map<String, Object> params);

    /**
     * 批量导入人员信息
     * @param personnelList 人员信息列表
     * @return 导入数量
     */
    int batchImportPersonnel(List<Personnel> personnelList);

    /**
     * 导出人员信息为Excel
     * @param params 查询参数
     * @return Excel文件路径
     */
    String exportPersonnelToExcel(Map<String, Object> params);
}