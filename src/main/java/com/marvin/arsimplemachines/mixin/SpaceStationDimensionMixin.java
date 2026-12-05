package com.marvin.arsimplemachines.mixin;

import advRocketry.Config;
import advRocketry.Dimension.SpaceStationDimension;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import java.util.Set;

@Mixin(SpaceStationDimension.class)
public abstract class SpaceStationDimensionMixin {

    @Shadow
    public Set<?> warpCores;

    @ModifyExpressionValue(method = "tickPosition", at = @At(value = "FIELD",
                    target = "LadvRocketry/Config;INSTANCE:LadvRocketry/Config;"))
    private Config arsimplemachines_scaleSpeed(Config config) {
        int cores = Math.max(1, warpCores.size());
        Config copy = new Config();

        copy.station_SpaceTravel_AU_Per_Second = config.station_SpaceTravel_AU_Per_Second * cores;
        copy.station_SpaceTravel_Min_Speed = config.station_SpaceTravel_Min_Speed;
        copy.station_SpaceTravel_Rotation_Rate = config.station_SpaceTravel_Rotation_Rate;
        copy.station_Max_Orbit_R_Factor = config.station_Max_Orbit_R_Factor;
        copy.station_Warp_Fuel_Multiplier = config.station_Warp_Fuel_Multiplier;
        copy.station_Max_Fuel = config.station_Max_Fuel;
        return copy;
    }
}