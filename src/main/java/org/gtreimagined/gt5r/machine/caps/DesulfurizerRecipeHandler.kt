package org.gtreimagined.gt5r.machine.caps

import net.minecraft.nbt.CompoundTag
import net.minecraft.world.item.ItemStack
import org.gtreimagined.gt5r.blockentity.multi.BlockEntityDesulfurizer
import org.gtreimagined.gtlib.capability.machine.MachineRecipeHandler
import org.gtreimagined.gtlib.capability.machine.MultiMachineFluidHandler
import org.gtreimagined.gtlib.machine.event.IMachineEvent
import org.gtreimagined.gtlib.machine.event.MachineEvent
import org.gtreimagined.gtlib.recipe.IRecipe
import org.gtreimagined.gtlib.recipe.map.IRecipeMap.Companion.EMPTY_FLUID
import org.gtreimagined.gtlib.recipe.map.IRecipeMap.Companion.EMPTY_ITEM

class DesulfurizerRecipeHandler(tile: BlockEntityDesulfurizer) : MachineRecipeHandler<BlockEntityDesulfurizer>(tile) {
    val secondRecipeHandler: MachineRecipeHandler<BlockEntityDesulfurizer> = object: MachineRecipeHandler<BlockEntityDesulfurizer>(tile){
        override fun findRecipe(): IRecipe? {
            if (lastRecipe != null) {
                activeRecipe = lastRecipe
                if (canRecipeContinue()) {
                    activeRecipe = null
                    return lastRecipe
                }
                activeRecipe = null
            }
            val map = recipeMap
            return if (map != null) map.find(
                tile.itemHandler.map { it.inputs }.orElse(EMPTY_ITEM)!!,
                tile.fluidHandler.map {
                    if (it is MultiMachineFluidHandler && it.inputHatches.size == 6){
                        return@map it.inputHatches[0].inputs + it.inputHatches[2].inputs
                    }
                    it.inputs
                }.orElse(EMPTY_FLUID)!!,
                tile.getMachineTier(), this::validateRecipe) else null
        }

        override fun addOutputs() {
            val activeRecipe = activeRecipe ?: return
            if (activeRecipe.hasOutputItems()) {
                tile.itemHandler.ifPresent { h ->
                    //Roll the chances here..
                    val out: Array<ItemStack> =
                        activeRecipe.getOutputItems(true).toList().toTypedArray()
                    if (h.canOutputsFit(out)) {
                        h.addOutputs(*out)
                    }
                    tile.onMachineEvent(MachineEvent.ITEMS_OUTPUTTED)
                }
            }
            if (activeRecipe.hasOutputFluids()) {
                tile.fluidHandler.ifPresent { h ->
                    if (h is MultiMachineFluidHandler){
                        h.outputHatches[1].addOutputs(activeRecipe.outputFluids[0])
                        h.outputHatches[5].addOutputs(activeRecipe.outputFluids[1])
                        tile.onMachineEvent(MachineEvent.FLUIDS_OUTPUTTED)
                    }
                }
            }
        }

        override fun canOutput(): Boolean {
            val activeRecipe = activeRecipe?: return false
            //ignore chance for canOutput.
            if (tile.itemHandler.isPresent && activeRecipe.hasOutputItems() && !tile.itemHandler.map { t ->
                    t.canOutputsFit(activeRecipe.getOutputItems(false).toList().toTypedArray())
                }.orElse(false)!!) return false
            return !tile.fluidHandler.isPresent || !activeRecipe.hasOutputFluids() || tile.fluidHandler.map {
                if (it is MultiMachineFluidHandler) {
                    return@map it.outputHatches[1].canOutputsFit(listOf(activeRecipe.outputFluids[0])) &&
                            it.outputHatches[5].canOutputsFit(listOf(activeRecipe.outputFluids[1]))
                }
                false
            }.orElse(false)!!
        }

        override fun validateRecipe(r: IRecipe?): Boolean {
            if (r != null){
                if (this@DesulfurizerRecipeHandler.activeRecipe == r) return false
                if (thirdRecipeHandler.activeRecipe == r) return false
                if (fourthRecipeHandler.activeRecipe == r) return false
                if (fifthRecipeHandler.activeRecipe == r) return false
            }
            return super.validateRecipe(r)
        }
    }
    val thirdRecipeHandler: MachineRecipeHandler<BlockEntityDesulfurizer> = object: MachineRecipeHandler<BlockEntityDesulfurizer>(tile){
        override fun findRecipe(): IRecipe? {
            if (lastRecipe != null) {
                activeRecipe = lastRecipe
                if (canRecipeContinue()) {
                    activeRecipe = null
                    return lastRecipe
                }
                activeRecipe = null
            }
            val map = recipeMap
            return if (map != null) map.find(
                tile.itemHandler.map { it.inputs }.orElse(EMPTY_ITEM)!!,
                tile.fluidHandler.map {
                    if (it is MultiMachineFluidHandler && it.inputHatches.size == 6){
                        return@map it.inputHatches[0].inputs + it.inputHatches[3].inputs
                    }
                    it.inputs
                }.orElse(EMPTY_FLUID)!!,
                tile.getMachineTier(), this::validateRecipe) else null
        }

        override fun addOutputs() {
            val activeRecipe = activeRecipe ?: return
            if (activeRecipe.hasOutputItems()) {
                tile.itemHandler.ifPresent { h ->
                    //Roll the chances here..
                    val out: Array<ItemStack> =
                        activeRecipe.getOutputItems(true).toList().toTypedArray()
                    if (h.canOutputsFit(out)) {
                        h.addOutputs(*out)
                    }
                    tile.onMachineEvent(MachineEvent.ITEMS_OUTPUTTED)
                }
            }
            if (activeRecipe.hasOutputFluids()) {
                tile.fluidHandler.ifPresent { h ->
                    if (h is MultiMachineFluidHandler){
                        h.outputHatches[2].addOutputs(activeRecipe.outputFluids[0])
                        h.outputHatches[5].addOutputs(activeRecipe.outputFluids[1])
                        tile.onMachineEvent(MachineEvent.FLUIDS_OUTPUTTED)
                    }
                }
            }
        }

        override fun canOutput(): Boolean {
            val activeRecipe = activeRecipe?: return false
            //ignore chance for canOutput.
            if (tile.itemHandler.isPresent && activeRecipe.hasOutputItems() && !tile.itemHandler.map { t ->
                    t.canOutputsFit(activeRecipe.getOutputItems(false).toList().toTypedArray())
                }.orElse(false)!!) return false
            return !tile.fluidHandler.isPresent || !activeRecipe.hasOutputFluids() || tile.fluidHandler.map {
                if (it is MultiMachineFluidHandler) {
                    return@map it.outputHatches[2].canOutputsFit(listOf(activeRecipe.outputFluids[0])) &&
                            it.outputHatches[5].canOutputsFit(listOf(activeRecipe.outputFluids[1]))
                }
                false
            }.orElse(false)!!
        }

        override fun validateRecipe(r: IRecipe?): Boolean {
            if (r != null){
                if (this@DesulfurizerRecipeHandler.activeRecipe == r) return false
                if (secondRecipeHandler.activeRecipe == r) return false
                if (fourthRecipeHandler.activeRecipe == r) return false
                if (fifthRecipeHandler.activeRecipe == r) return false
            }
            return super.validateRecipe(r)
        }
    }
    val fourthRecipeHandler: MachineRecipeHandler<BlockEntityDesulfurizer> = object: MachineRecipeHandler<BlockEntityDesulfurizer>(tile){
        override fun findRecipe(): IRecipe? {
            if (lastRecipe != null) {
                activeRecipe = lastRecipe
                if (canRecipeContinue()) {
                    activeRecipe = null
                    return lastRecipe
                }
                activeRecipe = null
            }
            val map = recipeMap
            return if (map != null) map.find(
                tile.itemHandler.map { it.inputs }.orElse(EMPTY_ITEM)!!,
                tile.fluidHandler.map {
                    if (it is MultiMachineFluidHandler && it.inputHatches.size == 6){
                        return@map it.inputHatches[0].inputs + it.inputHatches[4].inputs
                    }
                    it.inputs
                }.orElse(EMPTY_FLUID)!!,
                tile.getMachineTier(), this::validateRecipe) else null
        }

        override fun addOutputs() {
            val activeRecipe = activeRecipe ?: return
            if (activeRecipe.hasOutputItems()) {
                tile.itemHandler.ifPresent { h ->
                    //Roll the chances here..
                    val out: Array<ItemStack> =
                        activeRecipe.getOutputItems(true).toList().toTypedArray()
                    if (h.canOutputsFit(out)) {
                        h.addOutputs(*out)
                    }
                    tile.onMachineEvent(MachineEvent.ITEMS_OUTPUTTED)
                }
            }
            if (activeRecipe.hasOutputFluids()) {
                tile.fluidHandler.ifPresent { h ->
                    if (h is MultiMachineFluidHandler){
                        h.outputHatches[3].addOutputs(activeRecipe.outputFluids[0])
                        h.outputHatches[5].addOutputs(activeRecipe.outputFluids[1])
                        tile.onMachineEvent(MachineEvent.FLUIDS_OUTPUTTED)
                    }
                }
            }
        }

        override fun canOutput(): Boolean {
            val activeRecipe = activeRecipe?: return false
            //ignore chance for canOutput.
            if (tile.itemHandler.isPresent && activeRecipe.hasOutputItems() && !tile.itemHandler.map { t ->
                    t.canOutputsFit(activeRecipe.getOutputItems(false).toList().toTypedArray())
                }.orElse(false)!!) return false
            return !tile.fluidHandler.isPresent || !activeRecipe.hasOutputFluids() || tile.fluidHandler.map {
                if (it is MultiMachineFluidHandler) {
                    return@map it.outputHatches[3].canOutputsFit(listOf(activeRecipe.outputFluids[0])) &&
                            it.outputHatches[5].canOutputsFit(listOf(activeRecipe.outputFluids[1]))
                }
                false
            }.orElse(false)!!
        }

        override fun validateRecipe(r: IRecipe?): Boolean {
            if (r != null){
                if (this@DesulfurizerRecipeHandler.activeRecipe == r) return false
                if (secondRecipeHandler.activeRecipe == r) return false
                if (thirdRecipeHandler.activeRecipe == r) return false
                if (fifthRecipeHandler.activeRecipe == r) return false
            }
            return super.validateRecipe(r)
        }
    }
    val fifthRecipeHandler: MachineRecipeHandler<BlockEntityDesulfurizer> = object: MachineRecipeHandler<BlockEntityDesulfurizer>(tile){
        override fun findRecipe(): IRecipe? {
            if (lastRecipe != null) {
                activeRecipe = lastRecipe
                if (canRecipeContinue()) {
                    activeRecipe = null
                    return lastRecipe
                }
                activeRecipe = null
            }
            val map = recipeMap
            return if (map != null) map.find(
                tile.itemHandler.map { it.inputs }.orElse(EMPTY_ITEM)!!,
                tile.fluidHandler.map {
                    if (it is MultiMachineFluidHandler && it.inputHatches.size == 6){
                        return@map it.inputHatches[0].inputs + it.inputHatches[5].inputs
                    }
                    it.inputs
                }.orElse(EMPTY_FLUID)!!,
                tile.getMachineTier(), this::validateRecipe) else null
        }

        override fun addOutputs() {
            val activeRecipe = activeRecipe ?: return
            if (activeRecipe.hasOutputItems()) {
                tile.itemHandler.ifPresent { h ->
                    //Roll the chances here..
                    val out: Array<ItemStack> =
                        activeRecipe.getOutputItems(true).toList().toTypedArray()
                    if (h.canOutputsFit(out)) {
                        h.addOutputs(*out)
                    }
                    tile.onMachineEvent(MachineEvent.ITEMS_OUTPUTTED)
                }
            }
            if (activeRecipe.hasOutputFluids()) {
                tile.fluidHandler.ifPresent { h ->
                    if (h is MultiMachineFluidHandler){
                        h.outputHatches[4].addOutputs(activeRecipe.outputFluids[0])
                        h.outputHatches[5].addOutputs(activeRecipe.outputFluids[1])
                        tile.onMachineEvent(MachineEvent.FLUIDS_OUTPUTTED)
                    }
                }
            }
        }

        override fun canOutput(): Boolean {
            val activeRecipe = activeRecipe?: return false
            //ignore chance for canOutput.
            if (tile.itemHandler.isPresent && activeRecipe.hasOutputItems() && !tile.itemHandler.map { t ->
                    t.canOutputsFit(activeRecipe.getOutputItems(false).toList().toTypedArray())
                }.orElse(false)!!) return false
            return !tile.fluidHandler.isPresent || !activeRecipe.hasOutputFluids() || tile.fluidHandler.map {
                if (it is MultiMachineFluidHandler) {
                    return@map it.outputHatches[4].canOutputsFit(listOf(activeRecipe.outputFluids[0])) &&
                            it.outputHatches[5].canOutputsFit(listOf(activeRecipe.outputFluids[1]))
                }
                false
            }.orElse(false)!!
        }

        override fun validateRecipe(r: IRecipe?): Boolean {
            if (r != null){
                if (this@DesulfurizerRecipeHandler.activeRecipe == r) return false
                if (secondRecipeHandler.activeRecipe == r) return false
                if (thirdRecipeHandler.activeRecipe == r) return false
                if (fourthRecipeHandler.activeRecipe == r) return false
            }
            return super.validateRecipe(r)
        }
    }

