package utilities;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.testng.annotations.DataProvider;

import java.io.IOException;

public class Dataprovider {

    //DataProvider 1
    @DataProvider(name="LoginData")
    public String [][] getData() throws IOException {
        String path = ".\\testdata\\test_data_practice.xlsx";

        ExcelUtils xutils = new ExcelUtils(path);
        int rowCount = xutils.getRowCount("Sheet1");
        int colCount = xutils.getCellCount("Sheet1", 1);
        String[][] logindata = new String[rowCount][colCount];

        for (int r = 1; r <= rowCount; r++) {
            for (int c = 0; c < colCount; c++) {
                logindata[r - 1][c] = xutils.getCellData("Sheet1", r, c);
            }
        }
        return logindata;
    }
}
