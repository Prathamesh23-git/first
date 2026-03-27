package Frameworks;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class DataProviderTask1 {
	
	@Test
	public  void evenOdd() throws IOException{
		
		
		
		FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\Downloads\\numbers_and_names.xlsx");
		
		
		Workbook wb=WorkbookFactory.create(fis);
		
	    Sheet sh = wb.getSheet("Names");
	    
	    int rows =sh.getPhysicalNumberOfRows();
	    
	    int column= sh.getRow(0).getPhysicalNumberOfCells();
	    
	    //Object obj[][] = new Object[rows][column];
	    
	    for (int i=0;i<rows;i++) {
	    	
	    	for(int j=0;j<column;j++) {
	    		
	    		String name = sh.getRow(i).getCell(j).toString();
	    		System.out.println(name);
	    		
	    		String reverse ="";
	    		for(int k=name.length()-1;k>=0;k--) {
	    			
	    			System.out.println(name.charAt(k));
	    			
	    			reverse+=name.charAt(k);
	    	
	    		}
	    		System.out.println(reverse);
	    	}
	    }
	    
		
		
		
	}

}
