package com.yucareux.marketstalls;

import com.yucareux.marketstalls.registry.ModBlocks;
import com.yucareux.marketstalls.registry.ModCreativeTabs;
import com.yucareux.marketstalls.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(MarketStalls.MOD_ID)
public final class MarketStalls {

   public static final String MOD_ID = "marketstalls";
   public static final Logger LOGGER = LoggerFactory.getLogger("marketstalls");

   public MarketStalls(IEventBus modBus) {
      ModBlocks.REGISTRY.register(modBus);
      ModItems.REGISTRY.register(modBus);
      ModCreativeTabs.REGISTRY.register(modBus);

      LOGGER.info("Market Stalls initialised — single block, right-click to trade.");
   }
}
