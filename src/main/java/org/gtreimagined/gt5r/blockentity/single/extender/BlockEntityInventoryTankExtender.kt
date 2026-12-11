package org.gtreimagined.gt5r.blockentity.single.extender

import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.level.block.state.BlockState
import net.minecraftforge.common.capabilities.Capability
import net.minecraftforge.common.util.LazyOptional
import net.minecraftforge.common.util.NonNullSupplier
import net.minecraftforge.fluids.capability.IFluidHandler
import net.minecraftforge.items.IItemHandler
import org.gtreimagined.gt5r.machine.caps.ExtenderSidedFluidWrapper
import org.gtreimagined.gt5r.machine.caps.ExtenderSidedItemWrapper
import org.gtreimagined.gtlib.capability.machine.MachineCoverHandler
import org.gtreimagined.gtlib.capability.machine.MachineFluidHandler
import org.gtreimagined.gtlib.capability.machine.MachineItemHandler
import org.gtreimagined.gtlib.machine.types.Machine
import java.util.function.Function
import java.util.function.Predicate
import java.util.function.Supplier

open class BlockEntityInventoryTankExtender(type: Machine<*>, pos: BlockPos?, state: BlockState?) :
    BlockEntityExtender(type, pos, state) {
    init {
        this.fluidHandler.set {
            object : MachineFluidHandler<BlockEntityExtender>(this) {
                override fun forSide(side: Direction?): LazyOptional<IFluidHandler> {
                    return LazyOptional.of {
                        ExtenderSidedFluidWrapper(this.tile, this, this.tile.coverHandler.orElse(null), side)
                    }
                }
            }
        }
        this.itemHandler.set {
            object : MachineItemHandler<BlockEntityExtender>(this) {
                override fun forSide(side: Direction?): LazyOptional<IItemHandler?> {
                    return LazyOptional.of {
                        ExtenderSidedItemWrapper(
                            tile,
                            side,
                            tile!!.coverHandler.map { it }
                                .orElse(null),
                            { side -> this.allowsInput(side) },
                            { side -> this.allowsOutput(side) })
                    }
                }
            }
        }
    }

    override fun <U> canExtendCapability(capability: Capability<U>): Boolean {
        return false
    }
}
