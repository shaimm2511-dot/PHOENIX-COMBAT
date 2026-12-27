# PHOENIX COMBAT

A Forge 1.16.5 martial-arts-inspired combat mod foundation.

## Requirements
- Minecraft Java Edition 1.16.5
- Minecraft Forge 1.16.5 (36.2.39)
- Java 8 for local development/building

## Controls
| Key | Action |
|---|---|
| J | Light strike / combo |
| K | Heavy strike |
| L | Dodge |
| B | Toggle guard |

Keys can be changed in **Options → Controls**.

## Build with GitHub Actions
1. Create a GitHub repository.
2. Upload the contents of this project (keep the `.github` folder).
3. Open the **Actions** tab.
4. Run **Build PHOENIX COMBAT**, or push a commit.
5. Open the completed workflow run.
6. Download the `phoenix-combat-1.16.5` artifact.
7. Extract it and place the JAR in your Minecraft `mods` folder.

## Build locally
Install a Java 8 JDK and Gradle 7.3.3, then run:

```bash
gradle build
```

The mod JAR is created in `build/libs/`.

## Current scope
This is the first playable foundation: server-authoritative attacks, simple forward hit detection, combo damage scaling, a short evasive buff, and a toggle guard. It does not yet include custom player-model animations, cinematic finishers, or a full animation framework. Those are planned for later versions.

## Multiplayer note
Install the mod on both the client and server. The server validates and applies combat actions.
