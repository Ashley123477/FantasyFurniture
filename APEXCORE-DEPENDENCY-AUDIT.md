# FantasyFurniture → ApexCore Dependency Audit (1.20.2 baseline)

Baseline: upstream `1.20.2/dev` branch (commit `5c9b14b1`), local layout identical (only
`legacy_src` → `src` rename). Local ApexCore reference matches upstream `1.20.2/dev` exactly.

## 1. Repository shape (1.20.2)

| Project (Gradle) | Dir | Mod id | Role |
|---|---|---|---|
| `:common` | projects/platforms/common | `fantasyfurniture` (resources) | Core framework + furniture base (blocks, components, block entities, menus, recipe, SeatEntity, mixins, datagen wiring) |
| `:mcforge` | projects/platforms/mcforge | `fantasyfurniture` | Forge entrypoint, impls, mods.toml, access transformers |
| `:nordic-common` | projects/modules/nordic/common | `fantasyfurniture_nordic` | Nordic furniture set content |
| `:nordic-mcforge` | projects/modules/nordic/mcforge | `fantasyfurniture_nordic` | Forge glue; jarJars `:mcforge` |
| `:complete-common` | projects/complete/common | `fantasyfurniture_complete` | "Complete" set (framework-only, no own blocks) |
| `:complete-mcforge` | projects/complete/mcforge | `fantasyfurniture_complete` | Forge glue; jarJars `:mcforge` + `:nordic-mcforge` → **final published jar** |
| `src/` (was `legacy_src`) | src | — | **Dead legacy 1.18-era code, not compiled by the 1.20.2 build** |
| `:fabric*` | projects/**/fabric | — | Out of scope (NeoForge port target) |

Key facts:
- Final jar embeds core+nordic+complete via jar-in-jar; mods.toml of each declares the other mod ids as deps (core declares `apexcore` mandatory).
- No `src/generated/resources` committed: **blockstates, item models, loot tables, recipes, tags, en_us lang, pack.mcmeta are all produced by the datagen pipeline** (`ProviderTypes` / `ApexDataProvider`) at build/publish time. Committed resources: hand-made block models (nordic), all textures, uk_ua lang, gui sprites, furniture_station model, banners.
- Mixins (8, all common, no client/server split): MixinBedBlock, MixinDoorBlock, MixinDoorInteractGoal, MixinFurnaceResultSlot, MixinInteractWithDoor, MixinPiglinAi, MixinVillager, MixinZombieVillager.
- Access transformers: vanilla-only (PoiTypes BEDS field + registerBlockStates, AbstractFurnaceBlockEntity canBurn/burn/slot fields, CreativeModeTab internals, DoorInteractGoal hasDoor).

## 2. Direct ApexCore references from FantasyFurniture (44 classes + 1 wildcard)

All imports of `xyz.apex.minecraft.apexcore.*` / `xyz.apex.lib.*` in the **active** code:

- core: `ApexTags`
- lib: `PhysicalSide`, `SideOnly`
- component.block: `BaseBlockComponent`, `BaseBlockComponentHolder`, `BlockComponentHolder`, `BlockComponentRegistrar`, `BlockComponentType`
- component.block.entity: `BaseBlockEntityComponentHolder`, `BaseContainerBlockEntityComponent`, `BlockEntityComponentHolder`, `BlockEntityComponentRegistrar`, `BlockEntityComponentType`
- component.block.entity.types: `BlockEntityComponentTypes`
- component.block.types: `BlockComponentTypes`, `HorizontalFacingBlockComponent`
- helper: `EntityHelper`, `InteractionResultHelper`, `TagHelper`, `VoxelShapeHelper`
- hook: `CreativeModeTabHooks`
- menu: `EnhancedSlot`, `SimpleContainerMenu`, `SimpleContainerMenuScreen`
- multiblock: `MultiBlockComponent`, `MultiBlockType`
- registry: `AbstractRegistrar`, `Registrar`; builder: `BlockBuilder`, `BlockEntityBuilder`; entry: `*` (wildcard → BlockEntry, BlockEntityEntry, ItemEntry, RegistryEntry, MenuEntry, EntityEntry, RecipeEntry, ...), factory: `BlockFactory`; generic: `WoodTypeBuilder`
- resgen: `ApexDataProvider`, `ProviderLookup`, `ProviderTypes`, `RecipeProvider`, state: `MultiVariantBuilder`, `PropertyDispatch`, `Variant`
- mcforge: `EventBuses`
- `xyz.apex.lib.Services` (shipped in the apexcore-common artifact)

