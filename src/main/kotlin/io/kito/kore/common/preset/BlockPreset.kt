package io.kito.kore.common.preset


import io.kito.kore.common.datagen.DataGenHelper
import io.kito.kore.common.registry.BlockRegister.BlockBuilder
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.RotatedPillarBlock

open class BlockPreset<V, T : Block>(val preset: BlockBuilder<T>.(V) -> Unit,
                                     parents: Array<out Preset<V, BlockBuilder<T>>> = arrayOf()) :
    Preset<V, BlockBuilder<T>>(parents)
{
    override fun BlockBuilder<T>.action(value: V) { preset(value) }

    companion object {
        fun <T, B : Block> DataGenHelper.cubeAllState() =
            BlockPreset<T, B>({ cubeAllModel() })
        
        fun <T, B : RotatedPillarBlock> DataGenHelper.logState() =
            BlockPreset<T, B>({ logModel() })
    }
}