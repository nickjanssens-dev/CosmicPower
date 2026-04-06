# Cosmic Power ☄️

Cosmic Power is a fast-paced, on-rails space shooter inspired by classic arcade and console games like *Star Fox* and *Space Harrier*.
The game is built in **Java using LibGDX**, focusing on performance, clean architecture, and retro-style visuals using sprite-based pseudo-3D.

---

## 🎮 Concept

In Cosmic Power, the player pilots a spacecraft through a series of dynamic space environments.
The ship moves forward automatically while the player dodges enemies, avoids obstacles, and eliminates incoming threats.

Instead of full 3D rendering, the game uses a **pseudo-3D system**:

* Objects exist in a 3D-like space (`x, y, z`)
* Distance (`z`) determines scale and movement
* Sprites are scaled to simulate depth

This approach keeps the game lightweight while still delivering a strong sense of speed and immersion.

---

## ⚙️ Tech Stack

* **Language:** Java (JDK 17)
* **Framework:** LibGDX
* **IDE:** IntelliJ IDEA
* **Build Tool:** Gradle

---

## 🧠 Core Features (Planned)

* On-rails gameplay (automatic forward movement)
* Player-controlled ship movement (2D plane)
* Shooting mechanics with projectiles
* Enemy waves and spawn patterns
* Depth-based scaling system (pseudo-3D)
* Collision detection
* Score system
* Boss encounters
* Visual effects (explosions, movement feedback)

---

## 🏗️ Project Structure

* `core/` → Main game logic

  * Player
  * Enemy
  * Projectile
  * Game systems (spawning, collision, etc.)
* `lwjgl3/` → Desktop launcher

---

## 🚀 Getting Started

### Requirements

* Java 17+
* IntelliJ IDEA (recommended)
* Gradle (handled automatically)

### Run the project

1. Clone the repository:

```bash
git clone https://github.com/yourusername/cosmic-power.git
```

2. Open the project in IntelliJ:

* Open the root folder or `build.gradle`
* Let Gradle sync

3. Run the game:

* Run `Lwjgl3Launcher`
  **or**
* Use Gradle:

```bash
./gradlew lwjgl3:run
```

---

## 🎯 Development Goals

This project is designed as:

* A **learning project** for game development in Java
* A **technical exploration** of pseudo-3D rendering
* A **portfolio piece** demonstrating structured game architecture

---

## 🧩 Future Improvements

* Sound effects and music
* UI / HUD polish
* Multiple levels and branching paths
* Power-ups and upgrades
* Controller support
* Performance optimization

---

## 📜 License

This project is for educational and portfolio purposes.

---

## 👤 Author

Nick Janssens
ICT Student | Aspiring Developer

---
