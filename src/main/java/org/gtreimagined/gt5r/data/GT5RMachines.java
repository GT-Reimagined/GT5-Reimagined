package org.gtreimagined.gt5r.data;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import org.gtreimagined.gt5r.GT5Reimagined;
import org.gtreimagined.gt5r.block.BlockBathingPot;
import org.gtreimagined.gt5r.block.BlockCasing;
import org.gtreimagined.gt5r.block.BlockColoredWall;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityDesulfurizer;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityBathingPot;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityMagicEnergyConverter;
import org.gtreimagined.gt5r.blockentity.single.BlockEntitySteamMacerator;
import org.gtreimagined.gt5r.blockentity.single.miniportals.BlockEntityMiniEndPortal;
import org.gtreimagined.gt5r.blockentity.single.miniportals.BlockEntityMiniJAMDPortal;
import org.gtreimagined.gt5r.blockentity.single.miniportals.BlockEntityMiniNetherPortal;
import org.gtreimagined.gt5r.blockentity.single.miniportals.BlockEntityMiniTwilightPortal;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityAssemblyLine;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityBasicAssemblyLine;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityBedrockDrill;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityCokeOven;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityCombustionEngine;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityDistillationTower;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityElectricBlastFurnace;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityFusionReactor;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityImplosionCompressor;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityLargeAutoclave;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityLargeBath;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityLargeBoiler;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityLargeCentrifuge;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityLargeChemicalReactor;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityLargeElectrolyzer;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityLargeHeatExchanger;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityLargeMacerator;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityLargeOreWasher;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityLargeSifter;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityLargeTurbine;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityLongDistancePipeEndpoint;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityMultiSmelter;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityOilCrackingUnit;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityOilDrillingRig;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityOreMiningRig;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityPrimitiveBlastFurnace;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityProcessingArray;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityPyrolysisOven;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityTreeGrowthSimulator;
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityVacuumFreezer;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityAssembler;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityAutocrafter;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityBath;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityBuffer;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityCoalBoiler;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityCropHarvester;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityFluxTransformer;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityHighCapacityInputHatch;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityHighCapacityOutputHatch;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityHull;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityIUpgradedBatchMachine;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityInputBus;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityInputHatch;
import org.gtreimagined.gt5r.blockentity.single.bridge.BlockEntityInventoryBridge;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityItemFilter;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityLavaBoiler;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityMacerator;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityNuclearReactorCore;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityPrinter;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityPump;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityRockBreaker;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityScanner;
import org.gtreimagined.gt5r.blockentity.single.BlockEntitySeismicProspector;
import org.gtreimagined.gt5r.blockentity.single.BlockEntitySolarBoiler;
import org.gtreimagined.gt5r.blockentity.single.BlockEntitySolarPanel;
import org.gtreimagined.gt5r.blockentity.single.BlockEntitySteamTurbine;
import org.gtreimagined.gt5r.blockentity.single.BlockEntityTypeFilter;
import org.gtreimagined.gt5r.blockentity.single.bridge.BlockEntityInventoryTankBridge;
import org.gtreimagined.gt5r.blockentity.single.bridge.BlockEntityTankBridge;
import org.gtreimagined.gt5r.blockentity.single.bridge.BlockEntityUniversalBridge;
import org.gtreimagined.gt5r.blockentity.single.extender.BlockEntityInventoryExtender;
import org.gtreimagined.gt5r.blockentity.single.extender.BlockEntityInventoryTankExtender;
import org.gtreimagined.gt5r.blockentity.single.extender.BlockEntityTankExtender;
import org.gtreimagined.gt5r.blockentity.single.extender.BlockEntityUniversalExtender;
import org.gtreimagined.gt5r.client.GT5RModelManager;
import org.gtreimagined.gt5r.items.IItemReactorRod;
import org.gtreimagined.gt5r.machine.BridgeMachine;
import org.gtreimagined.gt5r.machine.ExtenderMachine;
import org.gtreimagined.gt5r.machine.HeatExchangerMachine;
import org.gtreimagined.gt5r.machine.MiniPortalMachine;
import org.gtreimagined.gtcore.data.GTCoreBlocks;
import org.gtreimagined.gtcore.data.GTCoreCovers;
import org.gtreimagined.gtcore.machine.DrumMachine;
import org.gtreimagined.gtcore.machine.MultiblockTankMachine;
import org.gtreimagined.gtcore.machine.SteamMachine;
import org.gtreimagined.gtlib.GTAPI;
import org.gtreimagined.gtlib.Ref;
import org.gtreimagined.gtlib.blockentity.BlockEntityMachine;
import org.gtreimagined.gtlib.blockentity.single.BlockEntityBatteryBuffer;
import org.gtreimagined.gtlib.blockentity.single.BlockEntityDigitalTransformer;
import org.gtreimagined.gtlib.blockentity.single.BlockEntityTransformer;
import org.gtreimagined.gtlib.cover.ICover;
import org.gtreimagined.gtlib.integration.recipeviewer.GTLibRecipeViewerPlugin;
import org.gtreimagined.gtlib.machine.BlockMachine;
import org.gtreimagined.gtlib.machine.MachineState;
import org.gtreimagined.gtlib.machine.Tier;
import org.gtreimagined.gtlib.machine.types.BasicMachine;
import org.gtreimagined.gtlib.machine.types.BasicMultiMachine;
import org.gtreimagined.gtlib.machine.types.GeneratorMachine;
import org.gtreimagined.gtlib.machine.types.HatchMachine;
import org.gtreimagined.gtlib.machine.types.MultiMachine;
import org.gtreimagined.gtlib.machine.types.TankMachine;
import org.gtreimagined.gtlib.material.Material;
import org.gtreimagined.gtlib.texture.Texture;
import org.gtreimagined.gtlib.util.Dir;
import org.gtreimagined.gtlib.util.Utils;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Supplier;

import static org.gtreimagined.gt5r.data.Materials.*;
import static org.gtreimagined.gtlib.Data.*;
import static org.gtreimagined.gtlib.machine.MachineFlag.*;
import static org.gtreimagined.gtlib.machine.Tier.*;

public class GT5RMachines {
    public static BasicMachine HULL = new BasicMachine(GT5Reimagined.ID, "hull").setTiers(Tier.getAllElectric()).setOverlayTextures(Textures.STATE_IGNORANT_TIER_SPECIFIC_OVERLAY_HANDLER).setNoOutputCover().addFlags(GUI, ITEM, FLUID).setTile(BlockEntityHull::new).addTooltipInfo((machine, stack, world, tooltip, flag) -> {
        tooltip.remove(tooltip.size() - 1);
        tooltip.remove(tooltip.size() - 1);
        tooltip.add(Utils.translatable("machine.voltage.in").append(": ").append(Utils.literal(machine.getTier().getVoltage() + " (" + machine.getTier().getId().toUpperCase() + ")")).withStyle(ChatFormatting.GREEN));
        tooltip.add(Utils.translatable("machine.voltage.out").append(": ").append(Utils.literal(machine.getTier().getVoltage() + " (" + machine.getTier().getId().toUpperCase() + ")")).withStyle(ChatFormatting.GREEN));
        //tooltip.add(Utils.translatable("generic.amp").append(": ").append(Utils.literal(String.valueOf(4)).withStyle(ChatFormatting.YELLOW)));
        tooltip.add(Utils.translatable("machine.power.capacity").append(": ").append(Utils.literal(String.valueOf(512L + machine.getTier().getVoltage() * 8L))).withStyle(ChatFormatting.BLUE));
    });

