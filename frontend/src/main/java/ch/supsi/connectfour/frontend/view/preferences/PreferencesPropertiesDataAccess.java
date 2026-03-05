package ch.supsi.connectfour.frontend.view.preferences;

import ch.supsi.connectfour.frontend.model.preferences.PreferencesDataAccessInterface;

import java.io.*;
import java.net.URISyntaxException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.net.*;
import java.nio.file.FileSystems;
import java.nio.file.FileSystem;

public class PreferencesPropertiesDataAccess implements PreferencesDataAccessInterface {

    private static final String defaultPreferencesPath = "/default-user-preferences.properties";

    private static final String userHomeDirectory = System.getProperty("user.home");

    private static final String preferencesDirectory = ".connectFour";

    private static final String preferencesFile = "preferences.properties";

    public static PreferencesPropertiesDataAccess dao;

    private static Properties userPreferences;

    protected PreferencesPropertiesDataAccess() {}

    public static PreferencesPropertiesDataAccess getInstance() {
        if (dao == null) {
            dao = new PreferencesPropertiesDataAccess();
        }

        return dao;
    }

    private Path getUserPreferencesDirectoryPath() {
        return Path.of(userHomeDirectory, preferencesDirectory);
    }

    private boolean userPreferencesDirectoryExists() {
        return Files.exists(this.getUserPreferencesDirectoryPath());
    }

    private void createUserPreferencesDirectory() {
        try {
            Files.createDirectories(this.getUserPreferencesDirectoryPath());
        } catch (IOException ignoredForDemoPurposes) {}
    }

    private Path getUserPreferencesFilePath() {
        return Path.of(userHomeDirectory, preferencesDirectory, preferencesFile);
    }

    private boolean userPreferencesFileExists() {
        return Files.exists(this.getUserPreferencesFilePath());
    }

    private boolean createUserPreferencesFile(Properties defaultPreferences) {
        if (defaultPreferences == null) {
            return false;
        }

        if (!userPreferencesDirectoryExists()) {
            this.createUserPreferencesDirectory();
        }

        if (!userPreferencesFileExists()) {
            try {
                FileOutputStream outputStream = new FileOutputStream(String.valueOf(this.getUserPreferencesFilePath()));
                defaultPreferences.store(outputStream, null);
                return true;
            } catch (IOException ignoredForDemoPurposes) {
                return false;
            }
        }

        return true;
    }

    private Properties loadDefaultPreferences() {
        Properties defaultPreferences = new Properties();
        try {
            InputStream defaultPreferencesStream = this.getClass().getResourceAsStream(defaultPreferencesPath);
            defaultPreferences.load(defaultPreferencesStream);
        } catch (IOException ignored) {}

        return defaultPreferences;
    }

    private Properties loadPreferences(Path path) {
        Properties preferences = new Properties();
        try {
            preferences.load(new FileInputStream(String.valueOf(path)));
        } catch (IOException ignoredForDemoPurposes) {
            return null;
        }

        return preferences;
    }
    private void savePreferences() {
        try {
            FileOutputStream outputStream = new FileOutputStream(String.valueOf(this.getUserPreferencesFilePath()));
            userPreferences.store(outputStream, null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Properties getPreferences() {
        if (userPreferences != null) {
            return userPreferences;
        }

        if (userPreferencesFileExists()) {
            userPreferences = this.loadPreferences(this.getUserPreferencesFilePath());
            return userPreferences;
        }

        userPreferences = this.loadDefaultPreferences();
        if(this.createUserPreferencesFile(userPreferences)) {
            return userPreferences;
        }

        return null;
    }

    @Override
    public void changeSetting(String key, String newValue) {
        if (key == null || key.isEmpty() || newValue == null || newValue.isEmpty()) {
            return;
        }

        if (userPreferences == null) {
            return;
        }
        userPreferences.setProperty(key, newValue);
        savePreferences();
    }

    @Override
    public Properties loadLanguageByLanguageTag(String languageTag) {
        ResourceBundle translations = ResourceBundle.getBundle("i18n.labels", Locale.forLanguageTag(languageTag));
        if (translations == null) {
            return null;
        }

        Properties properties = new Properties();
        Enumeration<String> keys = translations.getKeys();
        while (keys.hasMoreElements()) {
            String key = keys.nextElement();
            properties.put(key, translations.getString(key));
        }
        return properties;
    }

    @Override
    public String getKey(String value, String languageTag) {
        try {
            String[] bundleNames = getBundleNames("i18n");
            for (String bundleName : bundleNames) {
                ResourceBundle bundle = ResourceBundle.getBundle(bundleName);
                Enumeration<String> keys = bundle.getKeys();
                while (keys.hasMoreElements()) {
                    String key = keys.nextElement();
                    String val = bundle.getString(key);
                    if (val.equals(value)) {
                        return key;
                    }
                }
            }
        } catch (URISyntaxException | IOException e){
            e.printStackTrace();
        }
        return null;
    }
    private String[] getBundleNames(String folderName) throws URISyntaxException, IOException {
        List<String> bundleNamesList = new ArrayList<>();
        URL folderURL = Thread.currentThread().getContextClassLoader().getResource(folderName);
        if (folderURL == null) {
            throw new IllegalArgumentException("Folder " + folderName + " not found");
        }
        URI uri = folderURL.toURI();
        Path folderPath;
        if ("jar".equals(uri.getScheme())) {
            // Resource is inside a JAR file
            try (FileSystem fileSystem = FileSystems.newFileSystem(uri, Collections.emptyMap())) {
                folderPath = fileSystem.getPath(folderName);
                processDirectoryStream(folderPath, folderName, bundleNamesList);
            }
        } else {
            // Resource is a regular file on the filesystem
            folderPath = Paths.get(uri);
            processDirectoryStream(folderPath, folderName, bundleNamesList);
        }
        return bundleNamesList.toArray(new String[0]);
    }

    private void processDirectoryStream(Path folderPath, String folderName, List<String> bundleNamesList) throws IOException {
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(folderPath, "*.properties")) {
            for (Path entry : stream) {
                String fileName = entry.getFileName().toString();
                String bundleName = folderName + "/" + fileName.substring(0, fileName.lastIndexOf('.'));
                bundleNamesList.add(bundleName);
            }
        }
    }
}
