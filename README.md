# Incubator Mod（孵蛋器）

一个面向 **Minecraft 1.21.1 / NeoForge** 的小型模组，依赖 **Create（机械动力）6.0+** 与 **Create: Dragons Plus**。

## 内容

| 内容 | 说明 |
| --- | --- |
| 孵蛋器 `incubatormod:incubator` | 按「鸡蛋生产器」Blockbench 模型制作的多部件方块：安山机壳底座 + 玻璃罩 + 一枚蛋。相邻的机械动力漏斗（安山 / 黄铜）可以从中抽取鸡蛋，每 20 tick（1 秒）1 个，无限供应。 |
| “金锭” `incubatormod:fake_gold_ingot` | 铁锭 + 黄色染料在**搅拌器**中混合得到的假金锭；烧炼后可变成真正的金锭。 |
| 进度「印钞机」 | 获得一块模组的“金锭”（铁锭 + 黄色染料搅拌而成）时解锁（父进度：`create:fan_processing`）。 |

## 配方

- **孵蛋器**（工作台）：

  ```
  GGG
  GEG
  AWK
  ```

  `G` 玻璃 · `E` 鸡蛋 · `A` 安山机壳 · `W` 小麦种子 · `K` 干海带

- **“金锭”**：搅拌器，铁锭 + 100 mB 黄色染料（`create_dragons_plus:yellow_dye`）
- **下界岩**：搅拌器，圆石 + 100 mB 红色染料（`create_dragons_plus:red_dye`）
- **红石**：搅拌器（加热），铜锭 + 100 mB 红色染料，产出 4 个，另有 25% / 1% / 0.1% 的额外掉落（+1 / +5 / +30）
- **真金锭**：熔炉烧炼“金锭”

## 构建

需要 JDK 21。

```bash
./gradlew build          # Windows: gradlew.bat build
```

产物位于 `build/libs/incubatormod-<version>.jar`。推送到 `main` 会触发 GitHub Actions 自动构建；推送 `v*` 标签会额外创建 GitHub Release 并附上模组 jar。

## 目录结构

```
src/main/java/com/leo/incubatormod/   模组入口、方块 / 物品 / 方块实体注册、能力注册
src/main/resources/assets/            模型、贴图、语言文件
src/main/resources/data/              配方、进度、战利品表、挖掘标签
tools/                                Blockbench 模型转换脚本及其源文件（incubator.bbmodel）
```

修改 `tools/incubator.bbmodel` 后可重新生成方块模型：

```bash
python tools/bbmodel_to_block_model.py tools/incubator.bbmodel src/main/resources/assets/incubatormod/models/block/incubator.json
```