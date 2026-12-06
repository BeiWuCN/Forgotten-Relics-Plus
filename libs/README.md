# 锁定依赖

`dependencies.lock.json` 是构建依赖的唯一清单，记录文件名、SHA-256、下载地址、Gradle 配置和可选性。构建不再扫描并引入目录中的所有 jar。

| 依赖 | 版本 | 用途 |
| --- | --- | --- |
| Thaumaturge | 1.1.1，CurseForge 正式发布包 | 编译与运行必需 |
| Lithostitched | 1.8.0，NeoForge 21.1 | Thaumaturge 运行依赖 |
| Botania Revived | 3.0.1，公开发布包 | 编译适配器，默认开发运行依赖 |
| Botania | 457，本地现有构件 | 仅编译旧版适配器，开发运行可切换 |
| Curios | 9.5.1+1.21.1 | 编译与运行必需 |
| TerraBlender | 4.1.0.8 | 可选开发依赖，新版 Thaumaturge 已不再要求 |
| Patchouli | 93 | Botania 运行依赖 |
| JEI | 19.64.0.455 | 可选开发依赖，与 Thaumaturge 1.1.0 的 JEI 注入匹配 |
| Mezz Config | 0.6.3 | 新版 JEI 的运行依赖 |
| Jade | 见锁定清单 | 可选开发环境，仅加入运行类路径 |
| Modern UI | 3.13.0.1，Minecraft 1.21.1 NeoForge | 可选开发环境，用于客户端界面与字体渲染 |

Thaumaturge 使用 CurseForge 的 Minecraft 1.21.1 / NeoForge 1.1.1 正式发布包（文件 ID 9815157），锁定文件名为 `thaumaturge-1.21.1-NeoForge-1.1.1.jar`，SHA-256 为 `52587fe1f024a6af874174ff8a9c10d4b7c15328584eaa643c288fd3914d63df`，可由依赖脚本自动下载。开发环境使用 1.1.1，最低运行要求仍为 Thaumaturge 1.1.0；充能 API 和研究笔记注入保持兼容。

本地光影开发环境使用 Iris 1.8.14-beta.1 与 Sodium 0.8.13，放在 `run/mods`；Iris 1.8.12 与 Sodium 0.6.13 的组合不兼容新版 Thaumaturge。这两项不是本模组的必需依赖。

在项目根目录执行 `pwsh -File scripts/setup-dependencies.ps1 -Source "前置 jar 所在目录"`。可用的公开地址会自动下载；本地构建构件需要从指定目录提供，或设置 `DEPS_BASE_URL` 为存放这些文件的下载目录。添加 `-Optional` 可同时安装可选依赖。

脚本与 Gradle 都会验证文件哈希。替换依赖时需要审核并更新锁定清单；核心前置的重复版本会阻止构建。jar 本身不入库。

GitHub Actions 使用仓库 secret `DEPS_BASE_URL` 获取无公开下载地址的文件。该地址应提供锁定清单中的原文件，CI 不会上传或重新发布依赖 jar。

## Botania 双版本兼容

玩家安装 Botania Revived 2.0.4 至 3.x 中任意一个版本（推荐 3.0.1）或原来的 Botania 457-SNAPSHOT 即可。两者共用 `botania` 模组 ID，不能同时安装。加载器仅在没有任何一种时报告缺少 `botania` 前置；不兼容的旧版本会单独报告版本要求。

Revived 3.0 没有改动遗物适配器所用的接口，编译目标定为 3.0.1，模组声明的版本范围放宽到 `[2.0.4,4)`，2.0.4 与 3.0.x 都可运行。3.0.1 的 jar 取自官方 GitHub Release `v3.0.1-build.27`，锁定文件名为 `Botania-Revived-1.21.1-3.0.1-NeoForge.jar`，SHA-256 为 `e462f9da2b32d9dbad44ad7947c82b032fd3969bd56bc6815ff6d8aa11210bf9`，下载地址写在锁定清单里，依赖脚本可直接获取。

构建需要两份 jar 来编译彼此隔离的适配器，不会将依赖打包。默认开发运行只加载 Revived；加 `-PbotaniaProvider=legacy` 测试 457，加 `-PbotaniaProvider=none` 验证缺少前置提示。Revived 可由依赖脚本公开下载，457 编译依赖仍需本地提供。

CurseForge 中 Revived 标记为可选关系以允许继续使用 457；实际运行仍强制要求二者之一。

## Thaumaturge 1.1.1 兼容检查（2026-11-28）

使用 CurseForge 文件 9815157，在 Minecraft 1.21.1 / NeoForge 21.1.248 上通过构建、49 项单元测试、资源检查与数据生成（生成资源无变化）。Botania Revived 2.0.4 和 Botania 457 两种环境各通过 15 项游戏测试，包含适配器、35 个无条件遗物配方及 Botania 要素物品检查。Revived 客户端进入存档副本并完成 JEI 19.64.0.455 初始化，研究笔记与腐化迷雾注入加载正常。未发现需要额外业务代码改动的兼容问题；最低 Thaumaturge 运行版本仍为 1.1.0。
