package org.gtreimagined.gt5r.blockentity.single.bridge

import lombok.Getter
import lombok.Setter
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.state.BlockState
import org.gtreimagined.gtcore.blockentity.BlockEntityRedstoneWire
import org.gtreimagined.gtlib.blockentity.pipe.BlockEntityCable
import org.gtreimagined.gtlib.machine.Tier
import org.gtreimagined.gtlib.machine.types.Machine
import org.gtreimagined.tesseract.api.eu.EUHolder

class BlockEntityUniversalBridge(type: Machine<*>, pos: BlockPos?, state: BlockState?) :
    BlockEntityInventoryTankBridge(type, pos, state) {

    override fun canBridgeBlockEntity(entity: BlockEntity?): Boolean {
        return super.canBridgeBlockEntity(entity) || entity is BlockEntityRedstoneWire<*> || entity is BlockEntityCable<*>
    }

    override fun canBridgeBlockEntity(tier: Tier, blockEntity: BlockEntity): Boolean {
        if (blockEntity is BlockEntityCable<*>){
            return this.tier.voltage >= tier.voltage
        }
        return super.canBridgeBlockEntity(tier, blockEntity)
    }
}
