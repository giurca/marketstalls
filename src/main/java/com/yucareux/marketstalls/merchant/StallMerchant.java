package com.yucareux.marketstalls.merchant;

import com.yucareux.marketstalls.trade.MarketTrades;
import javax.annotation.Nullable;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;

/**
 * Stand-alone merchant backing the Market Stall block. Implements the bare-minimum
 * {@link Merchant} surface so vanilla {@code MerchantMenu} can drive the standard
 * trading screen — no villager entity, no POI, no profession needed.
 *
 * <p>Each interaction constructs a fresh instance so trade stock isn't shared between
 * players or between right-click sessions. {@link #notifyTrade(MerchantOffer)} still
 * decrements the per-session offer uses, so a player can't drain a high-cost trade
 * infinitely within one session — they have to close and reopen.
 */
public final class StallMerchant implements Merchant {

   private final ServerPlayer customer;
   private final MerchantOffers offers;

   public StallMerchant(ServerPlayer customer) {
      this.customer = customer;
      this.offers = MarketTrades.buildOffers(customer.getRandom());
   }

   @Nullable
   @Override
   public Player getTradingPlayer() {
      return this.customer;
   }

   @Override
   public void setTradingPlayer(@Nullable Player player) {
      // The block-merchant has a 1:1 lifetime with this trading session; ignore.
   }

   @Override
   public MerchantOffers getOffers() {
      return this.offers;
   }

   @Override
   public void overrideOffers(MerchantOffers offers) {
      // Stock is fixed per-session; ignore replays.
   }

   @Override
   public void notifyTrade(MerchantOffer offer) {
      offer.increaseUses();
   }

   @Override
   public void notifyTradeUpdated(ItemStack item) {
      // No reactive UI on item swap — fixed stock.
   }

   @Override
   public int getVillagerXp() {
      return 0;
   }

   @Override
   public void overrideXp(int xp) {
      // We don't level up.
   }

   @Override
   public boolean showProgressBar() {
      return false;
   }

   @Override
   public SoundEvent getNotifyTradeSound() {
      return SoundEvents.VILLAGER_TRADE;
   }

   @Override
   public boolean isClientSide() {
      return this.customer.level().isClientSide();
   }
}
