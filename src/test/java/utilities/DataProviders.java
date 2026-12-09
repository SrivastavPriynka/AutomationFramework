package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders 
{
	//Data Provider 1
	@DataProvider(name = "LoginData")
	public String[][] getData() throws IOException
	{
		String path = ".//testData//opencart_data.xlsx"; //taking xl file from test data
		ExcelUtility exutil = new ExcelUtility(path); //creating an object for excel utility
		int totalrows = exutil.getRowCount("Sheet1");
		int totalcols = exutil.getCellCount("Sheet1", 1);
		
		//created two dimensions array which can store data
		String logindata[][] =  new String[totalrows][totalcols];
		
		//logic
		for(int i=1; i<=totalrows; i++)
		{
			for(int j=0; j<totalcols; j++)
			{
				//why i have written logindata[i-1] bcz array index start from 0
				logindata[i-1][j]=exutil.getCellData("Sheet1", i, j);
			}
		}
		return logindata; //return two dimensional array
		
	}
}
