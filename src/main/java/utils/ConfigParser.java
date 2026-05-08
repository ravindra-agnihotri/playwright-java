package utils;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigParser {

    public static String getConfig(String key){
        Properties properties = new Properties();
        try {

            properties.load(new FileReader("./src/main/resources/config.properties"));

        }catch (IOException ioException){
            System.out.println(ioException.getMessage());
        }
        return properties.getProperty(key);
    }
}
