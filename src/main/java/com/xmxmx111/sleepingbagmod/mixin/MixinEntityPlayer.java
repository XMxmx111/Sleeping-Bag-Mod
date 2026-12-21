package com.xmxmx111.sleepingbagmod.mixin;

import com.xmxmx111.sleepingbagmod.blocks.BlockSleepingBag;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityPlayer.class)
public class MixinEntityPlayer {


    @Inject(method = "setSpawnChunk", at = @At("Head"), cancellable = true)
    private void onSetSpawnChunk(ChunkCoordinates p_71063_1_, boolean p_71063_2_, CallbackInfo ci)
    {
        EntityPlayer player = (EntityPlayer) (Object) this;
        World world = player.worldObj;
        if (p_71063_1_ != null)
        {
            Block block = world.getBlock(p_71063_1_.posX, p_71063_1_.posY, p_71063_1_.posZ);
            if (!world.isRemote && block instanceof BlockSleepingBag)
            {
                ci.cancel();
            }
        }
    }
}
