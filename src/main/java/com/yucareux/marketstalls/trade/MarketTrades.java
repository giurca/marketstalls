package com.yucareux.marketstalls.trade;

import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffers;

/**
 * Single flat catalog of every Market Stall trade. Right-clicking the block constructs
 * a fresh {@link MerchantOffers} via {@link #buildOffers(RandomSource)}; each item is
 * emitted as four currency variants (emerald / diamond / oak log / spruce log) by
 * {@link TradeBuilder#common}. Premium items emit an emerald-only offer.
 *
 * <p>Curated from the original eight-stall split:
 * Food Cart · Lumber Cart · Hardware · Mason · Botanist · Apothecary · Cartographer · Curiosities.
 * The original level-tiered structure is gone (no merchant XP without a villager); higher-priced
 * items just cost more.
 */
public final class MarketTrades {

   public static MerchantOffers buildOffers(RandomSource random) {
      TradeBuilder b = new TradeBuilder(random);

      // ── Food Cart ──────────────────────────────────────────────────────────────
      b.common(1, Items.WHEAT_SEEDS, 8, 16);
      b.common(1, Items.BEETROOT_SEEDS, 8, 16);
      b.common(1, Items.PUMPKIN_SEEDS, 4, 16);
      b.common(1, Items.MELON_SEEDS, 4, 16);
      b.common(2, Items.CARROT, 8, 16);
      b.common(2, Items.POTATO, 8, 16);
      b.commonModded(2, "farmersdelight:rice", 8, 16);
      b.commonModded(2, "farmersdelight:cabbage_seeds", 4, 16);
      b.commonModded(2, "farmersdelight:onion", 4, 16);
      b.commonModded(2, "farmersdelight:tomato_seeds", 4, 16);
      b.common(2, Items.SUGAR_CANE, 8, 12);
      b.common(2, Items.COCOA_BEANS, 8, 12);
      b.common(3, Items.HONEYCOMB, 4, 12);
      b.common(3, Items.HONEY_BOTTLE, 2, 12);
      b.commonModded(3, "farmersdelight:wheat_dough", 8, 12);
      b.commonModded(3, "farmersdelight:cooking_pot", 1, 4);
      b.commonModded(3, "farmersdelight:skillet", 1, 4);
      b.commonModded(3, "farmersdelight:cutting_board", 1, 4);
      b.common(4, Items.PUMPKIN_PIE, 4, 12);
      b.common(4, Items.CAKE, 1, 6);
      b.common(4, Items.RABBIT_STEW, 2, 8);
      b.common(5, Items.BEETROOT_SOUP, 4, 12);
      b.common(5, Items.MUSHROOM_STEW, 4, 12);
      b.common(6, Items.BREAD, 16, 12);
      b.commonModded(5, "farmersdelight:bacon_and_eggs", 4, 12);
      b.commonModded(5, "farmersdelight:pasta_with_meatballs", 4, 12);
      b.commonModded(5, "farmersdelight:vegetable_soup", 4, 12);
      b.common(3, Items.SUSPICIOUS_STEW, 4, 8);
      b.common(3, Items.GLOW_BERRIES, 8, 8);
      b.common(3, Items.SWEET_BERRIES, 8, 8);
      b.common(8, Items.GOLDEN_CARROT, 8, 12);
      b.common(8, Items.GOLDEN_APPLE, 1, 4);
      b.commonModded(3, "farmersdelight:dumplings", 4, 8);
      b.commonModded(3, "farmersdelight:roasted_mutton_chops", 4, 8);
      b.commonModded(3, "farmersdelight:fried_rice", 4, 8);
      b.commonModded(6, "farmersdelight:rice_roll_medley_block", 1, 4);
      b.commonModded(6, "farmersdelight:roast_chicken_block", 1, 4);
      b.commonModded(6, "farmersdelight:stuffed_pumpkin_block", 1, 4);
      b.premium(4, Items.ENCHANTED_GOLDEN_APPLE, 1, 2);

      // ── Lumber Cart ───────────────────────────────────────────────────────────
      b.common(1, Items.OAK_LOG, 16, 16);
      b.common(1, Items.BIRCH_LOG, 16, 16);
      b.common(1, Items.SPRUCE_LOG, 16, 16);
      b.common(1, Items.JUNGLE_LOG, 16, 16);
      b.common(1, Items.ACACIA_LOG, 16, 16);
      b.common(2, Items.OAK_SAPLING, 4, 16);
      b.common(2, Items.BIRCH_SAPLING, 4, 16);
      b.common(2, Items.SPRUCE_SAPLING, 4, 16);
      b.common(2, Items.JUNGLE_SAPLING, 4, 16);
      b.common(2, Items.ACACIA_SAPLING, 4, 16);
      b.common(3, Items.MANGROVE_LOG, 16, 12);
      b.common(3, Items.MANGROVE_PROPAGULE, 4, 12);
      b.common(3, Items.BAMBOO_BLOCK, 16, 12);
      b.common(3, Items.BAMBOO, 16, 12);
      b.common(3, Items.STRIPPED_OAK_LOG, 16, 12);
      b.common(3, Items.STRIPPED_BIRCH_LOG, 16, 12);
      b.common(3, Items.STRIPPED_SPRUCE_LOG, 16, 12);
      b.common(3, Items.STRIPPED_JUNGLE_LOG, 16, 12);
      // Rare-biome saplings — the actual reason this catalog exists for many players.
      b.common(3, Items.CHERRY_SAPLING, 2, 8);
      b.common(3, Items.DARK_OAK_SAPLING, 2, 8);
      b.common(3, Items.AZALEA, 2, 8);
      b.common(3, Items.FLOWERING_AZALEA, 2, 8);
      b.commonModded(3, "minecraft:pale_oak_sapling", 2, 8);
      b.common(5, Items.CHERRY_LOG, 16, 8);
      b.common(5, Items.DARK_OAK_LOG, 16, 8);
      b.common(5, Items.CRIMSON_STEM, 16, 8);
      b.common(5, Items.WARPED_STEM, 16, 8);
      b.commonModded(5, "minecraft:pale_oak_log", 16, 8);
      b.commonModded(5, "minecraft:resin_clump", 8, 8);
      b.common(6, Items.WARPED_HYPHAE, 16, 6);
      b.common(6, Items.CRIMSON_HYPHAE, 16, 6);
      b.common(6, Items.SHROOMLIGHT, 8, 6);

      // ── Hardware Stall (Blaze Burner included as requested) ───────────────────
      b.common(1, Items.IRON_INGOT, 4, 16);
      b.common(1, Items.COPPER_INGOT, 8, 16);
      b.common(1, Items.GOLD_INGOT, 4, 16);
      b.common(1, Items.COAL, 16, 16);
      b.common(2, Items.REDSTONE, 16, 16);
      b.common(2, Items.LAPIS_LAZULI, 8, 16);
      b.commonModded(2, "create:zinc_ingot", 4, 16);
      b.commonModded(2, "create:andesite_alloy", 16, 16);
      b.common(3, Items.IRON_BLOCK, 1, 12);
      b.common(3, Items.COPPER_BLOCK, 1, 12);
      b.common(4, Items.GOLD_BLOCK, 1, 12);
      b.commonModded(3, "create:brass_ingot", 4, 12);
      b.commonModded(3, "create:zinc_block", 1, 12);
      b.commonModded(3, "create:brass_block", 1, 12);
      b.commonModded(3, "tfmg:bauxite", 8, 12);
      b.commonModded(3, "tfmg:lead_ore", 8, 12);
      b.commonModded(3, "tfmg:rubber", 8, 12);
      b.commonModded(3, "immersiveengineering:raw_aluminum", 8, 12);
      b.commonModded(3, "immersiveengineering:raw_lead", 8, 12);
      b.commonModded(3, "immersiveengineering:raw_silver", 8, 12);
      b.commonModded(3, "immersiveengineering:raw_nickel", 8, 12);
      // Headline trade — Blaze Burner.
      b.commonModded(5, "create:blaze_burner", 1, 4);
      b.commonModded(3, "create:empty_blaze_burner", 1, 4);
      b.commonModded(3, "create:goggles", 1, 4);
      b.commonModded(5, "create:wrench", 1, 4);
      b.commonModded(3, "immersiveengineering:storage_aluminum", 1, 8);
      b.commonModded(3, "tfmg:steel_ingot", 4, 8);
      b.commonModded(4, "tfmg:bronze_ingot", 4, 8);
      b.common(5, Items.IRON_PICKAXE, 1, 4);
      b.common(5, Items.IRON_AXE, 1, 4);
      b.common(10, Items.NETHERITE_SCRAP, 1, 4);
      b.common(6, Items.ANCIENT_DEBRIS, 1, 4);
      b.commonModded(6, "tfmg:crude_oil_bucket", 1, 8);
      b.commonModded(6, "tfmg:sulfur", 8, 8);
      b.commonModded(6, "tfmg:industrial_iron_block", 1, 8);
      b.commonModded(6, "immersiveengineering:storage_steel", 1, 8);
      b.commonModded(6, "immersiveengineering:storage_uranium", 1, 8);
      b.premium(3, Items.NETHERITE_INGOT, 1, 4);
      b.premium(2, Items.DIAMOND_BLOCK, 1, 4);
      b.premiumModded(4, "create:precision_mechanism", 1, 4);
      b.premiumModded(4, "create:rose_quartz", 8, 6);
      b.premiumModded(5, "createaddition:capacitor", 1, 4);

      // ── Mason's Stall ─────────────────────────────────────────────────────────
      b.common(1, Items.STONE, 32, 16);
      b.common(1, Items.COBBLESTONE, 32, 16);
      b.common(1, Items.GRANITE, 16, 16);
      b.common(1, Items.DIORITE, 16, 16);
      b.common(1, Items.ANDESITE, 16, 16);
      b.common(1, Items.DEEPSLATE, 16, 16);
      b.common(2, Items.TUFF, 16, 16);
      b.common(2, Items.CALCITE, 16, 16);
      b.common(3, Items.POLISHED_DEEPSLATE, 16, 12);
      b.common(3, Items.POLISHED_TUFF, 16, 12);
      b.common(3, Items.POLISHED_GRANITE, 16, 12);
      b.common(3, Items.SMOOTH_BASALT, 16, 12);
      b.common(3, Items.AMETHYST_BLOCK, 4, 12);
      b.common(3, Items.AMETHYST_SHARD, 8, 12);
      b.common(4, Items.BUDDING_AMETHYST, 1, 4);
      b.common(3, Items.SCULK, 8, 8);
      b.common(3, Items.SCULK_VEIN, 16, 8);
      b.common(4, Items.SCULK_CATALYST, 1, 4);
      b.common(4, Items.SCULK_SHRIEKER, 1, 4);
      b.common(4, Items.SCULK_SENSOR, 1, 4);
      b.common(4, Items.CALIBRATED_SCULK_SENSOR, 1, 4);
      b.common(6, Items.REINFORCED_DEEPSLATE, 1, 4);
      b.common(3, Items.COPPER_BULB, 4, 8);
      b.common(3, Items.HEAVY_CORE, 1, 4);
      b.common(3, Items.TRIAL_SPAWNER, 1, 4);
      b.common(3, Items.VAULT, 1, 4);
      b.common(3, Items.CHISELED_TUFF, 4, 8);
      b.premium(3, Items.ECHO_SHARD, 4, 6);
      b.premium(2, Items.TUFF_BRICKS, 32, 6);

      // ── Botanist's Stall ──────────────────────────────────────────────────────
      b.common(1, Items.DANDELION, 8, 16);
      b.common(1, Items.POPPY, 8, 16);
      b.common(1, Items.BLUE_ORCHID, 8, 16);
      b.common(1, Items.AZURE_BLUET, 8, 16);
      b.common(1, Items.OXEYE_DAISY, 8, 16);
      b.common(1, Items.CORNFLOWER, 8, 16);
      b.common(1, Items.LILY_OF_THE_VALLEY, 8, 16);
      b.common(1, Items.RED_TULIP, 8, 16);
      b.common(2, Items.SUNFLOWER, 4, 12);
      b.common(2, Items.PEONY, 4, 12);
      b.common(2, Items.LILAC, 4, 12);
      b.common(2, Items.ROSE_BUSH, 4, 12);
      b.common(2, Items.KELP, 16, 12);
      b.common(2, Items.SEA_PICKLE, 8, 12);
      b.common(3, Items.BROWN_MUSHROOM, 8, 12);
      b.common(3, Items.RED_MUSHROOM, 8, 12);
      b.common(3, Items.PINK_PETALS, 8, 8);
      b.common(3, Items.WITHER_ROSE, 1, 4);
      b.common(3, Items.SPORE_BLOSSOM, 4, 8);
      b.common(4, Items.TORCHFLOWER_SEEDS, 4, 8);
      b.common(4, Items.PITCHER_POD, 4, 8);
      b.common(6, Items.RED_MUSHROOM_BLOCK, 4, 6);
      b.common(6, Items.BROWN_MUSHROOM_BLOCK, 4, 6);
      b.common(6, Items.MUSHROOM_STEM, 4, 6);
      b.common(6, Items.WARPED_FUNGUS, 4, 6);
      b.common(6, Items.CRIMSON_FUNGUS, 4, 6);
      b.common(6, Items.NETHER_WART, 8, 6);
      b.common(6, Items.TWISTING_VINES, 8, 6);
      b.common(6, Items.WEEPING_VINES, 8, 6);
      b.premium(3, Items.CHORUS_FLOWER, 4, 4);
      b.premium(3, Items.CHORUS_PLANT, 4, 4);
      b.premium(4, Items.MOSS_BLOCK, 16, 6);
      b.premium(5, Items.MYCELIUM, 8, 4);

      // ── Apothecary ────────────────────────────────────────────────────────────
      b.common(1, Items.STRING, 16, 16);
      b.common(1, Items.SPIDER_EYE, 4, 16);
      b.common(1, Items.BONE, 16, 16);
      b.common(1, Items.GUNPOWDER, 8, 16);
      b.common(1, Items.ROTTEN_FLESH, 16, 16);
      b.common(2, Items.SLIME_BALL, 8, 16);
      b.common(2, Items.MAGMA_CREAM, 4, 16);
      b.common(2, Items.GLOW_INK_SAC, 4, 16);
      b.common(3, Items.BLAZE_POWDER, 8, 12);
      b.common(3, Items.BLAZE_ROD, 4, 12);
      b.common(3, Items.GHAST_TEAR, 2, 12);
      b.common(3, Items.ENDER_PEARL, 4, 12);
      b.common(3, Items.PRISMARINE_SHARD, 8, 12);
      b.common(3, Items.PRISMARINE_CRYSTALS, 4, 12);
      b.common(4, Items.PHANTOM_MEMBRANE, 4, 12);
      b.common(4, Items.GLOWSTONE_DUST, 16, 8);
      b.common(4, Items.FERMENTED_SPIDER_EYE, 4, 8);
      b.common(4, Items.BREWING_STAND, 1, 4);
      b.common(4, Items.RABBIT_FOOT, 4, 8);
      b.common(4, Items.RABBIT_HIDE, 8, 8);
      b.common(4, Items.LEATHER, 16, 8);
      b.common(5, Items.TURTLE_SCUTE, 4, 8);
      b.common(6, Items.WITHER_SKELETON_SKULL, 1, 2);
      b.common(6, Items.DRAGON_BREATH, 4, 6);
      b.common(6, Items.SHULKER_SHELL, 2, 4);
      b.common(6, Items.NAUTILUS_SHELL, 2, 4);
      b.common(6, Items.HEART_OF_THE_SEA, 1, 2);
      // Mansion-locked headline item — premium-tier.
      b.premium(8, Items.TOTEM_OF_UNDYING, 1, 2);
      b.premium(8, Items.WITHER_SKELETON_SKULL, 1, 2);
      b.premium(10, Items.NETHER_STAR, 1, 1);

      // ── Cartographer Plus ─────────────────────────────────────────────────────
      b.common(1, Items.MAP, 4, 16);
      b.common(1, Items.PAPER, 32, 16);
      b.common(2, Items.GLASS_PANE, 16, 16);
      b.common(2, Items.COMPASS, 1, 8);
      b.common(3, Items.RECOVERY_COMPASS, 1, 8);
      b.common(3, Items.LODESTONE, 1, 4);
      b.common(3, Items.SPYGLASS, 1, 8);
      b.common(3, Items.TRIAL_KEY, 1, 4);
      b.common(3, Items.GLOBE_BANNER_PATTERN, 1, 4);
      b.common(3, Items.WHITE_BANNER, 4, 4);
      b.common(6, Items.OMINOUS_TRIAL_KEY, 1, 4);
      b.common(6, Items.OMINOUS_BOTTLE, 4, 4);

      // ── Curiosities Stall ─────────────────────────────────────────────────────
      b.common(2, Items.MUSIC_DISC_13, 1, 1);
      b.common(2, Items.MUSIC_DISC_CAT, 1, 1);
      b.common(2, Items.MUSIC_DISC_BLOCKS, 1, 1);
      b.common(2, Items.MUSIC_DISC_CHIRP, 1, 1);
      b.common(2, Items.MUSIC_DISC_FAR, 1, 1);
      b.common(2, Items.MUSIC_DISC_MALL, 1, 1);
      b.common(3, Items.MUSIC_DISC_MELLOHI, 1, 1);
      b.common(3, Items.MUSIC_DISC_STAL, 1, 1);
      b.common(3, Items.MUSIC_DISC_STRAD, 1, 1);
      b.common(3, Items.MUSIC_DISC_WARD, 1, 1);
      b.common(4, Items.MUSIC_DISC_11, 1, 1);
      b.common(4, Items.MUSIC_DISC_WAIT, 1, 1);
      b.common(4, Items.MUSIC_DISC_OTHERSIDE, 1, 1);
      b.common(5, Items.MUSIC_DISC_PIGSTEP, 1, 1);
      b.common(5, Items.MUSIC_DISC_RELIC, 1, 1);
      b.common(5, Items.MUSIC_DISC_5, 1, 1);
      b.common(5, Items.MUSIC_DISC_PRECIPICE, 1, 1);
      b.common(5, Items.MUSIC_DISC_CREATOR, 1, 1);
      b.common(5, Items.MUSIC_DISC_CREATOR_MUSIC_BOX, 1, 1);
      b.common(3, Items.JUKEBOX, 1, 6);
      b.common(6, Items.BEACON, 1, 2);
      b.common(6, Items.CONDUIT, 1, 2);
      b.common(6, Items.DRAGON_HEAD, 1, 2);
      b.premium(8, Items.DRAGON_EGG, 1, 1);
      b.premium(12, Items.ELYTRA, 1, 1);
      b.premium(8, Items.END_CRYSTAL, 4, 4);
      b.premium(6, Items.ENDER_EYE, 8, 4);

      return b.build();
   }

   private MarketTrades() {
   }
}
