package com.marvin.arsimplemachines.mixin;
import advRocketry.Config;
import advRocketry.Dimension.SpaceStationDimension;
import advRocketry.Items.ItemAtmAnalyzer;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Set;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

@Mixin(ItemAtmAnalyzer.class)
public class ItemAtmAnalyzerMixin {

    private static final Pattern TEMP_PATTERN = Pattern.compile("Temperature:\\s*([0-9.]+)");
    private static final Pattern WATER_PATTERN = Pattern.compile("Water level:\\s*([0-9.]+)");
    private static final Pattern GAS_PATTERN = Pattern.compile("([glsu])\\s+([a-zA-Z0-9_]+)\\s+([0-9.]+)");
    @Redirect(
            method = "use",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/player/Player;sendSystemMessage(Lnet/minecraft/network/chat/Component;)V"
            )
    )
    private void arsimplemachines$modifyAnalyzerText(Player player, Component component) {

        String text = component.getString();

        Matcher matcher = TEMP_PATTERN.matcher(text);
        if (matcher.find()) {
            double kelvin = Double.parseDouble(matcher.group(1));
            double celsius = kelvin - 273.15;
            text = matcher.replaceFirst(String.format("Temperature: %.1f °C", celsius));
        }

        Matcher waterMatcher = WATER_PATTERN.matcher(text);
        if (waterMatcher.find()) {
            double waterLevel = Double.parseDouble(waterMatcher.group(1));
            text = waterMatcher.replaceFirst(String.format("Water level: %.1f", waterLevel));
        }
        Matcher gasMatcher = GAS_PATTERN.matcher(text);

        StringBuffer gasBuffer = new StringBuffer();

        while (gasMatcher.find()) {
            String gas = gasMatcher.group(2);

            switch (gas.toLowerCase()) {
                case "oxygen" -> gas = "Oxygen";
                case "nitrogen" -> gas = "Nitrogen";
                case "methane" -> gas = "Methane";
                case "co2" -> gas = "CO₂";
                case "water" -> gas = "Water";
            }

            double fraction = Double.parseDouble(gasMatcher.group(3));
            double percent = fraction * 100.0;

            String left = String.format("%-10s", gas);
            String right = String.format("%7.2f%%", percent);

            gasMatcher.appendReplacement(
                    gasBuffer,
                    left + right
            );
        }
        gasMatcher.appendTail(gasBuffer);
        text = gasBuffer.toString();
        while (text.contains("\n\n")) {
            text = text.replace("\n\n", "\n");
        }
        text = text.replace("Composition:", "Planet Composition:");
        text = text.replace("Temperature:","\nTemperature:");
        player.sendSystemMessage(Component.literal(text));
    }
}