package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
static Properties prop;
	
	static {
		try {
			FileInputStream fis=new FileInputStream("src/main/resources/config.properties");
			prop=new Properties();
			prop.load(fis);
			
		}
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
		public static String getProperty(String key) {
			return prop.getProperty(key);
		}
		
		 /**
	     * Returns an integer value for the given key.
	     */
	    public static int getInt(String key) {
	        return Integer.parseInt(getProperty(key));
	    }
	}
		

