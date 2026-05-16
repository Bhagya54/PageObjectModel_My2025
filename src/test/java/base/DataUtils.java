package base;

import java.lang.reflect.Method;

import org.testng.annotations.DataProvider;

public class DataUtils extends BaseTest{
	@DataProvider(name = "dp")
	public Object[][] getData(Method m) {

		String sheetName = m.getName();
		int rowCount = excel.getRowCount(sheetName);// 4
		int colCount = excel.getColumnCount(sheetName);
		System.out.println(rowCount + "  " + colCount);// 4 2
		Object[][] data = new Object[rowCount - 1][colCount];

		for (int row = 2; row <= rowCount; row++) {// row=4
			for (int col = 0; col < colCount; col++) {// col=1<2
				data[row - 2][col] = excel.getCellData(sheetName, col, row);
			}
		}
		return data;
	}
}
