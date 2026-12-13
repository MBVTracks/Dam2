package com.example.javaspringfx.common;

import com.example.javaspringfx.common.utils.Constants;
import lombok.Getter;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.util.Properties;

@Getter
@Log4j2
@Component
public class Configuration {

    @Value("${pathJsonUsers}")
    private String pathJsonUsers;

    @Value("${pathJsonGroups}")
    private String pathJsonGroups;

    @Value("${pathJsonMessages}")
    private String pathJsonMessages;

    private Configuration() {
        try {
            Properties p = new Properties();
            p.load(getClass().getClassLoader()
                    .getResourceAsStream(Constants.PROPERTIES));
            this.pathJsonUsers = p.getProperty(Constants.JSON_USER);
            this.pathJsonGroups = p.getProperty(Constants.JSON_GROUP);
            this.pathJsonMessages = p.getProperty(Constants.JSON_MESSAGE);

        } catch (IOException e) {
            log.error(e.getMessage(),e);
        }
    }
}
