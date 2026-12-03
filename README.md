# OmniPanel F6 Shortcut

A client-side Fabric keybind for Minecraft Java 26.3 that sends the existing `/panel` command to a Paper server running OmniPanel.

## What this does
- Press **F6** in-game to send `/panel`.
- Uses the server's existing OmniPanel plugin and permission checks.
- Adds a configurable keybind under **Options → Controls → Key Binds → OmniPanel Shortcut**.

## Requirements
- Minecraft Java Edition 26.3
- Fabric Loader and Fabric API for Minecraft 26.3
- Permission to use `/panel` on the Paper server

## Build
The GitHub Actions workflow builds the mod with Java 25. Push to `main` or run **Actions → Build OmniPanel F6 Shortcut → Run workflow**. Download the `OmniPanel-F6-Shortcut-Minecraft-26.3` artifact from the completed run.

Put the resulting `.jar` in the Minecraft **client's** `mods` folder. Do not put this shortcut mod in the Paper server's `plugins` folder; the existing OmniPanel Paper plugin remains on the server.

## Notes
F6 sends `/panel`; it does not grant permissions or bypass server checks. Whether the panel closes on a second press depends on OmniPanel's own behavior.
