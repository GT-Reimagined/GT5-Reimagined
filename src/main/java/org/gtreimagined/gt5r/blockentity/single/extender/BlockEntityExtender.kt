package org.gtreimagined.gt5r.blockentity.single.extender

import it.unimi.dsi.fastutil.Pair
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraftforge.common.capabilities.Capability
import net.minecraftforge.common.util.LazyOptional
import org.gtreimagined.gt5r.blockentity.single.bridge.BlockEntityBridge
import org.gtreimagined.gtlib.blockentity.BlockEntityMachine
import org.gtreimagined.gtlib.blockentity.IExtendingBlockEntity
import org.gtreimagined.gtlib.machine.Tier
import org.gtreimagined.gtlib.machine.types.Machine

abstract class BlockEntityExtender(type: Machine<*>, pos: BlockPos?, state: BlockState?) :
    BlockEntityMachine<BlockEntityExtender>(type, pos, state), IExtendingBlockEntity {
    override fun getExtendedBlockEntity(side: Direction): Pair<Direction, BlockEntity?> {
        val be = if (side == getOutputFacing()) getCachedBlockEntity(getSecondaryOutputFacing()) else getCachedBlockEntity(getOutputFacing())
        val face = if (side == getOutputFacing()) getSecondaryOutputFacing().opposite else getOutputFacing().opposite
        return Pair.of(face, be)
    }

    private fun isNotExtendingBlockEntity(entity: BlockEntity): Boolean {
        return entity !is BlockEntityBridge && entity !is BlockEntityExtender
    }

    override fun canExtendBlockEntity(tier: Tier, blockEntity: BlockEntity): Boolean {
        return false
    }

    protected abstract fun <U> canExtendCapability(capability: Capability<U>): Boolean

    override fun <U> getCapability(cap: Capability<U>, side: Direction?): LazyOptional<U> {
        if (canExtendCapability(cap) && side != null) {
            val output: Direction
            if (side == this.getOutputFacing()) {
                output = this.getSecondaryOutputFacing()
            } else output = this.getOutputFacing()
            val neighbor = this.getCachedBlockEntity(output)
            if (neighbor != null && isNotExtendingBlockEntity(neighbor)) {
                return neighbor.getCapability<U>(cap, output.opposite)
            }
        }
        return super.getCapability<U>(cap, side)
    }
}
