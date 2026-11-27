package com.raven.arsimplemachines.blockentityrenderers;

import ARLib.obj.ModelFormatException;
import ARLib.obj.Static;
import ARLib.obj.WavefrontObject;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.raven.arsimplemachines.ArSimpleMachines;
import com.raven.arsimplemachines.blockentity.ElectricArcFurnaceControllerBlockEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.LevelRenderer;
import org.joml.Matrix4f;
import ARLib.multiblockCore.BlockMultiblockMaster;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class ElectricArcFurnaceRenderer implements BlockEntityRenderer<ElectricArcFurnaceControllerBlockEntity> {

    private static WavefrontObject model;

    private static final ResourceLocation TEX =
            ResourceLocation.fromNamespaceAndPath(ArSimpleMachines.MODID, "textures/block/blastbrick2.png");

    static {
        try {
            ResourceLocation objPath = ResourceLocation.fromNamespaceAndPath(ArSimpleMachines.MODID, "models/block/obj/arcfurnace.obj"
            );
            model = new WavefrontObject(objPath);

        } catch (ModelFormatException e) {
            System.out.println("✗ FAILED to load arcFurnace.obj");
            throw new RuntimeException(e);

        } catch (Exception e) {
            System.out.println("✗ UNEXPECTED ERROR loading arcFurnace.obj");
            throw new RuntimeException(e);
        }
    }
    public ElectricArcFurnaceRenderer(BlockEntityRendererProvider.Context context) {
    }
    private static final RenderType LIGHTNING_TYPE =
            RenderType.lightning();
    private float randomOffset() {
        return (float)(Math.random() * 2 - 1);
    }

    @Override
    public void render(ElectricArcFurnaceControllerBlockEntity be, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffer, int light, int overlay) {

        if (be == null || be.getLevel() == null) return;

        BlockState state = be.getBlockState();

        // ARLib-native formed check
        boolean isFormed = state.getValue(BlockMultiblockMaster.STATE_MULTIBLOCK_FORMED);
        if (!isFormed) return;

        boolean anim = be.renderData.running;


        // ARLib-native facing property
        Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);

        VertexConsumer vc = buffer.getBuffer(Static.ENTITY_SOLID_TRIANGLES.apply(TEX));
        poseStack.pushPose();

        poseStack.translate(1.5, 0.0, 0.5);
        switch (facing) {

            case EAST -> {
                poseStack.mulPose(Axis.YP.rotationDegrees(0));
                poseStack.translate(0, 0, 5.0);
            }

            case SOUTH -> {
                poseStack.mulPose(Axis.YP.rotationDegrees(270));
                poseStack.translate(1, 0, 6);
            }

            case WEST -> {
                poseStack.mulPose(Axis.YP.rotationDegrees(180));
                poseStack.translate(2, 0, 5);
            }

            case NORTH -> {
                poseStack.mulPose(Axis.YP.rotationDegrees(90));
                poseStack.translate(1, 0, 4);
            }
        }
        poseStack.translate(-0.5, 0.0, -2.5);

        // Hull always renders
        model.renderPart("Hull_Mesh", poseStack, vc, light, overlay);

        float rod1Y = be.renderData.rod1Y;
        float rod2Y = be.renderData.rod2Y;
        float rod3Y = be.renderData.rod3Y;

        // Rod 1
        poseStack.pushPose();
        poseStack.translate(0.0, rod1Y, 0.0);
        model.renderPart("Rod1_Mesh", poseStack, vc, light, overlay);
        poseStack.popPose();

// Rod 2
        poseStack.pushPose();
        poseStack.translate(0.0, rod2Y, 0.0);
        model.renderPart("Rod2_Mesh", poseStack, vc, light, overlay);
        poseStack.popPose();

// Rod 3
        poseStack.pushPose();
        poseStack.translate(0.0, rod3Y, 0.0);
        model.renderPart("Rod3_Mesh", poseStack, vc, light, overlay);
        poseStack.popPose();


        if (be.renderData.running && !be.getRenderStack().isEmpty()) {
            poseStack.pushPose();
            float time =  be.getLevel().getGameTime() + partialTicks;
            float progress = (float)be.getRecipeProgress()/ Math.max(1, be.getRecipeMaxProgress());
            float scale = 2.5f - (progress * 1.5f);
            int glowLight = progress > 0.5f ? 0xF000F0 : light;
            poseStack.translate(-2.5,1.0 + Math.sin(time * 0.1) * 0.15,-2.5);
            poseStack.mulPose(Axis.YP.rotationDegrees(time * 2f));
            poseStack.scale(scale, scale, scale);

            Minecraft.getInstance().getItemRenderer().renderStatic(
                            be.getRenderStack(),
                            ItemDisplayContext.GROUND,
                            glowLight,
                            OverlayTexture.NO_OVERLAY,
                            poseStack,
                            buffer,
                            be.getLevel(),
                            0);
            poseStack.popPose();

            float itemX = -2.5f;
            float itemY = 1.5f;
            float itemZ = -2.5f;

// Rod 1 -> Item
            renderArcBolt(
                    poseStack,
                    buffer,
                    -1.8f,
                    rod1Y + 2.2f,
                    -2.2f,
                    itemX,
                    itemY,
                    itemZ,1f, 0f, 0f
            );

// Rod 2 -> Item
            renderArcBolt(
                    poseStack,
                    buffer,
                    -2.5f,
                    rod2Y + 2.2f,
                    -2.5f,
                    itemX,
                    itemY,
                    itemZ, 0f, 1f, 0f
            );

// Rod 3 -> Item
            renderArcBolt(
                    poseStack,
                    buffer,
                    -3.2f,
                    rod3Y + 2.2f,
                    -2.8f,
                    itemX,
                    itemY,
                    itemZ,  0f, 0f, 1f
            );
        }
        poseStack.popPose();
    }
    private void renderArcBolt(
            PoseStack poseStack,
            MultiBufferSource buffer,
            float startX,
            float startY,
            float startZ,
            float endX,
            float endY,
            float endZ, float r,
            float g,

            float b) {

        VertexConsumer vc = buffer.getBuffer(LIGHTNING_TYPE);

        Matrix4f mat = poseStack.last().pose();

        float x = startX;
        float y = startY;
        float z = startZ;

        for (int i = 1; i <= 6; i++) {

            float t = i / 6.0f;

            float nx = startX + (endX - startX) * t;
            float ny = startY + (endY - startY) * t;
            float nz = startZ + (endZ - startZ) * t;

            nx += randomOffset() * 0.05f;
            nz += randomOffset() * 0.05f;

            float thickness = 0.03f;

            vc.addVertex(mat,
                            x + thickness,
                            y,
                            z + thickness)
                    .setColor(1f,1f,1f,0.9f)
                    .setUv(0,0)
                    .setLight(0xF000F0)
                    .setOverlay(0);

            vc.addVertex(mat,
                            nx,
                            ny,
                            nz)
                    .setColor(r,g,b,0.9f)
                    .setUv(0,0)
                    .setLight(0xF000F0)
                    .setOverlay(0);

            vc.addVertex(mat,
                            nx - thickness,
                            ny,
                            nz - thickness)
                    .setColor(r,g,b,0.9f)
                    .setUv(0,0)
                    .setLight(0xF000F0)
                    .setOverlay(0);

            x = nx;
            y = ny;
            z = nz;
        }
    }
    @Override
    public int getViewDistance() {
        return 256;
    }

    @Override
    public boolean shouldRenderOffScreen(ElectricArcFurnaceControllerBlockEntity be) {
        return true;
    }
    @Override
    public net.minecraft.world.phys.AABB getRenderBoundingBox(ElectricArcFurnaceControllerBlockEntity be) {
        var pos = be.getBlockPos();

        // Covers your entire 4×2×? lathe footprint
        return new net.minecraft.world.phys.AABB(
                pos.getX() - 2,
                pos.getY() - 1,
                pos.getZ() - 2,
                pos.getX() + 3,
                pos.getY() + 3,
                pos.getZ() + 3
        );
    }

}
