package com.example.sealsample.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @Author：GYYY666
 * @Data：2025/10/2518:56
 */
public class CodeGenerator {
    private static final String[] ENTERPRISE_CODES = {"8888", "6666"};
    private static final String[] MATERIAL_TYPES = {
            "石子", "机制砂", "天然砂", "水泥", "粉煤灰", "外加剂", "矿粉"
    };

    // 材料类型编码映射
    private static final String[] MATERIAL_CODES = {
            "S", "J", "T", "C", "F", "A", "K"
    };

    private AtomicInteger dailyCounter8888 = new AtomicInteger(0);
    private AtomicInteger dailyCounter6666 = new AtomicInteger(0);
    private String lastApplyDate8888 = "";
    private String lastApplyDate6666 = "";

    /**
     * 生成瓶盖码（≤16位）
     * 格式：企业编码(4) + 日期(8) + 序号(4)
     */
    public String generateLidCode(String enterpriseCode, LocalDateTime applyTime, int sequence) {
        String dateStr = applyTime.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String sequenceStr = String.format("%04d", sequence);
        return enterpriseCode + dateStr + sequenceStr;
    }

    /**
     * 生成瓶身码（≤22位）
     * 格式：企业编码(4) + 材料类型(1) + 适用月份(6) + 日期(8) + 序号(3)
     */
    public String generateBodyCode(String enterpriseCode, String materialType,
                                   String applyMonth, LocalDateTime applyTime, int sequence) {
        String materialCode = getMaterialCode(materialType);
        String dateStr = applyTime.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String sequenceStr = String.format("%03d", sequence);

        // 适用月份格式化为 yyyyMM
        String monthStr = applyMonth.replace("-", "").replace("/", "");
        if (monthStr.length() == 6) {
            monthStr = "20" + monthStr; // 假设是21世纪
        }

        return enterpriseCode + materialCode + monthStr + dateStr + sequenceStr;
    }

    /**
     * 获取材料类型编码
     */
    private String getMaterialCode(String materialType) {
        for (int i = 0; i < MATERIAL_TYPES.length; i++) {
            if (MATERIAL_TYPES[i].equals(materialType)) {
                return MATERIAL_CODES[i];
            }
        }
        return "X"; // 未知材料
    }

    /**
     * 验证申请规则
     */
    public boolean validateApplication(String enterpriseCode, LocalDateTime applyTime) {
        String currentDate = applyTime.format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        if ("8888".equals(enterpriseCode)) {
            if (!currentDate.equals(lastApplyDate8888)) {
                lastApplyDate8888 = currentDate;
                dailyCounter8888.set(0);
            }
            return dailyCounter8888.get() == 0;
        } else if ("6666".equals(enterpriseCode)) {
            if (!currentDate.equals(lastApplyDate6666)) {
                lastApplyDate6666 = currentDate;
                dailyCounter6666.set(0);
            }
            return dailyCounter6666.get() == 0;
        }

        return false;
    }

    /**
     * 更新申请计数
     */
    public void updateApplicationCount(String enterpriseCode) {
        if ("8888".equals(enterpriseCode)) {
            dailyCounter8888.incrementAndGet();
        } else if ("6666".equals(enterpriseCode)) {
            dailyCounter6666.incrementAndGet();
        }
    }

    /**
     * 批量生成编码
     */
    public List<String[]> generateBatchCodes(SealSample sample) {
        List<String[]> codes = new ArrayList<>();

        // 验证申请
        if (!validateApplication(sample.getEnterpriseCode(), sample.getApplyTime())) {
            throw new IllegalArgumentException("每家企业每天只能申请一次");
        }

        // 生成编码
        for (int i = 1; i <= sample.getQuantity(); i++) {
            String lidCode = generateLidCode(sample.getEnterpriseCode(),
                    sample.getApplyTime(), i);
            String bodyCode = generateBodyCode(sample.getEnterpriseCode(),
                    sample.getMaterialType(),
                    sample.getApplyMonth(),
                    sample.getApplyTime(), i);
            codes.add(new String[]{lidCode, bodyCode});
        }

        // 更新计数
        updateApplicationCount(sample.getEnterpriseCode());

        return codes;
    }
}