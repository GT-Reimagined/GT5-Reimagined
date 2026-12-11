package org.gtreimagined.gt5r.blockentity.single.bridge

import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraftforge.common.capabilities.Capability
import net.minecraftforge.common.util.LazyOptional
import org.gtreimagined.gt5r.blockentity.single.extender.BlockEntityExtender
import org.gtreimagined.gtlib.blockentity.BlockEntityMachine
import org.gtreimagined.gtlib.blockentity.IBridgeBlockEntity
import org.gtreimagined.gtlib.machine.Tier
import org.gtreimagined.gtlib.machine.types.Machine
import org.gtreimagined.gtlib.util.getOffsetFacing

abstract class BlockEntityBridge(type: Machine<*>, pos: BlockPos?, state: BlockState?) :
    BlockEntityMachine<BlockEntityBridge>(type, pos, state), IBridgeBlockEntity {
    override fun getBridgedBlockEntity(side: Direction): BlockEntity? {
        val entity = getCachedBlockEntity(side)
        return if (canBridgeBlockEntity(entity) && isNotExtendingBlockEntity(entity)) entity else null
    }

    private fun isNotExtendingBlockEntity(entity: BlockEntity?): Boolean {
        return entity !is BlockEntityBridge && entity !is BlockEntityExtender
    }

    override fun canBridgeBlockEntity(tier: Tier, blockEntity: BlockEntity): Boolean {
        return canBridgeBlockEntity(blockEntity)
    }

    protected abstract fun canBridgeBlockEntity(entity: BlockEntity?): Boolean

    protected abstract fun <U> canBridgeCapability(capability: Capability<U>): Boolean

    override fun <U> getCapability(cap: Capability<U>, side: Direction?): LazyOptional<U> {
        if (side != null && canBridgeCapability<U>(cap)) {
            val neighbor = getCachedBlockEntity(side.opposite)
            if (isNotExtendingBlockEntity(neighbor)) {
                if (neighbor != null) {
                    return neighbor.getCapability<U>(cap, side)
                }
            }
        }
        return super.getCapability<U>(cap, side)
    }

    override fun onBlockUpdate(neighbor: BlockPos) {
        super.onBlockUpdate(neighbor)
        val facing = getOffsetFacing(this.blockPos, neighbor)
        val offset = blockPos.relative(facing!!.opposite)
        getLevel()!!.neighborChanged(offset, getLevel()!!.getBlockState(offset).block, blockPos)
    }
}
