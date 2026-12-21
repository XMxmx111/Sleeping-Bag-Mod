package com.xmxmx111.sleepingbagmod;

import com.xmxmx111.sleepingbagmod.blocks.BlockSleepingBag;
import com.xmxmx111.sleepingbagmod.init.ModBlocks;
import com.xmxmx111.sleepingbagmod.init.ModItems;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import static net.minecraft.block.Block.soundTypeCloth;

@Mod(modid = SleepingBagMod.MODID, version = SleepingBagMod.VERSION)
public class SleepingBagMod
{
    public static final String MODID = "sleepingbagmod";
    public static final String VERSION = "1.0";

    @EventHandler
    public void preInit(FMLPreInitializationEvent event)
    {
        ModEvents modEvents = new ModEvents();
        ModItems.sleeping_bag.setUnlocalizedName("sleepingBag");
        ModItems.sleeping_bag.setCreativeTab(CreativeTabs.tabDecorations);
        ModItems.sleeping_bag.setMaxStackSize(1);
        ModBlocks.sleeping_bag.setUnlocalizedName("sleepingBag");
        ModBlocks.sleeping_bag.setHardness(0.2F);
        ModBlocks.sleeping_bag.setStepSound(soundTypeCloth);
        GameRegistry.registerItem(ModItems.sleeping_bag, "sleeping_bag_item");
        GameRegistry.registerBlock(ModBlocks.sleeping_bag, "sleeping_bag");

        if (event.getSide().isClient())
        {
            registerModels();
        }

        MinecraftForge.EVENT_BUS.register(modEvents);
    }

    @SideOnly(Side.CLIENT)
    private void registerModels()
    {
        ModelLoader.setCustomModelResourceLocation(ModItems.sleeping_bag, 0, new ModelResourceLocation(MODID + ":sleeping_bag", "inventory"));
        ModelLoader.setCustomStateMapper(ModBlocks.sleeping_bag, (new StateMap.Builder()).ignore(BlockSleepingBag.OCCUPIED).build());
    }

    @EventHandler
    public void init(FMLInitializationEvent event)
    {
        GameRegistry.addRecipe(new ItemStack(ModItems.sleeping_bag),"AAA",'A',Blocks.wool);
    }
}
