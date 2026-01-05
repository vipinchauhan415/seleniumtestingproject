package DataDrivenTestingwithExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertiesFile {

	public static void main(String[] args) throws IOException {
		
		//location of properties file
		
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\testdata\\config.properties");
		
		//Create obj of the prop class
		Properties Propertiesobj=new Properties();
		Propertiesobj.load(file);
		
		//reading data from properties file
		String url= Propertiesobj.getProperty("appurl");
		String email= Propertiesobj.getProperty("email");
		String pwd= Propertiesobj.getProperty("password");
		String orid= Propertiesobj.getProperty("orderid");
		String custid= Propertiesobj.getProperty("customerid");
		
		System.out.println(url+" "+email+" "+pwd+" "+orid+" "+custid);
		
		//Reading all the 'keys' from properties file
		Set<String> keys=Propertiesobj.stringPropertyNames();//it method return string set of string
		System.out.println(keys);
		
		Set<Object> key2=Propertiesobj.keySet();
		System.out.println(key2);
		
		//Reading all the 'values' from properties file
		Collection<Object> values=Propertiesobj.values();
		System.out.println(values);
		

	}

}
