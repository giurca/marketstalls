package com.yucareux.marketstalls.trade;

import com.yucareux.marketstalls.MarketStalls;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.util.RandomSource;

/**
 * Builds the merchant offer list for the Market Stall block.
 *
 * <p>Currency model — each call to {@link #common(int, Item, int, int)} or {@link
 * #premium(int, Item, int, int)} emits FOUR parallel offers for the same result:
 * <ul>
 *   <li><b>Emerald</b>: {@code n} (the headline price; emeralds are the prestige currency)</li>
 *   <li><b>Diamond</b>: {@code 2n} (twice the emerald cost)</li>
 *   <li><b>Oak log</b>: {@code 8n} (logs are the bulk-cheap currency for early-game players)</li>
 *   <li><b>Spruce log</b>: {@code 8n} (alternate biome-friendly log option)</li>
 * </ul>
 * Modded items are referenced by registry id and silently dropped if absent so the trade
 * list still constructs cleanly when Create / FD / IE / TFMG aren't installed.
 */
public final class TradeBuilder {

   /** Common-tier multipliers vs. emerald baseline. */
   private static final int DIAMOND_MULT = 2;
   private static final int LOG_MULT = 8;

   private final List<MerchantOffer> offers = new ArrayList<>();
   private final RandomSource random;

   public TradeBuilder(RandomSource random) {
      this.random = random;
   }

   public MerchantOffers build() {
      MerchantOffers result = new MerchantOffers();
      result.addAll(offers);
      return result;
   }

   // ─── Vanilla items ──────────────────────────────────────────────────────────────

   /**
    * Common-tier sale: emits four currency variants (emerald / diamond / oak / spruce log).
    * Generous max-uses since the stall has no level gating.
    */
   public TradeBuilder common(int emeraldCost, Item result, int resultCount, int maxUses) {
      addQuad(emeraldCost, result, resultCount, maxUses);
      return this;
   }

   /**
    * Premium-tier sale: emerald-only. No log/diamond fallback for the truly rare items
    * (Totem, Elytra, Nether Star, Dragon Egg) — keeps emeralds meaningful at the top end.
    */
   public TradeBuilder premium(int emeraldCost, Item result, int resultCount, int maxUses) {
      addOffer(new ItemStack(Items.EMERALD, emeraldCost), result, resultCount, maxUses);
      return this;
   }

   // ─── Modded items (resolved lazily, silently dropped if absent) ────────────────

   public TradeBuilder commonModded(int emeraldCost, String itemId, int resultCount, int maxUses) {
      Item item = lookupItem(itemId);
      return item == null ? this : common(emeraldCost, item, resultCount, maxUses);
   }

   public TradeBuilder premiumModded(int emeraldCost, String itemId, int resultCount, int maxUses) {
      Item item = lookupItem(itemId);
      return item == null ? this : premium(emeraldCost, item, resultCount, maxUses);
   }

   // ─── Internals ─────────────────────────────────────────────────────────────────

   private void addQuad(int emeraldCost, Item result, int resultCount, int maxUses) {
      addOffer(new ItemStack(Items.EMERALD, emeraldCost), result, resultCount, maxUses);
      addOffer(new ItemStack(Items.DIAMOND, emeraldCost * DIAMOND_MULT), result, resultCount, maxUses);
      addOffer(new ItemStack(Items.OAK_LOG, emeraldCost * LOG_MULT), result, resultCount, maxUses);
      addOffer(new ItemStack(Items.SPRUCE_LOG, emeraldCost * LOG_MULT), result, resultCount, maxUses);
   }

   private void addOffer(ItemStack cost, Item result, int resultCount, int maxUses) {
      offers.add(new MerchantOffer(
         new ItemCost(cost.getItem(), cost.getCount()),
         Optional.empty(),
         new ItemStack(result, resultCount),
         maxUses,
         0,           // xp granted to the (non-existent) merchant
         0.0F         // priceMultiplier irrelevant without demand-pricing
      ));
   }

   private static Item lookupItem(String itemId) {
      ResourceLocation id = ResourceLocation.tryParse(itemId);
      if (id == null) {
         MarketStalls.LOGGER.warn("Bad item id in trade builder: {}", itemId);
         return null;
      }
      Item item = BuiltInRegistries.ITEM.get(id);
      if (item == Items.AIR || item == null) {
         MarketStalls.LOGGER.debug("Trade item not present (mod not installed?): {}", itemId);
         return null;
      }
      return item;
   }
}
