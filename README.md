# Zindan Savasları

A turn-based dungeon combat game written in Java. Features two game modes: a GUI-based battle screen and a dialog-based adventure mode.

## Features

- Two game modes: GUI battle screen and dialog-based adventure
- 3 heroes — if one dies, the next one enters the fight
- Combat system with random damage calculation
- Flee option (costs 5 HP)
- Rest option in GUI mode (+5 HP, monster attacks back)
- Monster death and hero death detection
- HP bars with progress indicators (GUI mode)
- Combat log panel (GUI mode)
- Hero entry animation (GUI mode)

## Files

| File | Description |
|---|---|
| `OyunEkrani.java` | GUI battle screen, main entry point for visual mode |
| `Game.java` | Dialog-based adventure mode, main entry point |
| `Kahraman.java` | Hero class — combat, flee, walk, death logic |
| `Canavar.java` | Monster class — HP, attack, death logic |
| `Hareket.java` | Interface — defines movement/combat methods |

## How to Run

**GUI Mode:**
```bash
javac OyunEkrani.java
java OyunEkrani
```

**Dialog Mode:**
```bash
javac Game.java
java Game
```

> Note: Place `Kahraman.jpg`, `Gaston.jpg`, `Kedi.jpg` and `Canavar.jpg` in the resources folder for images to load in GUI mode.

## Gameplay

**GUI Mode**
- Click **SALDIR!** to attack the monster
- Click **PAS GEÇ (+5 CAN)** to rest and recover HP — monster gets a free attack
- Game ends when either the monster or all 3 heroes die

**Dialog Mode**
- Each hero walks and encounters a monster
- Choose **1** to fight or **2** to flee
- Fighting deals random damage to both sides
- Fleeing costs 5 HP
- When a hero dies, the next one takes over
- Game ends when all 3 heroes are dead

## Technical Details

| Detail | Value |
|---|---|
| Language | Java |
| UI | Swing (JFrame, JOptionPane) |
| Damage calculation | `Math.random()` |
| Hero count | 3 |
| Dependencies | None (standard Java library only) |
