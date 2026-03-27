package Frameworks;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class ReadDataFromPropertiesFile {
	
	@Test
	public void properties() throws IOException {
		
		//step:1 create object of Properties
		Properties p = new Properties();
		
		//create stream
		FileInputStream file = new FileInputStream(".\\src\\main\\resources\\Demo.properties"); 

		//Load insides properties
		p.load(file);
		
		//read data 
		String browser=p.getProperty("browsers");
		System.out.println(browser);
		
		String url=p.getProperty("url");
		System.out.println(url);
		
		String username=p.getProperty("username");
		System.out.println(username);
		
		String password=p.getProperty("password");
		System.out.println(password);
		
		
		
		
	
		
	}

}
