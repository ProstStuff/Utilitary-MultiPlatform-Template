# Utilitary Multi Loader Template

A multi-loader template with [Utilitary](https://github.com/ProstStuff/Utilitary) library, based
on [jaredlll08 MultiLoader-Template](https://github.com/jaredlll08/MultiLoader-Template).

This template uses Fabric Loom Minecraft rather than NeoForm Minecraft.<br/>
Data-generation also run on Fabric instead of NeoForge.

---

## Getting Started

See [MultiLoader-Template Getting Started](https://github.com/jaredlll08/MultiLoader-Template#getting-started) to get started.

Reopen the project if Fabric runs (Fabric Client, Fabric Server, Fabric Data) is not generated.

---

## Removing Utilitary

If you want to use this template without Utilitary, remove these lines that are related to "utilitary":

`gradle.properties`

```properties
utilitary_version=1.2.0-beta
utilitary_file_version=1.2.0+26.1
json5_version=3.0.0
```

`build-logic/src/main/groovy/multiloader-common.gradle`

```groovy
var expandProps = [
        ...,
        "utilitary_version" : utilitary_version,
        "utilitary_file_version" : utilitary_file_version,
]
```

`common/build.gradle`, `fabric/build.gradle`, and `neoforge/build.gradle`

```groovy
implementation/compileOnly "maven.modrinth:utilitary:${utilitary_file_version}-*"
implementation/compileOnly "de.marhali:json5-java:${json5_version}"
```

`fabric/src/main/resources/fabric.mod.json`

```json
{
  ...,
  "depends": {
    ...,
    "utilitary": ">=${utilitary_version}"
  }
}
```

`neoforge/src/main/resources/META-INF/neoforge.mods.toml`

```toml
[[dependencies.${mod_id}]]
modId = "utilitary"
type="required"
versionRange = "[${utilitary_version},)"
ordering = "AFTER"
side = "BOTH"
```

Resync (or refresh) Gradle if you've removed them.