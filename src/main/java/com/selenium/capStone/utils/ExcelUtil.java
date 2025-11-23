package com.selenium.capStone.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtil {

    public static Object[][] getData(String excelPath, String sheetName) {

        Object[][] data = null;

        try {

            FileInputStream file = new FileInputStream(new File(excelPath));
            Workbook workbook = WorkbookFactory.create(file);
            Sheet sheet = workbook.getSheet(sheetName);

            int rowCount = sheet.getPhysicalNumberOfRows();
            int colCount = sheet.getRow(0).getLastCellNum();

            data = new Object[rowCount - 1][colCount];

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);

                for (int j = 0; j < colCount; j++) {
                    data[i - 1][j] = formatter.formatCellValue(row.getCell(j));
                }
            }

            workbook.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return data;
    }
}
/*
✔ Opens Excel file
✔ Reads sheet by name
✔ Automatically counts rows & columns
✔ Returns data as 2-dimensional Object[][]
✔ Compatible with TestNG @DataProvider

*/