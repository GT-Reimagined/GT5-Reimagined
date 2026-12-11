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
import org.gtreimagined.gt5r.machine.caps.BridgeSidedFluidWrapper
import org.gtreimagined.gtlib.capability.machine.MachineFluidHandler
import org.gtreimagined.gtlib.machine.types.Machine
import java.util.function.Supplier

class BlockEntityTankBridge(type: Machine<*>, pos: BlockPos?, state: BlockState?) :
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
    }

    override fun canBridgeBlockEntity(entity: BlockEntity?): Boolean {
        return entity != null && entity.getCapability<IFluidHandler?>(ForgeCapabilities.FLUID_HANDLER).isPresent
    }

    override fun <U> canBridgeCapability(capability: Capability<U>): Boolean {
        return false
    }
}
