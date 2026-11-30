## Overview

**Nomekop** is a turn-based RPG in Java inspired by the tactical depth of Pokémon, built around a clean, modular architecture without heavy enterprise frameworks.

The core gameplay focuses on tactical decisions each turn:
- **Type matchups:** effectiveness multipliers (`2.0x`, `1.0x`, `0.5x`, and immunities) that reward reading the opponent and switching smartly.
- **Moves with trade-offs:** power, accuracy, limited PP, and supporting or status effects rather than flat damage.
- **Team & turn management:** building a party of creatures, switching under pressure, and resolving turns based on speed and priorities.
- **Progression & rivals:** facing different opponents and teams with distinct playstyles.

## Project Structure

- `src/main/java/com/franelo/nomekop/model/`: Game entities and data (`Tipo`, `Movimiento`, `Criatura`, `Equipo`).
- `src/main/java/com/franelo/nomekop/combat/`: Turn-based combat engine, turn order, damage calculation, and status effects.
- `src/main/java/com/franelo/nomekop/ui/`: User interface, menus, and console input/output.
- `src/main/java/com/franelo/nomekop/Main.java`: Application entry point.
- `src/main/resources/`: Non-Java resources (data files, configurations, or static text).
- `src/test/java/com/franelo/nomekop/`: Unit tests with JUnit.
- `.vscode/`: Editor-specific configuration for the project.
- `pom.xml`, `.gitignore`, and `README.md`: Maven build configuration, Git ignore rules, and documentation.