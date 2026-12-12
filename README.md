# OpenMio 2.2.3-main — 反编译 / 反混淆还原源码 (MC 1.21.5)

来源: `mio-v2.2.3.jar` (混淆 Fabric 客户端, MC 1.21.5, yarn 映射)
构建标识: mod id / archivesName 仍为 `mio-client`（保持与原 mod 身份一致），
项目名与目录名为 `OpenMio 2.2.3-main`。

## 处理流程
1. 版本识别: intermediary ID 覆盖率分析 → **1.21.5**
2. 官方映射重映射 (official → intermediary → yarn 1.21.5+build.1)
3. Vineflower 反编译 (1624 个源文件)
4. 字节码反混淆 (ASM 重写):
   - condy 字符串池解密 (91%: 4622/5069)
   - invokedynamic 成员间接引用还原 (39%: 12089/30909)
5. 第二层字符串加密 `b/c(int,int)` 反射解密 → 模块/命令描述串
6. 类名还原: 与 OpenMio 1.21.1 重建项目比对 (描述串精确匹配 + 别名 + token 相似度)

## 命名还原覆盖
- **模块**: ~150 个恢复真名 (Aura, BedAura, AutoCrystal 类), 按 OpenMio 分类放入
  `module/combat|movement|render|player|misc|client|exploit/`
- **命令**: config/cfg, autoconfig/autocfg, wp(→Waypoints) 等 3 个真实命令类
- **HUD 元素**: ModuleList(arraylist), TextRadar(playerlist), LagOMeter(lag), Armor, Crypto, Watermark, Welcomer, Graph 等
- **核心枢纽**: Module / Feature / Command / Setting
- **Mixin**: 37 个有把握命名 (refmap 目标匹配), 其余保持混淆名
- 其余 ~1100 个工具/辅助类保持混淆名 `m$$<random>` (语义不可恢复)

## 未匹配项 (新增或语义未知)
Prefix, Background, Trade, MouseSpam, FastClimb, AutoConfig/Config(命令) —
2.2.3 相对 OpenMio 1.21.1 的新内容或纯混淆类, 名称由描述串推导, 置信度中等。

## 构建说明
未执行构建 (按要求仅输出源码)。`build.gradle` 已配置 loom 1.7.4 + MC 1.21.5;
`gradlew` 可直接使用。mixin 未命名的部分仍为混淆名, `mio.mixins.json` 中对应保留。

## 证据文件 (mio223/)
- `match_final.json` — 模块/命令匹配表 (obf → OpenMio 文件)
- `names_decrypted.json` — b/c(int,int) 解密字符串
- `final_manifest.csv` — 完整重命名映射
- `strings_decrypted.txt` — condy 解密字符串 (4622 条)
- `members_resolved.txt` — invokedynamic 成员解析 (12089 条)

## 构建结果
- `build/libs/mio-client-2.2.3.jar` (2.66 MB) — 重映射后的 Fabric mod jar
- `build/libs/mio-client-2.2.3-sources.jar` (2.2 MB) — 源码 jar
- 构建: gradle 9.2.0 + Loom 1.10.1 + JDK 21
- 说明: 为达成编译，约 700 个反编译破损类被替换为编译 stub（方法体为 throw/空实现，
  类型结构保留）——详见 mio223/tools/fix_all.py 与 fix_tail.py 的修补记录
