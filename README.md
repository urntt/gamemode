# gamemode

## English

English | [中文](#中文)

A client-side Fabric mod for Minecraft: Java Edition that lets you change your game mode on your client without asking the server.

`/gamemode <mode> @c` and the client game mode switcher (F3 + F5) change only the game mode your client uses, whatever your permissions are. Fly around in client creative, look through walls in client spectator, then switch back, while the server keeps your real game mode.

## Warning

**This mod is disabled in multiplayer by default. To use it in multiplayer, change the multiplayer mode in its settings, or, with OneConfig installed, turn the mod on in OneConfig, which then applies it on every server.**

A client game mode is not a server game mode. The mod changes the game mode your client uses and nothing else. The server, including the integrated server of a singleplayer world, keeps your real game mode and checks everything your client does. This mod does not try to bypass any check or anti-cheat.

### Multiplayer

- Servers that run anti-cheat systems may detect what your client does in a client game mode, such as flying or moving through blocks. In some multiplayer modes and on some servers, this can get you set back, kicked, or banned.
- Using the mod may break a server's rules. Check each server's rules before you enable it there. Use it in multiplayer at your own risk.
- Vanilla servers with `allow-flight` turned off kick players who fly for a few seconds. Flying in client creative or client spectator on such a server gets you kicked with "Flying is not enabled on this server".

### What the server still decides

- Moving through blocks in client spectator works only on your client. The server keeps your player out of the blocks and sets you back.
- Breaking blocks instantly and taking items from the creative inventory in client creative happen only on your client. The server corrects them, usually at once: the blocks come back and the items disappear. Placing blocks works as in your real game mode.
- You still take damage, get hungry and can die as in your real game mode. The client shows creative's or spectator's HUD, so you may not see your health.
- Other players see your real game mode, and so does the player list.

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) and [Fabric API](https://modrinth.com/mod/fabric-api).
2. Download the jar from this repository's [Releases](https://github.com/urntt/gamemode/releases) page. Each release supports a single Minecraft version, shown after the `+` in its version number. For example, `1.0.0+26.3` is for Minecraft 26.3.
3. Put the jar into your `.minecraft/mods` folder.

[Mod Menu](https://modrinth.com/mod/modmenu) and [OneConfig](https://modrinth.com/mod/oneconfig) are optional. Mod Menu opens the mod's configuration screen from its mod list. With OneConfig installed, you can also manage the settings in OneConfig (see [Settings](#settings)).

## Usage

Without OneConfig, the mod is on by default in singleplayer and disabled on multiplayer servers. With OneConfig installed, OneConfig manages it, and it is off until you turn it on there (see [Settings](#settings)). While a client game mode is active, the client uses it; otherwise the client uses the server's game mode, as in vanilla.

### Commands

`@c` stands for "client": the command runs on your client and never reaches the server. Every other `/gamemode` command, such as `/gamemode creative` or `/gamemode creative @s`, is sent to the server as usual.

| Command | Effect |
| --- | --- |
| `/gamemode <mode> @c` | Uses `survival`, `creative`, `adventure` or `spectator` as your client game mode. Choosing the server's game mode ends the client game mode. |
| `/gamemode @c` | Shows your client and server game modes, with clickable game modes. It changes nothing and works everywhere, even where client game modes are disabled. |

### Client game mode switcher

Hold F3 and press F5 to open the client game mode switcher. It looks and works like vanilla's game mode switcher (F3 + F4): press F5 again to select the next game mode, or point at one with the mouse, and release F3 to switch. The selected game mode shows whether choosing it sets a client game mode or returns to the server's game mode.

F5 alone still changes the camera perspective, and F3 + F4 is still vanilla's switcher, which needs permission and changes your real game mode. To use F3 + F5 as in vanilla, turn off **Client Game Mode Switcher Key** in the settings.

### When the client game mode ends

A client game mode lasts until you choose the server's game mode again, and it is never saved. It also ends when:

- the server changes your game mode, while **Follow Server Changes** is on (the default). The chat tells you. Respawning or changing dimension in the same game mode does not end it.
- you switch to Disabled mode, turn off the mod's card in OneConfig mode, or the multiplayer settings of custom mode rule out the server.
- you leave the world or the server.

### Key bindings

The key bindings are under **gamemode** in **Options → Controls → Key Binds**:

- **Client Game Mode Switcher (with F3)**, F5 by default, opens the switcher while the debug modifier key (F3) is held.
- **Open gamemode Settings**, unbound by default, opens the configuration screen. With Mod Menu installed, you can also open it from the mod list.

### Settings

Open the settings screen from Mod Menu, or bind the **Open gamemode Settings** key. The button at the top of the screen selects the mode:

| Mode | Effect |
| --- | --- |
| Disabled | Client game modes are turned off everywhere, and your client always uses the server's game mode. |
| Custom (default without OneConfig) | The settings on this screen apply. |
| OneConfig (default with OneConfig) | OneConfig manages the mod. Only offered when OneConfig is installed. |

Until you pick a mode, OneConfig mode applies while OneConfig is installed, and Custom mode otherwise. If you pick OneConfig mode and later remove OneConfig, the custom settings apply until you pick another mode.

In custom mode, these settings apply:

| Setting | Default | Meaning |
| --- | --- | --- |
| Client Game Mode Switcher Key | On | Whether the **Client Game Mode Switcher (with F3)** key opens the switcher. When off, the mod ignores the key, and F3 + F5 changes the perspective as in vanilla. |
| Follow Server Changes | On | When the server changes your game mode, the client game mode ends and you use the server's new game mode. When off, the client game mode stays. |
| Multiplayer Mode | Disabled | **Disabled**: never allows client game modes on servers. **Whitelist**: allows them only on servers in the server list. **Blacklist**: allows them on all servers except those in the server list. |
| Server List | Empty | The addresses the whitelist and blacklist modes use. |

In OneConfig mode, the mod's card in OneConfig turns client game modes on and off; it is **off by default**. The mod's page in OneConfig holds **Client Game Mode Switcher Key** and **Follow Server Changes**, with the same defaults as above. There is no multiplayer mode or server list: once the card is on, client game modes apply in singleplayer and on every server. To use different settings on some servers, keep them in different OneConfig profiles and switch profiles. This screen shows OneConfig's values greyed out and links to them with **Open in OneConfig**.

The custom settings are saved to `config/gamemode.json` as soon as you change them; OneConfig keeps its own (`gamemode-oneconfig.json`) with each profile. A configuration file from version 1.0.0, which had an on/off state instead of modes, keeps its other settings and starts in Disabled mode if the mod was off.

The multiplayer mode is a hard limit: on a server it rules out, the client always uses the server's game mode, and the commands and the switcher only report that client game modes are disabled there. Joining another player's LAN world or a Realm counts as multiplayer.

Server list entries are compared with the address you connect to, ignoring upper and lower case. An entry without a port, such as `mc.example.com`, matches the server on any port, while an entry with a port, such as `mc.example.com:25566`, matches only that port. The server list screen marks invalid addresses in red and does not save until they are fixed or removed.

## Development

Building requires the JDK version set by `java_version` in `gradle.properties`.

Build the mod:

```bash
./gradlew build
```

The jar is written to `build/libs/`.

Run the client game tests, which start Minecraft and check what each client game mode changes on the client while the server keeps the real one, the commands and their suggestions in the chat, the switcher, the server-change rule, the configuration modes and screens, that every tooltip of the configuration screen fits in the smallest window, the key bindings, and the multiplayer rules on a local dedicated server:

```bash
./gradlew runClientGameTest
```

The game tests need a display. On a headless Linux machine, run them under Xvfb. Xvfb offers no sRGB-capable OpenGL visuals, so install Mesa's Vulkan driver (`mesa-vulkan-drivers` on Ubuntu) for the game to fall back to. It renders on the CPU, which the game only accepts when the system property `renderpearl.vulkan.allowcpudevice` is set; `build.gradle` sets it for the game test run only:

```bash
xvfb-run -a -s "-screen 0 1920x1080x24" ./gradlew runClientGameTest
```

Screenshots taken by the tests are saved to `build/run/clientGameTest/screenshots/`.

By default, the development client and the tests run without OneConfig. Add `-PoneConfigRuntime=true` to run them with OneConfig installed, which offers the OneConfig mode, and the tests check it too:

```bash
./gradlew runClientGameTest -PoneConfigRuntime=true
```

The multiplayer tests start a local dedicated server, so the test setup in `build.gradle` accepts the [Minecraft EULA](https://aka.ms/MinecraftEULA) for that test server.

## License

[MIT](LICENSE)

## 中文

[English](#english) | 中文

一个适用于 Minecraft: Java Edition 的客户端 Fabric 模组，无需征得服务器同意，就能在客户端更改你的游戏模式。

`/gamemode <mode> @c` 和客户端游戏模式切换器（F3 + F5）只会更改客户端使用的游戏模式，不受你的权限限制。你可以在客户端创造模式下四处飞行，在客户端旁观模式下透视墙壁，然后再切换回来，而服务器始终保留你真实的游戏模式。

## 警告

**该模组在多人游戏下默认禁用。如需在多人游戏中使用，请在设置中更改多人模式；如果安装了 OneConfig，也可以在 OneConfig 中开启模组，开启后它会在所有服务器上生效。**

客户端游戏模式不是服务器游戏模式。该模组只会更改客户端使用的游戏模式，不会改变其他任何东西。服务器（包括单人世界的内置服务器）会保留你真实的游戏模式，并检查你的客户端的一切行为。此模组不会尝试绕过任何检查或反作弊系统。

### 多人游戏

- 运行反作弊系统的服务器可能会检测到你的客户端在客户端游戏模式下的行为，例如飞行或穿过方块。在某些多人模式下和某些服务器上，这可能导致你的移动被拉回、踢出或封禁。
- 使用该模组可能违反服务器规则。在服务器上启用前，请先查看该服务器的规则。在多人游戏中使用需自行承担风险。
- 关闭了 `allow-flight` 的原版服务器会踢出飞行了几秒的玩家。在这类服务器上以客户端创造或客户端旁观模式飞行，会被踢出并显示“Flying is not enabled on this server”。

### 服务器仍然决定的事

- 在客户端旁观模式下穿过方块只在你的客户端上有效。服务器会让你的玩家留在方块之外，并把你拉回。
- 在客户端创造模式下瞬间破坏方块和从创造模式物品栏中拿取物品都只发生在你的客户端上。服务器会纠正它们，而且通常是立即纠正：方块会恢复，物品会消失。放置方块则和在你真实的游戏模式下一样。
- 你仍然会像在真实的游戏模式下一样受到伤害、感到饥饿，甚至死亡。客户端显示的是创造模式或旁观模式的 HUD，因此你可能看不到自己的生命值。
- 其他玩家看到的是你真实的游戏模式，玩家列表中显示的也是如此。

## 安装

1. 安装 [Fabric Loader](https://fabricmc.net/use/) 和 [Fabric API](https://modrinth.com/mod/fabric-api)。
2. 从仓库的[发布页](https://github.com/urntt/gamemode/releases)下载模组。每个模组版本都支持一个特定的 Minecraft 版本（模组版本号中加号后面那部分就对应这个版本的模组支持的 Minecraft 版本，比如模组版本 `1.0.0+26.3` 对应 Minecraft 26.3）。
3. 将下载的模组 jar 放进 `.minecraft/mods` 文件夹。

可选安装 [Mod Menu](https://modrinth.com/mod/modmenu) 和 [OneConfig](https://modrinth.com/mod/oneconfig)。安装 Mod Menu 后，该模组的配置界面可以从它的模组列表中打开。安装 OneConfig 后，也可以在 OneConfig 中管理设置（详见[设置](#设置)）。

## 使用

未安装 OneConfig 时，模组默认在单人游戏中开启，在多人游戏服务器上禁用。安装 OneConfig 后，模组由 OneConfig 管理，在你于 OneConfig 中开启之前保持关闭（详见[设置](#设置)）。客户端游戏模式生效时，客户端会使用它；否则客户端会像原版一样使用服务器的游戏模式。

### 命令

`@c` 代表“客户端”（client）：命令在你的客户端上运行，永远不会发送到服务器。其他所有 `/gamemode` 命令，例如 `/gamemode creative` 或 `/gamemode creative @s`，都会照常发送到服务器。

| 命令 | 效果 |
| --- | --- |
| `/gamemode <mode> @c` | 将 `survival`、`creative`、`adventure` 或 `spectator` 用作你的客户端游戏模式。选择服务器的游戏模式会结束客户端游戏模式。 |
| `/gamemode @c` | 显示你的客户端游戏模式和服务器游戏模式，其中的游戏模式可以点击。它不会更改任何东西，并且在任何地方都能使用，即使在禁用了客户端游戏模式的地方也是如此。 |

### 客户端游戏模式切换器

按住 F3 并按 F5 即可打开客户端游戏模式切换器。它的外观和用法都和原版的游戏模式切换器（F3 + F4）一样：再次按 F5 选择下一个游戏模式，或者用鼠标指向某个游戏模式，然后松开 F3 进行切换。选中的游戏模式会显示选择它是会设置客户端游戏模式，还是会恢复为服务器的游戏模式。

单独按 F5 仍会切换视角，F3 + F4 也仍是原版的切换器，它需要权限，并且会更改你真实的游戏模式。如需像原版一样使用 F3 + F5，请在设置中关闭**启用切换客户端游戏模式快捷键**。

### 客户端游戏模式何时结束

客户端游戏模式会一直持续到你重新选择服务器的游戏模式为止，并且永远不会被保存。在以下情况下，它也会结束：

- 在开启**以服务器更改为准**（默认开启）时，服务器更改了你的游戏模式。聊天栏会提示你。在同一游戏模式下重生或切换维度不会结束客户端游戏模式。
- 你切换到了未生效模式，在 OneConfig 模式下关闭了该模组的卡片，或者自定义模式的多人游戏设置排除了当前服务器。
- 你离开了世界或服务器。

### 按键绑定

按键绑定位于**选项 → 按键控制 → 按键绑定**中的 **gamemode** 分类下：

- **切换客户端游戏模式（配合 F3）**，默认为 F5，会在按住调试修饰键（F3）时打开切换器。
- **打开 gamemode 设置**，默认未绑定，会打开配置界面。若安装了 Mod Menu，也可以从模组列表打开配置界面。

### 设置

可以从 Mod Menu 打开设置界面，也可以绑定**打开 gamemode 设置**快捷键来打开。界面顶部的按钮用于选择模式：

| 模式 | 效果 |
| --- | --- |
| 未生效 | 客户端游戏模式在所有地方都关闭，客户端始终使用服务器的游戏模式。 |
| 自定义（未安装 OneConfig 时的默认模式） | 使用此界面上的设置。 |
| OneConfig（安装了 OneConfig 时的默认模式） | 由 OneConfig 管理模组。只有安装了 OneConfig 后才能选择此模式。 |

在手动选择模式之前，如果安装了 OneConfig，则使用 OneConfig 模式，否则使用自定义模式。如果选择了 OneConfig 模式，但随后卸载了 OneConfig，那么在选择其他模式之前会使用自定义设置。

在自定义模式下，以下设置生效：

| 设置 | 默认值 | 说明 |
| --- | --- | --- |
| 启用切换客户端游戏模式快捷键 | 开启 | **切换客户端游戏模式（配合 F3）** 快捷键是否打开切换器。关闭后，模组会忽略该快捷键，F3 + F5 会像原版一样切换视角。 |
| 以服务器更改为准 | 开启 | 服务器更改你的游戏模式时，结束客户端游戏模式并使用服务器的新游戏模式。关闭后，客户端游戏模式保持不变。 |
| 多人模式 | 全部禁用 | **全部禁用**：在所有服务器上都不允许客户端游戏模式。**白名单**：只在服务器列表中的服务器上允许客户端游戏模式。**黑名单**：在服务器列表以外的服务器上允许客户端游戏模式。 |
| 服务器列表 | 空 | 白名单和黑名单模式使用的服务器地址。 |

在 OneConfig 模式下，通过 OneConfig 中该模组卡片上的开关开启或关闭客户端游戏模式，**默认关闭**。OneConfig 中该模组的页面包含**启用切换客户端游戏模式快捷键**和**以服务器更改为准**两个设置，默认值与上表相同。该模式下没有多人模式或服务器列表：卡片开启后，客户端游戏模式会在单人游戏和所有服务器上生效。如需在部分服务器上使用不同的设置，请把它们保存在不同的 OneConfig profile 中，并切换 profile。模组自身的配置界面会以灰色显示 OneConfig 中的值，并可以通过**在 OneConfig 中打开**跳转到这些设置。

自定义设置在修改后会立即保存到 `config/gamemode.json`；OneConfig 会随每个 profile 保存自己的配置文件（`gamemode-oneconfig.json`）。1.0.0 版本的配置文件使用开关状态而不是模式，读取时会保留其中的其他设置；如果当时模组处于关闭状态，则会以未生效模式启动。

多人模式是一个强限制：在被它排除的服务器上，客户端始终使用服务器的游戏模式，命令和切换器也只会提示客户端游戏模式在此处已禁用。加入其他玩家开放的局域网世界或 Realm 也视为多人游戏。

服务器列表中的条目会与实际连接的服务器地址进行比较，不区分大小写。不带端口的条目（例如 `mc.example.com`）会匹配该服务器的所有端口，而带端口的条目（例如 `mc.example.com:25566`）只会匹配指定端口。服务器列表界面会以红色标记无效地址，在修正或删除这些地址之前无法保存。

## 开发

构建模组需要使用 `gradle.properties` 中 `java_version` 指定的 JDK 版本。

构建模组：

```bash
./gradlew build
```

生成的 jar 文件位于 `build/libs/`。

运行客户端游戏测试。测试会启动 Minecraft，检查在服务器保留真实游戏模式的情况下每种客户端游戏模式在客户端上改变了什么、聊天栏中的命令及其补全建议、切换器、服务器更改规则、配置模式和配置界面、配置界面上的每个提示框能否在最小的窗口中完整显示、按键绑定，以及本地专用服务器上的多人游戏规则：

```bash
./gradlew runClientGameTest
```

游戏测试需要图形显示环境。在无图形界面的 Linux 机器上，需要通过 Xvfb 运行测试。由于 Xvfb 不提供支持 sRGB 的 OpenGL 图形配置，因此需要安装 Mesa 的 Vulkan 驱动（Ubuntu 上的软件包为 `mesa-vulkan-drivers`），供游戏回退使用。该驱动使用 CPU 进行渲染，而只有设置了系统属性 `renderpearl.vulkan.allowcpudevice` 时，游戏才会接受这类设备；`build.gradle` 只在运行游戏测试时设置该属性：

```bash
xvfb-run -a -s "-screen 0 1920x1080x24" ./gradlew runClientGameTest
```

测试生成的截图保存在 `build/run/clientGameTest/screenshots/`。

默认情况下，开发客户端和测试都在未安装 OneConfig 的情况下运行。添加 `-PoneConfigRuntime=true` 可以在安装了 OneConfig 的情况下运行它们，这时可以选择 OneConfig 模式，测试也会检查该模式：

```bash
./gradlew runClientGameTest -PoneConfigRuntime=true
```

多人游戏测试会启动本地专用服务器，因此 `build.gradle` 中的测试配置会为该测试服务器接受 [Minecraft EULA](https://aka.ms/MinecraftEULA)。

## 许可证

[MIT](LICENSE)
