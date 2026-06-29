package org.utilities;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;

public class ExcelUtil {

    public static String getCellData(String filePath, int row, int col) {

        try {
            FileInputStream fis = new FileInputStream(filePath);
            Workbook wb = WorkbookFactory.create(fis);
            Sheet sheet = wb.getSheetAt(0);

            DataFormatter df = new DataFormatter();
            String data = df.formatCellValue(sheet.getRow(row).getCell(col));

            wb.close();
            return data;

        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}