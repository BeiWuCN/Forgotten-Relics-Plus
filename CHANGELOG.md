# 更新日志

## 1.8.2 — 2026-11-28

### English

#### Compatibility

- Add support for **Botania Revived 2.0.4**, while retaining compatibility with the existing **Botania 457-SNAPSHOT** build. Install either distribution; both use the `botania` mod ID and cannot be installed together. The loader reports a missing dependency when neither is installed.
- Select the matching Botania adapter for sounds, spell particles, Babylon weapon models, Gaia Guardian detection, Terror Crown brainwashing and mana-powered repairs.
- Map renamed Revived items to the identifiers used by existing relic recipes, research and aspect data. Map renamed blocks as well, fixing missing tall mystical flowers and shimmering mushrooms when loading a 457 world with Revived.
- Only load Diluted Ender Essence aspect data when that item exists, since Revived does not provide it.
- Verify compatibility with the **CurseForge Thaumaturge 1.1.1 release for Minecraft 1.21.1 / NeoForge**. Update the development dependency to 1.1.1; the minimum supported Thaumaturge version remains **1.1.0**.
- Update installation instructions and the CurseForge dependency relationship. Revived is listed as optional on CurseForge to allow existing 457 installations; one supported Botania distribution is still required in game.

#### Validation

- Build, 49 unit tests, resource validation and unchanged datagen output passed.
- Both Botania distributions passed 15 game tests, including relic recipe loading and Botania compatibility checks.
- Entered a copy of an existing world with Revived and Thaumaturge 1.1.1; JEI initialization completed. Verified loading of the research-note and taint-fog hooks.

#### Upgrade notes

- Recommended: **Botania Revived 2.0.4**. Existing **Botania 457-SNAPSHOT** users may continue using it. Do not install both.
- Tested with **Thaumaturge 1.1.1**, **JEI 19.64.0.455** and **Mezz Config 0.6.3**.
- Minecraft remains **1.21.1**, with **NeoForge 21.1.248+** and **Java 21**.
- Back up your world before switching Botania distributions. This update maps the renamed items and blocks used by this project; it does not guarantee migration of every Botania feature or third-party addon.

### 简体中文

#### 兼容性更新

- 支持 **Botania Revived 2.0.4**，同时保留对原有 **Botania 457-SNAPSHOT** 的兼容。两种版本任选其一；两者共用 `botania` 模组 ID，不能同时安装。两者都未安装时，加载器会提示缺少前置。
- 根据已安装版本选择对应适配器，兼容音效、法术粒子、巴比伦武器模型、盖亚守护者识别，以及恐惧王冠的洗脑与魔力修复功能。
- 为 Revived 中改名的物品补充旧 ID 映射，保留遗物配方、研究和要素数据；同时补充方块映射，修复使用 Revived 加载 457 存档时，高大的神秘花和微光蘑菇等改名方块丢失的问题。
- 稀释末影精华的要素数据改为仅在该物品存在时加载，兼容未提供该物品的 Revived。
- 验证与 **CurseForge 上 Minecraft 1.21.1 / NeoForge 的 Thaumaturge 1.1.1 正式版**兼容。开发依赖更新至 1.1.1，最低运行要求仍为 **Thaumaturge 1.1.0**。
- 更新安装说明和 CurseForge 依赖关系。为了允许继续使用 457，Revived 在 CF 上列为可选关系；游戏运行时仍必须安装受支持的 Botania 版本之一。

#### 验证

- 构建、49 项单元测试、资源检查和数据生成通过，生成资源无变化。
- 两种 Botania 环境各通过 15 项游戏测试，覆盖遗物配方加载及 Botania 兼容接口。
- 使用 Revived 与 Thaumaturge 1.1.1 进入已有存档的副本，完成 JEI 初始化，并确认研究笔记、腐化迷雾相关注入正常加载。

#### 升级提示

- 推荐使用 **Botania Revived 2.0.4**；已有 **Botania 457-SNAPSHOT** 的玩家可以继续使用。不要同时安装两者。
- 本次验证使用 **Thaumaturge 1.1.1**、**JEI 19.64.0.455** 和 **Mezz Config 0.6.3**。
- Minecraft 版本仍为 **1.21.1**，使用 **NeoForge 21.1.248+** 和 **Java 21**。
- 切换 Botania 分支前请备份存档。本次映射覆盖本项目涉及的改名物品和方块，不代表所有 Botania 功能及第三方附属均可无损迁移。

## 1.8.1 — 2026-11-09

### 兼容性
- NeoForge 最低版本从 21.1.250 降到 **21.1.248**，与 Thaumic Energistics: CE 2.7.5.3 的 NeoForge 下限保持一致。
- 无功能性改动。

## 1.8.0 — 2026-11-05

### 兼容性更新

- 适配 Minecraft 1.21.1 / NeoForge 的 Thaumaturge 1.1.0，最低前置版本由 1.0.2 提升至 **1.1.0**。
- 将遗物、典籍和武器的耗能调用迁移至新版 `spendVis` 接口。
- 将欧米伽之核的充能迁移至新版 `addVis` 接口，将奥术秘宝的灵气充能迁移至新版 `drawFromAura` 接口。
- 验证新版上游下复杂度 2～8 的研究笔记、研究解锁与注魔配方兼容性。

- 将可选 JEI 依赖更新至 **19.64.0.455**，修复与 Thaumaturge 1.1.0 同用时进入世界崩溃的问题，并添加旧版 JEI 的加载前版本检查。

### 开发与验证

- 更新依赖锁定清单及安装说明，支持自动下载并校验 Thaumaturge 1.1.0 正式发布包。
- 通过 49 项单元测试、13 项游戏内测试，以及研究笔记、配方、资源和客户端启动、进入存档及 JEI 初始化验证。

### 升级提示

- 请同时将 Thaumaturge 更新至 **1.1.0 或更高版本**。
- 如安装 JEI，请一并更新至 **19.64.0.455 或更高版本**，并安装其所需的 **Mezz Config 0.6.3+（低于 1.0.0）**。
- Minecraft 版本仍为 **1.21.1**，使用 **NeoForge 21.1.250+** 和 **Java 21**。
