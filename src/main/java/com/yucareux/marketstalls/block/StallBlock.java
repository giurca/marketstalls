package com.yucareux.marketstalls.block;

import com.yucareux.marketstalls.merchant.StallMerchant;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * The single Market Stall block. Right-clicking opens a custom Merchant UI backed by
 * {@link StallMerchant} — there's no villager binding, no POI, no profession. The block
 * IS the merchant. Trades are global to all players (each interaction creates a fresh
 * {@code MerchantOffers} so stock isn't shared between players).
 */
public class StallBlock extends HorizontalDirectionalBlock {

   public static final com.mojang.serialization.MapCodec<StallBlock> CODEC = simpleCodec(StallBlock::new);

   private static final VoxelShape SHAPE = Shapes.block();

   public StallBlock(BlockBehaviour.Properties properties) {
      super(properties);
      this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
   }

   public static BlockBehaviour.Properties defaultProperties() {
      return BlockBehaviour.Properties.of()
         .mapColor(MapColor.WOOD)
         .strength(2.0F, 3.0F)
         .sound(SoundType.WOOD)
         .ignitedByLava();
   }

   @Override
   protected com.mojang.serialization.MapCodec<? extends HorizontalDirectionalBlock> codec() {
      return CODEC;
   }

   @Override
   public BlockState getStateForPlacement(BlockPlaceContext context) {
      return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
   }

   @Override
   protected void createBlockStateDefinition(StateDefinition.Builder<net.minecraft.world.level.block.Block, BlockState> builder) {
      builder.add(FACING);
   }

   @Override
   protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
      return SHAPE;
   }

   @Override
   protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
      if (level.isClientSide) {
         return InteractionResult.SUCCESS;
      }
      if (player instanceof ServerPlayer serverPlayer) {
         StallMerchant merchant = new StallMerchant(serverPlayer);
         merchant.openTradingScreen(serverPlayer, Component.translatable("block.marketstalls.market_stall"), 1);
      }
      return InteractionResult.CONSUME;
   }

   @Override
   protected ItemInteractionResult useItemOn(net.minecraft.world.item.ItemStack stack, BlockState state, Level level, BlockPos pos,
                                             Player player, InteractionHand hand, BlockHitResult hit) {
      // Even when the player is holding an item, route the right-click into the trade UI
      // (otherwise vanilla would try to place the held block onto our stall).
      return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
   }
}