    /**
     ** Steam Singleblock Machines
     **/
    public static SteamMachine SOLID_FUEL_BOILER = new SteamMachine(GT5Reimagined.ID, "solid_fuel_boiler").setTiers(BRONZE, STEEL).setMap(RecipeMaps.SOLID_FUEL_BOILERS).addFlags(GUI, STEAM, ITEM, FLUID, CELL).setBaseTexture(Textures.BRICKED_HANDLER).setTile(BlockEntityCoalBoiler::new).setNoOutputCover()
            .addTooltipInfo((machine, stack, world, tooltip, flag) -> {
                tooltip.add(Utils.translatable("tooltip.gt5r.solid_fuel_boiler." + machine.getTier().getId()));
            });
    public static SteamMachine LAVA_BOILER = new SteamMachine(GT5Reimagined.ID, "lava_boiler").setTiers(STEEL).addFlags(GUI, STEAM, ITEM, FLUID).setBaseTexture(Textures.BRICKED_HANDLER).setTile(BlockEntityLavaBoiler::new).setNoOutputCover().addTooltipInfo("tooltip.gt5r.boiler");
    public static SteamMachine SOLAR_BOILER = new SteamMachine(GT5Reimagined.ID, "solar_boiler").setTiers(BRONZE).addFlags(GUI, STEAM, ITEM, FLUID).setBaseTexture(Textures.BRICKED_HANDLER).setTile(BlockEntitySolarBoiler::new).setAllowsFrontIO().setNoOutputCover().addTooltipInfo("tooltip.gt5r.solid_fuel_boiler.bronze");
    public static SteamMachine STEAM_ALLOY_SMELTER = new SteamMachine(GT5Reimagined.ID, "steam_alloy_smelter").setTiers(BRONZE, STEEL).addFlags(GUI, ITEM, FLUID).setBaseTexture(Textures.BRICKED_HANDLER).setSound(GT5RSounds.FURNACE,  0.6f).setOutputCover(GTCoreCovers.COVER_STEAM_VENT);
    public static SteamMachine STEAM_COMPRESSOR = new SteamMachine(GT5Reimagined.ID, "steam_compressor").setTiers(BRONZE, STEEL).addFlags(GUI, ITEM, FLUID).setOutputCover(GTCoreCovers.COVER_STEAM_VENT);
    public static SteamMachine STEAM_EXTRACTOR = new SteamMachine(GT5Reimagined.ID, "steam_extractor").setTiers(BRONZE, STEEL).addFlags(GUI, ITEM, FLUID).setSound(GT5RSounds.EXTRACTOR,  0.6f).setOutputCover(GTCoreCovers.COVER_STEAM_VENT);
    public static SteamMachine STEAM_FORGE_HAMMER = new SteamMachine(GT5Reimagined.ID, "steam_forge_hammer").setTiers(BRONZE, STEEL).addFlags(GUI, ITEM, FLUID).setOutputCover(GTCoreCovers.COVER_STEAM_VENT).setSound(SoundEvents.ANVIL_PLACE, 0.6f);
    public static SteamMachine STEAM_FURNACE = new SteamMachine(GT5Reimagined.ID, "steam_furnace").setTiers(BRONZE, STEEL).addFlags(GUI, ITEM, FLUID).setBaseTexture(Textures.BRICKED_HANDLER).setSound(GT5RSounds.FURNACE,  0.6f).setOutputCover(GTCoreCovers.COVER_STEAM_VENT);
    public static SteamMachine STEAM_MACERATOR = new SteamMachine(GT5Reimagined.ID, "steam_macerator").setTiers(BRONZE, STEEL).addFlags(GUI, ITEM, FLUID).setTile(BlockEntitySteamMacerator::new).setOutputCover(GTCoreCovers.COVER_STEAM_VENT).setSound(GT5RSounds.MACERATOR,  0.6f);
    public static SteamMachine STEAM_CUTTER = new SteamMachine(GT5Reimagined.ID, "steam_cutter").setEuMultiplier(1).setDurationMultiplier(2).setTiers(BRONZE, STEEL).addFlags(GUI, ITEM, FLUID).setOutputCover(GTCoreCovers.COVER_STEAM_VENT);
    public static SteamMachine STEAM_SIFTER = new SteamMachine(GT5Reimagined.ID, "steam_sifter").setTiers(BRONZE, STEEL).addFlags(GUI, ITEM, FLUID).setOutputCover(GTCoreCovers.COVER_STEAM_VENT);
    /**
     ** Hatchless Multiblock Machines (Steam Age)
     **/
    public static BasicMultiMachine<?> COKE_OVEN = new BasicMultiMachine<>(GT5Reimagined.ID, "coke_oven").setTiers(NONE).setMap(RecipeMaps.COKE_OVEN).addFlags(GUI, ITEM, FLUID).setTile(BlockEntityCokeOven::new);
    public static BasicMultiMachine<?> PRIMITIVE_BLAST_FURNACE = new BasicMultiMachine<>(GT5Reimagined.ID, "primitive_blast_furnace").setTiers(NONE).setMap(RecipeMaps.PRIMITIVE_BLAST_FURNACE).addFlags(GUI, ITEM).setTile(BlockEntityPrimitiveBlastFurnace::new);
    /**
     ** Electric Singleblock Machines
     **/
    /**
     * Processors
     **/
    public static BasicMachine ALLOY_SMELTER = new BasicMachine(GT5Reimagined.ID, "alloy_smelter").setMap(RecipeMaps.ALLOY_SMELTER).addFlags(GUI, ITEM).setSound(GT5RSounds.FURNACE,  0.6f);
    public static BasicMachine ARC_FURNACE = new BasicMachine(GT5Reimagined.ID, "arc_furnace").setMap(RecipeMaps.ARC_FURNACE).addFlags(GUI, ITEM, FLUID).setSound(GT5RSounds.FURNACE,  0.6f).setAmps(3);
    public static BasicMachine ASSEMBLER = new BasicMachine(GT5Reimagined.ID, "assembler").setMap(RecipeMaps.ASSEMBLER).setTile(BlockEntityAssembler::new).addFlags(GUI, ITEM, FLUID).setCustomModel();
    public static BasicMachine AUTOCLAVE = new BasicMachine(GT5Reimagined.ID, "autoclave").setMap(RecipeMaps.AUTOCLAVE).addFlags(GUI, ITEM, FLUID);
    public static BasicMachine AUTOCRAFTER = new BasicMachine(GT5Reimagined.ID, "autocrafter").addFlags(GUI, ITEM, RECIPE).setTile(BlockEntityAutocrafter::new);
    public static BasicMachine BENDER = new BasicMachine(GT5Reimagined.ID, "bender").setMap(RecipeMaps.BENDER).addFlags(GUI, ITEM);
    public static BasicMachine CANNER = new BasicMachine(GT5Reimagined.ID, "canner").setMap(RecipeMaps.CANNER).addFlags(GUI, ITEM);
    public static BasicMachine CENTRIFUGE = new BasicMachine(GT5Reimagined.ID, "centrifuge").setMap(RecipeMaps.CENTRIFUGE).addFlags(GUI, ITEM, FLUID);
    public static BasicMachine BATH = new BasicMachine(GT5Reimagined.ID, "bath").setTiers(NONE).removeFlags(EU).setMap(RecipeMaps.BATH).addFlags(GUI, ITEM, FLUID).setTile(BlockEntityBath::new).setBaseTexture(new Texture(GT5Reimagined.ID, "block/machine/base/hv"));
    public static BasicMachine DEHYDRATOR = new BasicMachine(GT5Reimagined.ID, "dehydrator").setMap(RecipeMaps.DEHYDRATOR).addFlags(GUI, ITEM, FLUID).setTile(BlockEntityIUpgradedBatchMachine::new).addTooltipInfo((machine, stack, world, tooltip, flag) -> {
        tooltip.add(Utils.translatable("machine.upgraded_batch.parallel", 1 << (machine.getTier().getIntegerId() - 1)));
    });
    public static BasicMachine CHEMICAL_REACTOR = new BasicMachine(GT5Reimagined.ID, "chemical_reactor").setMap(RecipeMaps.CHEMICAL_REACTOR).addFlags(GUI, ITEM, FLUID).setRendersContainedLiquids(true).setCustomModel();
    public static BasicMachine CIRCUIT_ASSEMBLER = new BasicMachine(GT5Reimagined.ID, "circuit_assembler").setTiers(Tier.getStandardWithIV()).setMap(RecipeMaps.CIRCUIT_ASSEMBLER).addFlags(GUI, ITEM, FLUID);
    public static BasicMachine COMPRESSOR = new BasicMachine(GT5Reimagined.ID, "compressor").setMap(RecipeMaps.COMPRESSOR).addFlags(GUI, ITEM);
    public static BasicMachine CRYSTALLIZATION_CHAMBER = new BasicMachine(GT5Reimagined.ID, "crystallization_chamber").setMap(RecipeMaps.CRYSTALLIZATION_CHAMBER).addFlags(GUI, ITEM, FLUID).setAmps(3);
    public static BasicMachine CUTTER = new BasicMachine(GT5Reimagined.ID, "cutter").setMap(RecipeMaps.CUTTER).addFlags(GUI, ITEM, FLUID);
    public static BasicMachine DISASSEMBLER = new BasicMachine(GT5Reimagined.ID, "disassembler").setMap(RecipeMaps.DISASSEMBLER).addFlags(GUI, ITEM).setCustomModel();
    public static BasicMachine DISTILLERY = new BasicMachine(GT5Reimagined.ID, "distillery").setMap(RecipeMaps.DISTILLERY).addFlags(GUI, ITEM, FLUID).setCustomModel().setRendersContainedLiquids(true).setSound(GT5RSounds.EXTRACTOR,  0.6f);
    public static BasicMachine ELECTRIC_OVEN = new BasicMachine(GT5Reimagined.ID, "electric_oven").setMap(RecipeMaps.ELECTRIC_OVEN).addFlags(GUI, ITEM).setSound(GT5RSounds.FURNACE, 0.6f);
    public static BasicMachine ELECTROLYZER = new BasicMachine(GT5Reimagined.ID, "electrolyzer").setMap(RecipeMaps.ELECTROLYZER).addFlags(GUI, ITEM, FLUID).setSound(GT5RSounds.MAGNETIZER, 0.6f);
    public static BasicMachine ELECTROMAGNETIC_SEPARATOR = new BasicMachine(GT5Reimagined.ID, "electromagnetic_separator").setMap(RecipeMaps.ELECTROMAGNETIC_SEPARATOR).addFlags(GUI, ITEM);
    public static BasicMachine EXTRACTOR = new BasicMachine(GT5Reimagined.ID, "extractor").setMap(RecipeMaps.EXTRACTOR).addFlags(GUI, ITEM).setSound(GT5RSounds.EXTRACTOR,  0.6f);
    public static BasicMachine EXTRUDER = new BasicMachine(GT5Reimagined.ID, "extruder").setMap(RecipeMaps.EXTRUDER).addFlags(GUI, ITEM).setCustomModel();
    public static BasicMachine FERMENTER = new BasicMachine(GT5Reimagined.ID, "fermenter").setMap(RecipeMaps.FERMENTER).addFlags(GUI, ITEM, FLUID).setCustomModel().setRendersContainedLiquids(true);
    public static BasicMachine FLUID_CANNER = new BasicMachine(GT5Reimagined.ID, "fluid_canner").setMap(RecipeMaps.FLUID_CANNER).addFlags(GUI, ITEM, FLUID).setSound(GT5RSounds.EXTRACTOR,  0.6f);
    public static BasicMachine FLUID_PRESS = new BasicMachine(GT5Reimagined.ID, "fluid_press").setMap(RecipeMaps.FLUID_PRESS).addFlags(GUI, ITEM, FLUID);
    public static BasicMachine FLUID_HEATER = new BasicMachine(GT5Reimagined.ID, "fluid_heater").setMap(RecipeMaps.FLUID_HEATER).addFlags(GUI, ITEM, FLUID);
    public static BasicMachine FLUID_SOLIDIFIER = new BasicMachine(GT5Reimagined.ID, "fluid_solidifier").setMap(RecipeMaps.FLUID_SOLIDIFYER).addFlags(GUI, ITEM, FLUID).setSound(GT5RSounds.EXTRACTOR,  0.6f);
    public static BasicMachine FORGE_HAMMER = new BasicMachine(GT5Reimagined.ID, "forge_hammer").setMap(RecipeMaps.FORGE_HAMMER).addFlags(GUI, ITEM).setSound(SoundEvents.ANVIL_PLACE, 0.6f);
    public static BasicMachine FORMING_PRESS = new BasicMachine(GT5Reimagined.ID, "forming_press").setMap(RecipeMaps.FORMING_PRESS).addFlags(GUI, ITEM);
    public static BasicMachine FURNACE = new BasicMachine(GT5Reimagined.ID, "furnace").setMap(RecipeMaps.ELECTRIC_FURNACE).addFlags(GUI, ITEM).setSound(GT5RSounds.FURNACE,  0.6f);
    public static BasicMachine LASER_CUTTER = new BasicMachine(GT5Reimagined.ID, "laser_cutter").setMap(RecipeMaps.LASER_CUTTER).addFlags(GUI, ITEM);
    public static BasicMachine LASER_ENGRAVER = new BasicMachine(GT5Reimagined.ID, "laser_engraver").setMap(RecipeMaps.LASER_ENGRAVER).addFlags(GUI, ITEM).setSound(GT5RSounds.MAGNETIZER,  0.6f);
    public static BasicMachine LATHE = new BasicMachine(GT5Reimagined.ID, "lathe").setMap(RecipeMaps.LATHE).addFlags(GUI, ITEM);
    public static BasicMachine MACERATOR = new BasicMachine(GT5Reimagined.ID, "macerator").setTiers(LV, MV, HV, EV).setMap(RecipeMaps.PULVERIZER).setTile(BlockEntityMacerator::new).addTooltipInfo("tooltip.macerator.0").setTierSpecificLang().setCustomModel().addFlags(GUI, ITEM).setSound(GT5RSounds.MACERATOR,  0.6f);
    public static BasicMachine MASS_FABRICATOR = new BasicMachine(GT5Reimagined.ID, "mass_fabricator").setTiers(Tier.getStandardWithIV()).setMap(RecipeMaps.MASS_FABRICATOR).addFlags(GUI, ITEM, FLUID).setNoOverclockCost(true);
    public static BasicMachine MIXER = new BasicMachine(GT5Reimagined.ID, "mixer").setMap(RecipeMaps.MIXER).addFlags(GUI, ITEM, FLUID);
    public static BasicMachine ORE_WASHER = new BasicMachine(GT5Reimagined.ID, "ore_washer").setMap(RecipeMaps.ORE_WASHER).addFlags(GUI, ITEM, FLUID);
    public static BasicMachine PACKAGER = new BasicMachine(GT5Reimagined.ID, "packager").setMap(RecipeMaps.PACKAGER).addFlags(GUI, ITEM);
    public static BasicMachine POLARIZER = new BasicMachine(GT5Reimagined.ID, "polarizer").setMap(RecipeMaps.POLARIZER).addFlags(GUI, ITEM);
    public static BasicMachine PRINTER = new BasicMachine(GT5Reimagined.ID, "printer").setTiers(Tier.LV).setMap(RecipeMaps.PRINTING).addFlags(GUI, ITEM, FLUID).setTile(BlockEntityPrinter::new);
    public static BasicMachine ROASTER = new BasicMachine(GT5Reimagined.ID, "roaster").setMap(RecipeMaps.ROASTER).addFlags(GUI, ITEM, FLUID).setAmps(3).setTile(BlockEntityIUpgradedBatchMachine::new).addTooltipInfo((machine, stack, world, tooltip, flag) -> {
        tooltip.add(Utils.translatable("machine.upgraded_batch.parallel", 1 << (machine.getTier().getIntegerId() - 1)));
    });
    public static BasicMachine RECYCLER = new BasicMachine(GT5Reimagined.ID, "recycler").setMap(RecipeMaps.RECYCLER).addFlags(GUI, ITEM, FLUID);
    public static BasicMachine REPLICATOR = new BasicMachine(GT5Reimagined.ID, "replicator").setTiers(Tier.getStandardWithIV()).setMap(RecipeMaps.REPLICATOR).addFlags(GUI, ITEM, FLUID).setNoOverclockCost(true);
    public static BasicMachine ROCK_BREAKER = new BasicMachine(GT5Reimagined.ID, "rock_breaker").setMap(RecipeMaps.ROCK_BREAKER).addFlags(GUI, ITEM).setTile(BlockEntityRockBreaker::new);
    public static BasicMachine SCANNER = new BasicMachine(GT5Reimagined.ID, "scanner").setTiers(Tier.getStandardWithIV()).setMap(RecipeMaps.SCANNER).addFlags(GUI, ITEM, FLUID).setTile(BlockEntityScanner::new).setSound(GT5RSounds.MAGNETIZER,  0.6f);
    public static BasicMachine SEISMIC_PROSPECTOR = new BasicMachine(GT5Reimagined.ID, "seismic_prospector").setTiers(LV, EV).setTile(BlockEntitySeismicProspector::new).setOutputCover(ICover.emptyFactory);
    public static BasicMachine SIFTER = new BasicMachine(GT5Reimagined.ID, "sifter").setMap(RecipeMaps.SIFTER).addFlags(GUI, ITEM);
    public static BasicMachine SMELTER = new BasicMachine(GT5Reimagined.ID, "smelter").setMap(RecipeMaps.SMELTER).addFlags(GUI, ITEM, FLUID);
    public static BasicMachine THERMAL_CENTRIFUGE = new BasicMachine(GT5Reimagined.ID, "thermal_centrifuge").setMap(RecipeMaps.THERMAL_CENTRIFUGE).addFlags(GUI,ITEM).setAmps(2);
    public static BasicMachine UNPACKAGER = new BasicMachine(GT5Reimagined.ID, "unpackager").setMap(RecipeMaps.UNPACKAGER).addFlags(GUI, ITEM);
    public static BasicMachine WIRE_MILL = new BasicMachine(GT5Reimagined.ID, "wire_mill").setMap(RecipeMaps.WIRE_MILL).addFlags(GUI, ITEM).setCustomModel();
    /**
     * Battery Buffers
     **/
    public static BasicMachine BATTERY_BUFFER_SIXTEEN = new BasicMachine(GT5Reimagined.ID, "16x_battery_buffer").setTiers(LV, MV, HV, EV, IV, LUV, ZPM, UV, UHV).addFlags(GUI, EU, ITEM).setOverlayTextures(Textures.TIER_SPECIFIC_OVERLAY_HANDLER).setNoOutputCover().setTile(BlockEntityBatteryBuffer::new).setVerticalFacingAllowed(true).setAllowsFrontIO();
    public static BasicMachine BATTERY_BUFFER_EIGHT = new BasicMachine(GT5Reimagined.ID, "8x_battery_buffer").setTiers(LV, MV, HV, EV, IV, LUV, ZPM, UV, UHV).addFlags(GUI, EU, ITEM).setOverlayTextures(Textures.TIER_SPECIFIC_OVERLAY_HANDLER).setNoOutputCover().setTile(BlockEntityBatteryBuffer::new).setVerticalFacingAllowed(true).setAllowsFrontIO();
    public static BasicMachine BATTERY_BUFFER_FOUR = new BasicMachine(GT5Reimagined.ID, "4x_battery_buffer").setTiers(LV, MV, HV, EV, IV, LUV, ZPM, UV, UHV).addFlags(GUI, EU, ITEM).setOverlayTextures(Textures.TIER_SPECIFIC_OVERLAY_HANDLER).setNoOutputCover().setTile(BlockEntityBatteryBuffer::new).setVerticalFacingAllowed(true).setAllowsFrontIO();
    public static BasicMachine BATTERY_BUFFER_ONE = new BasicMachine(GT5Reimagined.ID, "1x_battery_buffer").setTiers(LV, MV, HV, EV, IV, LUV, ZPM, UV, UHV).addFlags(GUI, EU, ITEM).setOverlayTextures(Textures.TIER_SPECIFIC_OVERLAY_HANDLER).setNoOutputCover().setTile(BlockEntityBatteryBuffer::new).setVerticalFacingAllowed(true).setAllowsFrontIO();
    /**
     * Filters
     **/
    public static BasicMachine ELECTRIC_ITEM_FILTER = new BasicMachine(GT5Reimagined.ID, "electric_item_filter").setTiers(Tier.getStandardWithIV()).addFlags(GUI, EU, ITEM).setTile(BlockEntityItemFilter::new).setNoOutputCover().setAllowsFrontCovers().setAllowsFrontIO().setVerticalFacingAllowed(true).setOverlayTextures(Textures.LEFT_RIGHT_HANDLER);
    public static BasicMachine ELECTRIC_TYPE_FILTER = new BasicMachine(GT5Reimagined.ID, "electric_type_filter").setTiers(Tier.getStandardWithIV()).addFlags(GUI, EU, ITEM).setTile(BlockEntityTypeFilter::new).setNoOutputCover().setAllowsFrontCovers().setAllowsFrontIO().setVerticalFacingAllowed(true).setOverlayTextures(Textures.LEFT_RIGHT_HANDLER);
    public static BasicMachine SUPER_BUFFER =new BasicMachine(GT5Reimagined.ID, "super_buffer").setTiers(Tier.getStandardWithIV()).addFlags(GUI, EU, ITEM).setTile(BlockEntityBuffer::new).setVerticalFacingAllowed(true).setAllowsFrontIO().setNoOutputCover().setAllowsFrontCovers().setOverlayTextures(Textures.LEFT_RIGHT_HANDLER);
    public static BasicMachine CHEST_BUFFER =new BasicMachine(GT5Reimagined.ID, "chest_buffer").setTiers(Tier.getStandardWithIV()).addFlags(GUI, EU, ITEM).setTile(BlockEntityBuffer::new).setVerticalFacingAllowed(true).setAllowsFrontIO().setNoOutputCover().setAllowsFrontCovers().setOverlayTextures(Textures.LEFT_RIGHT_HANDLER);

