package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadDataFromPropertiesFile {

	public static void main(String[] args) throws IOException
	{
		//create java representation object of physical file
		FileInputStream fis=new FileInputStream("C:\\Users\\pmadh\\OneDrive\\Desktop\\ADVANCE SELENIUM-GADDAM KAVYA MAM\\PROFILE.properties");
		
		//create object of properties file
		Properties prop=new Properties();
		
		//Load all the data from fis to prop
		prop.load(fis);
		
		//
		String BROWSER = prop.getProperty("BROWSER");
		String URL = prop.getProperty("URL");
		String USERNAME = prop.getProperty("USERNAME");
		String PASSWORD = prop.getProperty("PASSWORD");
		
		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
		

	}

}
