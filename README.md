# Memory Game

A Java desktop application for a single-player memory game, developed as a multi-module project with a dedicated backend and frontend. The implementation follows the MVC pattern and is designed around a layered backend architecture, while the frontend includes both a JavaFX graphical interface and a CLI entry point. The project is built for Java 21 and JavaFX 21, and it includes support for localized UI text, persistence, preferences, and game state management.

## Project summary

This project implements a classic memory game in which the player must find matching symbol groups on a fixed 6x8 board. The board is populated with capital letters from the English alphabet, and gameplay is based on a configurable cluster size. The user can choose cluster sizes of 2, 3, 4, 6, or 8, which changes how many cards are flipped during each turn.

The application is designed to satisfy the course requirements for a Java desktop project, including:

- game creation and restart
- save/load round persistence
- clean quit behavior with unsaved-change warnings
- preferences management
- language selection with locale-aware i18n
- help and credits dialogs
- desktop GUI layout and terminal fallback interface
- layered backend design and structured frontend interaction

## Current status

The repository now reflects a more complete implementation than the initial scaffolding. The project includes:

- a backend module with application, business, and data access responsibilities
- a frontend module with GUI and CLI frontends
- JavaFX views for the menu bar, toolbar, board, preferences, and feedback area
- controller and event-driven communication between model and UI
- command-based interaction for actions such as save, load, quit, new game, and language changes
- persistence logic for saved game files and configuration values
- user preferences handling with cold-reload behavior after restart

## Main features

### Gameplay

- Start a new round
- Save a round to disk
- Load a saved round from disk
- Quit the application cleanly without silently discarding progress
- Use a fixed 6x8 board
- Use capital letters from the English alphabet as card symbols
- Match cards in groups defined by the chosen cluster size
- Resolve turns according to cluster size rules
- Detect when the game is finished

### User preferences and configuration

- Set and persist application preferences
- Change the default cluster size for new games
- Change the active language and region via locale configuration
- Reload preferences only after restarting the application
- Handle invalid or corrupted preferences safely by failing startup with a clear message

### Interfaces

- JavaFX desktop GUI
- Menu bar and toolbar layout
- Central board area and feedback panel
- CLI entry point for terminal-based interaction
- Help, about, and application info dialogs

### Localization

- Support for at least English and Italian
- Locale-aware language selection
- UI strings and feedback text separated from logic to support future translations

## Architecture

The project follows the MVC architectural pattern and separates responsibilities across the application.

### Backend architecture

The backend is divided into layered modules:

- application layer: controllers and high-level orchestration
- business layer: game rules, board state, card state, and domain logic
- data access layer: persistence, preferences handling, and file management

This structure is reflected in classes such as:

- GameController
- GameModel
- PreferencesController
- PreferencesModel
- FileManagerModel
- TranslationPropertiesDataAccess
- Serializer

### Frontend architecture

The frontend contains the JavaFX and CLI presentation layer and implements interaction workflows using:

- controllers
- event bus communication
- command objects for actions
- model classes for state and updates
- FXML-based view components and dialog views

Examples of the frontend structure include:

- MainGui
- MainCli
- MainFx
- MenuBarViewFxml
- ToolBarViewFxml
- GameBoardViewFxml
- PreferencesViewFxml
- UserFeedbackViewFxml

## Project structure

```text
memory/
├── README.md
├── .github/
├── backend/
│   ├── pom.xml
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   └── test/
│   └── target/
├── frontend/
│   ├── pom.xml
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   └── test/
│   └── target/
├── git_routine.txt
├── status.txt
└── .gitignore
```

## Technology stack

- Java 21
- JavaFX 21
- Maven
- Java standard serialization / file-based persistence
- Locale-based resource bundles for translations
- Multi-module build structure

## Game behavior and rules

The application is intended to behave according to the project specification:

1. The app starts without an active game, leaving the board disabled until the user opens or creates one.
2. The user can start a new game, select or change cluster size, and begin matching cards.
3. The game tracks unsaved changes so that the user is warned before closing, starting a new game, or loading another one.
4. When a turn is complete, the game checks whether all selected cards match.
5. If matched, the cards remain visible; otherwise, they are hidden again after a short delay or after the next interaction.
6. A saved game includes enough information to reload the board and the original cluster size.

## Preferences and invalid configuration handling

User preferences are loaded at application startup. The design follows the course requirement that preferences are cold reloaded, meaning that any new changes are applied only after restarting the application.

If the preferences file is missing, corrupted, or contains invalid values, the application is expected to fail safely and print a clear message to the console indicating that the configuration is invalid and must be fixed or reset.

## GUI layout

The JavaFX UI follows a standard desktop application layout:

- top menu bar
- toolbar below the menu bar
- game board in the center
- feedback/log area at the bottom

This matches the required desktop integration and user workflow described by the project specification.

## CLI support

The frontend module also includes a CLI entry point. The terminal interface is designed to support gameplay and command-driven interaction, with board output after actions and direct user input for commands or coordinates.

## Persistence and safety

The application includes explicit save and load flows instead of silently autosaving. Important safety requirements are reflected in the design:

- warn before quitting with unsaved game progress
- warn before starting a new game if the current game has unsaved changes
- warn before loading a saved game if existing progress would be lost
- use Save and Save as... behavior consistently

## Build and execution

From the project root, build the application with Maven:

```bash
mvn clean package
```

### Run the GUI

From the frontend module:

```bash
cd frontend
mvn clean package -Pgui
java -jar target/memory-gui-jar-with-dependencies.jar
```

### Run the CLI version

```bash
cd frontend
mvn clean package -Pcli
java -jar target/memory-cli-jar-with-dependencies.jar
```

## Academic context

This project is intended to satisfy a formal software engineering assignment and includes the expected project conventions for:

- multi-module Java development
- layered backend design
- MVC frontend interaction
- desktop application behavior
- persistence and preference configuration
- internationalization
- presentation and defense requirements for the course

## Credits

Application name: Memory

Version: 1.0

Technology: Java 21 + JavaFX 21

## License

This repository is currently used for academic project work. If your course or institution requires a specific license, add it here before sharing or publishing the project externally.
