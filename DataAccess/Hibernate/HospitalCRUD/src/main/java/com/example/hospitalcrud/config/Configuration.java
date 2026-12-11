package com.example.hospitalcrud.config;

import lombok.Getter;
import lombok.extern.log4j.Log4j2;

import java.io.IOException;
import java.util.Properties;

@Getter
@Log4j2
public class Configuration {
    private static Configuration instance=null;
    private Properties p;

    private Configuration() {
        try {
            p = new Properties();
            p.loadFromXML(Configuration.class.getClassLoader().getResourceAsStream("config/properties.xml"));
        } catch (IOException e) {
            log.error(e.getMessage(), e);
        }
    }

    public static Configuration getInstance() {
        if (instance==null) {
            instance=new Configuration();
        }
        return instance;
    }

    public String getProperty(String key) {
        return p.getProperty(key);
    }
    public void setProperty(String key, String value) {
        p.setProperty(key, value);
    }
    public String getURL(){
        return p.getProperty("urlDB");
    }
    public String getDriver(){
        return p.getProperty("Driver");
    }
    public String getUsername(){
        return p.getProperty("user_name");
    }
    public String getPassword(){
        return p.getProperty("password");
    }
}
