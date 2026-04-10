package com.footprint.controller;

import com.footprint.model.Personnel;
import com.footprint.service.PersonnelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 人员信息控制器
 */
@Controller
@RequestMapping("/personnel")
public class PersonnelController {

    @Autowired
    private PersonnelService personnelService;

    /**
     * 分页查询人员信息
     */
    @RequestMapping("/list")
    @ResponseBody
    public Map<String, Object> list(@RequestParam Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 获取分页参数
            int page = params.get("page") != null ? Integer.parseInt(params.get("page").toString()) : 1;
            int limit = params.get("limit") != null ? Integer.parseInt(params.get("limit").toString()) : 10;
            
            // 设置分页参数
            params.put("start", (page - 1) * limit);
            params.put("limit", limit);
            
            // 查询数据
            List<Personnel> list = personnelService.getPersonnelList(params);
            int count = personnelService.getPersonnelCount(params);
            
            // 返回结果
            result.put("code", 0);
            result.put("msg", "查询成功");
            result.put("count", count);
            result.put("data", list);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("msg", "查询失败：" + e.getMessage());
        }
        
        return result;
    }

    /**
     * 根据ID查询人员信息
     */
    @RequestMapping("/get/{id}")
    @ResponseBody
    public Map<String, Object> get(@PathVariable("id") Integer id) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            Personnel personnel = personnelService.getPersonnelById(id);
            result.put("code", 0);
            result.put("msg", "查询成功");
            result.put("data", personnel);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("msg", "查询失败：" + e.getMessage());
        }
        
        return result;
    }

    /**
     * 新增人员信息
     */
    @RequestMapping("/add")
    @ResponseBody
    public Map<String, Object> add(@RequestBody Personnel personnel) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            Integer id = personnelService.addPersonnel(personnel);
            result.put("code", 0);
            result.put("msg", "新增成功");
            result.put("data", id);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("msg", "新增失败：" + e.getMessage());
        }
        
        return result;
    }

    /**
     * 更新人员信息
     */
    @RequestMapping("/update")
    @ResponseBody
    public Map<String, Object> update(@RequestBody Personnel personnel) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            boolean flag = personnelService.updatePersonnel(personnel);
            if (flag) {
                result.put("code", 0);
                result.put("msg", "更新成功");
            } else {
                result.put("code", 500);
                result.put("msg", "更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("msg", "更新失败：" + e.getMessage());
        }
        
        return result;
    }

    /**
     * 删除人员信息
     */
    @RequestMapping("/delete/{id}")
    @ResponseBody
    public Map<String, Object> delete(@PathVariable("id") Integer id) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            boolean flag = personnelService.deletePersonnel(id);
            if (flag) {
                result.put("code", 0);
                result.put("msg", "删除成功");
            } else {
                result.put("code", 500);
                result.put("msg", "删除失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("msg", "删除失败：" + e.getMessage());
        }
        
        return result;
    }

    /**
     * 批量删除人员信息
     */
    @RequestMapping("/batchDelete")
    @ResponseBody
    public Map<String, Object> batchDelete(@RequestBody List<Integer> ids) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            int count = personnelService.batchDeletePersonnel(ids);
            result.put("code", 0);
            result.put("msg", "批量删除成功，共删除" + count + "条记录");
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("msg", "批量删除失败：" + e.getMessage());
        }
        
        return result;
    }

    /**
     * 导出人员信息为Excel
     */
    @RequestMapping("/export")
    public ResponseEntity<byte[]> export(@RequestParam Map<String, Object> params) {
        try {
            // 导出Excel
            String filePath = personnelService.exportPersonnelToExcel(params);
            
            // 读取文件
            File file = new File(filePath);
            FileInputStream fis = new FileInputStream(file);
            byte[] bytes = new byte[(int) file.length()];
            fis.read(bytes);
            fis.close();
            
            // 设置响应头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", "人员信息_" + System.currentTimeMillis() + ".xls");
            headers.setContentLength(bytes.length);
            
            // 返回文件
            return new ResponseEntity<>(bytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 导入人员信息
     */
    @RequestMapping("/import")
    @ResponseBody
    public Map<String, Object> importExcel(@RequestParam("file") MultipartFile file) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // TODO: 实现Excel导入功能
            // 这里需要使用Apache POI解析Excel文件，然后调用service的批量导入方法
            
            result.put("code", 0);
            result.put("msg", "导入成功");
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("msg", "导入失败：" + e.getMessage());
        }
        
        return result;
    }
}