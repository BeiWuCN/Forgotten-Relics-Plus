# 更新日志

## 1.8.3 — 2026-12-06

### English

- Add support for **Botania Revived 3.0.1**; versions from **2.0.4** upwards remain accepted, as does **Botania 457-SNAPSHOT**.
- The adapter API used by the relics did not change in 3.0, so no gameplay code needed rework. Every renamed Botania item alias was re-checked against the 3.0.1 registry.
- The compile adapter and the default development runtime now use Botania Revived 3.0.1.
- Relics hold one item per slot again. A few carried relics could still be stacked to 64, which also multiplied their effect.

**Installation:** Install either Botania Revived 3.0.1 or Botania 457-SNAPSHOT, not both.

### 简体中文

- 支持 **Botania Revived 3.0.1**，同时继续兼容 **2.0.4** 及更高的 Revived 版本，以及 **Botania 457-SNAPSHOT**。
- 3.0 未改动遗物所用的适配器接口，因此玩法代码无需重写；已按 3.0.1 的物品注册表逐项复核全部 Botania 改名物品别名。
- 编译适配器与默认开发运行依赖更新至 Botania Revived 3.0.1。
- 遗物恢复为一格一个。此前少数「携带生效」遗物还能叠到 64 个，效果也会跟着叠加。

**安装说明：** Botania Revived 3.0.1 与 Botania 457-SNAPSHOT 二选一，不要同时安装。

## 1.8.2 — 2026-11-28

### English

- Add support for **Botania Revived 2.0.4**, while retaining compatibility with **Botania 457-SNAPSHOT**.
- Fix relic recipes, research and aspect data affected by renamed Revived items.
- Fix missing tall mystical flowers and shimmering mushrooms when loading a 457 world with Revived.
- Support **Thaumaturge 1.1.1**; the minimum required version remains **1.1.0**.

**Installation:** Install either Botania Revived or Botania 457-SNAPSHOT, not both.

### 简体中文

- 支持 **Botania Revived 2.0.4**，同时保留对 **Botania 457-SNAPSHOT** 的兼容。
- 修复 Revived 物品改名导致的遗物配方、研究和要素数据兼容问题。
- 修复使用 Revived 加载 457 存档时，高大的神秘花、微光蘑菇等方块丢失的问题。
- 兼容 **Thaumaturge 1.1.1**，最低要求仍为 **1.1.0**。

**安装说明：** Botania Revived 与 Botania 457-SNAPSHOT 二选一，不要同时安装。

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
