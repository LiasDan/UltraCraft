package com.liasdan.ultracraft.items.showa;

import com.liasdan.ultracraft.UltraCraftCore;
import com.liasdan.ultracraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.liasdan.ultracraft.effect.EffectCore;
import com.liasdan.ultracraft.items.OtherItems;
import com.liasdan.ultracraft.items.UltraTabs;
import com.liasdan.ultracraft.items.new_gen.ZeroItems;
import com.liasdan.ultracraft.items.others.BaseSwordItem;
import com.liasdan.ultracraft.items.others.UltraArmorItem;
import com.liasdan.ultracraft.items.others.UltraFormChangeItem;
import com.liasdan.ultracraft.items.others.UltraRiserItem;
import com.liasdan.ultracraft.items.showa.seven.UltraEyeItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

public class ShowaUltramanItems {

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(UltraCraftCore.MODID);

	public static final DeferredItem<Item> ULTRAMAN_ENERGY = ITEMS.register("ultraman_energy",
            () -> new UltraFormChangeItem(new Item.Properties(),0,"","ultraman","",
            		new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
            		new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
            		new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
						if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("red_color_timer",null));
						else layerInfo.add(new RenderLayerInfo("dark_color_timer",null));
					}
				}
			}.AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> ZOFFY_ENERGY = ITEMS.register("zoffy_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","zoffy","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
						if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("red_color_timer",null));
						else layerInfo.add(new RenderLayerInfo("dark_color_timer",null));
					}
				}
			}.AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> SEVEN_ENERGY = ITEMS.register("seven_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","ultra_seven","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
						if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("ultra_seven_dark_beam_lamp","seven"));
					}
					if (!rider.isHolding(EYE_SLUGGER.get())) {
						layerInfo.add(new RenderLayerInfo("eye_slugger", "seven"));
					}
				}
			}.ChangeModel("geo/seven.geo.json").AddToTabList(UltraTabs.ULTRAMAN));
	public static final DeferredItem<Item> SEVEN_X_ENERGY = ITEMS.register("seven_x_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"_x","ultra_seven","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
						if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("ultra_seven_x_dark_beam_lamp","seven"));
					}
					if (!rider.isHolding(EYE_SLUGGER.get())) {
						layerInfo.add(new RenderLayerInfo("eye_slugger", "seven"));
					}
				}
			}.ChangeModel("geo/seven.geo.json").AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> JACK_ENERGY = ITEMS.register("jack_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","jack","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
						if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("red_color_timer",null));
						else layerInfo.add(new RenderLayerInfo("dark_color_timer",null));
					}
				}
			}.AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> ACE_ENERGY = ITEMS.register("ace_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","ace","",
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
			}.ChangeModel("geo/ace.geo.json").AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> FATHER_ENERGY = ITEMS.register("father_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","father_of_ultra","",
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
			}.ChangeModel("geo/father.geo.json").AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> TARO_ENERGY = ITEMS.register("taro_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","taro","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
						if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("taro_red_color_timer","taro"));
						else layerInfo.add(new RenderLayerInfo("taro_dark_color_timer","taro"));
					}
				}
			}.ChangeModel("geo/taro.geo.json").AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> MOTHER_ENERGY = ITEMS.register("mother_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","mother_of_ultra","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
						if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("mother_of_ultra_red_color_timer","mother"));
						else layerInfo.add(new RenderLayerInfo("mother_of_ultra_dark_color_timer","mother"));
					}
				}
			}.ChangeModel("geo/mother.geo.json").AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> LEO_MANTLE = ITEMS.register("leo_mantle",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","leo","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD)
						layerInfo.add(new RenderLayerInfo("leo_mantle", "ultracape"));
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
						if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("ace_red_color_timer",null));
						else layerInfo.add(new RenderLayerInfo("ace_dark_color_timer",null));
					}
				}
			});
	public static final DeferredItem<Item> LEO_ENERGY = ITEMS.register("leo_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","leo","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
						if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("ace_red_color_timer",null));
						else layerInfo.add(new RenderLayerInfo("ace_dark_color_timer",null));
					}
				}
			}.addSwitchForm(LEO_MANTLE.get()).AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> ASTRA_ENERGY = ITEMS.register("astra_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","astra","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
						if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("ace_red_color_timer",null));
						else layerInfo.add(new RenderLayerInfo("ace_dark_color_timer",null));
					}
				}
			}.AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> KING_MANTLE = ITEMS.register("king_mantle",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"_mantle","king","king_buckle",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 4,true,false)).ChangeModel("geo/ultracape.geo.json"));
	public static final DeferredItem<Item> KING_ENERGY = ITEMS.register("king_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","king","king_buckle",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 4,true,false))
			.addSwitchForm(KING_MANTLE.get()).AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> JONEUS_ENERGY = ITEMS.register("joneus_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","joneus","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 3,true,false)).AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> ELEK_ENERGY = ITEMS.register("elek_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","elek","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)).AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> LOTO_ENERGY = ITEMS.register("loto_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","loto","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)).AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> EIGHTY_ENERGY = ITEMS.register("eighty_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","eighty","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
						if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("ace_red_color_timer",null));
						else layerInfo.add(new RenderLayerInfo("ace_dark_color_timer",null));
					}
				}
			}.AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> YULLIAN_ENERGY = ITEMS.register("yullian_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","yullian","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)).AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> SCOTT_ENERGY = ITEMS.register("scott_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","scott","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)).AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> CHUCK_ENERGY = ITEMS.register("chuck_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","chuck","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)).AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> BETH_ENERGY = ITEMS.register("beth_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","beth","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)).AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> GREAT_ENERGY = ITEMS.register("great_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","great","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
						if (((rider.tickCount / 15) & 1) == 0) layerInfo.add(new RenderLayerInfo("great_red_color_timer",null));
						else layerInfo.add(new RenderLayerInfo("great_dark_color_timer",null));
					}
				}
			}.AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> POWERED_ENERGY = ITEMS.register("powered_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","powered","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false))
			{
				public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {
					if (slot == EquipmentSlot.HEAD && rider.getHealth()<5) {
							layerInfo.add(new RenderLayerInfo("powered_red", null));
					}
				}
			}.AddToTabList(UltraTabs.ULTRAMAN));

	public static final DeferredItem<Item> ZEARTH_ENERGY = ITEMS.register("zearth_energy",
			() -> new UltraFormChangeItem(new Item.Properties(),0,"","zearth","",
					new MobEffectInstance(EffectCore.FLYING, 40, 0,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_BOOST, 40, 4,true,false),
					new MobEffectInstance(MobEffects.JUMP, 40, 1,true,false),
					new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 1,true,false),
					new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2,true,false)).AddToTabList(UltraTabs.ULTRAMAN));

    public static final DeferredItem<Item> BETA_CAPSULE = ITEMS.register("beta_capsule",
    		() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"ultraman",ULTRAMAN_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
	public static final DeferredItem<Item> BETA_CAPSULE_ZOFFY = ITEMS.register("beta_capsule_zoffy",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"zoffy",ZOFFY_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

	public static final DeferredItem<Item> ULTRA_EYE = ITEMS.register("ultra_eye",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"ultra_seven",SEVEN_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

	public static final DeferredItem<Item> COLOR_TIMER_JACK = ITEMS.register("color_timer_jack",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"jack",JACK_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

	public static final DeferredItem<Item> ULTRA_RINGS = ITEMS.register("ultra_rings",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"ace",ACE_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
	public static final DeferredItem<Item> COLOR_TIMER_FATHER = ITEMS.register("color_timer_father",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"father_of_ultra",FATHER_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

	public static final DeferredItem<Item> ULTRA_BADGE = ITEMS.register("ultra_badge",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"taro",TARO_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
	public static final DeferredItem<Item> COLOR_TIMER_MOTHER = ITEMS.register("color_timer_mother",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"mother_of_ultra",MOTHER_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

	public static final DeferredItem<Item> LEO_RING = ITEMS.register("leo_ring",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"leo",LEO_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
	public static final DeferredItem<Item> COLOR_TIMER_ASTRA = ITEMS.register("color_timer_astra",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"astra",ASTRA_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
	public static final DeferredItem<Item> KING_BUCKLE = ITEMS.register("king_buckle",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"king",KING_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

	public static final DeferredItem<Item> BEAM_FLASHER = ITEMS.register("beam_flasher",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"joneus",JONEUS_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
	public static final DeferredItem<Item> BEAM_FLASHER_ELEK = ITEMS.register("beam_flasher_elek",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"elek",ELEK_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
	public static final DeferredItem<Item> BEAM_FLASHER_LOTO = ITEMS.register("beam_flasher_loto",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"loto",LOTO_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

	public static final DeferredItem<Item> BRIGHT_STICK = ITEMS.register("bright_stick",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"eighty",EIGHTY_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
	public static final DeferredItem<Item> BRIGHT_BRACELET = ITEMS.register("bright_bracelet",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"yullian",YULLIAN_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

	public static final DeferredItem<Item> USA_RISER = ITEMS.register("usa_riser",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"scott",SCOTT_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
	public static final DeferredItem<Item> USA_RISER_CHUCK = ITEMS.register("usa_riser_chuck",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"chuck",CHUCK_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
	public static final DeferredItem<Item> BETH_RISER = ITEMS.register("beth_riser",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"beth",BETH_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

	public static final DeferredItem<Item> DELTA_PLASMA = ITEMS.register("delta_plasma",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"great",GREAT_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
	public static final DeferredItem<Item> FLASH_PRISM = ITEMS.register("flash_prism",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"powered",POWERED_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));
	public static final DeferredItem<Item> PIKARI_BRUSH = ITEMS.register("pikari_brush",
			() -> new UltraRiserItem(ArmorMaterials.DIAMOND,"zearth",ZEARTH_ENERGY,OtherItems.ULTRAMAN_HELMET,OtherItems.ULTRAMAN_CHESTPLATE,OtherItems.ULTRAMAN_LEGGINGS,new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

	public static final DeferredItem<SwordItem> EYE_SLUGGER = ITEMS.register("eye_slugger",
			() -> new BaseSwordItem(Tiers.DIAMOND, 5, -2.4F, new Item.Properties()).AddToTabList(UltraTabs.ULTRAMAN).ChangeRepairItem(OtherItems.LAND_OF_LIGHT_FRAGMENT.get()));

	public static void register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}

}