    override fun findRecipe(): IRecipe? {
        if (lastRecipe != null) {
            activeRecipe = lastRecipe
            if (canRecipeContinue()) {
                activeRecipe = null
                return lastRecipe
            }
            activeRecipe = null
        }
        val map = recipeMap
        return if (map != null) map.find(
            tile.itemHandler.map { it.inputs }.orElse(EMPTY_ITEM)!!,
            tile.fluidHandler.map {
                if (it is MultiMachineFluidHandler && it.inputHatches.size == 6){
                    return@map it.inputHatches[0].inputs + it.inputHatches[1].inputs
                }
                it.inputs
            }.orElse(EMPTY_FLUID)!!,
            tile.getMachineTier(), this::validateRecipe) else null
    }

    override fun addOutputs() {
        val activeRecipe = activeRecipe ?: return
        if (activeRecipe.hasOutputItems()) {
            tile.itemHandler.ifPresent { h ->
                //Roll the chances here..
                val out: Array<ItemStack> =
                    activeRecipe.getOutputItems(true).toList().toTypedArray()
                if (h.canOutputsFit(out)) {
                    h.addOutputs(*out)
                }
                tile.onMachineEvent(MachineEvent.ITEMS_OUTPUTTED)
            }
        }
        if (activeRecipe.hasOutputFluids()) {
            tile.fluidHandler.ifPresent { h ->
                if (h is MultiMachineFluidHandler){
                    h.outputHatches[0].addOutputs(activeRecipe.outputFluids[0])
                    h.outputHatches[5].addOutputs(activeRecipe.outputFluids[1])
                    tile.onMachineEvent(MachineEvent.FLUIDS_OUTPUTTED)
                }
            }
        }
    }
    override fun canOutput(): Boolean {
        val activeRecipe = activeRecipe?: return false
        //ignore chance for canOutput.
        if (tile.itemHandler.isPresent && activeRecipe.hasOutputItems() && !tile.itemHandler.map { t ->
                t.canOutputsFit(activeRecipe.getOutputItems(false).toList().toTypedArray())
            }.orElse(false)!!) return false
        return !tile.fluidHandler.isPresent || !activeRecipe.hasOutputFluids() || tile.fluidHandler.map {
            if (it is MultiMachineFluidHandler) {
                return@map it.outputHatches[0].canOutputsFit(listOf(activeRecipe.outputFluids[0])) &&
                        it.outputHatches[5].canOutputsFit(listOf(activeRecipe.outputFluids[1]))
            }
            false
        }.orElse(false)!!
    }

