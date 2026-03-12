# Shapeville - Geometry Learning Adventure

An interactive Java Swing application designed to help students learn geometry through engaging mini-games and exercises.

## Features

- **KS1 - Basic Shapes**: Learn to identify 2D and 3D shapes through interactive quizzes
- **KS2 - Area Calculation**: Practice calculating areas of various geometric shapes
- **Extra Tasks**: Additional challenges for extended learning
- **Progress Tracking**: Visual progress bar to track learning completion
- **Score System**: Persistent score saving across sessions
- **User-friendly GUI**: Clean and intuitive Swing-based interface

## Game Modules

| Module           | Description                                 |
| ---------------- | ------------------------------------------- |
| **KS1**          | Basic shape identification (2D & 3D shapes) |
| **KS2**          | Area calculation exercises                  |
| **Extra Task 1** | Angle recognition                           |
| **Extra Task 2** | Advanced geometry challenges                |

## Project Structure

```
Shapeville/
├── src/
│   ├── ShapevilleHomepage.java    # Main entry point
│   ├── KS1GameWindow.java         # KS1 game selection
│   ├── KS2GameWindow.java         # KS2 game selection
│   ├── Task1Window.java           # Shape identification
│   ├── Task2Window.java           # Angle recognition
│   ├── Task3Window.java           # Area calculation
│   ├── Task4Window.java           # Advanced tasks
│   ├── Extra1GameWindow.java      # Extra challenge 1
│   ├── Extra2GameWindow.java      # Extra challenge 2
│   └── ScoreManager.java          # Score persistence
├── resources/
│   ├── shapes/                    # Shape images (2D & 3D)
│   └── angles/                    # Angle type images
├── images/                        # Quiz question images
├── doc/                           # JavaDoc documentation
└── player_score.txt               # Saved player score
```

## Requirements

- Java 8 or higher
- No external dependencies required

## How to Run

### Compile and Run (Command Line)

```bash
# Navigate to the project directory
cd "Java project 3"

# Compile all Java files
javac *.java

# Run the application
java ShapevilleHomepage
```

### Run in IDE

1. Open the project in your favorite IDE (IntelliJ IDEA, Eclipse, VS Code, etc.)
2. Navigate to `ShapevilleHomepage.java`
3. Run the `main` method

## Technical Details

- **Language**: Java
- **GUI Framework**: Java Swing
- **Architecture**: MVC-inspired design with separate window classes
- **Data Persistence**: File-based score storage

## Supported Shapes

### 2D Shapes
- Circle, Square, Triangle, Rectangle, Oval
- Pentagon, Hexagon, Heptagon, Octagon
- Rhombus, Parallelogram, Trapezium, Kite

### 3D Shapes
- Cube, Cuboid, Sphere, Cylinder
- Cone, Pyramid, Prism, Tetrahedron

### Angle Types
- Acute Angle, Right Angle, Obtuse Angle
- Straight Angle, Reflex Angle

## License

This project is created for educational purposes. Feel free to use and modify for learning.

## Author

Created as a Java programming course final project.

---

*Happy Learning!*
