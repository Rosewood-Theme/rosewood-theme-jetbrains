# Rosewood Theme (JetBrains)

The JetBrains port of [Rosewood Theme](https://rosewoodtheme.com/) — one plugin
covers every IntelliJ-platform IDE (IntelliJ IDEA, PyCharm, WebStorm,
PhpStorm, Rider, and the rest).

All 6 variants are ported: **Rosewood**, **Spruce**, **Mahogany** (dark),
**Aspen**, **Birch**, **Maple** (light).

## Variants

**Rosewood**
![Rosewood variant](screenshots/rosewood.png)

**Spruce**
![Spruce variant](screenshots/spruce.png)

**Mahogany**
![Mahogany variant](screenshots/mahogany.png)

**Aspen**
![Aspen variant](screenshots/aspen.png)

**Birch**
![Birch variant](screenshots/birch.png)

**Maple**
![Maple variant](screenshots/maple.png)

## Install

Available on the [JetBrains Marketplace](https://plugins.jetbrains.com/plugin/37494-rosewood-theme):

1. In your IDE, open **Settings → Plugins → Marketplace**.
2. Search for **Rosewood Theme** and install it.
3. Pick a variant under **Settings → Appearance & Behavior → Appearance →
   Theme**.

To build and install a local copy instead:

```sh
./gradlew buildPlugin
```

Then **Settings → Plugins → ⚙️ → Install Plugin from Disk...** and pick the
zip from `build/distributions/`.

## Developing

This repo holds only what the JetBrains plugin needs — the generated editor
color scheme XML, the theme.json UI wrapper, and the Gradle/plugin packaging
config. The palette (`pinecone.config.js`) and the generator script that
produces `src/main/resources/theme/*.xml` and `*.theme.json` both live in the
[head repo](https://github.com/Rosewood-Theme/rosewood-theme), which writes
its output into this repo (expects this repo checked out as a sibling
directory). See that repo's README for how to regenerate.

`src/main/resources/theme/_pinecone-scheme-template.xml` and
`_pinecone-theme-template.json` are the source templates the generator fills
in — don't hand-edit the generated `*.xml`/`*.theme.json` files next to them,
since a rebuild overwrites them.

## License

MIT — see [LICENSE](LICENSE).
