package com.yucareux.marketstalls.registry;

/**
 * Single canonical stall identity. Kept as a record (rather than collapsed inline) so the
 * registries that consume it stay generic and so we can add visual/themed variants again
 * later without restructuring the registry layer.
 */
public record StallVariant(String id, String displayName, int tintRgb) {

   public static final StallVariant MARKET_STALL = new StallVariant("market_stall", "Market Stall", 0xCD853F);
}
