package com.liasdan.ultracraft.items.heisei;

import com.liasdan.ultracraft.UltraCraftCore;
import com.liasdan.ultracraft.blocks.machineBlocks.CosmicRefiner;
import com.liasdan.ultracraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.liasdan.ultracraft.effect.EffectCore;
import com.liasdan.ultracraft.items.OtherItems;
import com.liasdan.ultracraft.items.UltraTabs;
import com.liasdan.ultracraft.items.others.BaseItem;
import com.liasdan.ultracraft.items.others.UltraFormChangeItem;
import com.liasdan.ultracraft.items.others.UltraRiserItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

public class DynaItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(UltraCraftCore.MODID);

    public static final DeferredItem<Item> NEO_FRONTIER_SPACE_DUST = ITEMS.register("neo_frontier_space_dust",
            () -> new BaseItem(new Item.Properties()).AddToTabList(UltraTabs.TDG));

    public static final DeferredItem<Item> DYNA_FLASH_TYPE_ENERGY = ITEMS.register("dyna_flash_type_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"_flash_type","dyna","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1,true,false))
            {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
                        if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("ace_red_color_timer","ace"));
                        else layerInfo.add(new RenderLayerInfo("ace_dark_color_timer","ace"));
                    }
                }
            }.AddToList(CosmicRefiner.COSMIC_REFINER, 10).AddToTabList(UltraTabs.TDG));

    public static final DeferredItem<Item> DYNA_STRONG_TYPE_ENERGY = ITEMS.register("dyna_strong_type_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"_strong_type","dyna","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
            {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
                        if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("ace_red_color_timer","ace"));
                        else layerInfo.add(new RenderLayerInfo("ace_dark_color_timer","ace"));
                    }
                }
            }.AddToList(CosmicRefiner.COSMIC_REFINER, 10).AddToTabList(UltraTabs.TDG));

    public static final DeferredItem<Item> DYNA_MIRACLE_TYPE_ENERGY = ITEMS.register("dyna_miracle_type_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"_miracle_type","dyna","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 3,true,false))
            {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
                        if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("ace_red_color_timer","ace"));
                        else layerInfo.add(new RenderLayerInfo("ace_dark_color_timer","ace"));
                    }
                }
            }.AddToList(CosmicRefiner.COSMIC_REFINER, 10).AddToTabList(UltraTabs.TDG));

    public static final DeferredItem<Item> LIEFLASHER = ITEMS.register("lieflasher",
            () -> new UltraRiserItem(ArmorMaterials.DIAMOND,"dyna",DYNA_FLASH_TYPE_ENERGY, OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.TDG).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