    override fun onServerUpdate() {
        super.onServerUpdate()
        secondRecipeHandler.onServerUpdate()
        thirdRecipeHandler.onServerUpdate()
        fourthRecipeHandler.onServerUpdate()
        fifthRecipeHandler.onServerUpdate()
    }

    override fun init() {
        super.init()
        secondRecipeHandler.init()
        thirdRecipeHandler.init()
        fourthRecipeHandler.init()
        fifthRecipeHandler.init()
    }

    override fun onMultiBlockStateChange(isValid: Boolean, hardcore: Boolean) {
        super.onMultiBlockStateChange(isValid, hardcore)
        secondRecipeHandler.onMultiBlockStateChange(isValid, hardcore)
        thirdRecipeHandler.onMultiBlockStateChange(isValid, hardcore)
        fourthRecipeHandler.onMultiBlockStateChange(isValid, hardcore)
        fifthRecipeHandler.onMultiBlockStateChange(isValid, hardcore)
    }

    override fun onMachineEvent(event: IMachineEvent?, vararg data: Any?) {
        super.onMachineEvent(event, *data)
        secondRecipeHandler.onMachineEvent(event, data)
        thirdRecipeHandler.onMachineEvent(event, data)
        fourthRecipeHandler.onMachineEvent(event, data)
        fifthRecipeHandler.onMachineEvent(event, data)
    }

