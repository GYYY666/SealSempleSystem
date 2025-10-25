package com.example.sealsample.util;

/**
 * @Author：GYYY666
 * @Data：2025/10/2518:57
 */
// ExcelExporter.java

import com.example.sealsample.model.SealSample;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ExcelExporter {

    /**
     * 导出编码到Excel文件
     */
    public void exportToExcel(List<String[]> codes, SealSample sample, String filePath) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("封样桶编码");

        // 创建标题行样式
        CellStyle headerStyle = createHeaderStyle(workbook);

        // 创建数据行样式
        CellStyle dataStyle = createDataStyle(workbook);

        // 创建标题行
        Row headerRow = sheet.createRow(0);
        String[] headers = {"序号", "瓶盖码", "瓶身码", "材料类型", "适用月份", "企业编码", "申请时间"};

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // 填充数据
        for (int i = 0; i < codes.size(); i++) {
            Row row = sheet.createRow(i + 1);
            String[] codePair = codes.get(i);

            // 序号
            Cell cell0 = row.createCell(0);
            cell0.setCellValue(i + 1);
            cell0.setCellStyle(dataStyle);

            // 瓶盖码
            Cell cell1 = row.createCell(1);
            cell1.setCellValue(codePair[0]);
            cell1.setCellStyle(dataStyle);

            // 瓶身码
            Cell cell2 = row.createCell(2);
            cell2.setCellValue(codePair[1]);
            cell2.setCellStyle(dataStyle);

            // 材料类型
            Cell cell3 = row.createCell(3);
            cell3.setCellValue(sample.getMaterialType());
            cell3.setCellStyle(dataStyle);

            // 适用月份
            Cell cell4 = row.createCell(4);
            cell4.setCellValue(sample.getApplyMonth());
            cell4.setCellStyle(dataStyle);

            // 企业编码
            Cell cell5 = row.createCell(5);
            cell5.setCellValue(sample.getEnterpriseCode());
            cell5.setCellStyle(dataStyle);

            // 申请时间
            Cell cell6 = row.createCell(6);
            cell6.setCellValue(sample.getApplyTime().format(
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            cell6.setCellStyle(dataStyle);
        }

        // 自动调整列宽
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // 写入文件
        try (FileOutputStream outputStream = new FileOutputStream(filePath)) {
            workbook.write(outputStream);
        }

        workbook.close();
    }

    private CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 12);
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setAlignment(HorizontalAlignment.CENTER);
        return style;
    }

    private CellStyle createDataStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setAlignment(HorizontalAlignment.CENTER);
        return style;
    }
}