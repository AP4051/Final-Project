# Final Project Specification — Advanced Programming (Java)
## Project Title: Crossy Road Game Implementation using Java Swing

---

## 1. Introduction & Project Goal

The goal of this project is to design and implement an endless 2D arcade game inspired by **Crossy Road** in **Java**, using **Java Swing** for the graphical user interface and structured as a **Maven** project.  
The primary focus of this project is **Object-Oriented Design (OOP) and practical implementation of all four OOP pillars**, **clean layered architecture**, **event handling**, **JSON persistence**, and **dynamic infinite map generation**.

> [!NOTE]
> This project is divided into **Mandatory Requirements (100% base grade)** and **Bonus Features (extra credit)**. A clean and accurate implementation of all mandatory sections is sufficient to earn 100% of the base score.

---

## 2. Core Game Mechanics

The game takes place on a 2D grid (e.g., a suggested size of `10 × 15` cells):
- The player character starts near the bottom of the screen and can move in four directions (**Up, Down, Left, Right**).
- For player movement controls, students may choose to implement **either of the following two approaches** (or support both):
  1. **Keyboard Controls (`KeyListener` / `KeyBindings`):** Listening to keyboard events (`Arrow Keys` or `WASD`) to move the character.
  2. **On-Screen Control Panel (`JPanel` with Directional Buttons):** Placing a dedicated control panel below the game panel containing four directional `JButton`s (**Up, Down, Left, Right**) handled via `ActionListener` so clicking them moves the player character.
- As the player advances upward, the map continues **infinitely** (new rows are generated at the top of the screen while old rows off the bottom are removed).
- The path consists of different types of lanes (`Lane`), including:
  - **Safe Zone / Checkpoint (Grass):** Contains static obstacles such as trees or rocks (impassable, but do not cause Game Over).
  - **Road:** Contains moving hazards such as cars or trucks (colliding with them results in Game Over).
  - **River *(Optional / Recommended)*:** Contains water and moving logs (the player must ride on logs to cross; falling into water results in Game Over).
- Each new step forward increases the player's **Score**.

---

## 3. Mandatory Requirements (Core Project)

### 3.1. Main Menu
The application must start with a clean, organized main menu (similar to the sample below) containing the following options:
- **New Game:** Starts a fresh game session (with player name/profile entry or selection).
- **Load Game:** Resumes the latest saved game or lets the user select from previously saved games.
- **Exit:** Safely exits the application.
- A summary of player statistics (such as player name and best score) should also be visible in a corner of the main menu or profile selection area.

<p align="center">
  <img src="assets/images/mock_main_menu.png" alt="Suggested Main Menu Layout" width="380" />
</p>

### 3.2. Game Logic — Move-Driven / Turn-Based Mode
In the mandatory mode, the game operates on a **turn-based (move-driven)** model:
- As long as the player does not trigger a move (by pressing a key or clicking a directional button), the environment and obstacles remain stationary.
- Students may implement player movement using either of two control schemes (or both):
  - **Option 1 (Keyboard Events):** Using `KeyListener` (or `KeyBindings`) with `Arrow Keys` or `WASD`.
  - **Option 2 (Bottom Control Panel):** Adding a button panel below the game panel with four directional `JButton`s (`Up`, `Down`, `Left`, `Right`) using `ActionListener` to move the character on click.
- With **each single player move**, all moving obstacles across their lanes advance by one step (according to their defined direction and speed).
- After each move, **Collision Detection** is performed; colliding with a hazardous obstacle triggers **Game Over**.

### 3.3. Infinite Map Generation — Fixed Difficulty
- The map must be generated dynamically and infinitely.
- In the mandatory mode, the entire game uses a **fixed, balanced difficulty level** (obstacle density and spacing between safe/checkpoint lanes remain constant throughout the run).
- **Playability / Passability Rule:** When randomly generating each lane (especially safe lanes with static blocking obstacles such as trees), the generator must guarantee that at least one passable path exists for the player.

### 3.4. Save & Load with JSON
All file persistence must use the **JSON** format (using libraries such as **Gson** or **Jackson** managed via Maven):
- Support saving the current game state (via a Pause/Save button or auto-save during gameplay).
- A saved file must contain sufficient data to resume the game from the exact same state, including:
  - Current player position (`playerRow`, `playerCol`)
  - Current score and best score (`currentScore`, `bestScore`)
  - Current state of all active lanes and obstacle positions (`lanes` / `obstacles`)
  - Player statistics (total deaths, player name, etc.)
- Proper **Exception Handling** is mandatory for missing save files or corrupted/malformed JSON files.

#### Suggested JSON Schema Example
```json
{
  "playerName": "Ali",
  "bestScore": 42,
  "totalDeaths": 5,
  "currentGame": {
    "score": 18,
    "mode": "TURN_BASED",
    "difficultyLevel": 1,
    "playerX": 4,
    "playerY": 12,
    "lanes": [
      {
        "type": "SAFE",
        "obstacles": [1, 6, 8]
      },
      {
        "type": "ROAD",
        "direction": 1,
        "obstacles": [2, 3, 7]
      }
    ]
  }
}
```

