# Campo rural de captura (gerado). Executar com ~ ~ ~ no centro do campo.
kill @e[type=minecraft:marker,tag=champ_field,distance=..5]
fill ~-47 ~0 ~-42 ~0 ~14 ~-1 minecraft:air
fill ~1 ~0 ~-42 ~47 ~14 ~-1 minecraft:air
fill ~-47 ~0 ~0 ~0 ~14 ~42 minecraft:air
fill ~1 ~0 ~0 ~47 ~14 ~42 minecraft:air
fill ~-46 ~-1 ~-41 ~46 ~-1 ~41 minecraft:grass_block
fill ~13 ~-1 ~-25 ~31 ~-1 ~-11 minecraft:sand
fill ~14 ~-3 ~-24 ~30 ~-1 ~-12 minecraft:water
setblock ~14 ~-1 ~-24 minecraft:sand
setblock ~14 ~-1 ~-12 minecraft:sand
setblock ~30 ~-1 ~-24 minecraft:sand
setblock ~30 ~-1 ~-12 minecraft:sand
fill ~-31 ~-1 ~10 ~-17 ~-1 ~22 minecraft:sand
fill ~-30 ~-3 ~11 ~-18 ~-1 ~21 minecraft:water
setblock ~-30 ~-1 ~11 minecraft:sand
setblock ~-30 ~-1 ~21 minecraft:sand
setblock ~-18 ~-1 ~11 minecraft:sand
setblock ~-18 ~-1 ~21 minecraft:sand
fill ~-1 ~-1 ~-40 ~1 ~-1 ~40 minecraft:dirt_path
fill ~-45 ~-1 ~-1 ~45 ~-1 ~1 minecraft:dirt_path
fill ~-46 ~0 ~-41 ~46 ~0 ~-41 minecraft:oak_fence
fill ~-46 ~0 ~41 ~46 ~0 ~41 minecraft:oak_fence
fill ~-46 ~0 ~-41 ~-46 ~0 ~41 minecraft:oak_fence
fill ~46 ~0 ~-41 ~46 ~0 ~41 minecraft:oak_fence
fill ~-1 ~0 ~41 ~1 ~0 ~41 minecraft:air
fill ~-3 ~0 ~41 ~-3 ~4 ~41 minecraft:oak_log
fill ~3 ~0 ~41 ~3 ~4 ~41 minecraft:oak_log
fill ~-3 ~5 ~41 ~3 ~5 ~41 minecraft:oak_planks
fill ~-3 ~6 ~41 ~3 ~6 ~41 minecraft:oak_slab
summon minecraft:text_display ~0.5 ~6.6 ~41.5 {Tags:["champ_hub","champ_field_txt"],text:'{"text":"ÁREA DE CAPTURA","color":"green","bold":true}',billboard:"center",transformation:{translation:[0f,0f,0f],left_rotation:[0f,0f,0f,1f],scale:[2.0f,2.0f,2.0f],right_rotation:[0f,0f,0f,1f]}}
summon minecraft:text_display ~0.5 ~5.9 ~41.5 {Tags:["champ_hub","champ_field_txt"],text:'{"text":"Pokémon selvagens nesta campina","color":"yellow"}',billboard:"center",transformation:{translation:[0f,0f,0f],left_rotation:[0f,0f,0f,1f],scale:[0.9f,0.9f,0.9f],right_rotation:[0f,0f,0f,1f]}}
summon minecraft:marker ~0.5 ~0 ~0.5 {Tags:["champ_field"]}
fill ~-40 ~0 ~-34 ~-32 ~0 ~-28 minecraft:oak_planks
fill ~-40 ~1 ~-34 ~-32 ~4 ~-28 minecraft:spruce_planks
fill ~-39 ~1 ~-33 ~-33 ~3 ~-29 minecraft:air
fill ~-41 ~5 ~-35 ~-31 ~5 ~-27 minecraft:dark_oak_slab
fill ~-37 ~1 ~-28 ~-35 ~2 ~-28 minecraft:air
setblock ~-38 ~1 ~-33 minecraft:hay_block
setblock ~-34 ~1 ~-33 minecraft:hay_block
setblock ~-31 ~0 ~-22 minecraft:hay_block
setblock ~-30 ~0 ~-22 minecraft:hay_block
setblock ~-31 ~1 ~-22 minecraft:hay_block
fill ~41 ~0 ~24 ~41 ~4 ~24 minecraft:oak_log
fill ~39 ~3 ~22 ~43 ~4 ~26 minecraft:oak_leaves[persistent=true]
fill ~40 ~5 ~23 ~42 ~5 ~25 minecraft:oak_leaves[persistent=true]
setblock ~41 ~6 ~24 minecraft:oak_leaves[persistent=true]
setblock ~41 ~5 ~24 minecraft:oak_log
fill ~-6 ~0 ~-12 ~-6 ~3 ~-12 minecraft:oak_log
fill ~-8 ~2 ~-14 ~-4 ~3 ~-10 minecraft:oak_leaves[persistent=true]
fill ~-7 ~4 ~-13 ~-5 ~4 ~-11 minecraft:oak_leaves[persistent=true]
setblock ~-6 ~5 ~-12 minecraft:oak_leaves[persistent=true]
setblock ~-6 ~4 ~-12 minecraft:oak_log
fill ~-34 ~0 ~-5 ~-34 ~4 ~-5 minecraft:oak_log
fill ~-36 ~3 ~-7 ~-32 ~4 ~-3 minecraft:oak_leaves[persistent=true]
fill ~-35 ~5 ~-6 ~-33 ~5 ~-4 minecraft:oak_leaves[persistent=true]
setblock ~-34 ~6 ~-5 minecraft:oak_leaves[persistent=true]
setblock ~-34 ~5 ~-5 minecraft:oak_log
fill ~-10 ~0 ~10 ~-10 ~4 ~10 minecraft:oak_log
fill ~-12 ~3 ~8 ~-8 ~4 ~12 minecraft:oak_leaves[persistent=true]
fill ~-11 ~5 ~9 ~-9 ~5 ~11 minecraft:oak_leaves[persistent=true]
setblock ~-10 ~6 ~10 minecraft:oak_leaves[persistent=true]
setblock ~-10 ~5 ~10 minecraft:oak_log
fill ~-19 ~0 ~-6 ~-19 ~3 ~-6 minecraft:oak_log
fill ~-21 ~2 ~-8 ~-17 ~3 ~-4 minecraft:oak_leaves[persistent=true]
fill ~-20 ~4 ~-7 ~-18 ~4 ~-5 minecraft:oak_leaves[persistent=true]
setblock ~-19 ~5 ~-6 minecraft:oak_leaves[persistent=true]
setblock ~-19 ~4 ~-6 minecraft:oak_log
fill ~39 ~0 ~36 ~39 ~3 ~36 minecraft:oak_log
fill ~37 ~2 ~34 ~41 ~3 ~38 minecraft:oak_leaves[persistent=true]
fill ~38 ~4 ~35 ~40 ~4 ~37 minecraft:oak_leaves[persistent=true]
setblock ~39 ~5 ~36 minecraft:oak_leaves[persistent=true]
setblock ~39 ~4 ~36 minecraft:oak_log
fill ~36 ~0 ~17 ~36 ~4 ~17 minecraft:oak_log
fill ~34 ~3 ~15 ~38 ~4 ~19 minecraft:oak_leaves[persistent=true]
fill ~35 ~5 ~16 ~37 ~5 ~18 minecraft:oak_leaves[persistent=true]
setblock ~36 ~6 ~17 minecraft:oak_leaves[persistent=true]
setblock ~36 ~5 ~17 minecraft:oak_log
fill ~-36 ~0 ~19 ~-36 ~4 ~19 minecraft:oak_log
fill ~-38 ~3 ~17 ~-34 ~4 ~21 minecraft:oak_leaves[persistent=true]
fill ~-37 ~5 ~18 ~-35 ~5 ~20 minecraft:oak_leaves[persistent=true]
setblock ~-36 ~6 ~19 minecraft:oak_leaves[persistent=true]
setblock ~-36 ~5 ~19 minecraft:oak_log
fill ~-10 ~0 ~-20 ~-10 ~4 ~-20 minecraft:oak_log
fill ~-12 ~3 ~-22 ~-8 ~4 ~-18 minecraft:oak_leaves[persistent=true]
fill ~-11 ~5 ~-21 ~-9 ~5 ~-19 minecraft:oak_leaves[persistent=true]
setblock ~-10 ~6 ~-20 minecraft:oak_leaves[persistent=true]
setblock ~-10 ~5 ~-20 minecraft:oak_log
fill ~36 ~0 ~-8 ~36 ~3 ~-8 minecraft:oak_log
fill ~34 ~2 ~-10 ~38 ~3 ~-6 minecraft:oak_leaves[persistent=true]
fill ~35 ~4 ~-9 ~37 ~4 ~-7 minecraft:oak_leaves[persistent=true]
setblock ~36 ~5 ~-8 minecraft:oak_leaves[persistent=true]
setblock ~36 ~4 ~-8 minecraft:oak_log
fill ~-4 ~0 ~-33 ~-4 ~3 ~-33 minecraft:oak_log
fill ~-6 ~2 ~-35 ~-2 ~3 ~-31 minecraft:oak_leaves[persistent=true]
fill ~-5 ~4 ~-34 ~-3 ~4 ~-32 minecraft:oak_leaves[persistent=true]
setblock ~-4 ~5 ~-33 minecraft:oak_leaves[persistent=true]
setblock ~-4 ~4 ~-33 minecraft:oak_log
fill ~27 ~0 ~-31 ~27 ~3 ~-31 minecraft:oak_log
fill ~25 ~2 ~-33 ~29 ~3 ~-29 minecraft:oak_leaves[persistent=true]
fill ~26 ~4 ~-32 ~28 ~4 ~-30 minecraft:oak_leaves[persistent=true]
setblock ~27 ~5 ~-31 minecraft:oak_leaves[persistent=true]
setblock ~27 ~4 ~-31 minecraft:oak_log
fill ~41 ~0 ~-36 ~41 ~4 ~-36 minecraft:oak_log
fill ~39 ~3 ~-38 ~43 ~4 ~-34 minecraft:oak_leaves[persistent=true]
fill ~40 ~5 ~-37 ~42 ~5 ~-35 minecraft:oak_leaves[persistent=true]
setblock ~41 ~6 ~-36 minecraft:oak_leaves[persistent=true]
setblock ~41 ~5 ~-36 minecraft:oak_log
fill ~31 ~0 ~36 ~31 ~4 ~36 minecraft:oak_log
fill ~29 ~3 ~34 ~33 ~4 ~38 minecraft:oak_leaves[persistent=true]
fill ~30 ~5 ~35 ~32 ~5 ~37 minecraft:oak_leaves[persistent=true]
setblock ~31 ~6 ~36 minecraft:oak_leaves[persistent=true]
setblock ~31 ~5 ~36 minecraft:oak_log
fill ~14 ~0 ~22 ~14 ~4 ~22 minecraft:oak_log
fill ~12 ~3 ~20 ~16 ~4 ~24 minecraft:oak_leaves[persistent=true]
fill ~13 ~5 ~21 ~15 ~5 ~23 minecraft:oak_leaves[persistent=true]
setblock ~14 ~6 ~22 minecraft:oak_leaves[persistent=true]
setblock ~14 ~5 ~22 minecraft:oak_log
fill ~-41 ~0 ~9 ~-41 ~3 ~9 minecraft:oak_log
fill ~-43 ~2 ~7 ~-39 ~3 ~11 minecraft:oak_leaves[persistent=true]
fill ~-42 ~4 ~8 ~-40 ~4 ~10 minecraft:oak_leaves[persistent=true]
setblock ~-41 ~5 ~9 minecraft:oak_leaves[persistent=true]
setblock ~-41 ~4 ~9 minecraft:oak_log
fill ~19 ~0 ~8 ~19 ~3 ~8 minecraft:oak_log
fill ~17 ~2 ~6 ~21 ~3 ~10 minecraft:oak_leaves[persistent=true]
fill ~18 ~4 ~7 ~20 ~4 ~9 minecraft:oak_leaves[persistent=true]
setblock ~19 ~5 ~8 minecraft:oak_leaves[persistent=true]
setblock ~19 ~4 ~8 minecraft:oak_log
fill ~24 ~0 ~-6 ~24 ~3 ~-6 minecraft:oak_log
fill ~22 ~2 ~-8 ~26 ~3 ~-4 minecraft:oak_leaves[persistent=true]
fill ~23 ~4 ~-7 ~25 ~4 ~-5 minecraft:oak_leaves[persistent=true]
setblock ~24 ~5 ~-6 minecraft:oak_leaves[persistent=true]
setblock ~24 ~4 ~-6 minecraft:oak_log
fill ~-4 ~0 ~-5 ~-4 ~3 ~-5 minecraft:oak_log
fill ~-6 ~2 ~-7 ~-2 ~3 ~-3 minecraft:oak_leaves[persistent=true]
fill ~-5 ~4 ~-6 ~-3 ~4 ~-4 minecraft:oak_leaves[persistent=true]
setblock ~-4 ~5 ~-5 minecraft:oak_leaves[persistent=true]
setblock ~-4 ~4 ~-5 minecraft:oak_log
fill ~-4 ~0 ~21 ~-4 ~4 ~21 minecraft:oak_log
fill ~-6 ~3 ~19 ~-2 ~4 ~23 minecraft:oak_leaves[persistent=true]
fill ~-5 ~5 ~20 ~-3 ~5 ~22 minecraft:oak_leaves[persistent=true]
setblock ~-4 ~6 ~21 minecraft:oak_leaves[persistent=true]
setblock ~-4 ~5 ~21 minecraft:oak_log
fill ~-6 ~0 ~28 ~-6 ~3 ~28 minecraft:oak_log
fill ~-8 ~2 ~26 ~-4 ~3 ~30 minecraft:oak_leaves[persistent=true]
fill ~-7 ~4 ~27 ~-5 ~4 ~29 minecraft:oak_leaves[persistent=true]
setblock ~-6 ~5 ~28 minecraft:oak_leaves[persistent=true]
setblock ~-6 ~4 ~28 minecraft:oak_log
fill ~19 ~0 ~33 ~19 ~3 ~33 minecraft:oak_log
fill ~17 ~2 ~31 ~21 ~3 ~35 minecraft:oak_leaves[persistent=true]
fill ~18 ~4 ~32 ~20 ~4 ~34 minecraft:oak_leaves[persistent=true]
setblock ~19 ~5 ~33 minecraft:oak_leaves[persistent=true]
setblock ~19 ~4 ~33 minecraft:oak_log
fill ~5 ~0 ~-13 ~5 ~4 ~-13 minecraft:oak_log
fill ~3 ~3 ~-15 ~7 ~4 ~-11 minecraft:oak_leaves[persistent=true]
fill ~4 ~5 ~-14 ~6 ~5 ~-12 minecraft:oak_leaves[persistent=true]
setblock ~5 ~6 ~-13 minecraft:oak_leaves[persistent=true]
setblock ~5 ~5 ~-13 minecraft:oak_log
fill ~36 ~0 ~-25 ~36 ~3 ~-25 minecraft:oak_log
fill ~34 ~2 ~-27 ~38 ~3 ~-23 minecraft:oak_leaves[persistent=true]
fill ~35 ~4 ~-26 ~37 ~4 ~-24 minecraft:oak_leaves[persistent=true]
setblock ~36 ~5 ~-25 minecraft:oak_leaves[persistent=true]
setblock ~36 ~4 ~-25 minecraft:oak_log
fill ~29 ~0 ~17 ~29 ~4 ~17 minecraft:oak_log
fill ~27 ~3 ~15 ~31 ~4 ~19 minecraft:oak_leaves[persistent=true]
fill ~28 ~5 ~16 ~30 ~5 ~18 minecraft:oak_leaves[persistent=true]
setblock ~29 ~6 ~17 minecraft:oak_leaves[persistent=true]
setblock ~29 ~5 ~17 minecraft:oak_log
fill ~16 ~0 ~-37 ~16 ~3 ~-37 minecraft:oak_log
fill ~14 ~2 ~-39 ~18 ~3 ~-35 minecraft:oak_leaves[persistent=true]
fill ~15 ~4 ~-38 ~17 ~4 ~-36 minecraft:oak_leaves[persistent=true]
setblock ~16 ~5 ~-37 minecraft:oak_leaves[persistent=true]
setblock ~16 ~4 ~-37 minecraft:oak_log
setblock ~34 ~0 ~-16 minecraft:azure_bluet
setblock ~3 ~0 ~-16 minecraft:allium
setblock ~-3 ~0 ~9 minecraft:dandelion
setblock ~-22 ~0 ~-32 minecraft:dandelion
setblock ~-8 ~0 ~-11 minecraft:cornflower
setblock ~14 ~0 ~37 minecraft:short_grass
setblock ~-32 ~0 ~-11 minecraft:red_tulip
setblock ~-42 ~0 ~22 minecraft:cornflower
setblock ~40 ~0 ~-14 minecraft:fern
setblock ~27 ~0 ~-33 minecraft:azure_bluet
setblock ~32 ~0 ~38 minecraft:red_tulip
setblock ~44 ~0 ~-30 minecraft:azure_bluet
setblock ~-6 ~0 ~-35 minecraft:cornflower
setblock ~-32 ~0 ~11 minecraft:dandelion
setblock ~-24 ~0 ~29 minecraft:allium
setblock ~45 ~0 ~-38 minecraft:cornflower
setblock ~11 ~0 ~-34 minecraft:red_tulip
setblock ~31 ~0 ~26 minecraft:short_grass
setblock ~32 ~0 ~-34 minecraft:azure_bluet
setblock ~-10 ~0 ~29 minecraft:azure_bluet
setblock ~-33 ~0 ~31 minecraft:red_tulip
setblock ~24 ~0 ~16 minecraft:short_grass
setblock ~-3 ~0 ~24 minecraft:azure_bluet
setblock ~5 ~0 ~-16 minecraft:cornflower
setblock ~-44 ~0 ~4 minecraft:azure_bluet
setblock ~-4 ~0 ~8 minecraft:short_grass
setblock ~-14 ~0 ~36 minecraft:dandelion
setblock ~29 ~0 ~-34 minecraft:allium
setblock ~-39 ~0 ~37 minecraft:short_grass
setblock ~24 ~0 ~-29 minecraft:short_grass
setblock ~-6 ~0 ~33 minecraft:short_grass
setblock ~22 ~0 ~29 minecraft:short_grass
setblock ~-37 ~0 ~23 minecraft:short_grass
setblock ~-7 ~0 ~22 minecraft:azure_bluet
setblock ~33 ~0 ~-12 minecraft:fern
setblock ~33 ~0 ~31 minecraft:azure_bluet
setblock ~-17 ~0 ~4 minecraft:dandelion
setblock ~-6 ~0 ~-3 minecraft:pink_tulip
setblock ~17 ~0 ~-6 minecraft:short_grass
setblock ~-12 ~0 ~-37 minecraft:cornflower
setblock ~-31 ~0 ~27 minecraft:short_grass
setblock ~23 ~0 ~-35 minecraft:poppy
setblock ~12 ~0 ~-10 minecraft:oxeye_daisy
setblock ~-26 ~0 ~-9 minecraft:oxeye_daisy
setblock ~25 ~0 ~32 minecraft:short_grass
setblock ~34 ~0 ~-7 minecraft:oxeye_daisy
setblock ~23 ~0 ~-35 minecraft:cornflower
setblock ~37 ~0 ~-33 minecraft:short_grass
setblock ~-30 ~0 ~-30 minecraft:azure_bluet
setblock ~24 ~0 ~3 minecraft:pink_tulip
setblock ~36 ~0 ~-21 minecraft:dandelion
setblock ~-43 ~0 ~-11 minecraft:poppy
setblock ~23 ~0 ~-8 minecraft:short_grass
setblock ~9 ~0 ~40 minecraft:dandelion
setblock ~23 ~0 ~-38 minecraft:short_grass
setblock ~-9 ~0 ~-28 minecraft:dandelion
setblock ~-23 ~0 ~38 minecraft:cornflower
setblock ~-23 ~0 ~-38 minecraft:fern
setblock ~-9 ~0 ~22 minecraft:pink_tulip
setblock ~-40 ~0 ~7 minecraft:allium
setblock ~-3 ~0 ~19 minecraft:short_grass
setblock ~-10 ~0 ~-15 minecraft:red_tulip
setblock ~-3 ~0 ~-7 minecraft:azure_bluet
setblock ~7 ~0 ~24 minecraft:short_grass
setblock ~-37 ~0 ~15 minecraft:pink_tulip
setblock ~10 ~0 ~10 minecraft:pink_tulip
setblock ~41 ~0 ~35 minecraft:short_grass
setblock ~10 ~0 ~-20 minecraft:dandelion
setblock ~-30 ~0 ~-23 minecraft:pink_tulip
setblock ~10 ~0 ~-16 minecraft:allium
setblock ~-27 ~0 ~-4 minecraft:short_grass
setblock ~-3 ~0 ~-18 minecraft:oxeye_daisy
setblock ~-3 ~0 ~-29 minecraft:dandelion
setblock ~-36 ~0 ~23 minecraft:cornflower
setblock ~8 ~0 ~-37 minecraft:fern
setblock ~26 ~0 ~-39 minecraft:poppy
setblock ~37 ~0 ~-17 minecraft:oxeye_daisy
setblock ~19 ~0 ~22 minecraft:poppy
setblock ~-6 ~0 ~21 minecraft:dandelion
setblock ~18 ~0 ~30 minecraft:allium
setblock ~7 ~0 ~28 minecraft:short_grass
setblock ~27 ~0 ~9 minecraft:short_grass
setblock ~-4 ~0 ~31 minecraft:azure_bluet
setblock ~-45 ~0 ~-8 minecraft:poppy
setblock ~42 ~0 ~36 minecraft:pink_tulip
setblock ~12 ~0 ~-38 minecraft:short_grass
setblock ~-24 ~0 ~24 minecraft:short_grass
setblock ~-38 ~0 ~-12 minecraft:allium
setblock ~40 ~0 ~28 minecraft:short_grass
setblock ~25 ~0 ~-35 minecraft:fern
setblock ~26 ~0 ~-5 minecraft:azure_bluet
setblock ~34 ~0 ~-24 minecraft:cornflower
setblock ~19 ~0 ~22 minecraft:azure_bluet
setblock ~-44 ~0 ~23 minecraft:fern
setblock ~11 ~0 ~22 minecraft:azure_bluet
setblock ~-35 ~0 ~39 minecraft:short_grass
setblock ~-25 ~0 ~-14 minecraft:allium
setblock ~16 ~0 ~-6 minecraft:azure_bluet
setblock ~-6 ~0 ~19 minecraft:red_tulip
setblock ~21 ~0 ~13 minecraft:poppy
setblock ~17 ~0 ~8 minecraft:short_grass
setblock ~-10 ~0 ~27 minecraft:red_tulip
setblock ~-27 ~0 ~-34 minecraft:dandelion
setblock ~-31 ~0 ~6 minecraft:short_grass
setblock ~7 ~0 ~31 minecraft:fern
setblock ~16 ~0 ~11 minecraft:azure_bluet
setblock ~7 ~0 ~-22 minecraft:pink_tulip
setblock ~-6 ~0 ~-32 minecraft:allium
setblock ~14 ~0 ~-7 minecraft:short_grass
setblock ~18 ~0 ~-36 minecraft:fern
setblock ~-41 ~0 ~30 minecraft:allium
setblock ~18 ~0 ~-40 minecraft:short_grass
setblock ~-35 ~0 ~-8 minecraft:cornflower
setblock ~-24 ~0 ~-5 minecraft:red_tulip
setblock ~18 ~0 ~29 minecraft:red_tulip
setblock ~24 ~0 ~17 minecraft:pink_tulip
setblock ~9 ~0 ~37 minecraft:fern
setblock ~44 ~0 ~-28 minecraft:short_grass
setblock ~8 ~0 ~-13 minecraft:red_tulip
setblock ~-40 ~0 ~34 minecraft:allium
setblock ~3 ~0 ~28 minecraft:short_grass
setblock ~44 ~0 ~-29 minecraft:fern
setblock ~-12 ~0 ~32 minecraft:allium
setblock ~35 ~0 ~-4 minecraft:red_tulip
setblock ~17 ~0 ~6 minecraft:azure_bluet
setblock ~8 ~0 ~-28 minecraft:short_grass
setblock ~-19 ~0 ~-13 minecraft:short_grass
setblock ~-25 ~0 ~-32 minecraft:short_grass
setblock ~-39 ~0 ~-11 minecraft:poppy
setblock ~11 ~0 ~-22 minecraft:dandelion
setblock ~17 ~0 ~14 minecraft:poppy
setblock ~-31 ~0 ~-9 minecraft:short_grass
setblock ~21 ~0 ~20 minecraft:short_grass
setblock ~40 ~0 ~30 minecraft:pink_tulip
setblock ~-45 ~0 ~26 minecraft:short_grass
setblock ~-30 ~0 ~-3 minecraft:pink_tulip
setblock ~36 ~0 ~32 minecraft:short_grass
setblock ~-44 ~0 ~19 minecraft:oxeye_daisy
setblock ~39 ~0 ~-15 minecraft:pink_tulip
setblock ~-31 ~0 ~31 minecraft:short_grass
setblock ~8 ~0 ~19 minecraft:short_grass
setblock ~-21 ~0 ~-19 minecraft:cornflower
setblock ~-37 ~0 ~31 minecraft:red_tulip
setblock ~45 ~0 ~-12 minecraft:poppy
setblock ~-28 ~0 ~36 minecraft:azure_bluet
setblock ~-10 ~0 ~26 minecraft:pink_tulip
setblock ~34 ~0 ~27 minecraft:cornflower
setblock ~-21 ~0 ~3 minecraft:dandelion
setblock ~-13 ~0 ~-22 minecraft:dandelion
setblock ~-33 ~0 ~-17 minecraft:allium
setblock ~39 ~0 ~-17 minecraft:fern
setblock ~27 ~0 ~-34 minecraft:short_grass
setblock ~-36 ~0 ~-20 minecraft:allium
setblock ~-32 ~0 ~-38 minecraft:fern
setblock ~-22 ~0 ~-11 minecraft:poppy
setblock ~-9 ~0 ~-37 minecraft:dandelion
setblock ~36 ~0 ~-3 minecraft:short_grass
setblock ~4 ~0 ~-22 minecraft:short_grass
setblock ~6 ~0 ~-6 minecraft:short_grass
setblock ~35 ~0 ~9 minecraft:azure_bluet
setblock ~6 ~0 ~38 minecraft:allium
setblock ~-38 ~0 ~-39 minecraft:short_grass
setblock ~-12 ~0 ~-10 minecraft:red_tulip
setblock ~-29 ~0 ~-17 minecraft:red_tulip
setblock ~44 ~0 ~-17 minecraft:allium
setblock ~-37 ~0 ~5 minecraft:pink_tulip
setblock ~-3 ~0 ~-39 minecraft:short_grass
setblock ~-10 ~0 ~-32 minecraft:fern
setblock ~12 ~0 ~-14 minecraft:fern
setblock ~19 ~0 ~16 minecraft:azure_bluet
setblock ~37 ~0 ~26 minecraft:pink_tulip
setblock ~-6 ~0 ~-9 minecraft:short_grass
setblock ~-14 ~0 ~35 minecraft:azure_bluet
setblock ~20 ~0 ~24 minecraft:fern
setblock ~-28 ~0 ~-11 minecraft:short_grass
setblock ~-25 ~0 ~25 minecraft:cornflower
setblock ~10 ~0 ~38 minecraft:azure_bluet
setblock ~10 ~0 ~-20 minecraft:short_grass
setblock ~17 ~0 ~27 minecraft:cornflower
setblock ~-44 ~0 ~-39 minecraft:poppy
setblock ~-36 ~0 ~-20 minecraft:short_grass
setblock ~4 ~0 ~-16 minecraft:oxeye_daisy
setblock ~-13 ~0 ~-26 minecraft:short_grass
setblock ~-5 ~0 ~36 minecraft:red_tulip
setblock ~34 ~0 ~19 minecraft:pink_tulip
setblock ~13 ~0 ~-28 minecraft:pink_tulip
setblock ~-24 ~0 ~8 minecraft:azure_bluet
setblock ~-45 ~0 ~28 minecraft:poppy
setblock ~6 ~0 ~30 minecraft:allium
setblock ~20 ~0 ~11 minecraft:poppy
setblock ~-45 ~0 ~-36 minecraft:red_tulip
setblock ~10 ~0 ~34 minecraft:azure_bluet
setblock ~34 ~0 ~-12 minecraft:azure_bluet
setblock ~34 ~0 ~-19 minecraft:cornflower
setblock ~-33 ~0 ~-12 minecraft:red_tulip
setblock ~-37 ~0 ~-36 minecraft:short_grass
setblock ~16 ~0 ~31 minecraft:dandelion
setblock ~16 ~0 ~19 minecraft:fern
setblock ~-9 ~0 ~37 minecraft:azure_bluet
setblock ~-26 ~0 ~-21 minecraft:allium
setblock ~-40 ~0 ~26 minecraft:pink_tulip
setblock ~7 ~0 ~12 minecraft:allium
setblock ~25 ~0 ~14 minecraft:azure_bluet
setblock ~35 ~0 ~30 minecraft:azure_bluet
setblock ~24 ~0 ~32 minecraft:cornflower
setblock ~35 ~0 ~23 minecraft:pink_tulip
setblock ~-16 ~0 ~-31 minecraft:allium
setblock ~9 ~0 ~-31 minecraft:allium
setblock ~-35 ~0 ~9 minecraft:fern
setblock ~-30 ~0 ~23 minecraft:red_tulip
setblock ~20 ~0 ~36 minecraft:short_grass
setblock ~-24 ~0 ~38 minecraft:fern
setblock ~3 ~0 ~33 minecraft:pink_tulip
setblock ~-20 ~0 ~-13 minecraft:azure_bluet
setblock ~-5 ~0 ~-8 minecraft:azure_bluet
setblock ~-25 ~0 ~-33 minecraft:short_grass
setblock ~21 ~0 ~35 minecraft:short_grass
setblock ~42 ~0 ~12 minecraft:dandelion
setblock ~11 ~0 ~31 minecraft:poppy
setblock ~-6 ~0 ~-3 minecraft:allium
setblock ~7 ~0 ~13 minecraft:poppy
setblock ~-35 ~0 ~29 minecraft:oxeye_daisy
setblock ~-16 ~0 ~-33 minecraft:short_grass
setblock ~-28 ~0 ~-3 minecraft:poppy
setblock ~15 ~0 ~20 minecraft:dandelion
setblock ~-41 ~0 ~-20 minecraft:short_grass
setblock ~-29 ~0 ~31 minecraft:fern
setblock ~34 ~0 ~-32 minecraft:fern
setblock ~-17 ~0 ~24 minecraft:poppy
setblock ~-40 ~0 ~-37 minecraft:azure_bluet
setblock ~9 ~0 ~-9 minecraft:fern
setblock ~-13 ~0 ~-39 minecraft:azure_bluet
setblock ~32 ~0 ~-25 minecraft:short_grass
setblock ~-44 ~0 ~-26 minecraft:red_tulip
setblock ~-10 ~0 ~-11 minecraft:oxeye_daisy
setblock ~11 ~0 ~25 minecraft:azure_bluet
setblock ~-14 ~0 ~-19 minecraft:short_grass
setblock ~-35 ~0 ~4 minecraft:short_grass
setblock ~38 ~0 ~28 minecraft:allium
setblock ~45 ~0 ~-40 minecraft:short_grass
setblock ~24 ~0 ~-40 minecraft:red_tulip
setblock ~-15 ~0 ~8 minecraft:azure_bluet
setblock ~-12 ~0 ~-33 minecraft:cornflower
setblock ~-34 ~0 ~-11 minecraft:pink_tulip
setblock ~-30 ~0 ~-32 minecraft:dandelion
setblock ~-18 ~0 ~-23 minecraft:short_grass
setblock ~-44 ~0 ~-17 minecraft:azure_bluet
setblock ~-24 ~0 ~-24 minecraft:allium
setblock ~28 ~0 ~19 minecraft:fern
setblock ~-45 ~0 ~-11 minecraft:pink_tulip
setblock ~41 ~0 ~-30 minecraft:short_grass
setblock ~23 ~0 ~38 minecraft:cornflower
setblock ~-27 ~0 ~-35 minecraft:allium
setblock ~32 ~0 ~-39 minecraft:short_grass
setblock ~-15 ~0 ~-32 minecraft:pink_tulip
setblock ~-37 ~0 ~29 minecraft:dandelion
setblock ~-35 ~0 ~27 minecraft:red_tulip
setblock ~41 ~0 ~-25 minecraft:oxeye_daisy
setblock ~-6 ~0 ~10 minecraft:allium
setblock ~37 ~0 ~-18 minecraft:cornflower
setblock ~4 ~0 ~8 minecraft:red_tulip
setblock ~-24 ~0 ~7 minecraft:red_tulip
setblock ~27 ~0 ~30 minecraft:poppy
setblock ~17 ~0 ~15 minecraft:cornflower
setblock ~28 ~0 ~-7 minecraft:short_grass
setblock ~11 ~0 ~-24 minecraft:allium
setblock ~14 ~0 ~24 minecraft:short_grass
setblock ~-18 ~0 ~-9 minecraft:short_grass
setblock ~8 ~0 ~-20 minecraft:pink_tulip
setblock ~8 ~0 ~5 minecraft:oxeye_daisy
setblock ~-6 ~0 ~23 minecraft:dandelion
setblock ~42 ~0 ~-38 minecraft:dandelion
setblock ~-15 ~0 ~4 minecraft:poppy
setblock ~-37 ~0 ~30 minecraft:short_grass
setblock ~-40 ~0 ~-3 minecraft:cornflower
setblock ~37 ~0 ~-40 minecraft:dandelion
setblock ~23 ~0 ~-39 minecraft:cornflower
setblock ~-19 ~0 ~-9 minecraft:red_tulip
setblock ~42 ~0 ~13 minecraft:oxeye_daisy
setblock ~-28 ~0 ~31 minecraft:short_grass
setblock ~-13 ~0 ~-40 minecraft:short_grass
setblock ~8 ~0 ~-19 minecraft:red_tulip
setblock ~37 ~0 ~14 minecraft:fern
setblock ~5 ~0 ~29 minecraft:allium
setblock ~13 ~0 ~9 minecraft:short_grass
setblock ~-21 ~0 ~-20 minecraft:short_grass
setblock ~-17 ~0 ~-32 minecraft:fern
setblock ~-11 ~0 ~38 minecraft:allium
setblock ~40 ~0 ~-29 minecraft:red_tulip
setblock ~13 ~0 ~-3 minecraft:dandelion
setblock ~39 ~0 ~17 minecraft:short_grass
setblock ~-39 ~0 ~17 minecraft:short_grass
setblock ~-25 ~0 ~-20 minecraft:short_grass
setblock ~-28 ~0 ~9 minecraft:pink_tulip
setblock ~-22 ~0 ~-23 minecraft:fern
setblock ~-15 ~0 ~-26 minecraft:short_grass
setblock ~-45 ~0 ~19 minecraft:fern
setblock ~-8 ~0 ~11 minecraft:red_tulip
setblock ~-33 ~0 ~-13 minecraft:cornflower
setblock ~35 ~0 ~-34 minecraft:cornflower
setblock ~23 ~0 ~17 minecraft:fern
setblock ~10 ~0 ~-13 minecraft:cornflower
setblock ~-24 ~0 ~6 minecraft:short_grass
setblock ~-20 ~0 ~9 minecraft:short_grass
setblock ~-23 ~0 ~-3 minecraft:short_grass
setblock ~-15 ~0 ~18 minecraft:short_grass
setblock ~-19 ~0 ~-21 minecraft:oxeye_daisy
setblock ~42 ~0 ~-18 minecraft:dandelion
setblock ~14 ~0 ~25 minecraft:red_tulip
setblock ~-5 ~0 ~13 minecraft:red_tulip
setblock ~12 ~0 ~12 minecraft:short_grass
setblock ~4 ~0 ~-15 minecraft:short_grass
setblock ~36 ~0 ~-6 minecraft:short_grass
setblock ~-15 ~0 ~14 minecraft:short_grass
setblock ~16 ~0 ~-39 minecraft:pink_tulip
setblock ~31 ~0 ~-7 minecraft:cornflower
setblock ~8 ~0 ~-11 minecraft:fern
setblock ~-35 ~0 ~-18 minecraft:cornflower
setblock ~5 ~0 ~-22 minecraft:azure_bluet
setblock ~-45 ~0 ~-9 minecraft:red_tulip
setblock ~-24 ~0 ~-23 minecraft:short_grass
setblock ~-18 ~0 ~30 minecraft:poppy
setblock ~-6 ~0 ~-16 minecraft:dandelion
setblock ~-10 ~0 ~-25 minecraft:poppy
setblock ~-27 ~0 ~33 minecraft:short_grass
setblock ~39 ~0 ~25 minecraft:allium
setblock ~36 ~0 ~-29 minecraft:allium
setblock ~-17 ~0 ~37 minecraft:oxeye_daisy
setblock ~4 ~0 ~33 minecraft:dandelion
setblock ~7 ~0 ~38 minecraft:oxeye_daisy
setblock ~-12 ~0 ~36 minecraft:pink_tulip
setblock ~12 ~0 ~15 minecraft:red_tulip
setblock ~-41 ~0 ~20 minecraft:short_grass
setblock ~9 ~0 ~21 minecraft:azure_bluet
setblock ~17 ~0 ~16 minecraft:poppy
setblock ~-9 ~0 ~-13 minecraft:fern
setblock ~16 ~0 ~20 minecraft:short_grass
setblock ~18 ~0 ~18 minecraft:cornflower
setblock ~44 ~0 ~38 minecraft:short_grass
setblock ~-16 ~0 ~-15 minecraft:dandelion
setblock ~4 ~0 ~-21 minecraft:oxeye_daisy
setblock ~43 ~0 ~11 minecraft:oxeye_daisy
setblock ~28 ~0 ~31 minecraft:short_grass
setblock ~-4 ~0 ~-7 minecraft:short_grass
setblock ~-45 ~0 ~-3 minecraft:short_grass
setblock ~38 ~0 ~-3 minecraft:poppy
setblock ~-13 ~0 ~-9 minecraft:short_grass
setblock ~8 ~0 ~-19 minecraft:short_grass
setblock ~35 ~0 ~40 minecraft:oxeye_daisy
setblock ~28 ~0 ~-27 minecraft:poppy
setblock ~-45 ~0 ~23 minecraft:pink_tulip
setblock ~-7 ~0 ~-16 minecraft:fern
setblock ~40 ~0 ~33 minecraft:allium
setblock ~-8 ~0 ~6 minecraft:azure_bluet
setblock ~-44 ~0 ~-10 minecraft:short_grass
setblock ~15 ~0 ~27 minecraft:red_tulip
setblock ~11 ~0 ~-17 minecraft:pink_tulip
setblock ~30 ~0 ~7 minecraft:pink_tulip
setblock ~41 ~0 ~-29 minecraft:dandelion
setblock ~-20 ~0 ~-8 minecraft:poppy
setblock ~30 ~0 ~13 minecraft:pink_tulip
setblock ~41 ~0 ~-13 minecraft:red_tulip
setblock ~26 ~0 ~18 minecraft:azure_bluet
setblock ~-40 ~0 ~-37 minecraft:pink_tulip
setblock ~-14 ~0 ~-3 minecraft:poppy
setblock ~-22 ~0 ~32 minecraft:short_grass
setblock ~25 ~0 ~-34 minecraft:azure_bluet
setblock ~-20 ~0 ~5 minecraft:fern
setblock ~-7 ~0 ~-37 minecraft:short_grass
setblock ~-14 ~0 ~-15 minecraft:fern
setblock ~-7 ~0 ~22 minecraft:short_grass
setblock ~-4 ~0 ~6 minecraft:poppy
setblock ~-37 ~0 ~13 minecraft:pink_tulip
setblock ~5 ~0 ~35 minecraft:poppy
setblock ~-17 ~0 ~-30 minecraft:allium
setblock ~-16 ~0 ~6 minecraft:red_tulip
setblock ~13 ~0 ~34 minecraft:allium
setblock ~37 ~0 ~-39 minecraft:cornflower
setblock ~24 ~0 ~11 minecraft:poppy
setblock ~20 ~0 ~-39 minecraft:cornflower
setblock ~11 ~0 ~-21 minecraft:tall_grass[half=lower]
setblock ~11 ~1 ~-21 minecraft:tall_grass[half=upper]
setblock ~4 ~0 ~-38 minecraft:tall_grass[half=lower]
setblock ~4 ~1 ~-38 minecraft:tall_grass[half=upper]
setblock ~23 ~0 ~22 minecraft:tall_grass[half=lower]
setblock ~23 ~1 ~22 minecraft:tall_grass[half=upper]
setblock ~22 ~0 ~40 minecraft:tall_grass[half=lower]
setblock ~22 ~1 ~40 minecraft:tall_grass[half=upper]
setblock ~39 ~0 ~-34 minecraft:tall_grass[half=lower]
setblock ~39 ~1 ~-34 minecraft:tall_grass[half=upper]
setblock ~-9 ~0 ~24 minecraft:tall_grass[half=lower]
setblock ~-9 ~1 ~24 minecraft:tall_grass[half=upper]
setblock ~-10 ~0 ~19 minecraft:tall_grass[half=lower]
setblock ~-10 ~1 ~19 minecraft:tall_grass[half=upper]
setblock ~26 ~0 ~18 minecraft:tall_grass[half=lower]
setblock ~26 ~1 ~18 minecraft:tall_grass[half=upper]
setblock ~-24 ~0 ~35 minecraft:tall_grass[half=lower]
setblock ~-24 ~1 ~35 minecraft:tall_grass[half=upper]
setblock ~-34 ~0 ~-16 minecraft:tall_grass[half=lower]
setblock ~-34 ~1 ~-16 minecraft:tall_grass[half=upper]
setblock ~-4 ~0 ~15 minecraft:tall_grass[half=lower]
setblock ~-4 ~1 ~15 minecraft:tall_grass[half=upper]
setblock ~-4 ~0 ~-17 minecraft:tall_grass[half=lower]
setblock ~-4 ~1 ~-17 minecraft:tall_grass[half=upper]
setblock ~10 ~0 ~27 minecraft:tall_grass[half=lower]
setblock ~10 ~1 ~27 minecraft:tall_grass[half=upper]
setblock ~44 ~0 ~-21 minecraft:tall_grass[half=lower]
setblock ~44 ~1 ~-21 minecraft:tall_grass[half=upper]
setblock ~8 ~0 ~16 minecraft:tall_grass[half=lower]
setblock ~8 ~1 ~16 minecraft:tall_grass[half=upper]
setblock ~13 ~0 ~5 minecraft:tall_grass[half=lower]
setblock ~13 ~1 ~5 minecraft:tall_grass[half=upper]
setblock ~10 ~0 ~-25 minecraft:tall_grass[half=lower]
setblock ~10 ~1 ~-25 minecraft:tall_grass[half=upper]
setblock ~44 ~0 ~-28 minecraft:tall_grass[half=lower]
setblock ~44 ~1 ~-28 minecraft:tall_grass[half=upper]
setblock ~9 ~0 ~9 minecraft:tall_grass[half=lower]
setblock ~9 ~1 ~9 minecraft:tall_grass[half=upper]
setblock ~27 ~0 ~-39 minecraft:tall_grass[half=lower]
setblock ~27 ~1 ~-39 minecraft:tall_grass[half=upper]
setblock ~42 ~0 ~-23 minecraft:tall_grass[half=lower]
setblock ~42 ~1 ~-23 minecraft:tall_grass[half=upper]
setblock ~7 ~0 ~-40 minecraft:tall_grass[half=lower]
setblock ~7 ~1 ~-40 minecraft:tall_grass[half=upper]
setblock ~42 ~0 ~35 minecraft:tall_grass[half=lower]
setblock ~42 ~1 ~35 minecraft:tall_grass[half=upper]
setblock ~-10 ~0 ~19 minecraft:tall_grass[half=lower]
setblock ~-10 ~1 ~19 minecraft:tall_grass[half=upper]
setblock ~-44 ~0 ~25 minecraft:tall_grass[half=lower]
setblock ~-44 ~1 ~25 minecraft:tall_grass[half=upper]
setblock ~29 ~0 ~13 minecraft:tall_grass[half=lower]
setblock ~29 ~1 ~13 minecraft:tall_grass[half=upper]
setblock ~-16 ~0 ~9 minecraft:tall_grass[half=lower]
setblock ~-16 ~1 ~9 minecraft:tall_grass[half=upper]
setblock ~-8 ~0 ~-39 minecraft:tall_grass[half=lower]
setblock ~-8 ~1 ~-39 minecraft:tall_grass[half=upper]
setblock ~-4 ~0 ~-31 minecraft:tall_grass[half=lower]
setblock ~-4 ~1 ~-31 minecraft:tall_grass[half=upper]
setblock ~-11 ~0 ~34 minecraft:tall_grass[half=lower]
setblock ~-11 ~1 ~34 minecraft:tall_grass[half=upper]
setblock ~6 ~0 ~9 minecraft:tall_grass[half=lower]
setblock ~6 ~1 ~9 minecraft:tall_grass[half=upper]
setblock ~18 ~0 ~22 minecraft:tall_grass[half=lower]
setblock ~18 ~1 ~22 minecraft:tall_grass[half=upper]
setblock ~30 ~0 ~25 minecraft:tall_grass[half=lower]
setblock ~30 ~1 ~25 minecraft:tall_grass[half=upper]
setblock ~16 ~0 ~-39 minecraft:tall_grass[half=lower]
setblock ~16 ~1 ~-39 minecraft:tall_grass[half=upper]
setblock ~-30 ~0 ~-16 minecraft:tall_grass[half=lower]
setblock ~-30 ~1 ~-16 minecraft:tall_grass[half=upper]
setblock ~24 ~0 ~-32 minecraft:tall_grass[half=lower]
setblock ~24 ~1 ~-32 minecraft:tall_grass[half=upper]
setblock ~31 ~0 ~-5 minecraft:tall_grass[half=lower]
setblock ~31 ~1 ~-5 minecraft:tall_grass[half=upper]
setblock ~6 ~0 ~22 minecraft:tall_grass[half=lower]
setblock ~6 ~1 ~22 minecraft:tall_grass[half=upper]
setblock ~-15 ~0 ~37 minecraft:tall_grass[half=lower]
setblock ~-15 ~1 ~37 minecraft:tall_grass[half=upper]
setblock ~-27 ~0 ~-31 minecraft:tall_grass[half=lower]
setblock ~-27 ~1 ~-31 minecraft:tall_grass[half=upper]
setblock ~-6 ~0 ~16 minecraft:tall_grass[half=lower]
setblock ~-6 ~1 ~16 minecraft:tall_grass[half=upper]
setblock ~36 ~0 ~6 minecraft:tall_grass[half=lower]
setblock ~36 ~1 ~6 minecraft:tall_grass[half=upper]
setblock ~33 ~0 ~35 minecraft:tall_grass[half=lower]
setblock ~33 ~1 ~35 minecraft:tall_grass[half=upper]
setblock ~-26 ~0 ~34 minecraft:tall_grass[half=lower]
setblock ~-26 ~1 ~34 minecraft:tall_grass[half=upper]
setblock ~15 ~0 ~36 minecraft:tall_grass[half=lower]
setblock ~15 ~1 ~36 minecraft:tall_grass[half=upper]
setblock ~10 ~0 ~22 minecraft:tall_grass[half=lower]
setblock ~10 ~1 ~22 minecraft:tall_grass[half=upper]
setblock ~-11 ~0 ~-30 minecraft:tall_grass[half=lower]
setblock ~-11 ~1 ~-30 minecraft:tall_grass[half=upper]
setblock ~-17 ~0 ~-6 minecraft:tall_grass[half=lower]
setblock ~-17 ~1 ~-6 minecraft:tall_grass[half=upper]
setblock ~8 ~0 ~35 minecraft:tall_grass[half=lower]
setblock ~8 ~1 ~35 minecraft:tall_grass[half=upper]
setblock ~21 ~0 ~23 minecraft:tall_grass[half=lower]
setblock ~21 ~1 ~23 minecraft:tall_grass[half=upper]
setblock ~-44 ~0 ~37 minecraft:tall_grass[half=lower]
setblock ~-44 ~1 ~37 minecraft:tall_grass[half=upper]
setblock ~-19 ~0 ~27 minecraft:tall_grass[half=lower]
setblock ~-19 ~1 ~27 minecraft:tall_grass[half=upper]
setblock ~-39 ~0 ~33 minecraft:tall_grass[half=lower]
setblock ~-39 ~1 ~33 minecraft:tall_grass[half=upper]
setblock ~-19 ~0 ~33 minecraft:tall_grass[half=lower]
setblock ~-19 ~1 ~33 minecraft:tall_grass[half=upper]
setblock ~21 ~0 ~33 minecraft:tall_grass[half=lower]
setblock ~21 ~1 ~33 minecraft:tall_grass[half=upper]
setblock ~-34 ~0 ~-39 minecraft:tall_grass[half=lower]
setblock ~-34 ~1 ~-39 minecraft:tall_grass[half=upper]
setblock ~14 ~0 ~40 minecraft:tall_grass[half=lower]
setblock ~14 ~1 ~40 minecraft:tall_grass[half=upper]
setblock ~-14 ~0 ~20 minecraft:tall_grass[half=lower]
setblock ~-14 ~1 ~20 minecraft:tall_grass[half=upper]
setblock ~-25 ~0 ~35 minecraft:tall_grass[half=lower]
setblock ~-25 ~1 ~35 minecraft:tall_grass[half=upper]
setblock ~38 ~0 ~6 minecraft:tall_grass[half=lower]
setblock ~38 ~1 ~6 minecraft:tall_grass[half=upper]
setblock ~5 ~0 ~-31 minecraft:tall_grass[half=lower]
setblock ~5 ~1 ~-31 minecraft:tall_grass[half=upper]
setblock ~-42 ~0 ~14 minecraft:tall_grass[half=lower]
setblock ~-42 ~1 ~14 minecraft:tall_grass[half=upper]
setblock ~13 ~0 ~30 minecraft:tall_grass[half=lower]
setblock ~13 ~1 ~30 minecraft:tall_grass[half=upper]
setblock ~34 ~0 ~23 minecraft:tall_grass[half=lower]
setblock ~34 ~1 ~23 minecraft:tall_grass[half=upper]
setblock ~42 ~0 ~-7 minecraft:tall_grass[half=lower]
setblock ~42 ~1 ~-7 minecraft:tall_grass[half=upper]
setblock ~44 ~0 ~8 minecraft:tall_grass[half=lower]
setblock ~44 ~1 ~8 minecraft:tall_grass[half=upper]
setblock ~39 ~0 ~-25 minecraft:tall_grass[half=lower]
setblock ~39 ~1 ~-25 minecraft:tall_grass[half=upper]
setblock ~33 ~0 ~28 minecraft:tall_grass[half=lower]
setblock ~33 ~1 ~28 minecraft:tall_grass[half=upper]
setblock ~-17 ~0 ~-36 minecraft:tall_grass[half=lower]
setblock ~-17 ~1 ~-36 minecraft:tall_grass[half=upper]
setblock ~-45 ~0 ~-4 minecraft:tall_grass[half=lower]
setblock ~-45 ~1 ~-4 minecraft:tall_grass[half=upper]
setblock ~24 ~0 ~10 minecraft:tall_grass[half=lower]
setblock ~24 ~1 ~10 minecraft:tall_grass[half=upper]
setblock ~-35 ~0 ~13 minecraft:tall_grass[half=lower]
setblock ~-35 ~1 ~13 minecraft:tall_grass[half=upper]
setblock ~-23 ~0 ~5 minecraft:tall_grass[half=lower]
setblock ~-23 ~1 ~5 minecraft:tall_grass[half=upper]
setblock ~23 ~0 ~18 minecraft:tall_grass[half=lower]
setblock ~23 ~1 ~18 minecraft:tall_grass[half=upper]
setblock ~9 ~0 ~39 minecraft:tall_grass[half=lower]
setblock ~9 ~1 ~39 minecraft:tall_grass[half=upper]
setblock ~-37 ~0 ~12 minecraft:tall_grass[half=lower]
setblock ~-37 ~1 ~12 minecraft:tall_grass[half=upper]
setblock ~3 ~0 ~-22 minecraft:tall_grass[half=lower]
setblock ~3 ~1 ~-22 minecraft:tall_grass[half=upper]
setblock ~-44 ~0 ~20 minecraft:tall_grass[half=lower]
setblock ~-44 ~1 ~20 minecraft:tall_grass[half=upper]
setblock ~-10 ~0 ~3 minecraft:tall_grass[half=lower]
setblock ~-10 ~1 ~3 minecraft:tall_grass[half=upper]
setblock ~-16 ~0 ~36 minecraft:tall_grass[half=lower]
setblock ~-16 ~1 ~36 minecraft:tall_grass[half=upper]
setblock ~-44 ~0 ~-5 minecraft:tall_grass[half=lower]
setblock ~-44 ~1 ~-5 minecraft:tall_grass[half=upper]
setblock ~-29 ~0 ~-12 minecraft:tall_grass[half=lower]
setblock ~-29 ~1 ~-12 minecraft:tall_grass[half=upper]
setblock ~33 ~0 ~24 minecraft:tall_grass[half=lower]
setblock ~33 ~1 ~24 minecraft:tall_grass[half=upper]
setblock ~-19 ~0 ~-25 minecraft:tall_grass[half=lower]
setblock ~-19 ~1 ~-25 minecraft:tall_grass[half=upper]
setblock ~12 ~0 ~28 minecraft:tall_grass[half=lower]
setblock ~12 ~1 ~28 minecraft:tall_grass[half=upper]
setblock ~-12 ~0 ~-8 minecraft:tall_grass[half=lower]
setblock ~-12 ~1 ~-8 minecraft:tall_grass[half=upper]
setblock ~22 ~0 ~-6 minecraft:tall_grass[half=lower]
setblock ~22 ~1 ~-6 minecraft:tall_grass[half=upper]
setblock ~-28 ~0 ~-10 minecraft:tall_grass[half=lower]
setblock ~-28 ~1 ~-10 minecraft:tall_grass[half=upper]
setblock ~40 ~0 ~12 minecraft:tall_grass[half=lower]
setblock ~40 ~1 ~12 minecraft:tall_grass[half=upper]
setblock ~-24 ~0 ~24 minecraft:tall_grass[half=lower]
setblock ~-24 ~1 ~24 minecraft:tall_grass[half=upper]
