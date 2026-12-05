package com.marvin.arsimplemachines.mixin;

import advRocketry.Dimension.Dimension;
import advRocketry.Dimension.DimensionManager;
import advRocketry.Dimension.SpaceStationDimension;
import advRocketry.Items.ItemAtmAnalyzer;
import advRocketry.LifeSupport.LifeSupportSystem;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemAtmAnalyzer.class)
public class ItemAtmAnalyzerSpaceMixin {

    @Inject(
            method = "use",
            at = @At("HEAD"),
            cancellable = true
    )
    private void asm$stationAnalyzer(
            Level level,
            Player player,
            InteractionHand usedHand,
            CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir
    ) {

        if (level.isClientSide)
            return;

        Dimension dim = DimensionManager.INSTANCE_SERVER.get(level.dimension().location());

        if (!(dim instanceof SpaceStationDimension))
            return;

        BlockPos pos = player.blockPosition();

        boolean pressure = LifeSupportSystem.isPressurized(level, pos);
        boolean oxygen = LifeSupportSystem.isOxygenSupplied(level, pos);
        boolean safe = pressure && oxygen;

        StringBuilder msg = new StringBuilder();

        msg.append("\n=== STATION ATMOSPHERE ===\n");
        msg.append("Pressure: ")
                .append(pressure ? "OK" : "FAIL")
                .append("\n");

        msg.append("Oxygen: ")
                .append(oxygen ? "OK" : "FAIL")
                .append("\n");

        msg.append("Habitat Status: ")
                .append(safe ? "SAFE" : "UNSAFE");

        player.sendSystemMessage(Component.literal(msg.toString()));

        cir.setReturnValue(InteractionResultHolder.success(player.getItemInHand(usedHand)));
    }
}