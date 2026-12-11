package org.gtreimagined.gt5r.blockentity.single.extender

import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import net.minecraftforge.common.capabilities.Capability
import org.checkerframework.checker.units.qual.g
import org.gtreimagined.gtlib.blockentity.BlockEntityMachine
import org.gtreimagined.gtlib.blockentity.pipe.BlockEntityCable
import org.gtreimagined.gtlib.machine.Tier
import org.gtreimagined.gtlib.machine.types.Machine
import org.gtreimagined.tesseract.api.forge.TesseractCaps

class BlockEntityUniversalExtender(type: Machine<*>, pos: BlockPos?, state: BlockState?) :
    BlockEntityInventoryTankExtender(type, pos, state) {
    override fun <U> canExtendCapability(capability: Capability<U>): Boolean {
        return super.canExtendCapability(capability) || capability === TesseractCaps.ENERGY_HANDLER_CAPABILITY
    }

    override fun canExtendBlockEntity(tier: Tier, blockEntity: BlockEntity): Boolean {
        if (blockEntity is BlockEntityCable<*>){
            return this.tier.voltage >= tier.voltage
        }
        return super.canExtendBlockEntity(tier, blockEntity)
    }

    override fun getStrongRedstonePower(facing: Direction): Int {
        val machine = getCachedBlockEntity(facing)
        if (facing == this.getOutputFacing() && machine is BlockEntityMachine<*>) {
            return machine.getStrongRedstonePower(this.getSecondaryOutputFacing().opposite)
        }
        return super.getStrongRedstonePower(facing)
    }

    override fun getWeakRedstonePower(facing: Direction): Int {
        val machine = getCachedBlockEntity(facing)
        if (facing == this.getOutputFacing() && machine is BlockEntityMachine<*>) {
            return machine.getWeakRedstonePower(this.getSecondaryOutputFacing().opposite)
        }
        return super.getWeakRedstonePower(facing)
    }
}
