package com.liasdan.ultracraft.items.heisei;

import com.liasdan.ultracraft.UltraCraftCore;
import com.liasdan.ultracraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.liasdan.ultracraft.effect.EffectCore;
import com.liasdan.ultracraft.items.OtherItems;
import com.liasdan.ultracraft.items.UltraTabs;
import com.liasdan.ultracraft.items.others.BaseSwordItem;
import com.liasdan.ultracraft.items.others.UltraFormChangeItem;
import com.liasdan.ultracraft.items.others.UltraRiserItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

public class NeosItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(UltraCraftCore.MODID);

    public static final DeferredItem<Item> NEOS_ENERGY = ITEMS.register("neos_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"","neos","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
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
            }.AddToTabList(UltraTabs.NEOS));

    public static final DeferredItem<Item> ULTRASEVEN_21_ENERGY = ITEMS.register("ultraseven_21_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"","ultraseven_21","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
            {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
                        if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("ultraseven_21_dark_beam_lamp","seven"));
                    }
                    if (!rider.isHolding(VEZARD.get())) {
                        layerInfo.add(new RenderLayerInfo("vezard", "seven"));
                    }
                }
            }.ChangeModel("geo/seven.geo.json").AddToTabList(UltraTabs.NEOS));

    public static final DeferredItem<Item> ESTRELLAR = ITEMS.register("estrellar",
            () -> new UltraRiserItem(ArmorMaterials.DIAMOND,"neos",NEOS_ENERGY, OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.NEOS).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<Item> ULTRASEVEN_21_BEAM_LAMP = ITEMS.register("ultraseven_21_beam_lamp",
            () -> new UltraRiserItem(ArmorMaterials.DIAMOND,"ultraseven_21",ULTRASEVEN_21_ENERGY, OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.NEOS).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

    public static final DeferredItem<SwordItem> VEZARD = ITEMS.register("vezard",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(UltraTabs.NEOS).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
