# Cobblemon Server Tools — Minecraft Mod

Cobblemon Server Tools is a lightweight Fabric mod for Minecraft that provides small server-side utilities for running a Cobblemon community server. It adds helpful in-game commands, a welcome message for joining players, and a decorative Server Token item, making it easy to greet players and point them toward server tips without requiring any configuration.

## Features

- `/cobblemonhelp` command that shows server tips and lists the available utility commands.
- `/hello` command that sends a simple greeting response.
- A welcome message shown to players when they join the server.
- A decorative Server Token item added to the Ingredients creative tab.

## Requirements

- Fabric Loader 0.16.9 or newer
- Fabric API
- Minecraft ~1.21.11
- Java 21 or newer
- Cobblemon is optional: this mod does not depend on or bundle Cobblemon, so install it separately if you want a Cobblemon server.

## Install

1. Install Fabric Loader for Minecraft 1.21.11 on your server (or client).
2. Download and install the matching Fabric API version into the `mods` folder.
3. Place the compiled `cobblemon_server_tools-1.0.0.jar` into the `mods` folder.
4. If you want a Cobblemon server, install the Cobblemon mod separately into the same `mods` folder.
5. Start the server and accept the Minecraft EULA if prompted.

## Use

1. Join the server (or log in on a single-player world with the mod installed).
2. On join, you will automatically receive the welcome message: "Welcome to the Cobblemon server! Use /cobblemonhelp for server tips."
3. Type `/cobblemonhelp` in chat to see server tips and the available utility commands.
4. Type `/hello` to receive the greeting response from the mod.
5. Open the creative inventory and check the Ingredients tab to find the Server Token item.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/f0ab70b4-a7f3-4c5f-b7f7-8b131d355e2b?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=f0ab70b4-a7f3-4c5f-b7f7-8b131d355e2b