    /**
     * Bridges and Extenders
     */
    public static BasicMachine INVENTORY_BRIDGE = new BridgeMachine(GT5Reimagined.ID, "inventory_bridge").addFlags(ITEM).removeFlags(EU).setTile(BlockEntityInventoryBridge::new);
    public static BasicMachine TANK_BRIDGE = new BridgeMachine(GT5Reimagined.ID, "tank_bridge").addFlags(FLUID).removeFlags(EU).setTile(BlockEntityTankBridge::new);
    public static BasicMachine INVENTORY_TANK_BRIDGE = new BridgeMachine(GT5Reimagined.ID, "inventory_tank_bridge").addFlags(ITEM, FLUID).removeFlags(EU).setTile(BlockEntityInventoryTankBridge::new);
    public static BasicMachine UNIVERSAL_BRIDGE = new BridgeMachine(GT5Reimagined.ID, "universal_bridge").setTiers(HV, LUV, UHV).addFlags(ITEM, FLUID).setBaseTexture(new Texture(GT5Reimagined.ID, "block/machine/base/universal_bridge")).setTile(BlockEntityUniversalBridge::new);
    public static BasicMachine INVENTORY_EXTENDER = new ExtenderMachine(GT5Reimagined.ID, "inventory_extender").addFlags(ITEM).removeFlags(EU).setTile(BlockEntityInventoryExtender::new);
    public static BasicMachine TANK_EXTENDER = new ExtenderMachine(GT5Reimagined.ID, "tank_extender").addFlags(FLUID).removeFlags(EU).setTile(BlockEntityTankExtender::new);
    public static BasicMachine INVENTORY_TANK_EXTENDER = new ExtenderMachine(GT5Reimagined.ID, "inventory_tank_extender").addFlags(ITEM, FLUID).removeFlags(EU).setTile(BlockEntityInventoryTankExtender::new);
    public static BasicMachine UNIVERSAL_EXTENDER = new ExtenderMachine(GT5Reimagined.ID, "universal_extender").setTiers(HV, LUV, UHV).addFlags(ITEM, FLUID).setBaseTexture(new Texture(GT5Reimagined.ID, "block/machine/base/universal_bridge")).setTile(BlockEntityUniversalExtender::new);

