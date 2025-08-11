package Helper;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {

    public static String ReadExcelfnc(int x) throws IOException {
        // Open file
        FileInputStream file = new FileInputStream("C:\\Users\\hp\\IdeaProjects\\SumergeAutomationTask\\src\\test\\TestData.xlsx");

        // Load workbook
        Workbook workbook = new XSSFWorkbook(file);

        // Get first sheet
        Sheet sheet = workbook.getSheetAt(0);
        String value = sheet.getRow(x).getCell(x).getStringCellValue();
        // Loop through rows


        // Close resources
        workbook.close();
        file.close();
        return value;
    }

}

