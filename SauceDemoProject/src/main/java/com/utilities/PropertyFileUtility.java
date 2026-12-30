package com.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileUtility {
	public String getPropertyFile(String Key) throws IOException {
        // create the java representation object of physical file
		FileInputStream fis = new FileInputStream("./src/test/resources/commandata.properties");
		
		// load all the key
		Properties p = new Properties();
		p.load(fis);
		String value = p.getProperty(Key);
		return value;

}
}