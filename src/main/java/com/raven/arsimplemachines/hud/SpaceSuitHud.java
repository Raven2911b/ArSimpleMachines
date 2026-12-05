package com.raven.arsimplemachines.hud;

import advRocketry.Items.ItemPortablePressureTank;
import advRocketry.SpaceSuit.ChestPlate;
import advRocketry.SpaceSuit.ISpaceSuitInventory;
import advRocketry.SpaceSuit.SpaceSuit;
import advRocketry.Items.ItemAtmAnalyzer;
import advRocketry.LifeSupport.LifeSupportSystem;
import advRocketry.Dimension.DimensionManager;
import advRocketry.Dimension.PlanetDimension;
import advRocketry.Dimension.SpaceStationDimension;
import net.minecraft.core.BlockPos;
import com.raven.arsimplemachines.ArSimpleMachines;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;

public final class SpaceSuitHud {


    private SpaceSuitHud() {}
    private static final ResourceLocation HUD = ResourceLocation.fromNamespaceAndPath(ArSimpleMachines.MODID,"textures/gui/rockethud.png");

    public static void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        if (!hasFullSuit(mc)) return;

        ItemStack chest = mc.player.getItemBySlot(EquipmentSlot.CHEST);
        if (!(chest.getItem() instanceof ChestPlate)) return;

        CompoundTag data = ((ChestPlate) chest.getItem()).getCachedDataUnsafe(chest);
        int oxygenValue = data.contains("oxygen") ? data.getInt("oxygen") : 0;
        int hydrogenValue = data.contains("hydrogen") ? data.getInt("hydrogen") : 0;

        int oxygenMax = getOxygenCapacity(chest, mc);
        int hydrogenMax = getHydrogenCapacity(chest, mc);

        int x = 10;
        int y = mc.getWindow().getGuiScaledHeight() - 80;
        boolean hasAnalyzer =  mc.player.getOffhandItem().getItem() instanceof ItemAtmAnalyzer;
        // Draw HUD texture first
        graphics.blit(HUD,x,y,23,0,94, 17,256,256);;
        graphics.blit(HUD,x,y + 20,23,34,94,17,256,256);

        // Oxygen fill
        float oxygenPct = oxygenMax > 0
                ? oxygenValue / (float) oxygenMax
                : 0F;

        int oxygenFill = Math.max(0, (int)(80 * oxygenPct));

        // Always draw the bar if there is oxygen
        if (oxygenFill > 0) {
            graphics.fill(
                    x + 1,
                    y + 1,
                    x + oxygenFill,
                    y + 16,
                    0xAADD88AA
            );
        }

        // Then draw warning if low
        if (oxygenPct > 0.10F) {
            graphics.drawString(
                    mc.font,
                    "O₂ Level: " + (int) (oxygenPct * 100) + "%",
                    x + 8,
                    y + 4,
                    0xFFFFFFFF,
                    false
            );
        } else {
            boolean showWarning = true;
            if (mc.level != null) {
                showWarning = (mc.level.getGameTime() % 20) < 10;
            }

            if (showWarning) {
                graphics.drawString(
                        mc.font,
                        "⚠ OXYGEN ⚠",
                        x + 4,
                        y + 5,
                        0xFFFF5555,
                        false
                );
            }
        }
        // Hydrogen fill
        float hydrogenPct = hydrogenMax > 0
                ? hydrogenValue / (float) hydrogenMax
                : 0F;

        int hydrogenFill = Math.max(0, (int)(80 * hydrogenPct));
        if (hydrogenFill > 0) {
            graphics.fill(
                    x + 1,
                    y + 21,
                    x + hydrogenFill,
                    y + 36,
                    0xAA7FB6FF
            );
        }

        if (hydrogenPct > 0.10F) {
            graphics.drawString(
                    mc.font,
                    "H Level: " + (int) (hydrogenPct * 100) + "%",
                    x + 9,
                    y + 24,
                    0xFFFFFFFF,
                    false
            );
        } else {
            boolean showWarning = true;
            if (mc.level != null) {
                showWarning = (mc.level.getGameTime() % 20) < 10;
            }

            if (showWarning) {
                graphics.drawString(
                        mc.font,
                        "⚠ HYDROGEN ⚠",
                        x + 2,
                        y + 25,
                        0xFFFF5555,
                        false
                );
            }
        }
        if (hasAnalyzer) {

            boolean safe = false;

            advRocketry.Dimension.Dimension dim =
                    DimensionManager.INSTANCE_SERVER.get(
                            mc.level.dimension().location());

            if (dim instanceof SpaceStationDimension) {

                BlockPos pos = mc.player.blockPosition();

                boolean pressure =
                        LifeSupportSystem.isPressurized(mc.level, pos);

                boolean oxygen =
                        LifeSupportSystem.isOxygenSupplied(mc.level, pos);

                safe = pressure && oxygen;

            } else if (dim instanceof PlanetDimension planet) {

                safe = planet.getSurvivalProblems().isEmpty();
            }

            graphics.drawString(
                    mc.font,
                    safe ? "ATM: SAFE" : "ATM: UNSAFE",
                    x,
                    y - 12,
                    safe ? 0xFF55FF55 : 0xFFFF5555,
                    false
            );
        }
    }

    private static boolean hasFullSuit(Minecraft mc) {
        for (EquipmentSlot slot : new EquipmentSlot[] {
                EquipmentSlot.HEAD,
                EquipmentSlot.CHEST,
                EquipmentSlot.LEGS,
                EquipmentSlot.FEET
        }) {
            ItemStack stack = mc.player.getItemBySlot(slot);
            if (!(stack.getItem() instanceof SpaceSuit)) {
                return false;
            }
        }
        return true;
    }

    private static int getOxygenCapacity(ItemStack chest, Minecraft mc) {
        ItemStackHandler inv = ISpaceSuitInventory.loadInventory(chest, mc.player.registryAccess());
        if (inv == null) return 0;

        int total = 0;
        for (int i = 0; i < inv.getSlots(); i++) {
            ItemStack tank = inv.getStackInSlot(i);
            if (tank.getItem() instanceof ItemPortablePressureTank pressureTank) {
                total += pressureTank.capacity;
            }
        }
        return total;
    }

    private static int getHydrogenCapacity(ItemStack chest, Minecraft mc) {
        ItemStackHandler inv = ISpaceSuitInventory.loadInventory(chest, mc.player.registryAccess());
        if (inv == null) return 0;

        ItemStack jetpack = inv.getStackInSlot(0);
        if (!(jetpack.getItem() instanceof advRocketry.SpaceSuit.Jetpack)) return 0;

        ItemStackHandler jetpackInv = ISpaceSuitInventory.loadInventory(jetpack, mc.player.registryAccess());
        if (jetpackInv == null) return 0;

        int total = 0;
        for (int i = 0; i < jetpackInv.getSlots(); i++) {
            ItemStack tank = jetpackInv.getStackInSlot(i);
            if (tank.getItem() instanceof ItemPortablePressureTank pressureTank) {
                total += pressureTank.capacity;
            }
        }
        return total;
    }

}