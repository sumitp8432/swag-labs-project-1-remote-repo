package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DataDrivenClass {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		FileInputStream fs= new FileInputStream("D:\\workspace\\swag-labs-project-1\\excel-file\\data.xlsx");
		Workbook sheet=WorkbookFactory.create(fs);
		Sheet data= sheet.getSheet("login");
		Row r=data.getRow(1);
		Cell c=r.getCell(0);
		String username=c.getStringCellValue();
		System.out.println(username);
		String password=sheet.getSheet("login").getRow(1).getCell(1).getStringCellValue();
		System.out.println(password);

	}
}
