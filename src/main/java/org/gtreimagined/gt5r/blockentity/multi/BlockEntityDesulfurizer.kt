package org.gtreimagined.gt5r.blockentity.multi

import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.state.BlockState
import org.gtreimagined.gt5r.machine.caps.DesulfurizerRecipeHandler
import org.gtreimagined.gtlib.blockentity.multi.BlockEntityMultiMachine
import org.gtreimagined.gtlib.capability.machine.MachineFluidHandler
import org.gtreimagined.gtlib.capability.machine.MultiMachineFluidHandler
import org.gtreimagined.gtlib.machine.MachineState
import org.gtreimagined.gtlib.machine.types.Machine

class BlockEntityDesulfurizer(type: Machine<*>, pos: BlockPos, state: BlockState) :
    BlockEntityMultiMachine<BlockEntityDesulfurizer>(type, pos, state) {
    val inputHatchSet: MutableSet<Int> = mutableSetOf()
    val outputHatchSet: MutableSet<Int> = mutableSetOf()
    var isBottomInputPlaced = false
    init {
        recipeHandler.set { DesulfurizerRecipeHandler(this) }
        fluidHandler.set {
            object : MultiMachineFluidHandler<BlockEntityDesulfurizer>(this){
                override fun compareInputHatches(a: MachineFluidHandler<*>, b: MachineFluidHandler<*>): Int {
                    return if(a.tile.blockPos.y > b.tile.blockPos.y) 1 else -1
                }

                override fun compareOutputHatches(a: MachineFluidHandler<*>, b: MachineFluidHandler<*>): Int {
                    return if(a.tile.blockPos.y > b.tile.blockPos.y) 1 else -1
                }
            }
        }
    }

    override fun checkStructure(): Boolean {
        inputHatchSet.clear()
        outputHatchSet.clear()
        isBottomInputPlaced = false
        return super.checkStructure()
    }

    override fun toggleMachine(): Boolean {
        if (!canBeDisabled()) return false
        if (getMachineState() == MachineState.DISABLED) {
            setMachineState(disabledState)
            disabledState = null
            if (getMachineState().allowRecipeCheck()) {
                recipeHandler.ifPresent {
                    it.checkRecipe()
                    val r = it as DesulfurizerRecipeHandler
                    r.secondRecipeHandler.checkRecipe()
                    r.thirdRecipeHandler.checkRecipe()
                    r.fourthRecipeHandler.checkRecipe()
                    r.fifthRecipeHandler.checkRecipe()
                }
            }
        } else {
            disableMachine()
        }
        return true
    }
}