    /**
     * Drums
     */
    public static DrumMachine BRONZE_DRUM = null;
    public static DrumMachine INVAR_DRUM = null;
    public static DrumMachine STEEL_DRUM = null;
    public static DrumMachine STAINLESS_DRUM = null;
    public static DrumMachine MANASTEEL_DRUM = null;
    public static DrumMachine TITANIUM_DRUM = null;
    public static DrumMachine NETHERRITE_DRUM = null;
    public static DrumMachine TUNGSTENSTEEL_DRUM = null;
    public static DrumMachine TUNGSTEN_DRUM = null;
    public static DrumMachine GAIA_DRUM = null;
    public static DrumMachine ADAMANTIUM = null;

    public static MultiblockTankMachine WOOD_TANK;
    public static MultiblockTankMachine[] STEEL_TANKS;
    public static MultiblockTankMachine[] INVAR_TANKS;
    public static MultiblockTankMachine[] STAINLESS_STEEL_TANKS;
    public static MultiblockTankMachine[] TITANIUM_TANKS;
    public static MultiblockTankMachine[] NETHERITE_TANKS;
    public static MultiblockTankMachine[] TUNGSTENSTEEL_TANKS;
    public static MultiblockTankMachine[] TUNGSTEN_TANKS;
    public static MultiblockTankMachine[] ADAMANTIUM_TANKS;

    public static void initTanks() {
        BRONZE_DRUM = GTCoreBlocks.createDrum(Materials.Bronze, 16000);
        INVAR_DRUM = GTCoreBlocks.createDrum(Materials.Invar, 32000);
        STEEL_DRUM = GTCoreBlocks.createDrum(Materials.Steel, 48000);
        STAINLESS_DRUM = GTCoreBlocks.createDrum(StainlessSteel, 64000).acidProof();
        if (GTAPI.isModLoaded("botania")) MANASTEEL_DRUM = GTCoreBlocks.createDrum(Materials.Manasteel, 64000).acidProof().magicProof();
        TITANIUM_DRUM = GTCoreBlocks.createDrum(Materials.Titanium, 128000);
        NETHERRITE_DRUM = GTCoreBlocks.createDrum(Materials.Netherite, 128000).acidProof().magicProof();
        TUNGSTENSTEEL_DRUM = GTCoreBlocks.createDrum(Materials.TungstenSteel, 256000).magicProof();
        TUNGSTEN_DRUM = GTCoreBlocks.createDrum(Materials.Tungsten, 256000).acidProof().magicProof();
        if (GTAPI.isModLoaded("botania")) GAIA_DRUM = GTCoreBlocks.createDrum(Materials.GaiaSpirit, 1024000).acidProof().magicProof();
        ADAMANTIUM = GTCoreBlocks.createDrum(Materials.Adamantium, 4096000).acidProof().magicProof();
        WOOD_TANK = new MultiblockTankMachine(GT5Reimagined.ID, Wood, true, 432000, () -> GT5RBlocks.WOOD_WALL).maxHeat(350);
        STEEL_TANKS = createTankMachine(Materials.Steel, 3);
        INVAR_TANKS = createTankMachine(Materials.Invar, 2);
        STAINLESS_STEEL_TANKS = createTankMachine(StainlessSteel, 4);
        TITANIUM_TANKS = createTankMachine(Materials.Titanium, 8);
        NETHERITE_TANKS = createTankMachine(Netherite, 8);
        TUNGSTENSTEEL_TANKS = createTankMachine(Materials.TungstenSteel, 16);
        TUNGSTEN_TANKS = createTankMachine(Materials.Tungsten, 16);
        ADAMANTIUM_TANKS = createTankMachine(Materials.Adamantium, 256);
    }


