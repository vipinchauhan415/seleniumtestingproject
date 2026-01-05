package MsExcelFile;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\testdata\\book2.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet= workbook.getSheet("Sheet1");//Enter name of the sheet
		//XSSFSheet sheet= workbook.getSheetAt(0);//Enter index num of the sheet
		
		int totalRows=sheet.getLastRowNum();
		int totalCells=sheet.getRow(1).getLastCellNum();
		
		System.out.println("Number of rows :"+totalRows);//5
		System.out.println("Number of cells :"+totalCells);//4
		
		for(int r=0;r<totalRows;r++) {
			
			XSSFRow currentRow=sheet.getRow(r);
			for(int c=0;c<totalCells;c++)
			{
				XSSFCell cell= currentRow.getCell(c);
				System.out.print(cell.toString()+"\t");
			}
			System.out.println();
		}

		workbook.close();
		file.close();
	}

}
