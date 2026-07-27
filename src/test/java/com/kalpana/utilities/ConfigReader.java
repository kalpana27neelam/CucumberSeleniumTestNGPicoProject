package com.kalpana.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    static
    {
        try{
            String configFilePath="./src/test/resources/config.properties";
            FileInputStream fis=new FileInputStream(configFilePath);
            prop=new Properties();
            prop.load(fis);
            fis.close();
        }catch(Exception e)
        {
            System.out.println("Exception is :"+e.getMessage());
        }
    }

    public static String getPropertyValue(String key)
    {
        // Command-line override takes priority: mvn test -Dbrowser=firefox
        String systemProp = System.getProperty(key);
        if (systemProp != null) {
            return systemProp;
        }
        String value=prop.getProperty(key);
        if(value==null){
            throw new RuntimeException("Key :"+key+"not found in the config.properties file");
        }
        return value;
    }
}