    /**
     * Transformers
     **/
    public static BasicMachine TRANSFORMER = new BasicMachine(GT5Reimagined.ID, "transformer").addFlags(EU).setTiers(ULV, LV, MV, HV, EV, IV, LUV, ZPM, UV).setOverlayTextures(Textures.TIER_SPECIFIC_OVERLAY_HANDLER).setTile((v, pos, state) -> new BlockEntityTransformer<>(v, pos, state, 1)).setNoOutputCover().setAllowsFrontIO().setVerticalFacingAllowed(true).addTooltipInfo((machine, stack, world, tooltip, flag) -> {
        tooltip.remove(tooltip.size() - 1);
        tooltip.remove(tooltip.size() - 1);
        Tier upper = Tier.getTier(machine.getTier().getVoltage() * 4);
        tooltip.add(Utils.translatable("machine.transformer.voltage_info", Utils.literal(upper.getId().toUpperCase()), Utils.literal(machine.getTier().getId().toUpperCase())));
        tooltip.add(Utils.translatable("machine.voltage.in").append(": ").append(Utils.literal(upper.getVoltage() + " (" + upper.getId().toUpperCase() + ")")).withStyle(ChatFormatting.GREEN));
        tooltip.add(Utils.translatable("machine.voltage.out").append(": ").append(Utils.literal(machine.getTier().getVoltage() + " (" + machine.getTier().getId().toUpperCase() + ")")).withStyle(ChatFormatting.GREEN));
        tooltip.add(Utils.translatable("generic.amp").append(": ").append(Utils.literal(String.valueOf(4)).withStyle(ChatFormatting.YELLOW)));
        tooltip.add(Utils.translatable("machine.power.capacity").append(": ").append(Utils.literal(String.valueOf(512L + machine.getTier().getVoltage() * 8L))).withStyle(ChatFormatting.BLUE));
    });
    public static BasicMachine ADJUSTABLE_TRANSFORMER = new BasicMachine(GT5Reimagined.ID, "adjustable_transformer").setTiers(EV, IV).addFlags(GUI, EU).setTile(BlockEntityDigitalTransformer::new).setNoOutputCover().setAllowsFrontIO();
    public static BasicMachine FLUX_TRANSFORMER = new BasicMachine(GT5Reimagined.ID, "flux_transformer").setTiers(Tier.getAllElectric()).addFlags(EU, FE).setTile(BlockEntityFluxTransformer::new).setNoOutputCover().setAllowsFrontIO().setOverlayTextures(Textures.STATE_IGNORANT_TIER_SPECIFIC_OVERLAY_HANDLER);
    /**
     ** Generators
     **/
    public static GeneratorMachine COMBUSTION_GENERATOR = new GeneratorMachine(GT5Reimagined.ID, "combustion_generator").setTiers(LV, MV, HV).setMap(RecipeMaps.COMBUSTION_FUELS).addFlags(GUI, ITEM, FLUID, CELL).setAllowsFrontIO().setOverlayTextures(Textures.TIER_SPECIFIC_OVERLAY_HANDLER);
    public static GeneratorMachine SEMIFLUID_GENERATOR = new GeneratorMachine(GT5Reimagined.ID, "semifluid_generator").setTiers(LV, MV, HV).setMap(RecipeMaps.SEMI_FUELS).addFlags(GUI, ITEM, FLUID, CELL).setAllowsFrontIO().setOverlayTextures(Textures.TIER_SPECIFIC_OVERLAY_HANDLER);
    public static GeneratorMachine GAS_TURBINE = new GeneratorMachine(GT5Reimagined.ID, "gas_turbine").setTiers(LV, MV, HV).setMap(RecipeMaps.GAS_FUELS).addFlags(GUI, ITEM, FLUID, CELL).setAllowsFrontIO().setOverlayTextures(Textures.TIER_SPECIFIC_OVERLAY_HANDLER).setCustomModel();
    public static GeneratorMachine STEAM_TURBINE = new GeneratorMachine(GT5Reimagined.ID, "steam_turbine").setTiers(LV, MV, HV).setMap(RecipeMaps.STEAM_FUELS).addFlags(GUI, ITEM, FLUID, CELL).setTile(BlockEntitySteamTurbine::new).setOverlayTextures(Textures.TIER_SPECIFIC_OVERLAY_HANDLER).setEfficiency(t -> {
        return t.getIntegerId() == 1 ? 66 : t.getIntegerId() == 2 ? 75 : 86;
    }).setAllowsFrontIO().setCustomModel();
    public static GeneratorMachine MAGIC_ENERGY_CONVERTER = new GeneratorMachine(GT5Reimagined.ID, "magic_energy_converter").setTiers(LV, MV, HV).setMap(RecipeMaps.MAGIC_FUELS).addFlags(GUI, ITEM, FLUID, CELL).setAllowsFrontIO().setOverlayTextures(Textures.TIER_SPECIFIC_OVERLAY_HANDLER).setTile(BlockEntityMagicEnergyConverter::new);
    public static GeneratorMachine MAGIC_ENERGY_ABSORBER = new GeneratorMachine(GT5Reimagined.ID, "magic_energy_absorber").setTiers(LV, MV, HV, EV).addFlags(GUI, ITEM).setAllowsFrontIO().setOverlayTextures(Textures.TIER_SPECIFIC_OVERLAY_HANDLER).setEfficiency(t -> {
        return 100 - (10 * (5 - t.getIntegerId()));
    });
    public static GeneratorMachine SOLAR_PANEL = new GeneratorMachine(GT5Reimagined.ID, "solar_panel").setTiers(NONE, ULV, LV).addFlags(GUI).removeFlags(COVERABLE).setCustomShape(Shapes.box(0,0,0, 1, 0.5, 1)).setItemModelParent(new ResourceLocation(GT5Reimagined.ID, "block/preset/solar_panel")).setVerticalFacingAllowed(false).setTile(BlockEntitySolarPanel::new).setCustomModel().addTooltipInfo((machine, stack, world, tooltip, flag) -> {
        if (machine.getTier() == NONE){
            tooltip.add(Utils.translatable("machine.voltage.out").append(": ").append(Utils.literal(1 + "")).withStyle(ChatFormatting.GREEN));
            tooltip.add(Utils.translatable("machine.power.capacity").append(": ").append(Utils.literal("" + 80).withStyle(ChatFormatting.BLUE)));
        }
    });
    public static BasicMachine NUCLEAR_REACTOR_CORE = new BasicMachine(GT5Reimagined.ID, "nuclear_reactor_core").setSecondaryOutputCover(GT5RCovers.COVER_REACTOR_OUTPUT_SECONDARY).setSecondaryOutputDir(Dir.BACK).removeFlags(EU).setTiers(NONE).addFlags(GUI, ITEM, FLUID, UNCULLED).setRendersContainedLiquids(false).setCustomModel().setOverlayTextures(Textures.REACTOR_CORE_OVERLAY_HANDLER).setBaseTexture(Textures.REACTOR_CORE_BASE_HANDLER).setModelLoader(GT5RModelManager.LOADER_REACTOR).setTile(BlockEntityNuclearReactorCore::new).setBlockColorHandler(GT5RMachines::getBlockColorNuclear).setItemColorHandler((stack, block, i) -> i == 0 ? Materials.Lead.getRGB() : -1).setAllowsFrontCovers().setAllowsFrontIO().setNoTextureRotation(true).setOutputCover(GT5RCovers.COVER_REACTOR_OUTPUT).setOutputDir(Dir.FORWARD).setAllowsOutputCoversOnFacing(true);
    public static BasicMachine INVAR_SMALL_HEAT_EXCHANGER = new HeatExchangerMachine(GT5Reimagined.ID, "invar_small_heat_exchanger", 16);
    public static BasicMachine TUNGSTEN_SMALL_HEAT_EXCHANGER = new HeatExchangerMachine(GT5Reimagined.ID, "tungsten_small_heat_exchanger", 128);
    public static BasicMachine TUNGSTENSTEEL_SMALL_HEAT_EXCHANGER = new HeatExchangerMachine(GT5Reimagined.ID, "tungstensteel_small_heat_exchanger", 128).setEfficiency(9000);

    /**
     ** Multiblock Hatch Machines (Electrical Age)
     **/

