package cucumber.common;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {
static Properties properties = new Properties();
    public static String getProperty(String propertyName) {
        if(properties.getProperty(propertyName) == null){
            loadPropert();

        }

            return properties.getProperty(propertyName);


    }

    private static void loadPropert() {

        try {
            FileReader fileReader = new FileReader("src/application.properties");
          properties = new Properties();
            properties.load(fileReader);

        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
