package com.liasdan.ultracraft.items.heisei;

import com.liasdan.ultracraft.UltraCraftCore;
import com.liasdan.ultracraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.liasdan.ultracraft.effect.EffectCore;
import com.liasdan.ultracraft.items.OtherItems;
import com.liasdan.ultracraft.items.UltraTabs;
import com.liasdan.ultracraft.items.heisei.mebius.*;
import com.liasdan.ultracraft.items.others.UltraFormChangeItem;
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

public class MebiusItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(UltraCraftCore.MODID);

    public static final DeferredItem<Item> MEBIUS_ENERGY = ITEMS.register("mebius_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"","mebius","mebius_brace",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,40,0,true,false),
                    new MobEffectInstance(EffectCore.SLASH,40,0,true,false))
            {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
                        if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("mebius_red_color_timer",null));
                        else layerInfo.add(new RenderLayerInfo("mebius_dark_color_timer",null));
                    }
                }
            }.ChangeBeltModel("ultrabrace.geo.json").AddToTabList(UltraTabs.MEBIUS));
    public static final DeferredItem<Item> HIKARI_ENERGY = ITEMS.register("hikari_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"","hikari","knight_brace",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,40,1,true,false),
                    new MobEffectInstance(EffectCore.SLASH,40,1,true,false))
            {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
                        if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("ace_red_color_timer","ace"));
                        else layerInfo.add(new RenderLayerInfo("ace_dark_color_timer","ace"));
                    }
                }
            }.ChangeBeltModel("right_brace1.geo.json").AddToTabList(UltraTabs.MEBIUS));
    public static final DeferredItem<Item> TSURUGI_ENERGY = ITEMS.register("tsurugi_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"","tsurugi","knight_brace",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,40,0,true,false),
                    new MobEffectInstance(EffectCore.SLASH,40,1,true,false)).ChangeBeltModel("right_brace1.geo.json"));

    public static final DeferredItem<Item> MEBIUS_BRAVE_ENERGY = ITEMS.register("mebius_brave_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"","mebius_brave","mebius_brave_brace",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,40,1,true,false),
                    new MobEffectInstance(EffectCore.SLASH,40,1,true,false))
            {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
                        if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("mebius_red_color_timer",null));
                        else layerInfo.add(new RenderLayerInfo("mebius_dark_color_timer",null));
                    }
                }
            }.ChangeBeltModel("ultrabrace.geo.json"));
    public static final DeferredItem<Item> GUYS_ENERGY = ITEMS.register("guys_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"_burning_brave","mebius","mebius_brace",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,40,2,true,false),
                    new MobEffectInstance(EffectCore.SLASH,40,1,true,false),
                    new MobEffectInstance(EffectCore.FIREPUNCH,40,0,true,false))
            {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
                        if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("mebius_red_color_timer",null));
                        else layerInfo.add(new RenderLayerInfo("mebius_dark_color_timer",null));
                    }
                }
            }.ChangeBeltModel("ultrabrace.geo.json").AddToTabList(UltraTabs.MEBIUS));
    public static final DeferredItem<Item> MEBIUS_PHOENIX_BRAVE_ENERGY = ITEMS.register("mebius_phoenix_brave_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"_phoenix_brave","mebius","mebius_phoenix_brave_brace",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,40,2,true,false),
                    new MobEffectInstance(EffectCore.SLASH,40,2,true,false),
                    new MobEffectInstance(EffectCore.FIREPUNCH,40,0,true,false))
            {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
                        if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("mebius_red_color_timer",null));
                        else layerInfo.add(new RenderLayerInfo("mebius_dark_color_timer",null));
                    }
                }
            }.ChangeBeltModel("dual_brace.geo.json").AddToTabList(UltraTabs.MEBIUS));
    public static final DeferredItem<Item> MEBIUS_INFINITY_ENERGY = ITEMS.register("mebius_infinity_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"_infinity","mebius","mebius_brace",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,40,3,true,false),
                    new MobEffectInstance(EffectCore.SLASH,40,2,true,false))
            {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
                        if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("mebius_red_color_timer",null));
                        else layerInfo.add(new RenderLayerInfo("mebius_dark_color_timer",null));
                    }
                }
            }.ChangeBeltModel("ultrabrace.geo.json").AddToTabList(UltraTabs.MEBIUS));
    public static final DeferredItem<Item> ARB_GEAR_GEM = ITEMS.register("arb_gear_gem",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"_arb_gear","hikari","knight_brace",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,40,0,true,false),
                    new MobEffectInstance(EffectCore.SLASH,40,1,true,false)).ChangeBeltModel("right_brace1.geo.json").AddToTabList(UltraTabs.MEBIUS));

    public static final DeferredItem<Item> MEBIUS_BRACE = ITEMS.register("mebius_brace",
            () -> new MebiusBraceItem(ArmorMaterials.DIAMOND,"mebius",MEBIUS_ENERGY, OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.MEBIUS).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<Item> KNIGHT_BRACE = ITEMS.register("knight_brace",
            () -> new KnightBraceItem(ArmorMaterials.DIAMOND,"hikari",HIKARI_ENERGY, OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.MEBIUS).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<Item> KNIGHT_BRACE_TSURUGI = ITEMS.register("knight_brace_tsurugi",
            () -> new KnightBraceItem(ArmorMaterials.DIAMOND,"tsurugi",TSURUGI_ENERGY, OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.MEBIUS).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<Item> KNIGHT_MEBIUS_BRACE = ITEMS.register("knight_mebius_brace",
            () -> new MebiusBraceItem(ArmorMaterials.DIAMOND,"mebius_brave",MEBIUS_BRAVE_ENERGY, OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.MEBIUS).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
