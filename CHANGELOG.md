# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html). Each version carries the targeted Minecraft version as build metadata, for example `1.0.0+26.3`.

## [Unreleased]

## [1.1.1+26.4] - 2026-12-15

### Changed

- Update to Minecraft 26.4.
- The tooltips of the multiplayer mode and of OneConfig mode warn that anti-cheat may set you back, kick you or ban you for using a client game mode, and that the mod does not try to bypass any anti-cheat.
- OneConfig mode's description is shorter, so its tooltip fits on small screens.

## [1.1.0+26.3] - 2026-11-26

### Added

- Mod icon.
- A **Client Game Mode Switcher Key** setting, on by default. When off, the mod ignores the switcher key, and F3 + F5 works as in vanilla.
- A configuration mode, the first button of the settings screen: **Disabled** turns client game modes off everywhere, **Custom** applies the settings on the screen, and **OneConfig** lets [OneConfig](https://modrinth.com/mod/oneconfig) manage the mod. OneConfig is optional; while it is installed and no mode is picked, OneConfig mode applies, and Custom mode otherwise.
- OneConfig mode: the mod's card in OneConfig turns client game modes on and off and is off by default; its page holds **Client Game Mode Switcher Key** and **Follow Server Changes**. There are no server rules in OneConfig: once on, client game modes apply in singleplayer and on every server, and OneConfig profiles keep different settings apart. The mod's own screen shows OneConfig's values greyed out and links to them.

### Changed

- The settings screen only holds the mode, **Client Game Mode Switcher Key**, **Follow Server Changes**, the multiplayer mode and the server list. Outside custom mode, the settings are greyed out and show the values that apply; in OneConfig mode, the multiplayer settings are hidden.
- A configuration file from 1.0.0 keeps its other settings and starts in Disabled mode if the mod was turned off.

### Removed

- The **Client Game Mode** on/off setting and the **Toggle gamemode** key binding; Disabled mode replaces them.
- The singleplayer and server defaults and the **Reset on World Exit** and **Reset on Game Exit** rules.

## [1.0.0+26.3] - 2026-11-17

### Added

- `/gamemode <mode> @c` sets a client game mode that only the client uses, whatever the player's permissions are. Choosing the server's game mode ends it. `/gamemode @c` shows the client and server game modes with clickable game modes.
- A client game mode switcher that looks and works like vanilla's F3 + F4 switcher, opened with F3 + F5. Its key is configurable, and F5 alone still changes the perspective.
- The client game mode changes the client's abilities, block breaking, interaction and HUD, and the local player's own game mode, for example spectator noclip. The server keeps the real game mode, and nothing is sent to it.
- A **Follow Server Changes** setting, on by default: when the server changes the player's game mode, the client game mode ends. Respawning or changing dimension in the same game mode keeps it.
- A state for the whole mod, on by default, with a **Toggle gamemode** key binding (unbound by default), singleplayer and server defaults, and reset rules.
- Multiplayer rules: client game modes are disabled on multiplayer servers by default; a whitelist or blacklist mode with a server list allows them on chosen servers.
- A configuration screen built from vanilla widgets, opened with an **Open gamemode Settings** key binding (unbound by default) or through Mod Menu.
- English and Simplified Chinese translations.
