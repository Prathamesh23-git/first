package Frameworks;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadDataFromExcelFile {
	
	@Test
	public void readExcelFile() throws EncryptedDocumentException, IOException {
		
		FileInputStream file = new FileInputStream("C:\\Users\\Lenovo\\Downloads\\login_test_data.xlsx");
		
		Workbook wb =  WorkbookFactory.create(file);
		
		Sheet sh = wb.getSheet("LoginData");
		
		
		String email2=sh.getRow(1).getCell(0).toString();
		String pass2=sh.getRow(1).getCell(1).toString();
		
		String email3=sh.getRow(2).getCell(0).toString();
		String pass3=sh.getRow(2).getCell(1).toString();
		
		String email1=sh.getRow(3).getCell(0).toString();
		String pass1=sh.getRow(3).getCell(1).toString();
		
		
		System.out.println(email1);
		System.out.println(pass1);
		
		System.out.println(email2);
		System.out.println(pass2);
		
		System.out.println(email3);
		System.out.println(pass3);


		
		
		
		
		
	}

}
