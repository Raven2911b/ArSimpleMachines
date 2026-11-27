package com.raven.arsimplemachines.registry;

import com.raven.arsimplemachines.ArSimpleMachines;

import com.raven.arsimplemachines.blockentity.*;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ArSimpleMachines.MODID);


    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ObjTestBlockEntity>>
            OBJ_TEST = BLOCK_ENTITIES.register(
            "obj_test",
            () -> BlockEntityType.Builder.of(
                    ObjTestBlockEntity::new,
                    ModBlocks.OBJ_TEST.get()
            ).build(null)
    );

    // -------------------------
    // GAS CHARGE PAD
    // -------------------------
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GasChargePadBlockEntity>> GAS_CHARGE_PAD_BE =
            BLOCK_ENTITIES.register("gas_charge_pad",
                    () -> BlockEntityType.Builder.of(
                            GasChargePadBlockEntity::new,
                            ModBlocks.GAS_CHARGE_PAD.get()
                    ).build(null));

    // -------------------------
    // LATHE CONTROLLER
    // -------------------------
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LatheControllerBlockEntity>> LATHE_CONTROLLER =
            BLOCK_ENTITIES.register("lathe_controller",
                    () -> BlockEntityType.Builder.of(
                            LatheControllerBlockEntity::new,
                            ModBlocks.LATHE_CONTROLLER.get()
                    ).build(null));

    // -------------------------
    // FLUID CONVERTER
    // -------------------------
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FluidConverterBlockEntity>> FLUID_CONVERTER_CONTROLLER =
            BLOCK_ENTITIES.register("fluid_converter",
                    () -> BlockEntityType.Builder.of(
                            FluidConverterBlockEntity::new,
                            ModBlocks.FLUID_CONVERTER_CONTROLLER.get()
                    ).build(null));
    // -------------------------
    // ROLLING CONTROLLER
    // -------------------------
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RollingControllerBlockEntity>> ROLLING_CONTROLLER =
            BLOCK_ENTITIES.register("rolling_controller",
                    () -> BlockEntityType.Builder.of(
                            RollingControllerBlockEntity::new,
                            ModBlocks.ROLLING_CONTROLLER.get()
                    ).build(null));

    // -------------------------
    // CHEMICAL REACTOR CONTROLLER
    // -------------------------
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ChemicalReactorControllerBlockEntity>> CHEMICAL_REACTOR_CONTROLLER =
            BLOCK_ENTITIES.register("chemical_reactor_controller",
                    () -> BlockEntityType.Builder.of(
                            ChemicalReactorControllerBlockEntity::new,
                            ModBlocks.CHEMICAL_REACTOR_CONTROLLER.get()
                    ).build(null));

    // -------------------------
    // ELECTROLYZER CONTROLLER
    // -------------------------
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElectrolyzerControllerBlockEntity>> ELECTROLYZER_CONTROLLER =
            BLOCK_ENTITIES.register("electrolyzer_controller",
                    () -> BlockEntityType.Builder.of(
                            ElectrolyzerControllerBlockEntity::new,
                            ModBlocks.ELECTROLYZER_CONTROLLER.get()
                    ).build(null));

    // -------------------------
    // ELECTRIC ARC FURNACE CONTROLLER
    // -------------------------
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElectricArcFurnaceControllerBlockEntity>> ELECTRIC_ARC_FURNACE_CONTROLLER =
            BLOCK_ENTITIES.register("electric_arc_furnace_controller",
                    () -> BlockEntityType.Builder.of(
                            ElectricArcFurnaceControllerBlockEntity::new,
                            ModBlocks.ELECTRIC_ARC_FURNACE_CONTROLLER.get()
                    ).build(null));

    // ---------------------------------------------------------
    // CRYSTALLIZER CONTROLLER BE
    // ---------------------------------------------------------
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrystallizerControllerBlockEntity>> CRYSTALLIZER_CONTROLLER =
            BLOCK_ENTITIES.register("crystallizer_controller",
                    () -> BlockEntityType.Builder.of(
                            CrystallizerControllerBlockEntity::new,
                            ModBlocks.CRYSTALLIZER_CONTROLLER.get()
                    ).build(null));

    // ---------------------------------------------------------
    // CUTTING MACHINE CONTROLLER BE
    // ---------------------------------------------------------
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CuttingMachineControllerBlockEntity>> CUTTING_MACHINE_CONTROLLER =
            BLOCK_ENTITIES.register("cutting_machine_controller",
                    () -> BlockEntityType.Builder.of(
                            CuttingMachineControllerBlockEntity::new,
                            ModBlocks.CUTTING_MACHINE_CONTROLLER.get()
                    ).build(null));

    // -------------------------
    // PRECISION ASSEMBLER CONTROLLER
    // -------------------------
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PrecisionAssemblerControllerBlockEntity>> PRECISION_ASSEMBLER_CONTROLLER =
            BLOCK_ENTITIES.register("precision_assembler_controller",
                    () -> BlockEntityType.Builder.of(
                            PrecisionAssemblerControllerBlockEntity::new,
                            ModBlocks.PRECISION_ASSEMBLER_CONTROLLER.get()
                    ).build(null));
}
