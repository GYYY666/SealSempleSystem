package com.example.sealsample.model;

import java.time.LocalDateTime;

/**
 * @Author：GYYY666
 * @Data：2025/10/2518:55
 */

public class SealSample {
    private String enterpriseCode;    // 企业编码
    private String materialType;      // 材料类型
    private String applyMonth;        // 适用月份
    private LocalDateTime applyTime;  // 申请时间
    private int quantity;             // 申请数量

    // 构造方法
    public SealSample(String enterpriseCode, String materialType,
                      String applyMonth, LocalDateTime applyTime, int quantity) {
        this.enterpriseCode = enterpriseCode;
        this.materialType = materialType;
        this.applyMonth = applyMonth;
        this.applyTime = applyTime;
        this.quantity = quantity;
    }

    // getter 和 setter 方法
    public String getEnterpriseCode() { return enterpriseCode; }
    public void setEnterpriseCode(String enterpriseCode) { this.enterpriseCode = enterpriseCode; }

    public String getMaterialType() { return materialType; }
    public void setMaterialType(String materialType) { this.materialType = materialType; }

    public String getApplyMonth() { return applyMonth; }
    public void setApplyMonth(String applyMonth) { this.applyMonth = applyMonth; }

    public LocalDateTime getApplyTime() { return applyTime; }
    public void setApplyTime(LocalDateTime applyTime) { this.applyTime = applyTime; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}