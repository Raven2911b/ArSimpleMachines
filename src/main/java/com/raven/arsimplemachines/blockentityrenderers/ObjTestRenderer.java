package com.raven.arsimplemachines.blockentityrenderers;

import ARLib.obj.ModelFormatException;
import ARLib.obj.Static;
import ARLib.obj.WavefrontObject;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.raven.arsimplemachines.ArSimpleMachines;
import com.raven.arsimplemachines.blockentity.ObjTestBlockEntity;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

public class ObjTestRenderer implements BlockEntityRenderer<ObjTestBlockEntity> {

    private static WavefrontObject model;

    private static final ResourceLocation TEX =
            ResourceLocation.fromNamespaceAndPath(ArSimpleMachines.MODID,"textures/block/blastbrick2.png"
            );

    static {
        try {
            System.out.println("Loading obj_test.obj...");
            ResourceLocation objPath =
                    ResourceLocation.fromNamespaceAndPath(
                            ArSimpleMachines.MODID,
                            "models/block/obj/obj_test.obj"
                    );

            model = new WavefrontObject(objPath);

            System.out.println("SUCCESS: obj_test.obj loaded");

        } catch (ModelFormatException e) {
            System.out.println("✗ FAILED to load obj_test.obj");
            throw new RuntimeException(e);

        } catch (Exception e) {
            System.out.println("✗ UNEXPECTED ERROR loading obj_test.obj");
            throw new RuntimeException(e);
        }
    }

    public ObjTestRenderer(BlockEntityRendererProvider.Context ctx) {
    }

    @Override
    public void render(
            ObjTestBlockEntity be,
            float partialTicks,
            PoseStack poseStack,
            MultiBufferSource buffer,
            int light,
            int overlay) {
        System.out.println("ObjTestRenderer.render() called");
        if (be == null || be.getLevel() == null) return;

        Level level = be.getLevel();
        int calculatedLight = level == null
                ? 0xF000F0
                : LevelRenderer.getLightColor(level, be.getBlockPos());

        VertexConsumer vc =
                buffer.getBuffer(
                        Static.ENTITY_SOLID_TRIANGLES.apply(TEX));

        System.out.println("ObjTest position=" + be.getBlockPos()
                + " incomingLight=" + light
                + " calculatedLight=" + calculatedLight);
        poseStack.pushPose();

        model.renderPart("Hull_Mesh", poseStack, vc, calculatedLight, overlay);
        model.renderPart("Rod1_Mesh", poseStack, vc, calculatedLight, overlay);
        model.renderPart("Rod2_Mesh", poseStack, vc, calculatedLight, overlay);
        model.renderPart("Rod3_Mesh", poseStack, vc, calculatedLight, overlay);

        poseStack.popPose();
    }

    @Override
    public int getViewDistance() {
        return 256;
    }

    @Override
    public boolean shouldRenderOffScreen(ObjTestBlockEntity be) {
        return true;
    }

    @Override
    public net.minecraft.world.phys.AABB getRenderBoundingBox(ObjTestBlockEntity be) {
        var pos = be.getBlockPos();

        return new net.minecraft.world.phys.AABB(
                pos.getX() - 3,
                pos.getY() - 3,
                pos.getZ() - 3,
                pos.getX() + 3,
                pos.getY() + 3,
                pos.getZ() + 3
        );
    }
}