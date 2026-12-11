package org.gtreimagined.gt5r.blockentity.single.extender

import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.level.block.state.BlockState
import net.minecraftforge.common.capabilities.Capability
import net.minecraftforge.common.util.LazyOptional
import net.minecraftforge.common.util.NonNullSupplier
import net.minecraftforge.fluids.capability.IFluidHandler
import org.gtreimagined.gt5r.machine.caps.ExtenderSidedFluidWrapper
import org.gtreimagined.gtlib.capability.machine.MachineFluidHandler
import org.gtreimagined.gtlib.machine.types.Machine
import java.util.function.Supplier

class BlockEntityTankExtender(type: Machine<*>, pos: BlockPos?, state: BlockState?) :
    BlockEntityExtender(type, pos, state) {
    init {
        this.fluidHandler.set(Supplier {
            object : MachineFluidHandler<BlockEntityExtender>(this) {
                override fun forSide(side: Direction?): LazyOptional<IFluidHandler> {
                    return LazyOptional.of {
                        ExtenderSidedFluidWrapper(this.tile, this, this.tile.coverHandler.orElse(null), side)
                    }
                }
            }
        })
    }

    override fun <U> canExtendCapability(capability: Capability<U>): Boolean {
        return false
    }
}
