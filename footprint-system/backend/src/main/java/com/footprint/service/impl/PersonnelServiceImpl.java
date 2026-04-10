package com.footprint.service.impl;

import com.footprint.dao.PersonnelDao;
import com.footprint.model.Personnel;
import com.footprint.service.PersonnelService;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 人员信息服务实现类
 */
@Service
public class PersonnelServiceImpl implements PersonnelService {

    @Autowired
    private PersonnelDao personnelDao;

    @Override
    @Transactional
    public Integer addPersonnel(Personnel personnel) {
        // 检查身份证号是否已存在
        Personnel existing = personnelDao.selectByIdNumber(personnel.getIdNumber());
        if (existing != null) {
            throw new RuntimeException("身份证号已存在");
        }
        
        personnelDao.insert(personnel);
        return personnel.getId();
    }

    @Override
    public Personnel getPersonnelById(Integer id) {
        return personnelDao.selectById(id);
    }

    @Override
    public Personnel getPersonnelByIdNumber(String idNumber) {
        return personnelDao.selectByIdNumber(idNumber);
    }

    @Override
    @Transactional
    public boolean updatePersonnel(Personnel personnel) {
        // 检查身份证号是否与其他人员重复
        Personnel existing = personnelDao.selectByIdNumber(personnel.getIdNumber());
        if (existing != null && !existing.getId().equals(personnel.getId())) {
            throw new RuntimeException("身份证号已存在");
        }
        
        return personnelDao.update(personnel) > 0;
    }

    @Override
    @Transactional
    public boolean deletePersonnel(Integer id) {
        return personnelDao.deleteById(id) > 0;
    }

    @Override
    @Transactional
    public int batchDeletePersonnel(List<Integer> ids) {
        return personnelDao.batchDelete(ids);
    }

    @Override
    public List<Personnel> getPersonnelList(Map<String, Object> params) {
        return personnelDao.selectByPage(params);
    }

    @Override
    public int getPersonnelCount(Map<String, Object> params) {
        return personnelDao.count(params);
    }

    @Override
    @Transactional
    public int batchImportPersonnel(List<Personnel> personnelList) {
        return personnelDao.batchInsert(personnelList);
    }

    @Override
    public String exportPersonnelToExcel(Map<String, Object> params) {
        try {
            // 查询数据
            List<Personnel> personnelList = personnelDao.selectByPage(params);
            
            // 创建Excel工作簿
            Workbook workbook = new HSSFWorkbook();
            Sheet sheet = workbook.createSheet("人员信息");
            
            // 创建表头
            Row headerRow = sheet.createRow(0);
            String[] headers = {"姓名", "身份证号", "性别", "出生日期", "民族", "住址", "联系电话", "创建时间"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                // 设置表头样式
                CellStyle style = workbook.createCellStyle();
                Font font = workbook.createFont();
                font.setBold(true);
                style.setFont(font);
                style.setAlignment(HorizontalAlignment.CENTER);
                style.setVerticalAlignment(VerticalAlignment.CENTER);
                cell.setCellStyle(style);
            }
            
            // 填充数据
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat sdfDateTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            for (int i = 0; i < personnelList.size(); i++) {
                Personnel personnel = personnelList.get(i);
                Row row = sheet.createRow(i + 1);
                
                row.createCell(0).setCellValue(personnel.getName());
                row.createCell(1).setCellValue(personnel.getIdNumber());
                row.createCell(2).setCellValue(personnel.getGender() == 1 ? "男" : "女");
                row.createCell(3).setCellValue(personnel.getBirthDate() != null ? sdf.format(personnel.getBirthDate()) : "");
                row.createCell(4).setCellValue(personnel.getEthnicity());
                row.createCell(5).setCellValue(personnel.getAddress());
                row.createCell(6).setCellValue(personnel.getContactPhone());
                row.createCell(7).setCellValue(sdfDateTime.format(personnel.getCreatedAt()));
            }
            
            // 自动调整列宽
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }
            
            // 生成文件路径
            String filePath = "D:/footprint/export/personnel_" + System.currentTimeMillis() + ".xls";
            File file = new File(filePath);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            
            // 写入文件
            FileOutputStream fos = new FileOutputStream(filePath);
            workbook.write(fos);
            fos.close();
            workbook.close();
            
            return filePath;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("导出Excel失败", e);
        }
    }
}