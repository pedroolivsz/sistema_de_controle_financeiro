package org.pedro.com.br.repository;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigRepository {

    private static final Properties properties = new Properties();

    static {
        try(FileInputStream fileInputStream = new FileInputStream("config.properties")) {

            properties.load(fileInputStream);

        } catch (IOException ioException) {

            throw new RuntimeException("Não foi possível carregar o arquivo de configuração.", ioException);

        }
    }

    public static String getUrl() {
        return properties.getProperty("db.url");
    }

    public static String getUser() {
        return properties.getProperty("db.user");
    }

    public static String getPassword() {
        return properties.getProperty("db.password");
    }

}
