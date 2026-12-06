# Pokémon-Style RPG (Grade 11 Final Project)

A top-down, Pokémon-inspired adventure game written in Java with JavaFX. My friend [razriel](https://github.com/razriel) and I built it as our Grade 11 computer science final project in January 2025. It's about 4,000 lines of Java.

The game isn't finished. We aimed big, and the core systems below all work.

## Features

- **Free-roam overworld:** move around a tile-based map with WASD or the arrow keys, travelling between a village, a Pokécentre and routes.
- **Random encounters:** walking through grass can trigger a wild Pokémon battle.
- **Catching:** catch wild Pokémon, with a chance of failure on each try.
- **Party and storage:** a 6-slot party bag and a 24-slot storage box. You can swap Pokémon within the bag, within the box, or between the two.
- **13 Pokémon:** including the Bulbasaur, Charmander and Squirtle evolution lines, each with health, level and EXP.
- **Object-oriented design:** a base `PokemonClass` with a subclass for each Pokémon, plus shared helpers for catching, swapping and copying.

## Planned but not finished

- Evolutions
- Dialogue
- A full Pokécentre and more catchable Pokémon

## How to run it

You need a **JDK (11 or newer)** and the **JavaFX SDK**.

1. Open the project in **IntelliJ IDEA** and add the JavaFX SDK as a library.
2. Run `src/Pokemoney.java`, which is the main game.
3. Move with **WASD** or the **arrow keys**.

## Project layout

| File | What it does |
|---|---|
| `src/Pokemoney.java` | The main game: maps, movement, encounters, battles, bag and box screens |
| `src/PokemonTestFile.java` | `PokemonClass`, its Pokémon subclasses, and the catch and swap logic |
| `src/images/` | Map and Pokémon sprites |
| Other files | Early prototypes and graphics tests |

## Credits

Built by **Austin Chapin** ([maybeleaf](https://github.com/maybeleaf)) and [razriel](https://github.com/razriel).

Pokémon names and characters belong to Nintendo, Game Freak and The Pokémon Company. This is a non-commercial student project.
