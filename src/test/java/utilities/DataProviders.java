package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
		//DataProvider 1
		
		@DataProvider(name="LoginData")
		public String [][] getData() throws IOException
		{
			String path = ".\\testData\\Opencart_LoginData.xlsx";  //taking xl file from testdata
			ExcelUtility xlutil = new ExcelUtility(path);  //creating an object for excelutility
			int totalrows = xlutil.getRowCount("Sheet1");
			int totalcols = xlutil.getCellCount("Sheet1"
					+ "", 1);
			
			String loginData[][] = new String[totalrows][totalcols]; //created for 2 dimension array which can store
			
			for(int i=1; i<=totalrows; i++)
			{
				for(int j=0; j<totalcols; j++)
				{
					loginData[i-1][j]=xlutil.getCellData("Sheet1", i, j);
				}
			}
			return loginData; //returning two dimension array
		}
	
		
}
