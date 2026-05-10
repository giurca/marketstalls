package com.yucareux.marketstalls.registry;

import com.yucareux.marketstalls.MarketStalls;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {

   public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MarketStalls.MOD_ID);

   public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = REGISTRY.register(
      "main",
      (Supplier<CreativeModeTab>) () -> CreativeModeTab.builder()
         .title(Component.translatable("itemGroup.marketstalls.main"))
         .icon(() -> new ItemStack(ModItems.MARKET_STALL_ITEM.get()))
         .displayItems((parameters, output) -> output.accept(ModItems.MARKET_STALL_ITEM.get()))
         .build()
   );

   private ModCreativeTabs() {
   }
}