    public static MultiMachine ASSEMBLY_LINE = new MultiMachine(GT5Reimagined.ID, "assembly_line").setTiers(IV).setMap(RecipeMaps.ASSEMBLY_LINE).addFlags(GUI, ITEM, FLUID, EU).setTile(BlockEntityAssemblyLine::new).setTextureBlock(GT5RBlocks.SOLID_STEEL_CASING);
    public static MultiMachine AUTOCRAFTER_ASSEMBLY_LINE = new MultiMachine(GT5Reimagined.ID, "autocrafter_assembly_line").setTiers(HV).setMap(RecipeMaps.ASSEMBLER).addFlags(GUI, ITEM, FLUID, EU).setTile(BlockEntityBasicAssemblyLine::new).setTextureBlock(GT5RBlocks.SOLID_STEEL_CASING);
    public static MultiMachine BEDROCK_DRILL = new MultiMachine(GT5Reimagined.ID, "bedrock_drill").setTiers(EV).setMap(RecipeMaps.BEDROCK_DRILL).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(12).setTile(BlockEntityBedrockDrill::new).setTextureBlock(GT5RBlocks.TITANIUM_CASING);
    public static MultiMachine BLAST_FURNACE = new MultiMachine(GT5Reimagined.ID, "electric_blast_furnace").setTiers(LV).setMap(RecipeMaps.E_BLAST_FURNACE).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(11).setTile(BlockEntityElectricBlastFurnace::new).setCustomModel().setTextureBlock(GT5RBlocks.HEAT_PROOF_CASING);
    public static MultiMachine COMBUSTION_ENGINE = new MultiMachine(GT5Reimagined.ID, "combustion_engine").setTiers(EV).setMap(RecipeMaps.COMBUSTION_FUELS).addFlags(GUI, FLUID, EU, GENERATOR).addStructureTooltip(13).setTile(BlockEntityCombustionEngine::new).setCustomModel().setTextureBlock(GT5RBlocks.TITANIUM_CASING);
    public static MultiMachine CRACKING_UNIT = new MultiMachine(GT5Reimagined.ID, "cracking_unit").setTiers(HV).setMap(RecipeMaps.CRACKING).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(9).setTile(BlockEntityOilCrackingUnit::new).setCustomModel().setTextureBlock(GT5RBlocks.STAINLESS_STEEL_CASING);
    public static MultiMachine DESULFURIZER = new MultiMachine(GT5Reimagined.ID, "desulfurizer").setTiers(HV).setMap(RecipeMaps.DESULFURIZER).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(7).setTile(BlockEntityDesulfurizer::new).setCustomModel().setTextureBlock(GT5RBlocks.STAINLESS_STEEL_CASING);
    public static MultiMachine DISTLLATION_TOWER = new MultiMachine(GT5Reimagined.ID, "distillation_tower").setTiers(HV).setMap(RecipeMaps.DISTILLATION).addStructureTooltip(8).addFlags(GUI, ITEM, FLUID, EU).setTile(BlockEntityDistillationTower::new).setCustomModel().setTextureBlock(GT5RBlocks.STAINLESS_STEEL_CASING);
    public static MultiMachine CRYO_DISTLLATION_TOWER = new MultiMachine(GT5Reimagined.ID, "cryo_distillation_tower").setTiers(HV).setMap(RecipeMaps.CRYO_DISTILLATION).addStructureTooltip(8).addFlags(GUI, ITEM, FLUID, EU).setTile(BlockEntityDistillationTower::new).setCustomModel().setTextureBlock(GT5RBlocks.FROST_PROOF_CASING);
    public static MultiMachine FUSION_REACTOR = new MultiMachine(GT5Reimagined.ID, "fusion_control_computer").setTiers(LUV).setMap(RecipeMaps.FUSION).addFlags(GUI, FLUID, ITEM, EU).addStructureTooltip(7).setTile(BlockEntityFusionReactor::new).setTextureBlock(GT5RBlocks.FUSION_CASING);
    public static MultiMachine LARGE_HEAT_EXCHANGER = new MultiMachine(GT5Reimagined.ID, "large_heat_exchanger").setTiers(NONE).setMap(RecipeMaps.HEAT_EXCHANGER).addFlags(GUI, FLUID, ITEM, HEAT).addStructureTooltip(8).setTile(BlockEntityLargeHeatExchanger::new).setCustomModel().setTextureBlock(GT5RBlocks.TITANIUM_CASING);
    public static MultiMachine IMPLOSION_COMPRESSOR = new MultiMachine(GT5Reimagined.ID, "implosion_compressor").setTiers(HV).setMap(RecipeMaps.IMPLOSION_COMPRESSOR).addFlags(GUI, ITEM, EU).addStructureTooltip(7).setTile(BlockEntityImplosionCompressor::new).setTextureBlock(GT5RBlocks.SOLID_STEEL_CASING);
    public static MultiMachine LARGE_AUTOCLAVE = new MultiMachine(GT5Reimagined.ID, "large_autoclave").setTiers(HV).setMap(RecipeMaps.AUTOCLAVE).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(9).setTile(BlockEntityLargeAutoclave::new).setTextureBlock(GT5RBlocks.STAINLESS_STEEL_CASING);
    public static MultiMachine LARGE_BATHING_VAT = new MultiMachine(GT5Reimagined.ID, "large_bathing_vat").setTiers(NONE).setMap(RecipeMaps.BATH).addFlags(GUI, ITEM, FLUID).addStructureTooltip(8).setTile(BlockEntityLargeBath::new).setTextureBlock(GT5RBlocks.STAINLESS_STEEL_WALL).setBlockColorHandler((state, world, pos, machine, i) -> i == 0 ? StainlessSteel.getRGB() : -1).setItemColorHandler((stack, block, i) -> i == 0 ? StainlessSteel.getRGB() : -1);
    public static MultiMachine LARGE_BOILER = new MultiMachine(GT5Reimagined.ID, "large_boiler").setTiers(LV, MV, HV, EV).addFlags(GUI, ITEM, FLUID).setMap(RecipeMaps.LARGE_BOILERS).setTile(BlockEntityLargeBoiler::new).setCustomModel().setTierSpecificLang().addStructureTooltip(13, (machine, stack, world, flag, i) -> {
        if (i == 1){
            double total = machine.getTier() == LV ? 32000 : machine.getTier() == MV ? 36000 : machine.getTier() == HV ? 41600 : 48000;
            double production = machine.getTier() == LV ? 16000 : machine.getTier() == MV ? 24000 : machine.getTier() == HV ? 32000 : 40000;
            return new Object[]{total, production};
        }
        if (i >= 4 && i < 7){
            String tier = machine.getTier() == LV ? "bronze" : machine.getTier() == MV ? "steel" : machine.getTier() == HV ? "titanium" : "tungstensteel";
            String prefix = i == 5 && tier.equals("steel") ? "solid_" : "";
            String suffix = i == 5 && tier.equals("bronze") ? "plated_brick_" : i == 4 ? "firebox_" : i == 6 ? "pipe_" : "";
            return new Object[]{Utils.translatable(GT5Reimagined.get(BlockCasing.class, prefix + tier + "_" + suffix + "casing").getDescriptionId())};
        }
        if (i == 12){
            double seconds = machine.getTier() == LV ? 31.25 : machine.getTier() == MV ? 47.67 : machine.getTier() == HV ? 62.50 : 125;
            return new Object[]{seconds};
        }
        return new Object[0];
    });
    public static MultiMachine LARGE_CENTRIFUGE = new MultiMachine(GT5Reimagined.ID, "large_centrifuge").setTiers(HV).setMap(RecipeMaps.CENTRIFUGE).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(7).setTile(BlockEntityLargeCentrifuge::new).setTextureBlock(GT5RBlocks.TUNGSTENSTEEL_CASING);
    public static MultiMachine LARGE_CHEMICAL_REACTOR = new MultiMachine(GT5Reimagined.ID, "large_chemical_reactor").setTiers(HV).setMap(RecipeMaps.CHEMICAL_REACTOR).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(10).setTile(BlockEntityLargeChemicalReactor::new).setCustomModel().setTextureBlock(GT5RBlocks.CHEMICALLY_INERT_CASING);
    public static MultiMachine LARGE_ELECTROLYZER = new MultiMachine(GT5Reimagined.ID, "large_electrolyzer").setTiers(HV).setMap(RecipeMaps.ELECTROLYZER).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(9).setTile(BlockEntityLargeElectrolyzer::new).setTextureBlock(GT5RBlocks.STAINLESS_STEEL_CASING);
    public static MultiMachine LARGE_PULVERIZER = new MultiMachine(GT5Reimagined.ID, "large_pulverizer").setTiers(HV).setMap(RecipeMaps.PULVERIZER).addFlags(GUI, ITEM, EU).addStructureTooltip(8).setTile(BlockEntityLargeMacerator::new).setTextureBlock(GT5RBlocks.TUNGSTENSTEEL_WALL).setBlockColorHandler((state, world, pos, machine, i) -> i == 0 ? Materials.TungstenSteel.getRGB() : -1).setItemColorHandler((stack, block, i) -> i == 0 ? Materials.TungstenSteel.getRGB() : -1);
    public static MultiMachine LARGE_ORE_WASHER = new MultiMachine(GT5Reimagined.ID, "large_ore_washer").setTiers(EV).setMap(RecipeMaps.ORE_WASHER).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(9).setTile(BlockEntityLargeOreWasher::new).setTextureBlock(GT5RBlocks.TITANIUM_WALL).setBlockColorHandler((state, world, pos, machine, i) -> i == 0 ? Materials.Titanium.getRGB() : -1).setItemColorHandler((stack, block, i) -> i == 0 ? Materials.Titanium.getRGB() : -1);
    public static MultiMachine LARGE_SIFTER = new MultiMachine(GT5Reimagined.ID, "large_sifter").setTiers(EV).setMap(RecipeMaps.SIFTER).addFlags(GUI, ITEM, EU).addStructureTooltip(8).setTile(BlockEntityLargeSifter::new).setTextureBlock(GT5RBlocks.TITANIUM_CASING);
    public static MultiMachine LARGE_TURBINE = new MultiMachine(GT5Reimagined.ID, "large_turbine").setTiers(HV, EV, IV).setMap(RecipeMaps.STEAM_FUELS, HV).setMap(RecipeMaps.HP_STEAM_FUELS, IV).setMap(RecipeMaps.GAS_FUELS, EV).addFlags(GUI, ITEM, FLUID, EU, GENERATOR).setTile(BlockEntityLargeTurbine::new).setCustomModel(Textures.TURBINE).setTierSpecificLang().addStructureTooltip(8, (machine, stack, world, flag, i) -> {
        if (i == 0){
            return new Object[]{machine.getDisplayName(new ItemStack(machine))};
        }
        if (i == 5){
            String tier = machine.getTier() == HV ? "steel" : machine.getTier() == EV ? "stainless_steel" : "titanium";
            return new Object[]{Utils.translatable(GT5Reimagined.get(BlockCasing.class, tier + "_turbine_casing").getDescriptionId())};
        }
        if (i == 7){
            String amount = machine.getTier() == HV ? "105-1680" : "210-3360";
            return new Object[]{amount};
        }
        return new Object[0];
    });
    public static MultiMachine MULTI_SMELTER = new MultiMachine(GT5Reimagined.ID, "multi_smelter").setTiers(HV).setMap(RecipeMaps.ELECTRIC_FURNACE).addFlags(GUI, ITEM, EU).addStructureTooltip(10).setTile(BlockEntityMultiSmelter::new).setCustomModel().setTextureBlock(GT5RBlocks.HEAT_PROOF_CASING);
    public static MultiMachine OIL_DRILLING_RIG = new MultiMachine(GT5Reimagined.ID, "oil_drilling_rig").setTiers(MV).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(9).setTile(BlockEntityOilDrillingRig::new).setCustomModel().setTextureBlock(GT5RBlocks.SOLID_STEEL_CASING);
    public static MultiMachine ORE_MINING_RIG = new MultiMachine(GT5Reimagined.ID, "ore_mining_rig").setTiers(EV).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(11).setTile(BlockEntityOreMiningRig::new).setTextureBlock(GT5RBlocks.SOLID_STEEL_CASING);
    public static MultiMachine PROCESSING_ARRAY = new MultiMachine(GT5Reimagined.ID, "processing_array").setTiers(EV).addFlags(GUI, ITEM, FLUID, EU, RECIPE).addStructureTooltip(8).setTile(BlockEntityProcessingArray::new).setCustomModel().setTextureBlock(GT5RBlocks.TUNGSTENSTEEL_CASING);
    public static MultiMachine PYROLYSE_OVEN = new MultiMachine(GT5Reimagined.ID, "pyrolyse_oven").setTiers(MV).setMap(RecipeMaps.PYROLYSE_OVEN).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(12).setTile(BlockEntityPyrolysisOven::new).setCustomModel().setTextureBlock(GT5RBlocks.CASING_ULV);
    public static MultiMachine TREE_GROWTH_SIMULATOR = new MultiMachine(GT5Reimagined.ID, "tree_growth_simulator").setTiers(LV).setMap(RecipeMaps.TREE_GROWTH_SIMULATOR).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(12).setTile(BlockEntityTreeGrowthSimulator::new).setTextureBlock(GT5RBlocks.PLASTIC_CASING);
    public static MultiMachine VACUUM_FREEZER = new MultiMachine(GT5Reimagined.ID, "vacuum_freezer").setTiers(HV).setMap(RecipeMaps.VACUUM_FREEZER).addFlags(GUI, ITEM, FLUID, EU).addStructureTooltip(7).setTile(BlockEntityVacuumFreezer::new).setTextureBlock(GT5RBlocks.FROST_PROOF_CASING);
    /**
     * Long distance pipelines
     */
    public static BasicMultiMachine<?> LONG_DISTANCE_FLUID_ENDPOINT = new BasicMultiMachine<>(GT5Reimagined.ID,"long_distance_fluid_endpoint").setAllowsFrontIO().setVerticalFacingAllowed(true).setTiers(NONE).addFlags(FLUID).setTile(BlockEntityLongDistancePipeEndpoint::new);
    public static BasicMultiMachine<?> LONG_DISTANCE_ITEM_ENDPOINT = new BasicMultiMachine<>(GT5Reimagined.ID,"long_distance_item_endpoint").setAllowsFrontIO().setVerticalFacingAllowed(true).setTiers(NONE).addFlags(ITEM).setTile(BlockEntityLongDistancePipeEndpoint::new);
    public static BasicMultiMachine<?> LONG_DISTANCE_TRANSFORMER_ENDPOINT = new BasicMultiMachine<>(GT5Reimagined.ID,"long_distance_transformer_endpoint").setAllowsFrontIO().setVerticalFacingAllowed(true).setTiers(EV, IV, LUV, ZPM, UV).addFlags(EU).setTile(BlockEntityLongDistancePipeEndpoint::new).setOverlayTextures(Textures.STATE_IGNORANT_TIER_SPECIFIC_OVERLAY_HANDLER).setBaseTexture((m, tier, state) -> new Texture[]{tier.getBaseTexture(m.getDomain())});

