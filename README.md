# MCA: Buttocks Physics (v0.2.1)

Forge **1.20.1** addon for **Minecraft Comes Alive 7.7.3** + **MCA: female gender physics**.

## Fix in 0.2.1

Removed all `@Shadow` fields on `VillagerEditorScreen`.  
MCA 7.7.3 field access is done via **reflection**, which stops:

`InvalidMixinException: @Shadow field villager was not located … No refMap loaded`

## Required mods

| Mod | Mod ID |
|-----|--------|
| Minecraft Comes Alive 7.7.3+ | `mca` |
| MCA: female gender physics | `mcabp` |
| **This mod** | `mcabutt` |

Install on **client and server**.

## Buttocks tab controls

| Control | Range |
|---------|--------|
| Butt Size | 0.30 – 2.50 |
| Separation | -0.50 – +0.50 |
| Height | -0.50 – +0.50 |
| Depth | -0.30 – 1.00 |
| Rotation | -45° – +45° |
| Bounce Strength | 0 – 3× |
| Momentum | 0 – 100% |
| Physics | On / Off |

## Build (Gradle 8.8)

```bash
chmod +x gradlew
./gradlew build
```

## GitHub Actions

Push → build. Tag `v0.2.1` → release with jar.

## License

LGPL-3.0-only
