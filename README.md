<div align="center">

# 🎮 BREAKOUT

**A Classic Arcade Game Reimagined with Modern Visual Effects**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Greenfoot](https://img.shields.io/badge/Greenfoot-4.0-89CFF0?style=for-the-badge&logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCAyNCAyNCI+PHBhdGggZmlsbD0iI2ZmZiIgZD0iTTEyIDJDNi40OCAyIDIgNi40OCAyIDEyczQuNDggMTAgMTAgMTAgMTAtNC40OCAxMC0xMFMxNy41MiAyIDEyIDJ6bTAgMThjLTQuNDEgMC04LTMuNTktOC04czMuNTktOCA4LTggOCAzLjU5IDggOC0zLjU5IDgtOCA4eiIvPjwvc3ZnPg==)
![Game](https://img.shields.io/badge/Type-Arcade_Game-FF6B6B?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Playable-00C851?style=for-the-badge)

---

<img src="Screenshot 2025-12-15 074132.png" alt="Breakout Gameplay" width="700"/>

*Classic brick-breaking action with particle effects and smooth gameplay*

</div>

---

## 📖 About

**Breakout** is a modern recreation of the legendary arcade game, built using the **Greenfoot** game engine. Control the paddle, bounce the ball, and destroy all the bricks to progress through increasingly challenging levels. This implementation features smooth sub-pixel movement, colorful particle explosions, and a sleek dark-themed visual design.

---

## ✨ Features

| Feature | Description |
|---------|-------------|
| 🎯 **Smooth Ball Physics** | Sub-pixel precision movement using the `SmoothMover` class |
| 🧱 **Dynamic Brick System** | Colorful bricks with 3D bevel effects arranged in patterns |
| 💥 **Particle Effects** | Explosive particle bursts when bricks are destroyed |
| ⚡ **Ball Trail Effect** | Ghost-like trail particles follow the ball's path |
| 🎮 **Mouse Controls** | Intuitive mouse-based paddle movement |
| 📊 **Score & Lives System** | Track your score and remaining lives |
| 🔄 **Level Progression** | Multiple levels with increasing difficulty |
| 🖥️ **Modern UI** | Dark sleek theme with grid background and smooth fonts |
| 🔁 **Restart System** | Game over screen with quick restart option |

---

## 🕹️ How to Play

| Action | Control |
|--------|---------|
| **Start Game** | Press `SPACE` |
| **Move Paddle** | Move your mouse left/right |
| **Launch Ball** | Click anywhere |
| **Restart Game** | Press `R` after Game Over |

### 🎯 Objective
- Destroy all bricks by bouncing the ball off your paddle
- Earn **10 points** for each brick destroyed
- Clear all bricks to advance to the next level
- Don't let the ball fall below the paddle!
- You have **3 lives** — use them wisely

---

## 🏗️ Project Structure

```
BREAKOUT - GREENFOOT/
├── MyWorld.java       # Main game world, state management, level creation
├── Ball.java          # Ball physics, collision detection, trail effects
├── Paddle.java        # Mouse-controlled paddle with flash effect
├── Brick.java         # Destructible bricks with particle explosions
├── Counter.java       # Score and lives display component
├── GameOver.java      # Game Over GUI with restart functionality
├── Particle.java      # Animated particles for visual effects
├── SmoothMover.java   # Abstract class for sub-pixel movement
├── images/            # Game sprites and assets
├── sounds/            # Sound effects (optional)
└── project.greenfoot  # Greenfoot project configuration
```

---

## 🎨 Technical Highlights

### 🔧 Core Architecture

- **State Machine Pattern** — Game states (MENU, PLAYING, GAME_OVER, LEVEL_TRANSITION) managed cleanly
- **Sub-pixel Movement** — `SmoothMover` base class enables precise float-based positioning
- **Dynamic Image Generation** — All graphics rendered programmatically with Java 2D

### ⚙️ Physics System

```java
// Ball angle adjustment based on paddle hit position
int offset = getX() - paddle.getX();
dx = dx + (offset / 5.0); // Creates spin effect
```

### 🎆 Visual Effects

- **3D Bevel Bricks** — Light and shadow lines create depth illusion
- **Particle Explosions** — 15 particles spawn per brick with random velocity
- **Ball Trail** — Semi-transparent ghost particles create motion blur
- **Paddle Flash** — White flash feedback on ball contact

---

## 🛠️ Tech Stack

<div align="center">

| Technology | Purpose |
|------------|---------|
| ![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white) | Core Programming Language |
| ![Greenfoot](https://img.shields.io/badge/Greenfoot_4.x-89CFF0?style=flat-square) | Game Development Framework |
| ![Java 2D](https://img.shields.io/badge/Java_2D_Graphics-007396?style=flat-square&logo=java&logoColor=white) | Custom Rendering & Effects |
| ![OOP](https://img.shields.io/badge/OOP_Design-6DB33F?style=flat-square) | Clean Architecture |

</div>

---

## 🚀 Getting Started

### Prerequisites

- **Java JDK 11+** installed on your system
- **Greenfoot 3.x or 4.x** IDE ([Download here](https://www.greenfoot.org/download))

### Installation

1. Clone or download this repository
2. Open **Greenfoot IDE**
3. Select **Scenario** → **Open** and navigate to the project folder
4. Click the **Run** button or press the **Run** key

---

## 📸 Screenshots

<div align="center">

| Gameplay |
|:--------:|
| <img src="Screenshot 2025-12-15 074132.png" alt="Gameplay" width="600"/> |
| *Classic brick-breaking action with colorful bricks and particle effects* |

</div>

---

## 🎓 Learning Outcomes

This project demonstrates:

- ✅ **Object-Oriented Programming** — Inheritance, encapsulation, polymorphism
- ✅ **Game Loop Architecture** — State management and event handling
- ✅ **Physics Simulation** — Collision detection and response
- ✅ **Procedural Graphics** — Runtime image generation using Java 2D API
- ✅ **Particle Systems** — Spawning and managing visual effect entities
- ✅ **User Input Handling** — Mouse and keyboard event processing

---

## 📝 License

This project is created for educational purposes using the Greenfoot framework.

---

<div align="center">

**Made with ❤️ and Java**

*A classic that never gets old*

</div>
