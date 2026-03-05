package ch.supsi.connectfour.frontend.view.about;

import ch.supsi.connectfour.frontend.model.about.AboutPreferencesDataAccessInterface;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class AboutPropertiesDataAccess implements AboutPreferencesDataAccessInterface {

    private static final String pomPropertiesPath = "/pom.properties";
    public static AboutPropertiesDataAccess dao;
    private Properties pomProperties;

    protected AboutPropertiesDataAccess() {}

    public static AboutPropertiesDataAccess getInstance() {
        if (dao == null) {
            dao = new AboutPropertiesDataAccess();
        }
        return dao;
    }

    private Properties loadPomProperties() {
        Properties pomProperties = new Properties();
        try {
            InputStream pomStream = this.getClass().getResourceAsStream(pomPropertiesPath);
            pomProperties.load(pomStream);
        } catch (IOException ignored) {}
        return pomProperties;
    }

    @Override
    public Properties getPropertiesPom() {
        if (pomProperties == null) {
            pomProperties = loadPomProperties();
        }
        return pomProperties;
    }
}
