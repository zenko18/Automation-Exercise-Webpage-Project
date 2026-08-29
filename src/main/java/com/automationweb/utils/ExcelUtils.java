package com.automationweb.utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;

public class ExcelUtils {

    public static Object[][] getExcelData(String filePath, String sheetName) throws IOException
    {
        FileInputStream file =new FileInputStream(filePath);
        XSSFWorkbook wb = new XSSFWorkbook(file);
        XSSFSheet sheet= wb.getSheet(sheetName);
        int row = sheet.getPhysicalNumberOfRows();
        int column = sheet.getRow(0).getPhysicalNumberOfCells();
        //Object[numberOfRows][numberOfColumns]
        Object[][] data = new Object[row-1][1];

        DataFormatter dataFormatter = new DataFormatter();

        for (int i =1 ; i<row ;i++)
        {
            HashMap<String, String> userData = new HashMap<>();
            for (int j =0;j<column; j++)
            {
                String key = dataFormatter.formatCellValue(sheet.getRow(0).getCell(j));
                String value = dataFormatter.formatCellValue(sheet.getRow(i).getCell(j));
                userData.put(key, value);
            }
            data[i-1][0] = userData;
        }
        wb.close();
        file.close();
        return data;
    }
}
