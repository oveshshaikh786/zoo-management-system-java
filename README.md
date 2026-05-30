# Zoo Management System (Java)

A Java OOP project modelling a zoo with three animals — Tiger, Dolphin, and Penguin.
Includes a Swing desktop UI, a web version hosted on GitHub Pages, and a full suite of bug fixes applied to the original codebase.

**Live web version:** https://oveshshaikh786.github.io/zoo-management-system-java/

---

## Features

- Three animal types: Tiger, Dolphin, Penguin — each with unique properties and behaviours
- Abstract base class (`Animal`) with shared state and validation
- Interfaces: `Walk`, `Swim`, `Eat` — each animal implements what it can do
- Tiger implements `Serializable` for object persistence
- Swing desktop UI with per-animal forms, live stat cards, comparison table, and activity log
- Web version with dynamic per-animal themes (safari, ocean, arctic) that switch on tab click
- Input validation with `IllegalArgumentException` on all setters

---

## Project Structure

```
src/
  Animal.java       # Abstract base class — name, age, height, weight + validated setters
  Eat.java          # Interface — eatingFood(), eatingCompleted()
  Walk.java         # Interface — walking()
  Swim.java         # Interface — swimming()
  Tiger.java        # extends Animal, implements Walk, Serializable
  Dolphin.java      # extends Animal, implements Swim
  Penguin.java      # extends Animal, implements Walk, Swim — dual-mode movement
  ZooUI.java        # Swing desktop UI
index.html          # Self-contained web version (no build tools needed)
```

---

## Bugs Fixed

| # | File | Bug | Fix |
|---|------|-----|-----|
| 1 | `Penguin.java` | Missing space in walking() output | Added space before message string |
| 2 | `Tiger.java` | Redundant `implements Eat` (already inherited from Animal) | Removed duplicate |
| 3 | `Tiger/Dolphin/Penguin.java` | `toString()` omitted parent fields | Added `getNameOfAnimal()`, `getAge()`, `getHeight()`, `getWeight()` |
| 4 | `Animal.java` | Setters accepted negative values silently | Added guard clauses with `IllegalArgumentException` |
| 5 | `Eat/Walk/Swim.java` | Redundant `public` modifier on interface methods | Removed (interface methods are implicitly public) |
| 6 | `ZooUI.java` | Placeholder text parsed as number on Save | Added `v.equals(f.getToolTipText())` check in `parseInt`/`parseDouble` |

---

## OOP Concepts Demonstrated

- **Abstract class** — `Animal` holds shared state and forces `makeSound()` implementation via abstract method
- **Interfaces** — `Walk`, `Swim`, `Eat` define capability contracts independently of class identity
- **Interface inheritance** — `Animal implements Eat`, so all subclasses satisfy `Eat` automatically
- **Polymorphism** — Penguin calls `swimming()` or `walking()` at runtime based on `isSwimming` flag
- **Serialization** — `Tiger implements Serializable` for object persistence
- **Validate-before-assign** — all setters validate before writing to the field

---

## How to Run (Desktop UI)

**Requirements:** JDK 8 or higher

```bash
# Clone the repo
git clone https://github.com/oveshshaikh786/zoo-management-system-java.git
cd zoo-management-system-java

# Compile
javac src/Animal.java src/Eat.java src/Walk.java src/Swim.java \
      src/Tiger.java src/Dolphin.java src/Penguin.java src/ZooUI.java -d out

# Run
java -cp out ZooUI
```

---

## Web Version

Open `index.html` in any browser — no installation needed.

Or visit the live hosted version:
**https://oveshshaikh786.github.io/zoo-management-system-java/**

The web version features dynamic theming:
- **Tiger tab** → warm safari / amber theme
- **Dolphin tab** → deep ocean blue theme
- **Penguin tab** → arctic ice blue theme

---

## Technologies Used

- Java (JDK 8+)
- Java Swing (desktop UI)
- HTML / CSS / Vanilla JavaScript (web version)
- GitHub Pages (hosting)
