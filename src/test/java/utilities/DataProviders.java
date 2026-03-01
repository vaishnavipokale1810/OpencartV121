package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {
    @DataProvider(name = "LoginData")
    public String [][] getData() throws IOException {
        //dot is presenting current project location
        String path = ".\\testData\\Opencart_LoginData.xlsx"; //taking xl file from testData
        ExcelUtility excelUtility = new ExcelUtility(path); //creating excelutility object
        int totalRows = excelUtility.getRowCount("Sheet1");
        int totalColumns = excelUtility.getCellCount("Sheet1",1);

        String loginData[][] =new String[totalRows][totalColumns];
        for (int i=1; i<=totalRows; i++){
            for(int j= 0; j<totalColumns; j++){
                loginData[i-1][j]=excelUtility.getCellData("Sheet1",i,j);

            }
        }
        return loginData;



    }
}
