# Connect Four

A Java implementation of the classic Connect Four game, developed as part of a Software Engineering module.

## Description

This project implements the Connect Four game using a multilayer architecture. It demonstrates the application of software design principles and UML diagrams, featuring a user-friendly interface, robust game logic, and data persistence capabilities.

Connect Four is a two-player connection game where players take turns dropping colored discs into a vertical grid. The objective is to be the first to form a horizontal, vertical, or diagonal line of four discs.

### Features

- Intuitive graphical user interface
- Robust game logic with win detection
- Save and load game states
- Local multiplayer mode

## Visuals

<img src="assets/connectfour.png" alt="Connect Four Game" width="240" height="250"/>

## Requirements

- Java Runtime Environment (JRE) 8 or higher

## Installation & Usage

1. Download the JAR file from the repository.
2. Open a terminal in the directory where the JAR file is located.
3. Run the following command:

```bash
java -jar connectfour-jar-with-dependencies.jar
```

## Roadmap

Planned future enhancements:

- Improved graphics
- AI opponent
- Online multiplayer mode

## Project Structure

```
Group11-main/
├── backend/                        # Backend module
│   └── src/main/java/.../backend/
│       ├── controller/             # GameBackendController, GameBackendBusinessInterface
│       ├── model/                  # Game, GameBackendModel, GameBackendDataAccessInterface
│       └── view/                   # GameBackendDataAccess
│
├── frontend/                       # Frontend module (JavaFX)
│   └── src/main/
│       ├── java/.../frontend/
│       │   ├── controller/         # Controllers for about, game, logic, preferences, scene
│       │   ├── dispatcher/         # UI dispatchers (BoardView, MenuBar, Preferences, etc.)
│       │   ├── model/              # Models for about, game, logic, preferences, scene
│       │   └── view/               # Data access for about, preferences, scene
│       └── resources/
│           ├── graphicsElements/   # FXML UI layouts
│           ├── i18n/               # Localisation files (EN, IT)
│           └── icons/              # UI icons
│
├── assets/                         # Screenshots and images
├── doc/                            # UML diagrams and documentation
└── README.md
```

## Authors

- Pierpaolo Casati
- Chris Ferrari
- Banujan Kanapathipillai
