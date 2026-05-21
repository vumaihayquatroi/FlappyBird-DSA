<h1 align="center">🐦 Flappy Bird - DSA Project</h1>


<p align="center">
  A classic Flappy Bird clone built from scratch using Java Swing. This project is developed as a final assignment for the <strong>Data Structures and Algorithms</strong> course, focusing heavily on performance optimization through applied data structures and design patterns.
</p>

<hr>

## 🚀 Key Features & Algorithms

* **MVC Architecture:** The codebase is strictly divided into three packages (`main`, `GUI`, `level`). This separates the visual rendering (View) from the core physical logic (Controller), making the code highly maintainable and scalable.
* **Object Pooling (Array-based):** Instead of continuously instantiating (`new`) and destroying pipes via `ArrayList` (which causes memory overhead and lag), this project utilizes a static fixed-size Array (`Rectangle[]`). Pipes that move off-screen are "recycled" and repositioned, ensuring smooth 50 FPS gameplay without memory leaks.
* **AABB Collision Detection (Axis-Aligned Bounding Box):** Implemented an efficient boundary-checking algorithm using `.intersects()` to accurately detect high-speed collisions between the bird's physics hitbox and the obstacles.

## 🛠️ Languages & Tools

* **Core Language:** Java (JDK 11 or higher recommended)
* **GUI Framework:** Java Swing & AWT (Abstract Window Toolkit)
* **Development Environment:** Visual Studio Code
* **Version Control:** Git & GitHub

<hr>