    /**
     ** Hatches
     **/
    public static HatchMachine DYNAMO_HATCH = new HatchMachine(GT5Reimagined.ID, "dynamo_hatch", GT5RCovers.COVER_DYNAMO_COLORED, "dynamo").addFlags(EU).setOverlayTextures(Textures.HATCH_OVERLAY_HANDLER);
    public static HatchMachine ENERGY_HATCH = new HatchMachine(GT5Reimagined.ID, "energy_hatch", GT5RCovers.COVER_ENERGY_COLORED, "energy").addFlags(EU).setAmps(2).setOverlayTextures(Textures.HATCH_OVERLAY_HANDLER);
    public static HatchMachine INPUT_HATCH = new HatchMachine(GT5Reimagined.ID, "input_hatch", COVERINPUT, "fluid_input").addFlags(GUI, FLUID, CELL).addTooltipInfo(GT5RMachines::getFluidHatchTooltips).setTile(BlockEntityInputHatch::new);
    public static HatchMachine OUTPUT_HATCH = new HatchMachine(GT5Reimagined.ID, "output_hatch", COVEROUTPUT, "fluid_output").addFlags(GUI, FLUID, CELL).addTooltipInfo(GT5RMachines::getFluidHatchTooltips);
    public static HatchMachine INPUT_BUS = new HatchMachine(GT5Reimagined.ID, "input_bus", COVERINPUT, "item_input").setTiers(ULV, LV, MV, HV, EV).addFlags(GUI, ITEM).addTooltipInfo(GT5RMachines::getItemHatchTooltips).setTile(BlockEntityInputBus::new);
    public static HatchMachine OUTPUT_BUS = new HatchMachine(GT5Reimagined.ID, "output_bus", COVEROUTPUT, "item_output").setTiers(ULV, LV, MV, HV, EV).addFlags(GUI, ITEM).addTooltipInfo(GT5RMachines::getItemHatchTooltips);
    public static HatchMachine HIGH_CAPACITY_INPUT_HATCH = new HatchMachine(GT5Reimagined.ID, "high_capacity_input_hatch", COVERINPUT, "fluid_input").addFlags(GUI, FLUID, CELL).addTooltipInfo(GT5RMachines::getFluidHatchTooltips).setOverlayTextures(INPUT_HATCH.getOverlayTextures()).setTile(BlockEntityHighCapacityInputHatch::new);
    public static HatchMachine HIGH_CAPACITY_OUTPUT_HATCH = new HatchMachine(GT5Reimagined.ID, "high_capacity_output_hatch", COVEROUTPUT, "fluid_output").addFlags(GUI, FLUID, CELL).addTooltipInfo(GT5RMachines::getFluidHatchTooltips).setOverlayTextures(OUTPUT_HATCH.getOverlayTextures()).setTile(BlockEntityHighCapacityOutputHatch::new);
    public static HatchMachine SECONDARY_INPUT_HATCH = new HatchMachine(GT5Reimagined.ID, "secondary_input_hatch", COVERINPUT, "secondary_fluid_input").addFlags(GUI, FLUID, CELL).addTooltipInfo(GT5RMachines::getFluidHatchTooltips).setOverlayTextures(INPUT_HATCH.getOverlayTextures());
    public static HatchMachine SECONDARY_OUTPUT_HATCH = new HatchMachine(GT5Reimagined.ID, "secondary_output_hatch", COVEROUTPUT, "secondary_fluid_output").addFlags(GUI, FLUID, CELL).addTooltipInfo(GT5RMachines::getFluidHatchTooltips).setOverlayTextures(OUTPUT_HATCH.getOverlayTextures());
    public static HatchMachine MUFFLER_HATCH = new HatchMachine(GT5Reimagined.ID, "muffler_hatch", COVERMUFFLER, "muffler").setTiers(LV).addFlags(GUI, ITEM).setClientTicking();
    /**
     ** Tanks
     **/
    public static TankMachine QUANTUM_TANK = new TankMachine(GT5Reimagined.ID, "quantum_tank", t -> (int) (1602000 * Math.pow(6,  (t.getIntegerId() - 1)))).setTiers(Tier.getStandardWithIV()).addFlags(BASIC, GUI, CELL).setAllowsFrontCovers();