Transitive closure inside ApexCore (computed by static import/reference graph from those entry
points): **142 classes** spanning: `core` (ApexCore, ApexCoreClient, ApexCoreLoaded, ApexTags,
client render handlers), `lib.component.*`, `lib.container.*`, `lib.helper.*`, `lib.hook.*`,
`lib.menu.*`, `lib.multiblock.*`, `lib.network.*`, `lib.registry.*` (registrar, builders,
entries, factories, generic type builders), `lib.resgen.*` (providers: data, lang, loot, model,
particle, state, tag, advancements), `lib.support.*`, `lib.event.*`, `lib.enchantment.*`,
`lib.modloader.*`, `lib.client.renderer.*`, `lib.block.entity.BaseBlockEntity`,
`common.mixin` (AccessorBlock/InvokerBlock), `mcforge.lib` (EventBuses, EventBusHelper).

## 3. Classification (A–E)

### A. Copy/adapt internally (core functionality FF genuinely depends on)
- **Registry framework** (`registry.*`): Registrar/AbstractRegistrar (captures registrations, defers to platform event bus), Registration, RegistryHelper, RegistryProviderListener; builders (AbstractBuilder, Builder, BlockBuilder 782 lines, ItemBuilder, MenuBuilder, BlockEntityBuilder, EntityBuilder, CreativeModeTabBuilder, RecipeBuilder, SimpleBuilder, FeaturedBuilder); entries (RegistryEntry, BaseRegistryEntry, BlockEntry, ItemEntry, MenuEntry, BlockEntityEntry, EntityEntry, RecipeEntry, ItemLikeEntry, FeaturedEntry, ParticleEntry, EnchantmentEntry); factories (BlockFactory, BlockEntityFactory, ItemFactory, MenuFactory, ScreenFactory, EntityFactory, BlockItemFactory, EnchantmentFactory); generic (WoodTypeBuilder, BlockSetTypeBuilder).
  → Adapted to NeoForge: registration wired to `net.neoforged.neoforge.registries.RegisterEvent`; `IForgeMenuType.create` → vanilla `MenuType` constructor; `ForgeSpawnEggItem` → NeoForge `SpawnEggItem`/`DeferredSpawnEggItem` equivalent (only if used — FF does not use spawn eggs); recipe serializer → 1.21.1 `RecipeSerializer` with `StreamCodec`.
- **Block component system** (`component.block.*`): BaseBlockComponentHolder (delegates every Block lifecycle to registered components), BaseBlockComponent, BlockComponent(Holder/Registrar/Type/Impl), types (HorizontalFacingBlockComponent, MenuProviderBlockComponent, WaterLoggedBlockComponent).
  → 1.21.1 adaptation: `Block.use` removed in 1.21 → delegate through `useWithoutItem`/`useItemOn`; `codec()` (MapCodec) required on every block in 1.21.1 → instance-based `SimpleCodec`.
- **Block entity component system** (`component.block.entity.*`): holders, registrar, types (LockCode, LootTable, Nameable components).
- **Multiblock system** (`multiblock.*`): MultiBlockType (pattern parsing), MultiBlockComponent (placement/removal/validity).
- **Menu system** (`menu.*`): SimpleContainerMenu (generic container menu w/ sync), EnhancedSlot, SimpleContainerMenuScreen.
- **Datagen pipeline** (`resgen.*`): ApexDataProvider (owner→generator registry), ProviderType/ProviderTypes (static listener table for LANGUAGES, ITEM_TAGS, ENTITY_TYPE_TAGS, MODELS, BLOCK_STATES, LOOT, RECIPES, META, ...), ProviderLookup, RecipeProvider, lang (LanguageProvider/Builder), loot (BlockLootProvider, LootTableProvider, LootTypes), model (Models/ModelProvider/ModelBuilder/...), state (BlockStateProvider, MultiVariantBuilder, PropertyDispatch, Variant, Selector, conditions), tag (TagsProvider/TagBuilder), particle (ParticleDefinitionProvider), JsonHelper.
  → Adapted to 1.21.1 datagen: `GatherDataEvent.getLookupProvider()` returns `CompletableFuture<HolderLookup.Provider>`; providers take `(PackOutput, RegistryAccess)`; `addProvider(T)` no boolean; recipe builders 1.21.1 API.
