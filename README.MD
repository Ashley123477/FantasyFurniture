# Fantasy's Furniture

NeoForge 1.21.1 port. Requires Java 21.

## Building

Generate resources before building, including from a fresh clone:

```powershell
java -jar gradle/wrapper/gradle-wrapper.jar runData build
```

`src/generated` is intentionally ignored by Git. Building without datagen can
produce jars without the generated models, recipes, tags, and translations.
The wrapper-JAR invocation also works when the checkout path contains `&`.

If you only want some of the sets, use the core jar (`fantasyfurniture`) and the set jars you want. Don't use these together with the complete jar.

The core jar (`fantasyfurniture-1.21.1-10.1.jar`) contains only the shared core.
Install it alongside whichever individual furniture-set jars you want to use.

For the full suite, install `fantasyfurniture_complete-1.21.1-10.1.jar` by itself.
It embeds the core and all furniture sets.

Do not install the complete jar alongside the standalone core or individual set jars.

JEI and REI are optional integrations and are not bundled.

Upstream authorship and GPL licensing are retained in `LICENSE`, the module
metadata, and the embedded framework's provenance documentation.
