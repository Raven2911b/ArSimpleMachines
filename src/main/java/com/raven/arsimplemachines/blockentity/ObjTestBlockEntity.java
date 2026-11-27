package com.raven.arsimplemachines.blockentity;

import com.raven.arsimplemachines.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class ObjTestBlockEntity extends BlockEntity {

    public ObjTestBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.OBJ_TEST.get(), pos, state);
        System.out.println("ObjTestBlockEntity created");
    }
}