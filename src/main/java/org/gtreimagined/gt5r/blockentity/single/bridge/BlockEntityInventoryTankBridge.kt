package org.gtreimagined.gt5r.blockentity.single.bridge

import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraftforge.common.capabilities.Capability
import net.minecraftforge.common.capabilities.ForgeCapabilities
import net.minecraftforge.common.util.LazyOptional
import net.minecraftforge.common.util.NonNullSupplier
import net.minecraftforge.fluids.capability.IFluidHandler
import net.minecraftforge.items.IItemHandler
import org.gtreimagined.gt5r.machine.caps.BridgeSidedFluidWrapper
import org.gtreimagined.gt5r.machine.caps.BridgeSidedItemWrapper
import org.gtreimagined.gtlib.capability.machine.MachineCoverHandler
import org.gtreimagined.gtlib.capability.machine.MachineFluidHandler
import org.gtreimagined.gtlib.capability.machine.MachineItemHandler
import org.gtreimagined.gtlib.machine.types.Machine
import java.util.function.Function
import java.util.function.Predicate
import java.util.function.Supplier

open class BlockEntityInventoryTankBridge(type: Machine<*>, pos: BlockPos?, state: BlockState?) :
    BlockEntityBridge(type, pos, state) {
    init {
        this.fluidHandler.set(Supplier {
            object : MachineFluidHandler<BlockEntityBridge>(this) {
                override fun forSide(side: Direction?): LazyOptional<IFluidHandler?> {
                    return LazyOptional.of {
                        BridgeSidedFluidWrapper(
                            this.tile,
                            this,
                            this.tile.coverHandler.orElse(null),
                            side
                        )
                    }
                }
            }
        })
        this.itemHandler.set(Supplier {
            object : MachineItemHandler<BlockEntityBridge>(this) {
                override fun forSide(side: Direction?): LazyOptional<IItemHandler?> {
                    return LazyOptional.of {
                        BridgeSidedItemWrapper(tile, side,
                            tile.coverHandler.map { it }
                                .orElse(null),
                            { side -> this.allowsInput(side) },
                            { side -> this.allowsOutput(side) })
                    }
                }
            }
        })
    }

    override fun canBridgeBlockEntity(entity: BlockEntity?): Boolean {
        return entity != null && (entity.getCapability<IItemHandler?>(ForgeCapabilities.ITEM_HANDLER)
            .isPresent || entity.getCapability<IFluidHandler?>(ForgeCapabilities.FLUID_HANDLER).isPresent)
    }

    override fun <U> canBridgeCapability(capability: Capability<U>): Boolean {
        return false
    }
}
