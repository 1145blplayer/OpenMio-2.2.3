# OpenMio 2.2.3

<img width="1920" height="1080" alt="mio" src="https://github.com/user-attachments/assets/0a2d7ea2-036e-4d37-91b7-7fe19029d12c" />

Open-source reconstruction of the Mio Client 2.2.3 (Minecraft 1.21.5 Fabric utility mod) from its obfuscated jar — deobfuscated at bytecode level, decompiled, remapped to Yarn, and patched into a buildable Fabric Loom project.

## Build

```sh
# Java 21 for compilation (--release 21)
./gradlew build        # build/libs/mio-client-2.2.3.jar
./gradlew runClient    # dev launch (copy libs/mio-v2.2.3-loader.jar into run/mods/ first)
```

> The wrapper ships Gradle 8.8, but Fabric Loom 1.10.1 requires Gradle ≥ 8.12, and Gradle 8.8 cannot read Java 25 class files (`Unsupported class file major version 69`). Bump the wrapper to 9.3 and run on JDK 21–25.

## Stack

- Minecraft 1.21.5 · Yarn `1.21.5+build.1` · Fabric Loom 1.10.1 · Gradle 8.8 (wrapper)
- Fabric Loader 0.16.14 · Fabric API `0.128.2+1.21.5`
- Mixin 0.8.7 + MixinExtras 0.4.1 (jar-in-jar)
- Original `mio-v2.2.3-loader.jar` runtime dependency (see [Runtime](#runtime))

## Layout

```
src/main/java/
├── me/mioclient/
│   ├── api/          Setting system
│   ├── event/        66 event types
│   ├── feature/      Feature / Command base classes
│   ├── loader/       Globals
│   ├── module/       147 modules (client / combat / exploit / misc / movement / player / render)
│   ├── mixin/        225 mixin classes (58 live, 167 compile stubs)
│   └── *.java        1141 decompiled Helper / Mode / Predicate / Enum_* shims
├── baritone/            Baritone API stubs
├── com/jagrosh/         vendored discordipc
├── dev/tr7zw/           vendored EntityCulling hooks
├── net/caffeinemc/      vendored Sodium vertex API
└── nick/                compile-time view of the loader's runtime classes
libs/mio-v2.2.3-loader.jar   original obfuscated loader — compileOnly + runtime drop-in for run/mods/
```

## What works

- 147 modules registered across 7 categories; ~150 restored real names (Aura, BedAura, AutoCrystal, Speed, Scaffold…), the rest remain `m$$<random>`
- Module / command description strings recovered from the second-layer `b/c(int,int)` decryptor
- 58 mixins keep real `@Mixin` / `@Inject` targets
- 167 mixins failed to decompile and exist only as signature stubs; they are still registered in `mio.mixins.json`, which makes Fabric Mixin abort startup with `missing an @Mixin annotation`
- Several `@Accessor` / `@Invoker` methods were decompiled as `default` methods with empty bodies and must be declared `abstract` before Mixin will accept them

## Runtime

The original `mio-v2.2.3-loader.jar` (under `libs/`) ships the encrypted string pool, the `nick.Hash` / `nick.Ints` helpers and the `nick.Loader` / `nick.Plugin` Fabric entrypoint that bootstraps everything. Drop it next to this mod before launching:

```sh
mkdir -p run/mods && cp libs/mio-v2.2.3-loader.jar run/mods/
```

Same jar serves as the `compileOnly` dep at build time and the runtime mod at launch — one file, no version drift.

## Reconstruction pipeline

1. Version identification via intermediary ID coverage → **1.21.5**
2. Remap `official → intermediary → yarn 1.21.5+build.1`
3. Vineflower decompile (1624 source files)
4. ASM deobfuscation — condy string pool (91%, 4622/5069) and invokedynamic member refs (39%, 12089/30909)
5. Second-layer string decryption (`b/c(int,int)` reflection) → module / command descriptions
6. Class name restoration against the OpenMio 1.21.1 reconstruction (description match + alias + token similarity)
7. ~700 broken classes replaced with compile stubs (type structure kept, method bodies emptied)

## Evidence

- `CLASS_MANIFEST.csv` — full rename manifest
- `MIXIN_TARGETS.csv` — obfuscated mixin → intermediary target table

## License

Reconstruction for research and education. Original Mio Client copyright belongs to its author.
