# Changelog

Fantasy's Furniture for Minecraft 1.21.1 on NeoForge (Java 21). Newest version first.

## 10.5

### Seating

- Fix a crash when a seat is broken or replaced while someone is sitting on it.
- Standing up from a seat puts you on a free spot beside it, or on top of it, instead of inside the seat or the floor.
- When a seat is broken or removed under you, you stand up beside it instead of being left in the floor.

## 10.4

### Beds

- Fix players being kicked out of furniture beds as soon as they lie down.
- Sleeping now checks distance and obstructions at the correct end of the bed.
- Furniture beds set your respawn point again, and you respawn beside the bed.

### Stacked decorations

- Breaking a stack of food, bottles or chalices drops every item in it, not just one.
- Royal chalices keep their dye colour when broken, picked or taken off a stack, and only stack onto chalices of the same colour.
- Adding to a stack keeps its facing, colour and waterlogging.
- Using another item on a stack no longer takes items off it; take items off with an empty hand.
- Taking items off a stack in Creative mode no longer drops them.
- Fix the Bone skull blossoms' hitbox.

### Storage and crafting

- Renamed furniture containers no longer lose their contents after the world is reloaded.
- Shift-clicking in the Furniture Station moves items between the inventory and hotbar again, including the last hotbar slot.
- The JEI recipe transfer button fills every Furniture Station ingredient slot.
- Shift-clicking items into furniture storage uses every storage slot.

## 10.3

Restores features and fixes from the Forge 1.20.1 version that were missing from the port.

### Lighting and candles

- Restore green flames on Necrolord candelabras, floor lights, wall lights and chandeliers.
- Restore small flame particles on the Royal and Necrolord candelabras.
- Restore all four Royal chandelier flame positions.
- Waterlogged candle fixtures stop giving off light. Nordic floor, wall and chandelier lights also stop showing flames underwater.
- Bone and Venthyr decorative candles work as before: they start unlit, light with flint and steel or a fire charge, go out with an empty hand, and can't be lit while waterlogged.
- Putting out candles with an empty hand respects build permission, including Adventure mode.

### Seating and soft landings

- Restore sitting on Royal chairs, stools, cushions and floor cushions.
- Lower the Royal floor cushion's sitting height to match its surface.
- You can sit on an empty seat next to an occupied one; an occupied seat can't take a second rider.
- Seats are created on the server and cleaned up if sitting down fails.
- Restore half fall damage and bouncing on all 15 cushion, sofa and Bone skull seat blocks. Sneaking still stops the bounce.

### Restored furniture and decorations

- Nordic: boiled creme treats, sweetrolls, mead bottles, light soul gems and dark soul gems.
- Bone: candles, skeleton and wither chalices, skeleton and wither piles, and skeleton and wither skull blossoms.
- Dunmer: both original pottery variants.
- Their models, textures, items, recipes and loot are back, including skull blossom rendering.
- Food, bottle and chalice stacks can be built up one item at a time and taken down one item at a time.
- Restore the original Nordic small, wide and large tables alongside the connecting table. Wide and large tables place and break all their parts together in every direction.

### Crafting and compatibility

- Restore tagged plank and stone materials and binding clay across all 294 Furniture Station recipes. Nordic recipes no longer need brown wool in place of stone.
- Every module now requires exactly Minecraft 1.21.1.

## 10.2

- Fix long join times and client timeouts on servers: furniture hitbox rotations are now worked out once and reused instead of being rebuilt every time the game asks for them.
- Hitboxes and multiblock furniture are unchanged.

## 10.1

First release for Minecraft 1.21.1 on NeoForge, ported from the Forge 1.20.1 version.

- The ApexCore library is built in, so it no longer needs to be installed separately.
- The complete jar includes the core mod and every furniture set (Bone, Decorations, Dunmer, Necrolord, Nordic, Royal and Venthyr). Each set is also available as its own jar.
- Furniture storage, the Furniture Station and its recipes, and block entity data all work on 1.21.1.
- Restore the container screens, the Bone furniture set and the older model-based furniture sets.
- Optional JEI and REI support for the Furniture Station.
