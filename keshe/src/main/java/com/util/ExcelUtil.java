package com.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName ExcelUtil
 * @Description Excel操作工具类
 */
public class ExcelUtil {

    /**
     * 创建需要导出的Excel的工作薄
     *
     * @param sheetName      表格sheet名称
     * @param headerCellList 表头列对象
     * @param list           数据列对象
     * @param clazz          数据实体类
     * @param <T>
     * @return
     */
    public static <T> Workbook createWorkbook(String sheetName, String[] headerCellList, List<T> list, Class<T> clazz) {
        //定义工作薄
        Workbook wb = new XSSFWorkbook();

        //表头样式
        CellStyle headerStyle = wb.createCellStyle();
        // 设置单元格对齐方式,水平居中
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        //设置单元格背景色
        headerStyle.setFillForegroundColor(IndexedColors.YELLOW.index);
        //设置单元格填充方式
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        //单元格边框
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        // 设置字体样式
        Font headerFont = wb.createFont();
        // 字体大小
        headerFont.setFontHeightInPoints((short) 12);
        // 字体样式
        headerFont.setFontName("黑体");
        headerFont.setBold(true); //字段加粗
        headerFont.setItalic(true); //字体倾斜
        headerFont.setColor(IndexedColors.RED1.getIndex());// 字体颜色
        headerStyle.setFont(headerFont);


        //创建表格sheet
        Sheet sheet = wb.createSheet(sheetName);


        Field[] fields = clazz.getDeclaredFields();

        // 在sheet中创建表头，行数从0开始
        Row headerRow = sheet.createRow(0);
        if (null != headerCellList && headerCellList.length > 0) {
            for (int i = 0; i < headerCellList.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headerCellList[i]);//表头列赋值
                cell.setCellStyle(headerStyle);//将表头样式应用到表头列上
                // 自动设置宽度
                sheet.autoSizeColumn(i);
            }
        }else { //如果没有表头列数据，则默认按表字段名称创建
            int cellNum=0;

            for (Field field : fields) {
                String type = field.getGenericType().toString();
                //排除父表列
                if(type.equals("class java.lang.String") || type.equals("class java.lang.Integer")) {
                    Cell cell = headerRow.createCell(cellNum);
                    cell.setCellValue(field.getName());
                    cell.setCellStyle(headerStyle);
                    // 自动设置宽度
                    sheet.autoSizeColumn(cellNum);
                    cellNum++;
                }
            }
        }

        // 数据样式 和表头的样式做一下区分
        CellStyle dataStyle = wb.createCellStyle();
        //单元格边框
        dataStyle.setBorderTop(BorderStyle.THIN);
        dataStyle.setBorderLeft(BorderStyle.THIN);
        dataStyle.setBorderRight(BorderStyle.THIN);
        dataStyle.setBorderBottom(BorderStyle.THIN);
        // 设置居中样式，水平居中
        dataStyle.setAlignment(HorizontalAlignment.CENTER);
        //设置单元格背景色
        dataStyle.setFillForegroundColor(IndexedColors.LIGHT_TURQUOISE.index);
        //设置单元格填充方式
        dataStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        // 设置单元格内容自动换行（文字超出列宽自动换行）
//        dataStyle.setWrapText(true);


        //数据行从序号1开始
        try {
            int rowNum = 1;
            for (T t : list) {
                // 默认的行数从0开始，为了统一格式设置从1开始，就是从excel的第二行开始
                Row dataRow = sheet.createRow(rowNum++);
                Integer cellNum = 0;
                for (Field field : fields) {
                    String type = field.getGenericType().toString();
                    String name = field.getName();
                    name = name.substring(0, 1).toUpperCase() + name.substring(1);
                    Cell dataCell = dataRow.createCell(cellNum);
                    //排除父表列
                    if (type.equals("class java.lang.String") || type.equals("class java.lang.Integer")) {
                        Method m = t.getClass().getMethod("get" + name);
                        // 为当前列赋值
                        if (type.equals("class java.lang.String")) {
                            String value = (String) m.invoke(t);
                            dataCell.setCellValue(value);
                        } else {
                            Integer value = (Integer) m.invoke(t);
                            dataCell.setCellValue(value);
                        }
                        //设置数据的样式
                        dataCell.setCellStyle(dataStyle);
                        cellNum++;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return wb;
    }


    /**
     * 解析Excel表格并转换成对应对象的Map list
     *
     * @param st    表格sheet
     * @param clazz 要转换的对象类
     * @param <T>   对象类
     * @return
     * @throws IOException
     */
    public static <T> List<Map> analysisExcel(Sheet st, Class<T> clazz) throws IOException {
        List<Map> list = new ArrayList<>();
        Row row = null;
        // 获取最大行数
        int maxRowNum = st.getLastRowNum();
        // 获取第一行
        row = st.getRow(0);
        // 获取最大列数
        int maxColNum = row.getLastCellNum();
        List<String> arrayList = new ArrayList<>();
        Field[] declaredFields = clazz.getDeclaredFields();

        // 把需要封装的实体类的属性名存入arrayList
        for (int i = 0; i < declaredFields.length; i++) {
            Field field = declaredFields[i];
            String type = field.getGenericType().toString();
            String name = field.getName();
            //排除父表列
            if (type.equals("class java.lang.String") || type.equals("class java.lang.Integer")) {
                arrayList.add(name);
            }
        }

        // 循环遍历excel表格，把每条数据封装成 map集合，再放入list集合中
        //因为第一行为表头列，从表格第二行开始遍历
        for (int i = 1; i <= maxRowNum; i++) {
            Map<String, String> map = new HashMap<>();
            row = st.getRow(i);
            if (row != null) {
                for (int j = 0; j < maxColNum; j++) {
                    String cellData = getCellFormatValue(row.getCell(j));
                    map.put(arrayList.get(j), cellData); // map 封装
                }
                list.add(map); // map存入list
            }
        }
        return list;
    }


    // 用于获取表格中的数据方法
    private static String getCellFormatValue(Cell cell) {
        String cellValue = null;
        if (cell != null) {
            //判断cell类型
            switch (cell.getCellType()) {
                case NUMERIC: {
                    cellValue = String.valueOf(cell.getNumericCellValue());
                    break;
                }
//                case FORMULA:{
//                    //判断cell是否为日期格式
//                    if(DateUtil.isCellDateFormatted(cell)){
//                        //转换为日期格式YYYY-mm-dd
//                        cellValue = cell.getDateCellValue();
//                    }else{
//                        //数字
//                        cellValue = String.valueOf(cell.getNumericCellValue());
//                    }
//                    break;
//                }
                case STRING: {
                    cellValue = cell.getRichStringCellValue().getString();
                    break;
                }
                default:
                    cellValue = "";
            }
        } else {
            cellValue = "";
        }
        return cellValue;
    }

}
