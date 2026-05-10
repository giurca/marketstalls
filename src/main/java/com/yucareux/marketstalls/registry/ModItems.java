package com.yucareux.marketstalls.registry;

import com.yucareux.marketstalls.MarketStalls;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {

   public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(MarketStalls.MOD_ID);

   public static final DeferredItem<BlockItem> MARKET_STALL_ITEM = REGISTRY.registerSimpleBlockItem(ModBlocks.MARKET_STALL);

   private ModItems() {
   }
}