### 3.5. Game Panel & Game Over Screen
- Clear visual rendering of the character, obstacles, lane types, and gameplay scene.
- A **Pause** button (pauses the game, allows saving, and provides a return to Main Menu).
- A **Game Over** screen displaying the final score, player's best record, and **Restart** / **Main Menu** options.

### 3.6. Side Information & Statistics Panel (Stats HUD)
Similar to the sample image below, displaying a dedicated, well-organized statistics panel alongside the game board (and a summary in the corner of the main menu) is **mandatory** and must show:
- Player Name (`Player Name`)
- Best Score (`Best Score`)
- Current Score (`Current Score`)
- Total Deaths (`Total Deaths`)
- Current Difficulty Level or Elapsed Time / Moves (`Difficulty / Moves / Time`)

<p align="center">
  <img src="assets/images/mock_gameplay_hud.png" alt="Suggested Game Board & Side Stats HUD (Option 1: KeyListener Keyboard Controls)" width="460" />
</p>

<p align="center">
  <img src="assets/images/mock_gameplay_buttons.png" alt="Suggested Game Board with Bottom Movement Control Panel (Option 2: Directional Buttons)" width="460" />
</p>

---

## 4. Bonus Features

Implementing each of the following features earns additional bonus credit:

### 4.1. Real-Time Mode — *(Bonus)*
Add the ability to choose between two game modes in the menu (`Turn-Based` and `Real-Time`):
- In Real-Time mode, obstacles move continuously **independently of player input**, driven by time (using `javax.swing.Timer`).
- The player must time their movements carefully to cross between moving hazards.
- When paused, the timer must stop properly and resume cleanly upon unpausing.

### 4.2. Progressive Difficulty with Cap — *(Bonus)*
- The game starts at a **minimum difficulty (`MIN_DIFFICULTY`)** (fewer obstacles and more frequent safe checkpoints).
- As the player progresses and passes a certain number of rows/points (e.g., every 10 or 15 points), difficulty gradually increases (higher obstacle density, wider gaps between safe zones, and faster obstacle speeds in Real-Time mode).
- Difficulty increases up to a defined **maximum cap (`MAX_DIFFICULTY`)** and remains capped there so the game stays fair and playable.

### 4.3. Multithreading — *(Bonus)*
- Use `Thread` (or `ExecutorService`) to handle background tasks concurrently without freezing the UI—for example:
  - Running the obstacle/game update loop on a background thread (e.g., in Real-Time mode or independent lane updates) or performing asynchronous auto-saving in a separate thread.
- **Important Technical Note:** Ensure **Thread Safety** (preventing concurrent modification issues on lane/obstacle collections) and perform all Swing UI updates strictly on the **Event Dispatch Thread (EDT)** using `SwingUtilities.invokeLater(...)`, along with clean thread shutdown on Pause or Exit.

### 4.4. Logging System — *(Bonus)*
- Implement a structured logging system (using `java.util.logging` or **SLF4J / Logback** via Maven) to record important runtime events to a log file (e.g., `logs/game.log`) and/or console:
  - Log events such as game start/pause/over, collisions, difficulty changes, Save/Load actions, and JSON I/O or parsing errors.
  - Use appropriate log levels (`INFO`, `WARNING`, `ERROR` / `SEVERE`) with timestamps.

---

## 5. Technical Requirements, OOP Pillars & Class Architecture Guide

### 5.1. Build Tool & Technology Stack (Maven is Mandatory)
- **The project MUST be built as a standard Maven project:**
  - Include a `pom.xml` at the project root configured for **Java 17 or higher** (`maven.compiler.source` and `maven.compiler.target`).
  - Follow the standard Maven directory layout (`src/main/java` and `src/main/resources`).
  - Manage all external libraries (such as **Gson** or **Jackson** for JSON, and **JUnit 5** if unit tests are included) strictly through `<dependencies>` in `pom.xml` (do not manually bundle `.jar` files).
- **UI Framework:** Java Swing (no pre-built game engines allowed).
- **Rendering Recommendation:** Use a custom `JPanel` and override `paintComponent(Graphics g)` (with `Graphics2D`) rather than creating dozens of `JButton` or `JLabel` components for grid cells.

### 5.2. Mandatory Implementation of the Four Pillars of OOP
All **four fundamental pillars of Object-Oriented Programming** must be meaningfully designed and implemented in the codebase and will be evaluated during the defense:

1. **Encapsulation:**
   - Keep fields in model and engine classes `private` (or `protected` only where needed by subclasses).
   - Expose state through meaningful behavioral methods (e.g., `move(Direction dir)`, `incrementScore()`, `update()`) and controlled getters/setters. Avoid leaking mutable internal collections directly (e.g., return `Collections.unmodifiableList(...)` or defensive copies).
2. **Abstraction:**
   - Hide implementation details and define high-level contracts using `interface` and `abstract class` so that `GameEngine` and `GamePanel` interact with abstractions rather than concrete details (e.g., how a specific obstacle is rendered or how JSON serialization is performed).
