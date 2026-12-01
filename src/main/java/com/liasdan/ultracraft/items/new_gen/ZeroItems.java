package com.liasdan.ultracraft.items.new_gen;

import com.liasdan.ultracraft.UltraCraftCore;
import com.liasdan.ultracraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.liasdan.ultracraft.effect.EffectCore;
import com.liasdan.ultracraft.items.OtherItems;
import com.liasdan.ultracraft.items.UltraTabs;
import com.liasdan.ultracraft.items.others.BaseBlasterItem;
import com.liasdan.ultracraft.items.others.BaseSwordItem;
import com.liasdan.ultracraft.items.others.UltraFormChangeItem;
import com.liasdan.ultracraft.items.others.UltraRiserItem;
import com.liasdan.ultracraft.world.attribute.UCAttributes;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import software.bernie.geckolib.util.Color;

import java.util.List;

public class ZeroItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(UltraCraftCore.MODID);

    public static final DeferredItem<Item> ZERO_ENERGY = ITEMS.register("zero_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"","zero","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() != ZERO_SLUGGER.asItem() && rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.ZERO_SLUGGER.asItem() || rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.ZERO_TWIN_SWORD.asItem()) {
                            layerInfo.add(new RenderLayerInfo("zero_slugger", "seven"));
                        }
                    }
            }.ChangeModel("geo/seven.geo.json").AddToTabList(UltraTabs.ZERO));
    public static final DeferredItem<Item> ZERO_STRONG_CORONA_ENERGY = ITEMS.register("zero_strong_corona_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"_strong_corona","zero","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false)){
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() != ZERO_SLUGGER.asItem() && rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.ZERO_SLUGGER.asItem()) {
                        layerInfo.add(new RenderLayerInfo("zero_slugger_strong_corona", "seven"));
                    }
                }
            }.ChangeModel("geo/seven.geo.json").AddToTabList(UltraTabs.ZERO));
    public static final DeferredItem<Item> ZERO_LUNA_MIRACLE_ENERGY = ITEMS.register("zero_luna_miracle_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"_luna_miracle","zero","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,40, 2, true, false)){
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() != ZERO_SLUGGER.asItem() && rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.ZERO_SLUGGER.asItem()) {
                        layerInfo.add(new RenderLayerInfo("zero_slugger_luna_miracle", "seven"));
                    }
                }
            }.ChangeModel("geo/seven.geo.json").AddToTabList(UltraTabs.ZERO));
    public static final DeferredItem<Item> ZERO_WILD_BURST_ENERGY = ITEMS.register("zero_wild_burst_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"_wild_burst","zero","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() != ZERO_SLUGGER.asItem() && rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.ZERO_SLUGGER.asItem()) {
                        layerInfo.add(new RenderLayerInfo("zero_slugger", "seven"));
                    }
                }
            }.ChangeModel("geo/seven.geo.json").AddToTabList(UltraTabs.ZERO));
    public static final DeferredItem<Item> ZERO_SHINING_ENERGY = ITEMS.register("zero_shining_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"_shining","zero","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 4,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 4, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() != ZERO_SLUGGER.asItem() && rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.ZERO_SLUGGER.asItem()) {
                        layerInfo.add(new RenderLayerInfo("zero_slugger", "seven"));
                    }
                }
            }.ChangeModel("geo/seven.geo.json").AddToTabList(UltraTabs.ZERO));

    public static final DeferredItem<Item> ULTIMATE_BRACE_SHINING = ITEMS.register("ultimate_brace_shining",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "_shining","zero", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 5,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 5,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 4, true, false)){
                public void transformationEffect(ItemStack itemstack, LivingEntity player, Double tick) {
                    super.transformationEffect(itemstack, player, tick);
                    if (tick == 30d) {
                        ((ServerLevel) player.level()).sendParticles(ParticleTypes.SMOKE,
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);
                        ((ServerLevel) player.level()).sendParticles(ParticleTypes.ELECTRIC_SPARK,
                                player.getX(), player.getY() + 1,
                                player.getZ(), 100, 0, 0, 0, 1);

                    }
                    if (tick == 2) UltraRiserItem.set_Form_Item(itemstack, ZERO_SHINING_ENERGY.get(), 1);
                }
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && UltraRiserItem.isTransforming(rider)) {
                        if (rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ULTIMATE_BOW.asItem())
                            layerInfo.add(new RenderLayerInfo("ultimate_armor", "ultimate_armor"));
                    }
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() != ZERO_SLUGGER.asItem() && rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.ZERO_SLUGGER.asItem()) {
                        layerInfo.add(new RenderLayerInfo("zero_slugger", "seven"));
                    }
                    if (slot == EquipmentSlot.HEAD && rider.getAttribute(UCAttributes.IS_TRANSFORMING).getBaseValue() < 1200) {
                        if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("zero_red_color_timer","seven"));
                        else layerInfo.add(new RenderLayerInfo("zero_dark_color_timer","seven"));
                    }
                }
            }.SetFormDelay(300).SetHenshinTick(3600).addNeedForm(ZERO_SHINING_ENERGY.get()).ChangeModel("geo/seven.geo.json"));
    public static final DeferredItem<Item> ULTIMATE_BRACE_LUNA_MIRACLE = ITEMS.register("ultimate_brace_luna_miracle",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "_luna_miracle","zero", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,40, 2, true, false)){
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && !UltraRiserItem.isTransforming(rider)) {
                        if (rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ULTIMATE_BOW.asItem())
                            layerInfo.add(new RenderLayerInfo("ultimate_armor", "ultimate_armor"));
                    }
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() != ZERO_SLUGGER.asItem() && rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.ZERO_SLUGGER.asItem()) {
                        layerInfo.add(new RenderLayerInfo("zero_slugger_luna_miracle", "seven"));
                    }
                }
            }.addAlternative(ULTIMATE_BRACE_SHINING.get()).ChangeModel("geo/seven.geo.json").addNeedForm(ZERO_LUNA_MIRACLE_ENERGY.get()));
    public static final DeferredItem<Item> ULTIMATE_BRACE_STRONG_CORONA = ITEMS.register("ultimate_brace_strong_corona",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "_strong_corona","zero", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 3,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 0, true, false)){
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && !UltraRiserItem.isTransforming(rider)) {
                        if (rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ULTIMATE_BOW.asItem())
                            layerInfo.add(new RenderLayerInfo("ultimate_armor", "ultimate_armor"));
                    }
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() != ZERO_SLUGGER.asItem() && rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.ZERO_SLUGGER.asItem()) {
                        layerInfo.add(new RenderLayerInfo("zero_slugger_strong_corona", "seven"));
                    }
                }
            }.addAlternative(ULTIMATE_BRACE_LUNA_MIRACLE.get()).ChangeModel("geo/seven.geo.json").addNeedForm(ZERO_STRONG_CORONA_ENERGY.get()));
    public static final DeferredItem<Item> ULTIMATE_BRACE = ITEMS.register("ultimate_brace",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "","zero", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)){
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD && !UltraRiserItem.isTransforming(rider)) {
                        if (rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ULTIMATE_BOW.asItem())
                            layerInfo.add(new RenderLayerInfo("ultimate_armor", "ultimate_armor"));
                    }
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() != ZERO_SLUGGER.asItem() && rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.ZERO_SLUGGER.asItem()) {
                        layerInfo.add(new RenderLayerInfo("zero_slugger", "seven"));
                    }
                }
            }.addAlternative(ULTIMATE_BRACE_STRONG_CORONA.get()).ChangeModel("geo/seven.geo.json").addNeedForm(ZERO_ENERGY.get()).AddToTabList(UltraTabs.ZERO));

    public static final DeferredItem<Item> TECTOR_GEAR = ITEMS.register("tector_gear",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "_tector_gear", "zero", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.WEAKNESS, 40, 0, true, false)).AddToTabList(UltraTabs.ZERO));
    public static final DeferredItem<Item> TECTOR_GEAR_HATRED = ITEMS.register("tector_gear_hatred",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "_tector_gear_hatred", "zero", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1, true, false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0, true, false),
                    new MobEffectInstance(MobEffects.WEAKNESS, 40, 0, true, false)).AddToTabList(UltraTabs.ZERO));

    public static final DeferredItem<Item> CORRUPTED_MIRROR_SHARDS = ITEMS.register("corrupted_mirror_shards",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "_corrupted", "mirror_knight", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)));
    public static final DeferredItem<Item> MIRROR_SHARDS = ITEMS.register("mirror_shards",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "", "mirror_knight", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)).addSwitchForm(CORRUPTED_MIRROR_SHARDS.get()).AddToTabList(UltraTabs.ZERO));

    public static final DeferredItem<Item> EMPTY_GLENFIRE_CORE = ITEMS.register("empty_glenfire_core",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "", "glenfire", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false),
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 2, true, false),
                    new MobEffectInstance(EffectCore.FIREPUNCH, 40, 1, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() == FIRE_STICK.asItem() | (rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() == FIRE_STICK.asItem())) {
                        layerInfo.add(new RenderLayerInfo("glenfire_fire_stick", null));
                    }
                }
            }.AddToTabList(UltraTabs.ZERO));

    public static final DeferredItem<Item> EMPTY_JEAN_BOT_CORE = ITEMS.register("empty_jean_bot_core",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "", "jean_bot", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)){
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() != JEAN_AXE.asItem() && rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.JEAN_AXE.asItem()) {
                        layerInfo.add(new RenderLayerInfo("jean_axe", "jean_bot"));
                    }
                }
            }.ChangeModel("geo/jean_bot.geo.json").AddToTabList(UltraTabs.ZERO));
    public static final DeferredItem<Item> JEAN_BOT_KILLER_CORE = ITEMS.register("jean_bot_killer_core",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "_killer", "jean_bot", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false))
            {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() != JEAN_AXE.asItem() && rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.JEAN_AXE.asItem()) {
                        layerInfo.add(new RenderLayerInfo("jean_axe", "jean_bot"));
                    }
                }
            }.ChangeModel("geo/jean_bot.geo.json"));

    public static final DeferredItem<Item> EMPTY_JEAN_NINE_CORE = ITEMS.register("empty_jean_nine_core",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "", "jean_nine", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)).AddToTabList(UltraTabs.ZERO));
    public static final DeferredItem<Item> JEAN_KILLER_CORE = ITEMS.register("jean_killer_core",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "_killer", "jean_nine", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)).addAlternative(JEAN_BOT_KILLER_CORE.get()).AddToTabList(UltraTabs.ZERO));

    public static final DeferredItem<Item> SAGA_ENERGY = ITEMS.register("saga_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"","saga","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 6,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED,40,3,true,false)));

    public static final DeferredItem<Item> BELIAL_ENERGY = ITEMS.register("belial_energy",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "", "belial", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)).AddToTabList(UltraTabs.ZERO));
    public static final DeferredItem<Item> KAISER_EMERAL_MANTLE = ITEMS.register("kaiser_emeral_mantle",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "_kaiser","belial","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 5,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (slot == EquipmentSlot.HEAD)
                        layerInfo.add(new RenderLayerInfo("kaiser_mantle", "kaiser_mantle"));
                }
            });
    public static final DeferredItem<Item> KAISER_EMERAL = ITEMS.register("kaiser_emeral",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "_kaiser","belial","",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 5,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)).addSwitchForm(KAISER_EMERAL_MANTLE.get()).AddToTabList(UltraTabs.ZERO));

    public static final DeferredItem<Item> ZERO_DARKNESS_ENERGY = ITEMS.register("zero_darkness_energy",
            () -> new UltraFormChangeItem(new Item.Properties(), 0, "", "zero_darkness", "",
                    new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
                    new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
                    new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false),
                    new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1, true, false)) {
                public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
                    if (rider.getItemBySlot(EquipmentSlot.OFFHAND).getItem() != DARK_SLUGGER.asItem() && rider.getItemBySlot(EquipmentSlot.MAINHAND).getItem() != ZeroItems.DARK_SLUGGER.asItem()) {
                        layerInfo.add(new RenderLayerInfo("dark_slugger", "seven"));
                    }
                }
            }.ChangeModel("geo/seven.geo.json"));

    public static final DeferredItem<Item> ULTRA_ZERO_EYE = ITEMS.register("ultra_zero_eye",
            () -> new UltraRiserItem(ArmorMaterials.DIAMOND,"zero",ZERO_ENERGY, OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

    public static final DeferredItem<Item> MIRROR_VISOR = ITEMS.register("mirror_visor",
            () -> new UltraRiserItem(ArmorMaterials.DIAMOND, "mirror_knight", MIRROR_SHARDS, OtherItems.ULTRAMAN_HELMET, OtherItems.ULTRAMAN_CHESTPLATE, OtherItems.ULTRAMAN_LEGGINGS, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<Item> GLENFIRE_CORE = ITEMS.register("glenfire_core",
            () -> new UltraRiserItem(ArmorMaterials.DIAMOND, "glenfire", EMPTY_GLENFIRE_CORE, OtherItems.ULTRAMAN_HELMET, OtherItems.ULTRAMAN_CHESTPLATE, OtherItems.ULTRAMAN_LEGGINGS, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<Item> JEAN_BOT_CORE = ITEMS.register("jean_bot_core",
            () -> new UltraRiserItem(ArmorMaterials.DIAMOND, "jean_bot", EMPTY_JEAN_BOT_CORE, OtherItems.ULTRAMAN_HELMET, OtherItems.ULTRAMAN_CHESTPLATE, OtherItems.ULTRAMAN_LEGGINGS, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<Item> GUNPAD_JEAN_NINE = ITEMS.register("gunpad_jean_nine",
            () -> new UltraRiserItem(ArmorMaterials.DIAMOND, "jean_nine", EMPTY_JEAN_NINE_CORE, OtherItems.ULTRAMAN_HELMET, OtherItems.ULTRAMAN_CHESTPLATE, OtherItems.ULTRAMAN_LEGGINGS, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

    public static final DeferredItem<Item> SAGA_BRACE = ITEMS.register("saga_brace",
            () -> new UltraRiserItem(ArmorMaterials.DIAMOND, "saga", SAGA_ENERGY, OtherItems.ULTRAMAN_HELMET, OtherItems.ULTRAMAN_CHESTPLATE, OtherItems.ULTRAMAN_LEGGINGS, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

    public static final DeferredItem<Item> COLOR_TIMER_BELIAL = ITEMS.register("color_timer_belial",
            () -> new UltraRiserItem(ArmorMaterials.DIAMOND, "belial", BELIAL_ENERGY, OtherItems.ULTRAMAN_HELMET, OtherItems.ULTRAMAN_CHESTPLATE, OtherItems.ULTRAMAN_LEGGINGS, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

    public static final DeferredItem<Item> DARK_ZERO_EYE = ITEMS.register("dark_zero_eye",
            () -> new UltraRiserItem(ArmorMaterials.DIAMOND,"zero_darkness",ZERO_DARKNESS_ENERGY, OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

    public static final DeferredItem<SwordItem> ZERO_SLUGGER = ITEMS.register("zero_slugger",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<SwordItem> ZERO_TWIN_SWORD = ITEMS.register("zero_twin_sword",
            () -> new BaseSwordItem(Tiers.DIAMOND, 7, -2.4F, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<SwordItem> ULTIMATE_SWORD = ITEMS.register("ultimate_sword",
            () -> new BaseSwordItem(Tiers.DIAMOND, 9, -2.4F, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<BaseBlasterItem> ULTIMATE_BOW = ITEMS.register("ultimate_bow",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 9, -2.4F, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<SwordItem> FIRE_STICK = ITEMS.register("fire_stick",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<SwordItem> JEAN_AXE = ITEMS.register("jean_axe",
            () -> new BaseSwordItem(Tiers.DIAMOND, 7, -2.4F, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<BaseBlasterItem> GUNPAD = ITEMS.register("gunpad",
            () -> new BaseBlasterItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).isChanger(GUNPAD_JEAN_NINE.get()).AddToTabList(UltraCraftCore.FORM_WEAPON_ITEM).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
    public static final DeferredItem<SwordItem> DARK_SLUGGER = ITEMS.register("dark_slugger",
            () -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(UltraTabs.ZERO).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
