package com.yucareux.marketstalls.registry;

import com.yucareux.marketstalls.MarketStalls;
import com.yucareux.marketstalls.block.StallBlock;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {

   public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(Registries.BLOCK, MarketStalls.MOD_ID);

   public static final DeferredHolder<Block, StallBlock> MARKET_STALL = REGISTRY.register(
      StallVariant.MARKET_STALL.id(),
      (Supplier<StallBlock>) () -> new StallBlock(StallBlock.defaultProperties())
   );

   private ModBlocks() {
   }
}