- **Helpers**: `TagHelper` (TagKey factories incl. `apexcore:`-namespaced tags), `VoxelShapeHelper`, `EntityHelper`, `InteractionResultHelper`, `BlockHelper`.
- **Hook: CreativeModeTabHooks** (+ mcforge impl) — tab feature display (display items, output).
- **Support infrastructure**: `PhysicalSide`, `SideOnly`, `PlatformOnly` annotations, `Services` (ServiceLoader singleton loading), `EventBuses`/`EventBusHelper` (mod bus registry + RegisterEvent/GatherDataEvent wiring), `ApexCore`/`ApexCoreClient`/`ApexCoreLoaded` bootstrap contract, `ApexTags`.

### B. Replace with vanilla/NeoForge 1.21.1 (no internalisation needed)
- `EventBuses.registerForJavaFML` → direct NeoForge mod-bus registration in the mod entrypoint.
- `IForgeMenuType.create` → `new MenuType<>(constructor)`.
- `ForgeSpawnEggItem` → not used by FF. Drop.
- `PoiTypes` bed-state registration (AT hack) → 1.21.1: `PoiType` is a record w/ mutable NeoForge `PoiStateSet` (public accessor) + public `GameData.getBlockStatePointOfInterestTypeMap()` — no AT needed.
- `AbstractFurnaceBlockEntity` canBurn/burn (AT'd in 1.20.2 Forge) → FF already carries its own static copies in `FantasyFurnitureImpl`; 1.21.1 vanilla keeps them `private static`, so FF's copies are used as-is. Drop those AT lines.
- `AttachCapabilitiesEvent` (ApexCore `MinecraftForgeEvents`) → **no-op in ApexCore anyway** (capability lookup commented out as TODO in upstream). Drop entirely.
- `ModLoadingContext.get().getActiveNamespace()` → `ModContainer` / entrypoint context.

### C. Replace with NeoForge API
- `RegisterEvent` (net.neoforged...registries.RegisterEvent) — same semantics, drop-in.
- `GatherDataEvent` (net.neoforged...data.event) — lookup provider type change (see A).
- Access transformers file: keep (NeoForge supports `META-INF/accesstransformer.cfg`), minus the dropped entries.
- Mod metadata: `neoforge.mods.toml` (single mod `fantasyfurniture`).

### D. Reimplement locally (ApexCore abstraction unnecessary)
- `ApexCore.INSTANCE` platform dispatch (ServiceLoader of ApexCoreImpl) → replaced by a direct internal bootstrap in FF's entrypoint (one mod, one platform).
- `ApexCore.createNetworkManager` / `lib.network.*` (C2S/S2C Packet, NetworkManager) → **FF active code uses no ApexCore networking at all** (the old SimpleChannel packet `C2SSyncSelectedResultPacket` lives in the dead legacy `src/` tree). No packets exist in the active 1.20.2 code — nothing to port. *(Verified: zero packet classes in active source.)*
- `SupportManager`/`SupportLevel`/`SupportHelper`/`SupportSyncPacket` (JEI/REI "support" detection + sync) → FF active code never queries support levels. Drop.
- `lib.event.*` (Event/EventType bus) → unused by FF. Drop.
- `lib.modloader.*` (Mod/ModLoader) → unused. Drop.
- `lib.enchantment.*` / `EnchantmentBuilder` → FF registers no enchantments. Drop (slimmed registrar omits the builder).
- `lib.client.renderer.ItemStackRenderer` / `ItemStackRenderHandler` → unused by FF. Drop.
- `lib.hook.*` except CreativeModeTabHooks (ColorHandler, Entity, GameRule, Generic, Menu, Particle, Renderer) → unused. Drop.
- `lib.container.CompositeContainer`/`EmptyContainer` → only referenced by BaseContainerBlockEntityComponent's (unused) capability path. Verify during port; keep only if the inventory component path needs them.
- `lib.block.entity.BaseBlockEntity` → unused by FF. Drop.
- `common.mixin.AccessorBlock`/`InvokerBlock` → used by VoxelShapeHelper; port only if VoxelShapeHelper needs them (it does for `getBlockState`/shape utilities — verify per-method).

### E. Unused/dead and safely removable (FF side)
- `src/` legacy tree (xyz.apex.forge.fantasyfurniture.*, incl. TrustManager, old NetworkManager, AllBlocks/AllItems, legacy renderers/screens) — not part of the 1.20.2 build. Remove from the migration branch (fully preserved in `1.20.2/dev` branch history).
- All `fabric` platform code.
- `mods.toml`/`fabric.mod.json` ApexCore dependency declarations.
- Publish-plugin wiring for Modrinth/CurseForge (replaced by minimal NeoForge publishing config or dropped).

## 4. ApexCore static state / initialisation order (must be preserved)

1. `ApexCore.INSTANCE` (ServiceLoader) → `bootstrap()`:
   - registers `ApexTags` (tag keys), `BlockComponentTypes`, `BlockEntityComponentTypes`, `MultiBlockTypes` static component registries,
   - `SupportManager` (dropped),
   - `ProviderTypes.registerDefaultMcMetaGenerator`, lang description entries,
   - runs `ApexCoreLoaded` listeners.
   → Internalised as `InternalCore.bootstrap()` called first in the FF mod entrypoint (common side), before any `Registrar.register()` call.
2. Each `Registrar` (owner = mod id): entries captured at class-init of the owning interface; `register()` deferred until platform wiring exists.
   → In 1.20.2 Forge: `ApexCoreImpl.register(registrar)` subscribes the registrar to the mod bus `RegisterEvent`; `onRegisterPre` fires per-registry-key, registers entries, then `onRegisterPost`.
   → NeoForge equivalent: identical mechanism (mod bus `RegisterEvent`, per-registry-key dispatch).
3. `EventBuses.register(ownerId, bus)`: stores bus per owner, then `ApexDataProvider.register(ownerId, ...)` subscribes `GatherDataEvent` for that owner.
   → Single-mod NeoForge: one bus (the mod bus) registered for all three registrar owners.
4. `FantasyFurniture.INSTANCE.bootstrap()` (ServiceLoader → mcforge impl):
   - `FantasyFurniture.super.bootstrap()` → `REGISTRAR.register()` + `registerGenerators()` (wires resource generators to ProviderTypes),
   - `EventBuses.registerForJavaFML()`,
   - client: `FantasyFurnitureClient.INSTANCE.bootstrap()`.
   → Entry point order: `InternalCore.bootstrap()` → register mod bus listeners (RegisterEvent/GatherDataEvent) → `FantasyFurniture.INSTANCE.bootstrap()` → `NordicFurnitureSet`/`CompleteFurnitureSet` bootstrap → client bootstrap via DistExecutor.

## 5. Registry IDs that must not change (canonical)

- `fantasyfurniture:*` — core blocks/items/menus/recipe types/serializers/entities (furniture_station, seat, small/medium/large_container + furnace menus, furniture_station recipe type+serializer, ...)
- `fantasyfurniture_nordic:*` — nordic set blocks/items/wood type (`fantasyfurniture_nordic:oak`-style wood type? — registered via WoodTypeBuilder under nordic owner; verify key)
- `fantasyfurniture_complete:*` — complete set (framework registrations)
- Tags generated: `fantasyfurniture:*` + `apexcore:placement_visualizer` block tag (datagen output; tag **key** is apexcore-namespaced — keep the key so existing saved datapack references keep meaning; FF blocks are listed in it via `.tag(ApexTags.Blocks.PLACEMENT_VISUALIZER)`).
- Block-entity types, menu types, particle types, entity types as registered today.

## 6. Saved-data compatibility

- Block entities serialize via vanilla `CompoundTag` (lock codes, inventory contents, names, loot tables). No ApexCore-namespaced NBT keys observed in active code (to be re-verified file-by-file during port; NBT field names must stay byte-identical).
- Furniture station recipe: custom `FurnitureStationRecipe` with CODEC (1.20.2 codec-based) → 1.21.1 keeps codec, adds StreamCodec. Recipe ID unchanged.
- No custom ItemStack NBT in active code (legacy tree only) → no Data Component migration required for active behaviour. *(To be re-verified: search active code for getTag/getOrCreateTag/setTag.)*
- Worlds: block registry IDs unchanged → chunk NBT block ids resolve identically.

## 7. Migration order (build the graph bottom-up)

1. Build scaffold (ModDevGradle, neoforge.mods.toml, AT, mixins json, resources merge).
2. Internal: `Services`, `PhysicalSide`, `SideOnly`, `PlatformOnly`, `InternalCore`(+Loaded), `ApexTags` (→ `InternalTags`), `EventBuses` (slimmed, NeoForge).
3. Internal: registry framework (entries → builders → registrar → NeoForge RegisterEvent wiring).
4. Internal: component systems (block, block entity) + multiblock + helpers + tags.
5. Internal: menu system (SimpleContainerMenu/EnhancedSlot/Screen) — 1.21.1 Menu/Screen API.
6. Internal: resgen datagen pipeline — 1.21.1 providers.
7. Core mod (blocks, components, block entities, menus, recipe, SeatEntity, mixins, events).
8. Nordic set.
9. Complete set.
10. NeoForge entrypoint + client entrypoint + datagen run + commit generated resources.
11. Compile loop, then client + dedicated-server runtime validation.