3. **Inheritance:**
   - Establish clean class hierarchies to share common state and logic across related entities (such as `Lane` subtypes and `Obstacle` subtypes) and eliminate code duplication.
4. **Polymorphism:**
   - Store and process objects through base types or interfaces (e.g., `List<Lane>`, `List<Obstacle>`, `List<Renderable>`) and invoke overridden methods uniformly.
   - Avoid chains of `if/else` or `instanceof` checks in `GameEngine` to determine lane or obstacle behavior; rely on dynamic dispatch instead.

### 5.3. Architecture Guide: What Should Be an `interface` vs. an `abstract class`?

For a clean design, the following high-level separation is recommended (exact naming and detailed class organization are left to the student):

- **Interfaces (`interface`) — for capabilities and behavioral contracts:**
  - **`Renderable` / `Drawable`:** For entities drawn on the screen (e.g., `Player`, `Lane`, `Obstacle`).
  - **`Movable`:** Only for moving obstacles (`Car`, `Truck`, `Log`), so static obstacles like `Tree` are not forced to implement movement methods.
  - **`Collidable`:** Defines collision/entry behavior when the player steps onto an obstacle or cell (blocking, fatal, or rideable).
  - **`SaveManager`:** Contract for saving and loading game state so the game engine is decoupled from the JSON library (`JsonSaveManager` implements it).
  - *(Optional for bonus features)* Interfaces such as `DifficultyStrategy` or `GameMode` to separate difficulty/mode logic cleanly.

- **Abstract Classes (`abstract class`) — for `is-a` hierarchies and shared state:**
  - **`Lane`:** All lanes share common state (such as row index and obstacle list), while update and collision behaviors differ across subclasses like `SafeLane`, `RoadLane` (and optionally `RiverLane`).
  - **`Obstacle` (and optionally `MovableObstacle`):** All obstacles share position and size, while movement and collision effects are implemented in subclasses such as `Tree`, `Car`, `Truck`, and `Log`.

### 5.4. Suggested Directory Structure (Standard Maven Layout)
The tree below is a general template; exact sub-packaging and additional classes are left to the student's OOP design:

```text
crossy-road/
├── pom.xml
└── src/main/
    ├── java/com/crossyroad/
    │   ├── Main.java
    │   ├── model/        (Player, GameState, Lane, SafeLane, RoadLane, Obstacle, ...)
    │   ├── game/         (GameEngine, MapGenerator, CollisionHandler, DifficultyManager, ...)
    │   ├── storage/      (SaveManager, JsonSaveManager)
    │   └── ui/           (MainMenuPanel, GamePanel, StatsPanel, GameOverDialog, ...)
    └── resources/        (images, fonts, or config files if needed)
```

---

## 6. Suggested Grading Rubric (100 Base + 30 Bonus Points)

| Section | Description | Points |
| --- | --- | :---: |
| **OOP Design & Maven Structure** | Proper implementation of all 4 OOP pillars (Encapsulation, Abstraction, Inheritance, Polymorphism), layered separation, correct use of `interface` vs. `abstract class`, standard Maven setup (`pom.xml`) | 20 |
| **Core Game Logic (Move-Driven)** | Player movement, obstacle movement per step, collision detection, scoring, and Game Over | 25 |
| **Infinite Map Generation (Fixed Difficulty)** | Dynamic generation, pruning old lanes, guaranteed passable path | 15 |
| **JSON Save & Load** | Complete Save/Load of game state and player stats using Gson/Jackson, exception handling | 15 |
| **User Interface (Swing)** | Main menu, custom `GamePanel` (`paintComponent`), Pause, and Game Over screen | 15 |
| **Stats HUD Panel** | Displaying player name, current score, best score, total deaths, and difficulty/status on the side HUD and menu | 10 |
| **Total Core Score** | | **100** |
| **Bonus 1: Real-Time Mode** | Time-driven obstacle movement using `javax.swing.Timer` with proper Pause/Resume handling | +10 |
| **Bonus 2: Progressive Difficulty with Cap** | Gradual difficulty scaling with progression, capped at `MAX_DIFFICULTY` | +10 |
| **Bonus 3: Multithreading** | Safe background execution with `Thread` / `ExecutorService` and proper Swing UI updates on EDT | +5 |
| **Bonus 4: Logging System** | Structured logging to file/console with appropriate log levels (`INFO`, `WARNING`, `ERROR`) | +5 |

---

## 7. Submission Guidelines

- **GitHub Workflow (Fork & Commits):** **Fork** the official project repository on GitHub and develop the project incrementally with regular, meaningful **commits** and pushes until completion.
- **Standard Maven Project:** The project must include `pom.xml`, the `src/` directory, and a sample `JSON` save file under `data/` (excluding build artifacts such as `target/`), and must compile cleanly with:
  ```bash
  mvn clean compile
  ```
- **Quera ZIP Upload:** In addition to completing the project on your forked GitHub repository, you must also upload a **`.zip` archive** of the entire project to the course's Quera assignment page:
  - Quera Submission Link: https://quera.org/course/assignments/112294/problems/370793
- An in-person project defense / code walkthrough will be held to verify full understanding of the codebase and OOP architecture.
