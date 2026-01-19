package com.actitime.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

	public static Properties prop;

	public static void loadConfig() {

		try {
			prop = new Properties();

			InputStream input = ConfigReader.class.getClassLoader()
					.getResourceAsStream("config.properties");
			prop.load(input);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static String getProperty(String key) {
		return prop.getProperty(key);
	}
}
