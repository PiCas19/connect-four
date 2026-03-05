package ch.supsi.connectfour.frontend.model.about;

import ch.supsi.connectfour.frontend.controller.about.AboutPreferencesBusinessInterface;
import ch.supsi.connectfour.frontend.view.about.AboutPropertiesDataAccess;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

public class AboutModel implements AboutPreferencesBusinessInterface {

    private static AboutModel showModel;
    private final AboutPreferencesDataAccessInterface showPreferencesDao;

    private final Properties applicationProperties;

    protected AboutModel() {
        this.showPreferencesDao = AboutPropertiesDataAccess.getInstance();
        this.applicationProperties = showPreferencesDao.getPropertiesPom();
    }

    public static AboutModel getInstance() {
        if (showModel == null) {
            showModel = new AboutModel();
        }
        return showModel;
    }

    @Override
    public String getNumberVersion() {
        return  applicationProperties.getProperty("version");
    }

    @Override
    public String getBuildDate() {
        return applicationProperties.getProperty("build.date");
    }

    @Override
    public List<String> getDevelopers() {
        String developersString = applicationProperties.getProperty("developer.name");
        if (developersString != null && !developersString.isEmpty()) {
            return Arrays.asList(developersString.split(","));
        }
        return new ArrayList<>();
    }
}
