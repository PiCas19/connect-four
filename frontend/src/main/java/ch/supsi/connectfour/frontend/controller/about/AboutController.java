package ch.supsi.connectfour.frontend.controller.about;

import ch.supsi.connectfour.frontend.model.about.AboutModel;

import java.util.List;

public class AboutController {
    private static AboutController showController;
    private final AboutPreferencesBusinessInterface showModel;

    protected AboutController() {
        this.showModel = AboutModel.getInstance();
    }

    public static AboutController getInstance() {
        if (showController == null) {
            showController = new AboutController();
        }
        return showController;
    }

    public String showNumberVersion() {

        return this.showModel.getNumberVersion();
    }

    public String showBuildDate() {
        return this.showModel.getBuildDate();
    }

    public List<String> showDevelopers() {
        return this.showModel.getDevelopers();
    }


}
