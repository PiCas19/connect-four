package ch.supsi.connectfour.frontend.model.scene;

import ch.supsi.connectfour.frontend.controller.scene.SceneBusinessInterface;
import ch.supsi.connectfour.frontend.view.scene.ScenePropertiesDataAccess;

public class SceneModel implements SceneBusinessInterface {
    private static SceneModel myself;
    private final ScenePreferencesDataAccessInterface sceneDao;

    protected SceneModel(){
        this.sceneDao = ScenePropertiesDataAccess.getInstance();
    }
    public static SceneModel getInstance() {
        if (myself == null) {
            myself = new SceneModel();
        }

        return myself;
    }
    @Override
    public void displayScene(String menuName, String languageTag) {
        if (menuName == null || menuName.isEmpty())
            return;
        if (!menuName.matches(".*\\.fxml$"))
            return;

        this.sceneDao.displayScene(menuName, languageTag);
    }

}
