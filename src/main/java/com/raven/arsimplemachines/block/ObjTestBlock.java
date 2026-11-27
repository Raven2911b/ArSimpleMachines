package com.raven.arsimplemachines.block;

import com.raven.arsimplemachines.blockentity.ObjTestBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class ObjTestBlock extends Block implements EntityBlock {

    public ObjTestBlock() {
        super(Properties.of()
                .strength(2.0f)
                .requiresCorrectToolForDrops());

        System.out.println("ObjTestBlock created");
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        System.out.println("Creating ObjTestBlockEntity");
        return new ObjTestBlockEntity(pos, state);
    }
}