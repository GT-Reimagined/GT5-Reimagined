package org.gtreimagined.gt5r.client

import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.block.model.BakedQuad
import net.minecraft.client.renderer.block.model.ItemOverrides
import net.minecraft.client.renderer.texture.TextureAtlasSprite
import net.minecraft.client.resources.model.BakedModel
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.util.RandomSource
import net.minecraft.world.inventory.InventoryMenu
import net.minecraft.world.level.BlockAndTintGetter
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.material.Fluids
import org.gtreimagined.gt5r.blockentity.single.BlockEntityBathingPot
import org.gtreimagined.gtlib.client.ModelUtils
import org.gtreimagined.gtlib.client.VertexTransformer
import org.gtreimagined.gtlib.client.baked.GTBakedModel
import org.gtreimagined.gtlib.client.tesr.MachineTESR
import org.gtreimagined.gtlib.util.FluidUtils

class BathingPotBakedModel(p: TextureAtlasSprite, val baseModel: BakedModel, val insideModel: BakedModel, val fluidModel: BakedModel): GTBakedModel<BathingPotBakedModel>(p) {
    override fun getBlockQuads(state: BlockState?, side: Direction?, rand: RandomSource, level: BlockAndTintGetter, pos: BlockPos): List<BakedQuad> {
        val list = mutableListOf<BakedQuad>()
        list.addAll(ModelUtils.getQuadsFromBaked(baseModel, state, side, rand, level, pos))
        val be = level.getBlockEntity(pos)
        if (be is BlockEntityBathingPot){
            be.itemHandler.ifPresent {
                if (!it.inputHandler.isEmpty || !it.outputHandler.isEmpty) {
                    list.addAll(ModelUtils.getQuadsFromBaked(insideModel, state, side, rand, level, pos))
                }
            }
            be.fluidHandler.ifPresent {
                if (!it.isEmpty){
                    val inputTanks = it.inputTanks ?: return@ifPresent
                    var quads = ModelUtils.getQuadsFromBaked(fluidModel, state, side, rand, level, pos)
                    val fluid = inputTanks.getFluidInTank(0).fluid
                    if(inputTanks.getTank(0).isEmpty) return@ifPresent
                    quads = VertexTransformer.processMany(
                        quads,
                        FluidUtils.getFluidColor(fluid),
                        Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS)
                            .apply(FluidUtils.getStillTexture(fluid))
                    )
                    val hot = FluidUtils.getFluidTemperature(fluid) >= FluidUtils.getFluidTemperature(Fluids.LAVA)
                    for (bakedQuad in quads) {
                        MachineTESR.setLightData(bakedQuad, if (hot) 1 shl 7 else 16)
                    }
                    list.addAll(quads)
                }
            }
        }
        return list
    }

    override fun useAmbientOcclusion(): Boolean {
        return false
    }

    override fun isGui3d(): Boolean {
        return true
    }

    override fun usesBlockLight(): Boolean {
        return true
    }

    override fun isCustomRenderer(): Boolean {
        return true
    }

    override fun getOverrides(): ItemOverrides {
        return ItemOverrides.EMPTY
    }
}