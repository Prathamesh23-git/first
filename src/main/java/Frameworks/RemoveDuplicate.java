package Frameworks;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class RemoveDuplicate{
	@Test
public  void evenOdd() throws IOException{
		
		
		
		FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\Downloads\\numbers_and_names.xlsx");
		
		
		Workbook wb=WorkbookFactory.create(fis);
		
	    Sheet sh = wb.getSheet("Names");
	    
	    int rows =sh.getPhysicalNumberOfRows();
	    
	    int column= sh.getRow(0).getPhysicalNumberOfCells();
	    
	    //Object obj[][] = new Object[rows][column];
	    
	    for (int i=0;i<rows;i++) {
	    	
	    	for(int j=0;j<column;j++) 
	    	{
	    		
	    		String name = sh.getRow(i).getCell(j).toString();
	    	//	System.out.println(name);
	    		
	    		String duplicate ="";
	    		for(int k=0;k<name.length();k++)
	    		{
	    			
	    			//System.out.println(name.charAt(k));
	    			
	    			//String ch = name.charAt(k);
	    			String ch = String.valueOf(name.charAt(k));
	    			//System.out.println(ch);
	    			
	    			if(!duplicate.contains(ch)) {
	    				
	    				duplicate+=ch;
	    				
	    			}
	    				
	    	    }
	    		
	    		
	    		System.out.println(duplicate);
	        }
	    
		
		
		
	}

	}}
