package com.example.sealsample;

import com.example.sealsample.model.CodeGenerator;
import com.example.sealsample.model.SealSample;
import com.example.sealsample.util.ExcelExporter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class SealSampleSystemApplication {
    private CodeGenerator codeGenerator;
    private ExcelExporter excelExporter;

    public SealSampleSystemApplication() {
        this.codeGenerator = new CodeGenerator();
        this.excelExporter = new ExcelExporter();
    }

    public void processApplication(SealSample sample) {
        try {
            // 生成编码
            List<String[]> codes = codeGenerator.generateBatchCodes(sample);

            // 生成文件名
            String fileName = generateFileName(sample);

            // 导出到Excel
            excelExporter.exportToExcel(codes, sample, fileName);

            System.out.println("申请成功！生成文件: " + fileName);
            System.out.println("共生成 " + codes.size() + " 个封样桶编码");

        } catch (Exception e) {
            System.err.println("申请失败: " + e.getMessage());
        }
    }

    private String generateFileName(SealSample sample) {
        String timeStr = sample.getApplyTime().format(
                java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        return sample.getEnterpriseCode() + "_" +
                sample.getMaterialType() + "_" +
                timeStr + ".xlsx";
    }

    public static void main(String[] args) {
        SealSampleSystemApplication system = new SealSampleSystemApplication();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== 商品混凝土原材料封样桶编码系统 ===");

        // 输入申请信息
        System.out.print("请输入企业编码 (8888/6666): ");
        String enterpriseCode = scanner.nextLine();

        System.out.print("请输入材料类型 (石子/机制砂/天然砂/水泥/粉煤灰/外加剂/矿粉): ");
        String materialType = scanner.nextLine();

        System.out.print("请输入适用月份 (yyyy-MM): ");
        String applyMonth = scanner.nextLine();

        System.out.print("请输入申请数量: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符

        // 创建申请样本
        SealSample sample = new SealSample(
                enterpriseCode,
                materialType,
                applyMonth,
                LocalDateTime.now(),
                quantity
        );

        // 处理申请
        system.processApplication(sample);

        scanner.close();
    }
}