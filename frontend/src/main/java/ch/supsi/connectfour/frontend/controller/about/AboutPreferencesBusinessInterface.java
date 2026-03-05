package ch.supsi.connectfour.frontend.controller.about;

import java.util.List;

public interface AboutPreferencesBusinessInterface {
    String getNumberVersion();
    String getBuildDate();
    List<String> getDevelopers();

}
