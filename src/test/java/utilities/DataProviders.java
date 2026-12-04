package utilities;
import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

   @DataProvider (name="LoginData")
    public Object[][] loginDat()
    {
        return new Object[][] {
                // Username, Password, Expected Result

                // Valid credentials
                {"standard_user", "secret_sauce", true},

                // Invalid username
                {"invalid_user", "secret_sauce", false},

                // Invalid password
                {"standard_user", "invalid_password", false},

                // Both invalid
                {"invalid_user", "invalid_password", false},

                // Locked user
                {"locked_out_user", "secret_sauce", false}

        };
    }

    @DataProvider(name="Logindata")
    public Object[][] loginData() throws IOException {
        String excelPath="C:/Users/ADMIN/Downloads/LoginData.xlsx";
        ExcelUtils excel=new ExcelUtils();
      int rows=  excel.getRowCount(excelPath,"Sheet1");
      int cell=excel.getCellCount(excelPath,"Sheet1",1);
      Object [][]arr=new Object[rows][cell];

      for(int i=0;i<rows;i++)
      {
          for(int j=0;j<cell;j++)
          {
              arr[i][j]=excel.getSheetData(excelPath,"Sheet1",i+1,j);
          }
      }
      return arr;
    }
}
