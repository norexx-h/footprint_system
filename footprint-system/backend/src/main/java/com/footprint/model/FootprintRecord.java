package com.footprint.model;

import java.util.Date;

/**
 * 足迹采集记录实体类
 */
public class FootprintRecord {
    private Integer id;
    private Integer personnelId;
    private Date collectTime;
    private String collectLocation;
    private String collector;
    private String leftFootImagePath;
    private String rightFootImagePath;
    private String remark;
    private Date createdAt;
    private Date updatedAt;
    
    // 关联的人员信息（非数据库字段）
    private Personnel personnel;

    // getter and setter methods
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPersonnelId() {
        return personnelId;
    }

    public void setPersonnelId(Integer personnelId) {
        this.personnelId = personnelId;
    }

    public Date getCollectTime() {
        return collectTime;
    }

    public void setCollectTime(Date collectTime) {
        this.collectTime = collectTime;
    }

    public String getCollectLocation() {
        return collectLocation;
    }

    public void setCollectLocation(String collectLocation) {
        this.collectLocation = collectLocation;
    }

    public String getCollector() {
        return collector;
    }

    public void setCollector(String collector) {
        this.collector = collector;
    }

    public String getLeftFootImagePath() {
        return leftFootImagePath;
    }

    public void setLeftFootImagePath(String leftFootImagePath) {
        this.leftFootImagePath = leftFootImagePath;
    }

    public String getRightFootImagePath() {
        return rightFootImagePath;
    }

    public void setRightFootImagePath(String rightFootImagePath) {
        this.rightFootImagePath = rightFootImagePath;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Personnel getPersonnel() {
        return personnel;
    }

    public void setPersonnel(Personnel personnel) {
        this.personnel = personnel;
    }
}