    override fun onRemove() {
        super.onRemove()
        secondRecipeHandler.onRemove()
        thirdRecipeHandler.onRemove()
        fourthRecipeHandler.onRemove()
        fifthRecipeHandler.onRemove()
    }

    override fun resetProgress() {
        super.resetProgress()
        secondRecipeHandler.resetProgress()
        thirdRecipeHandler.resetProgress()
        fourthRecipeHandler.resetProgress()
        fifthRecipeHandler.resetProgress()
    }

    override fun validateRecipe(r: IRecipe?): Boolean {
        if (r != null){
            if (secondRecipeHandler.activeRecipe == r) return false
            if (thirdRecipeHandler.activeRecipe == r) return false
            if (fourthRecipeHandler.activeRecipe == r) return false
            if (fifthRecipeHandler.activeRecipe == r) return false
        }
        return super.validateRecipe(r)
    }

    override fun serialize(): CompoundTag {
        val firstTag = super.serialize()
        val secondTag = secondRecipeHandler.serialize()
        val thirdTag = thirdRecipeHandler.serialize()
        val fourthTag = fourthRecipeHandler.serialize()
        val fifthTag = fifthRecipeHandler.serialize()
        val tag = CompoundTag()
        tag.put("first", firstTag)
        tag.put("second", secondTag)
        tag.put("third", thirdTag)
        tag.put("fourth", fourthTag)
        tag.put("fifth", fifthTag)
        return tag
    }

    override fun deserialize(nbt: CompoundTag) {
        super.deserialize(nbt.getCompound("first"))
        secondRecipeHandler.deserialize(nbt.getCompound("second"))
        thirdRecipeHandler.deserialize(nbt.getCompound("third"))
        fourthRecipeHandler.deserialize(nbt.getCompound("fourth"))
        fifthRecipeHandler.deserialize(nbt.getCompound("fifth"))
    }
}