    public static BasicMachine PUMP = new BasicMachine(GT5Reimagined.ID, "electric_pump").addFlags(FLUID).setVerticalFacingAllowed(true).setTile(BlockEntityPump::new).setNoOutputCover();
    public static BasicMachine CROP_HARVESTER = new BasicMachine(GT5Reimagined.ID, "crop_harvester").setTiers(LV).addFlags(GUI, ITEM).setTile(BlockEntityCropHarvester::new);
    public static BasicMachine MINIATURE_NETHER_PORTAL = new MiniPortalMachine(GT5Reimagined.ID, "miniature_nether_portal").setBaseTexture(new Texture("block/obsidian")).setOverlayTextures(Textures.MINI_NETHER_PORTAL).setBlock((machine, tier) -> new BlockMachine(machine, tier, BlockBehaviour.Properties.of().strength(1.0f, 10.0f).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion())).setTile(BlockEntityMiniNetherPortal::new);
    public static BasicMachine MINIATURE_END_PORTAL = new MiniPortalMachine(GT5Reimagined.ID, "miniature_end_portal").setBaseTexture(new Texture("block/end_portal_frame_top")).setOverlayTextures(Textures.MINI_END_PORTAL).setBlock((machine, tier) -> new BlockMachine(machine, tier, BlockBehaviour.Properties.of().strength(3.0f, 9.0f).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion())).setTile(BlockEntityMiniEndPortal::new);
    public static BasicMachine MINIATURE_TWILIGHT_PORTAL = new MiniPortalMachine(GT5Reimagined.ID, "miniature_twilight_portal").setBaseTexture(new Texture("block/grass_block_top")).setOverlayTextures(Textures.MINI_TWILIGHT_PORTAL).setBlock((machine, tier) -> new BlockMachine(machine, tier, BlockBehaviour.Properties.of().strength(1.0f, 10.0f).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion())).setTile(BlockEntityMiniTwilightPortal::new).setBlockColorHandler((state, world, pos, machine, i) -> {
        if (machine != null && i == 1){
            if (machine.getMachineState() != MachineState.ACTIVE){
                Biome biome = machine.getLevel().getBiome(pos).value();
                return biome.getWaterColor();//0x3f76e4;
            }
        }
        return i == 0 ? 0x00FF00 : -1;
    }).setItemColorHandler((stack, block, i) -> i == 0 ? 0x00FF00 : -1);
    @Nullable
    public static BasicMachine MINIATURE_JAMD_PORTAL = null;
    public static BasicMachine BATHING_POT = new BasicMachine(GT5Reimagined.ID, "bathing_pot").setTiers(NONE).removeFlags(EU, COVERABLE).setBlock(BlockBathingPot::new).setItemBlockClass(() -> BlockBathingPot.class).setTile(BlockEntityBathingPot::new);
    /**
     ** Creative Machines
     **/

    private static MultiblockTankMachine[] createTankMachine(Material material, int multiplier){
        Supplier<Block> casing = () -> GT5Reimagined.get(BlockColoredWall.class, material.getId() + "_wall");
        MultiblockTankMachine[] multiblockTankMachines = {
                new MultiblockTankMachine(GT5Reimagined.ID, material, true, 432 * multiplier * 1000, casing).gasProof(),
                new MultiblockTankMachine(GT5Reimagined.ID, material, false, 2000 * multiplier * 1000, casing).gasProof()
        };
        if (material == StainlessSteel || material == Netherite || material == Tungsten || material == Adamantium){
            multiblockTankMachines[0].acidProof();
            multiblockTankMachines[1].acidProof();
        }
        List<Material> magicMaterials = List.of(Manasteel, Netherite, TungstenSteel, Tungsten, GaiaSpirit, Adamantium);
        if (magicMaterials.contains(material)){
            multiblockTankMachines[0].magicProof();
            multiblockTankMachines[1].magicProof();
        }
        return multiblockTankMachines;
    }

    public static void init() {
        GTAPI.registerJEICategoryWorkstation(RecipeMaps.ALLOY_SMELTER, MULTI_SMELTER, HV);
        GTLibRecipeViewerPlugin.addWorkstations(new ResourceLocation("crafting"), l -> {
            l.addAll(AUTOCRAFTER.getTiers().stream().map(t -> AUTOCRAFTER.getItem(t)).toList());
            l.add(AUTOCRAFTER_ASSEMBLY_LINE.getItem(HV));
        });
        if (GTAPI.isModLoaded("jamd")){
            MINIATURE_JAMD_PORTAL = new MiniPortalMachine(GT5Reimagined.ID, "miniature_jamd_portal").setBaseTexture(new Texture("jamd","block/mine_portal_block")).setOverlayTextures(Textures.MINI_NETHER_PORTAL).setBlock((machine, tier) -> new BlockMachine(machine, tier, BlockBehaviour.Properties.of().strength(1.0f, 10.0f).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion())).setTile(BlockEntityMiniJAMDPortal::new);
        }

        STEAM_ALLOY_SMELTER.setMap(RecipeMaps.ALLOY_SMELTER);
        STEAM_COMPRESSOR.setMap(RecipeMaps.COMPRESSOR);
        STEAM_EXTRACTOR.setMap(RecipeMaps.EXTRACTOR);
        STEAM_FORGE_HAMMER.setMap(RecipeMaps.FORGE_HAMMER);
        STEAM_FURNACE.setMap(RecipeMaps.ELECTRIC_FURNACE);
        STEAM_MACERATOR.setMap(RecipeMaps.PULVERIZER);
        STEAM_CUTTER.setMap(RecipeMaps.CUTTER);
        STEAM_SIFTER.setMap(RecipeMaps.SIFTER);
    }

    private static int getBlockColorNuclear(BlockState state, @Nullable BlockGetter world, @Nullable BlockPos pos, @Nullable BlockEntityMachine<?> machine, int i) {
        if (i > 0 && i < 9 && world != null && pos != null && machine != null){
            int slot = i > 4 ? i - 5 : i - 1;
            if (machine instanceof BlockEntityNuclearReactorCore core){
                if (i < 5){
                    boolean on = core.getMachineState() != MachineState.DISABLED && (core.mode & Ref.B[slot]) == 0;
                    return on ? -1 : Materials.Lead.getRGB();
                } else {
                    ItemStack rod = core.getRod(slot);
                    if (!rod.isEmpty() && rod.getItem() instanceof IItemReactorRod reactorRod){
                        return reactorRod.getItemColor(rod, state.getBlock(), 0);
                    }
                }
            }
        }
        if (i == 0) return Materials.Lead.getRGB();
        return -1;
    }

    private static void getFluidHatchTooltips(BlockMachine machine, ItemStack stack, @Nullable BlockGetter world, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Utils.translatable("tooltip.gt5r." + (machine.getId().contains("secondary") ? "secondary_" : "") + (machine.getId().contains("input") ? "input" : "output") + "_hatch"));
        int multiplier = machine.getId().contains("high_capacity") ? 32 : 8;
        tooltip.add(Utils.translatable("gtlib.tooltip.capacity", (multiplier * 1000 * (machine.getTier().getIntegerId() + 1)) + "L"));
    }

    private static void getItemHatchTooltips(BlockMachine machine, ItemStack stack, @Nullable BlockGetter world, List<Component> tooltip, TooltipFlag flag){
        tooltip.add(Utils.translatable("tooltip.gt5r." + (machine.getId().contains("input") ? "input" : "output") + "_bus"));
        int stacks = machine.getTier() == ULV ? 1 : machine.getTier() == LV ? 4 : machine.getTier() == MV ? 9 : 16;
        tooltip.add(Utils.translatable("gtlib.tooltip.capacity", stacks + " stacks"));
    }
}
