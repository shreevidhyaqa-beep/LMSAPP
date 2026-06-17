package dataProviders;

import org.testng.annotations.DataProvider;

import utilities.ExcelUtils;

public class LoginDataProvider {
	 @DataProvider(name = "validLoginData")
	    public static Object[][] getValidLoginData() {
	        int rowCount = ExcelUtils.getRowCount("ValidLogin");
	        Object[][] data = new Object[rowCount][2];

	        for (int i = 0; i < rowCount; i++) {
	            data[i][0] = ExcelUtils.getCellData("ValidLogin", i + 1, 0); // username
	            data[i][1] = ExcelUtils.getCellData("ValidLogin", i + 1, 1); // password
	        }

	        System.out.println("[DataProvider] Loaded " + rowCount + " valid login rows from Excel.");
	        return data;
	    }
	 
	 @DataProvider(name = "invalidLoginData")
	    public static Object[][] getInvalidLoginData() {
	        int rowCount = ExcelUtils.getRowCount("InvalidLogin");
	        Object[][] data = new Object[rowCount][3];

	        for (int i = 0; i < rowCount; i++) {
	            data[i][0] = ExcelUtils.getCellData("InvalidLogin", i + 1, 0); // username
	            data[i][1] = ExcelUtils.getCellData("InvalidLogin", i + 1, 1); // password
	            data[i][2] = ExcelUtils.getCellData("InvalidLogin", i + 1, 2); // expected error
	        }

	        System.out.println("[DataProvider] Loaded " + rowCount + " invalid login rows from Excel.");
	        return data;
	    }
}
