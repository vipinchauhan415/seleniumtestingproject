package MsExcelFile;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDatainSpecificRowCell {

	public static void main(String[] args) throws IOException {
		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile_random.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook();
		workbook.createSheet("Data");
		
		XSSFSheet sheet=workbook.createSheet("Data2");
		
		XSSFRow  row=sheet.createRow(3);
		XSSFCell cell=row.createCell(4);
		
		cell.setCellValue("Welcome");
		
		
		workbook.write(file);
		workbook.close();
		file.close();
		
		System.out.println("File is created");

	}

}
