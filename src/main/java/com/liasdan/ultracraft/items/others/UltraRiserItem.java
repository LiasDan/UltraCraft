package com.liasdan.ultracraft.items.others;

import com.google.common.collect.Lists;
import com.liasdan.ultracraft.UltraCraftCore;
import com.liasdan.ultracraft.client.renderer.armor.render_layer.render_layer_info.RenderLayerInfo;
import com.liasdan.ultracraft.effect.EffectCore;
import com.liasdan.ultracraft.items.OtherItems;
import com.liasdan.ultracraft.world.attribute.UCAttributes;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredItem;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.cache.texture.AutoGlowingTexture;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

import static com.liasdan.ultracraft.world.attribute.UCAttributes.IS_TRANSFORMING;

public class UltraRiserItem extends UltraArmorItem {

	public String armorNamePrefix;
	public UltraFormChangeItem Base_Form_Item;
	public String ultraName;
	private ArrayList<UltraFormChangeItem> Extra_Base_Form_Item;
	public Item HEAD;
	public Item TORSO;
	public Item LEGS; 
	public int Num_Base_Form_Item = 1;
	public String BELT_TEXT;

	public int Unlimited_Textures = 0;
	public int Unlimited_Belt_Textures = 0;

	public Boolean Has_basic_belt_info = true;
	public Boolean Show_belt_form_info = true;


	public UltraRiserItem(Holder<ArmorMaterial> material, String rider, DeferredItem<Item> baseFormItem, DeferredItem<Item> head, DeferredItem<Item>torso, DeferredItem<Item> legs, Properties properties)
	{
		super(material, ArmorItem.Type.BOOTS, properties);

		ultraName=rider;
		Base_Form_Item=((UltraFormChangeItem)baseFormItem.get());
		HEAD=head.get();
		TORSO=torso.get();
		LEGS=legs.get();

	}

	public boolean isTransformed(LivingEntity player) {
		if (!(player.getItemBySlot(EquipmentSlot.FEET).getItem()instanceof UltraRiserItem))return false;
		return player.getItemBySlot(EquipmentSlot.HEAD).getItem()==HEAD.asItem()
				&&player.getItemBySlot(EquipmentSlot.CHEST).getItem()==TORSO.asItem()
				&&player.getItemBySlot(EquipmentSlot.LEGS).getItem()==LEGS.asItem()
				&&player.getItemBySlot(EquipmentSlot.FEET).getItem()==this;
	}

	public static boolean isTransforming(LivingEntity rider) {
		if (rider.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof UltraRiserItem belt) {
			ItemStack stack = rider.getItemBySlot(EquipmentSlot.FEET);
			double henshin_tick = belt.getHenshinTick(stack, rider);
			return !(henshin_tick < 1);
		}
		return false;
	}


	public static Boolean isTransformingFromBlank(ItemStack itemStack, LivingEntity rider) {
		Double form_time = 30D;
		if (itemStack.getItem() instanceof UltraRiserItem belt) form_time = belt.getBaseHenshinTick(itemStack,rider);
		return get_Form_Item(itemStack, 1, form_time + 1) == OtherItems.BLANK_FORM.asItem()&isTransforming(rider) ;
	}

	public double getRenderType(ItemStack stack, double num , LivingEntity rider) {
		double form_double = 1;
		UltraFormChangeItem form = get_Form_Item(stack, 1, num);
		if (form.get_Show_Head()) {
			form_double = 4;
		}
		if (form.get_Show_Face()) {
			form_double = 2;
		}
		if (form.get_Show_under()) {
			form_double = 3;
		}
		if (form.get_Show_Player()) {
			form_double = 0;
		}
		return form_double;
	}

	public void beltTick(ItemStack stack, Level level, LivingEntity rider, int slotId) {
		if (stack.has(DataComponents.CUSTOM_DATA)) {
			CompoundTag tag = Objects.requireNonNull(stack.get(DataComponents.CUSTOM_DATA)).getUnsafe();
			if (tag.getBoolean("Update_form") && slotId == 36) {
				onFormChange(stack, rider, tag);
			}
			if (!isTransformed(rider) || slotId != 36) {
				tag.putBoolean("Update_form", true);
			}
			if (isTransformed(rider)) {
				tag.putDouble("render_type", getRenderType(stack, rider.getAttribute(IS_TRANSFORMING).getBaseValue(),rider));
			}
			if (!isTransformed(rider)) {
				tag.putDouble("render_type", 0);
			}

			if (!rider.level().isClientSide()) {
				for (int n = 0; n < Num_Base_Form_Item; n++) {
					UltraFormChangeItem form = get_Form_Item(stack, n + 1);
					form.transformationEffect(stack, rider, Objects.requireNonNull(rider.getAttribute(IS_TRANSFORMING)).getBaseValue());
					if (get_Form_Item(stack, n + 1, get_Form_Item(stack, n + 1).getHenshinTick() + 1) != get_Form_Item(stack, n + 1))UltraRiserItem.updateOldFormItemSlot(stack,n + 1);
				}
			}
		} else {
			set_Update_Form(stack);
		}
	}

	public void giveEffects(LivingEntity rider) {
		if (isTransformed(rider) && !rider.level().isClientSide()) {
			for (int n = 0; n < Num_Base_Form_Item; n++) {
				UltraFormChangeItem form = get_Form_Item(rider.getItemBySlot(EquipmentSlot.FEET), n + 1, rider.getAttribute(IS_TRANSFORMING).getBaseValue());
				UltraFormChangeItem formOld = get_Form_Item(rider.getItemBySlot(EquipmentSlot.FEET), n + 1);
				List<MobEffectInstance> potionEffectList = form.getPotionEffectList();
				List<MobEffectInstance> potionEffectListAttackForm = formOld.getPotionEffectList();
				for (MobEffectInstance effect : potionEffectList) {
					if ((effect.getEffect() != MobEffects.DAMAGE_BOOST &&
							effect.getEffect() != MobEffects.DIG_SPEED &&
							effect.getEffect() != MobEffects.REGENERATION &&
							effect.getEffect() != MobEffects.DAMAGE_RESISTANCE &&
							effect.getEffect() != MobEffects.MOVEMENT_SPEED &&
							effect.getEffect() != EffectCore.SLASH &&
							effect.getEffect() != EffectCore.PUNCH)
							|| rider instanceof Player) {
						int duration = 45;
						if (effect.getEffect() == MobEffects.NIGHT_VISION) {
							duration = 305;
						} else if (effect.getEffect() == EffectCore.SMALL || effect.getEffect() == EffectCore.BIG) {
							duration = 1;
						}
						if (effect.getEffect() == MobEffects.REGENERATION && rider.hasEffect(MobEffects.REGENERATION)
								&& rider.getEffect(MobEffects.REGENERATION).getDuration() > 1) {
							return;
						}
						rider.addEffect(new MobEffectInstance(effect.getEffect(), duration, effect.getAmplifier(), true, false));
					}
				}
				if (formOld.GetIsAttackForm()) {
					for (MobEffectInstance effect : potionEffectListAttackForm) {
						if ((effect.getEffect() != MobEffects.DAMAGE_BOOST &&
								effect.getEffect() != MobEffects.DIG_SPEED &&
								effect.getEffect() != MobEffects.REGENERATION &&
								effect.getEffect() != MobEffects.DAMAGE_RESISTANCE &&
								effect.getEffect() != MobEffects.MOVEMENT_SPEED &&
								effect.getEffect() != EffectCore.SLASH &&
								effect.getEffect() != EffectCore.PUNCH)
								|| rider instanceof Player) {
							int duration = 45;
							if (effect.getEffect() == MobEffects.NIGHT_VISION) {
								duration = 305;
							} else if (effect.getEffect() == EffectCore.SMALL || effect.getEffect() == EffectCore.BIG) {
								duration = 1;
							}
							rider.addEffect(new MobEffectInstance(effect.getEffect(), duration, effect.getAmplifier(), true, false));
						}
					}
				}
			}
		}
	}

	@Override
	public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
		if (entity instanceof LivingEntity rider && stack == rider.getItemBySlot(EquipmentSlot.FEET)) {
			this.beltTick(stack, level, rider, slotId);
			this.giveEffects(rider);
		}
		if (entity instanceof LivingEntity player) {
			if (stack.has(DataComponents.CUSTOM_DATA)) {
				if (!isTransformed(player) || slotId != 36) {
					Consumer<CompoundTag> data = form -> {
						form.putBoolean("rider_kicking", false);
						form.putDouble("rider_kick_cooldown", 200);
						form.putDouble("rider_kick_tick", 0);
						form.putDouble("render_type", 0);
						form.putDouble("changed_form_slot", 0);
						form.putBoolean("Update_form", true);
						if (get_Form_Item(stack, 1).GetIsAttackForm()) {
							form.putString("slot_tex" + 1, form.getString("slot_tex_old" + 1));
						}
						form.putString("slot_tex_old" + 1, OtherItems.BLANK_FORM.asItem().toString());

					};
					CustomData.update(DataComponents.CUSTOM_DATA, stack, data);
				}
			} else {
				set_Update_Form(stack);
			}
		}
	}

	public void onFormChange(ItemStack itemStack, LivingEntity rider, CompoundTag tag) {
		if (isTransformed(rider)) {
			OnTransformation(itemStack, rider);
			Consumer<CompoundTag> data = form -> {
				form.putBoolean("Update_form", false);
			};
			CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
			Objects.requireNonNull(rider.getAttribute(IS_TRANSFORMING)).setBaseValue(getBaseHenshinTick(itemStack,rider));
			Objects.requireNonNull(rider.getAttribute(UCAttributes.CAPE_ROT)).setBaseValue(0);
			Objects.requireNonNull(rider.getAttribute(UCAttributes.WHEEL_ROT)).setBaseValue(0);
			Objects.requireNonNull(rider.getAttribute(UCAttributes.BALL_ROT)).setBaseValue(0);
		}
	}

	public void OnTransformation(ItemStack itemstack, LivingEntity player) {
		if(isTransformed(player) && !player.level().isClientSide()) {
			for (int n = 0; n < Num_Base_Form_Item; n++) {
				UltraFormChangeItem form = get_Form_Item(itemstack, n + 1);
				form.OnTransformation(itemstack,player);
			}
		}
	}

	public UltraRiserItem Add_Extra_Base_Form_Items(DeferredItem<Item> item) {
		Extra_Base_Form_Item= Lists.newArrayList((UltraFormChangeItem)item.get());
		Num_Base_Form_Item=2;
		return this;
	}

	public UltraRiserItem Override_belt_text(String belt) {
		BELT_TEXT = belt;
		return this;
	}

	public UltraRiserItem Add_Extra_Base_Form_Items(DeferredItem<Item> item, DeferredItem<Item> item2) {
		Extra_Base_Form_Item= Lists.newArrayList((UltraFormChangeItem)item.get(),(UltraFormChangeItem)item2.get());
		Num_Base_Form_Item=3;
		return this;
	}

	public UltraRiserItem Add_Extra_Base_Form_Items(DeferredItem<Item> item, DeferredItem<Item> item2, DeferredItem<Item> item3) {
		Extra_Base_Form_Item= Lists.newArrayList((UltraFormChangeItem)item.get(),(UltraFormChangeItem)item2.get(),(UltraFormChangeItem)item3.get());
		Num_Base_Form_Item=4;
		return this;
	}

	public String GET_TEXT(ItemStack itemstack, EquipmentSlot equipmentSlot, LivingEntity ranger, String rangerName)
	{
		double henshin_tick = getHenshinTick(itemstack, ranger);
		boolean fly = ranger instanceof Player player && player.getAbilities().flying;

		if (equipmentSlot == EquipmentSlot.FEET) {
			String belt = ((UltraRiserItem)itemstack.getItem()).BELT_TEXT;
			if (!isTransformed(ranger)) {
				return "blank";
			}
			else {
				if (((UltraRiserItem) itemstack.getItem()).BELT_TEXT == null) {
					belt = get_Form_Item(itemstack, 1).getBeltTex();
				}
			}
			return "belts/"+belt;
		}

		else return get_Form_Item(itemstack,1, henshin_tick).getRangerName(rangerName)+get_Form_Item(itemstack,1, henshin_tick).getFormName(fly);

	}

	public String getUnlimitedTextures(ItemStack itemstack, LivingEntity ranger, String rangerName ,int num)
	{
		return "blank";
	}

	public String getUnlimitedBeltTextures(ItemStack itemStack, LivingEntity rider, String riderName, int num) {
		return "blank";
	}

	public ResourceLocation getModelResource(ItemStack itemstack, UltraArmorItem animatable, EquipmentSlot slot, LivingEntity rider) {
		double henshin_tick = getHenshinTick(itemstack, rider);
		if (get_Form_Item(itemstack, 1, henshin_tick).HasWingsIfFlying() && rider.getAttribute(UCAttributes.WINGS_OUT).getBaseValue() == 1){
			return ResourceLocation.fromNamespaceAndPath(UltraCraftCore.MODID, get_Form_Item(itemstack, 1, henshin_tick).get_FlyingModel(this.ultraName));
		}
		return ResourceLocation.fromNamespaceAndPath(UltraCraftCore.MODID, get_Form_Item(itemstack, 1, henshin_tick).get_Model(this.ultraName));
	}
	
	public ResourceLocation getBeltModelResource(ItemStack itemstack, UltraArmorItem animatable, EquipmentSlot slot, LivingEntity rider) {
		return ResourceLocation.fromNamespaceAndPath(UltraCraftCore.MODID, get_Form_Item(itemstack, 1).get_Belt_Model());
	}

	public void setCustomAnimations(UltraArmorItem an, long instanceId, AnimationState<UltraArmorItem> state) {

	}

	public void SetUnlimitedModels(List<RenderLayerInfo> layerInfo, ItemStack itemStack, LivingEntity rider, EquipmentSlot slot) {

		//if(slot==EquipmentSlot.HEAD&isTransformed(rider))layerInfo.add(new RenderLayerInfo("ferbus", "ferbus"));
		double henshin_tick = getHenshinTick(itemStack, rider);
		for (int n = 0; n < Num_Base_Form_Item; n++) {
			UltraFormChangeItem form = get_Form_Item(rider.getItemBySlot(EquipmentSlot.FEET), n + 1);
			form.SetUnlimitedModels(layerInfo, itemStack, rider, slot);
		}

		if (slot == EquipmentSlot.FEET) {
			String texture = GET_TEXT(itemStack, EquipmentSlot.FEET, rider, ultraName);
			ResourceLocation location = ResourceLocation.fromNamespaceAndPath(UltraCraftCore.MODID, "textures/armor/" + texture + ".png");
			if (this.getGlowForSlot(itemStack, EquipmentSlot.FEET, rider)) {
				if (ModList.get().isLoaded("iris"))
					layerInfo.add(new RenderLayerInfo(AutoGlowingTexture.getRenderType(location), null));
				else layerInfo.add(new RenderLayerInfo(texture, null, texture + "_glowmask"));
			}

			if (Unlimited_Belt_Textures != 0) {
				for (int n = 0; n < Unlimited_Belt_Textures; n++) {
					layerInfo.add(new RenderLayerInfo("belts/" + getUnlimitedBeltTextures(itemStack, rider, this.ultraName, n + 1), null));
				}
			}
		} else if (Unlimited_Textures != 0 & slot == EquipmentSlot.HEAD & isTransformed(rider)) {
			for (int n = 0; n < Unlimited_Textures; n++) {
				layerInfo.add(new RenderLayerInfo(getUnlimitedTextures(itemStack, rider, this.ultraName, n + 1), null));
			}
		}


	}

	public double getHenshinTick(ItemStack itemStack, LivingEntity rider) {
		double transformingTick = Objects.requireNonNull(rider.getAttribute(IS_TRANSFORMING)).getBaseValue();
		if (itemStack.has(DataComponents.CUSTOM_DATA)) {
			CompoundTag tag = Objects.requireNonNull(itemStack.get(DataComponents.CUSTOM_DATA)).getUnsafe();
			if (tag.getBoolean("Update_form")) {
				transformingTick = getBaseHenshinTick(itemStack,rider);
			}
		}
		return transformingTick;
	}

	public double getBaseHenshinTick(ItemStack stack, LivingEntity ride){
		return get_Form_Item(stack, 1).getHenshinTick();
	}

	public static void reset_Form_Item(ItemStack  itemstack)
	{
		if(itemstack.getItem() instanceof UltraRiserItem belt){
			if (belt.Num_Base_Form_Item!=1) {
				for (int n = 0; n < belt.Num_Base_Form_Item-1; n++)
				{
					set_Form_Item( itemstack,belt.Extra_Base_Form_Item.get(n),2+n);
				}
			}
			set_Form_Item(itemstack,belt.Base_Form_Item,1);
		}
	}

	public static void set_Update_Form(ItemStack itemstack)
	{
		if (!itemstack.has(DataComponents.CUSTOM_DATA)) {
			itemstack.set(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
		}
		if (itemstack.getItem() instanceof UltraRiserItem belt) {
			Consumer<CompoundTag> data = form -> {
				form.putBoolean("Update_form", true);
				form.putDouble("render_type", 0);
				form.putDouble("changed_form_slot", 0);
				form.putString("slot_tex_old" + 1, OtherItems.BLANK_FORM.asItem().toString());
				for (int n = 1; n <= belt.Num_Base_Form_Item; n++) {
					form.putString("slot_tex" + n, get_Form_Item(itemstack, n).toString());
				}
			};
			CustomData.update(DataComponents.CUSTOM_DATA, itemstack, data);
		}
	}

	public static void set_Form_Item(ItemStack itemStack, Item item,int slot)
	{
		if (!itemStack.has(DataComponents.CUSTOM_DATA)) {
			set_Update_Form(itemStack);
		}
		if (itemStack.getItem() instanceof UltraRiserItem driver) {
			Consumer<CompoundTag> data = form -> {
				if (!form.getString("slot_tex" + slot).equals(item.toString())) {
					form.putString("slot_tex" + slot, item.toString());
					form.putDouble("changed_form_slot", slot);
					form.putBoolean("Update_form", true);
				}
			};
			CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
			driver.Extra_set_Form_Item(itemStack, item, slot, itemStack.get(DataComponents.CUSTOM_DATA).copyTag());
		}
	}

	public static void setFormItemNoExtra(ItemStack itemStack, Item item, int slot) {
		if (!itemStack.has(DataComponents.CUSTOM_DATA)) {
			set_Update_Form(itemStack);
		}
		if (itemStack.getItem() instanceof UltraRiserItem driver) {
			Consumer<CompoundTag> data = form -> {
				if (!form.getString("slot_tex" + slot).equals(item.toString())) {
					form.putString("slot_tex" + slot, item.toString());
					form.putBoolean("Update_form", true);
				}
			};
			CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
		}
	}

	public static void revertFormItem(ItemStack itemStack, int slot) {
		Item form = UltraRiserItem.get_Form_Item(itemStack, 1, 200);
		if (form != OtherItems.BLANK_FORM.asItem()) {
			UltraRiserItem.set_Form_Item(itemStack, UltraRiserItem.get_Form_Item(itemStack, 1, 200), slot);
		} else {
			UltraRiserItem.reset_Form_Item(itemStack);
		}
	}

	public static void updateOldFormItem(ItemStack itemStack) {
		if (!itemStack.has(DataComponents.CUSTOM_DATA)) {
			set_Update_Form(itemStack);
		}
		if (itemStack.getItem() instanceof UltraRiserItem driver) {
			Consumer<CompoundTag> data = form -> {
				for (int n = 1; n <= driver.Num_Base_Form_Item; n++) {
					form.putString("slot_tex_old" + n, form.getString("slot_tex" + n));
				}
			};
			CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
		}
	}

	public static void updateOldFormItemSlot(ItemStack itemStack, int slot) {
		if (!itemStack.has(DataComponents.CUSTOM_DATA)) {
			set_Update_Form(itemStack);
		}
		if (itemStack.getItem() instanceof UltraRiserItem driver) {
			Consumer<CompoundTag> data = form -> {
				form.putString("slot_tex_old" + slot, form.getString("slot_tex" + slot));
			};
			CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
		}
	}

	public static void setOldFormItem(ItemStack itemStack, Item formItem, int slot) {
		if (!itemStack.has(DataComponents.CUSTOM_DATA)) {
			set_Update_Form(itemStack);
		}
		if (itemStack.getItem() instanceof UltraRiserItem) {
			Consumer<CompoundTag> data = form -> {
				form.putString("slot_tex_old" + slot, formItem.toString());
			};
			CustomData.update(DataComponents.CUSTOM_DATA, itemStack, data);
		}
	}

	public boolean getGlowForSlot(ItemStack itemStack, EquipmentSlot currentSlot, LivingEntity rider) {
		double transformingTick = getHenshinTick(itemStack, rider);
		if (currentSlot == EquipmentSlot.FEET) {
			return get_Form_Item(itemStack, 1).get_Is_Belt_Glowing();
		} else if (isTransformed(rider)) {
			return get_Form_Item(itemStack, 1, transformingTick).get_Is_Glowing();
		}
		return false;
	}

	public void openInventory(ServerPlayer player, InteractionHand hand, ItemStack itemstack) {
	}


	public void Extra_set_Form_Item(ItemStack itemstack, Item ITEM, int SLOT, CompoundTag tag)
	{
	}

	public boolean getPartsForSlot(ItemStack itemStack, EquipmentSlot currentSlot, String part) {
		return currentSlot.equals(EquipmentSlot.HEAD);
	}

	public static UltraFormChangeItem get_Form_Item(ItemStack itemstack,int SLOT, double num) {

		UltraRiserItem belt = (UltraRiserItem) itemstack.getItem();
		UltraFormChangeItem Base_Form_Item = (SLOT>=2 ? belt.Extra_Base_Form_Item.get(SLOT-2) : belt.Base_Form_Item);

		if (itemstack.has(DataComponents.CUSTOM_DATA)) {
			CompoundTag tag = Objects.requireNonNull(itemstack.get(DataComponents.CUSTOM_DATA)).getUnsafe();
			ResourceLocation UsedFormItem = ResourceLocation.parse(tag.getString("slot_tex" + SLOT));
			ResourceLocation UsedFormItemOld = ResourceLocation.parse(tag.getString("slot_tex_old" + SLOT));
			if (BuiltInRegistries.ITEM.get(UsedFormItem) instanceof UltraFormChangeItem formItem) {
				if (BuiltInRegistries.ITEM.get(UsedFormItemOld) instanceof UltraFormChangeItem formItem2 && (num > formItem.getFormDelay())) {
					return formItem2;

				} else if (num > formItem.getFormDelay()) {
					return (UltraFormChangeItem) OtherItems.BLANK_FORM.asItem();
				}
				return formItem;
			}
		}
		return Base_Form_Item;
	}

	public static UltraFormChangeItem get_Form_Item(ItemStack itemStack, int slot) {
		return get_Form_Item(itemStack, slot, 0d);
	}

	public static boolean wasSlotChanged(ItemStack itemStack, int slot) {
		if (itemStack.has(DataComponents.CUSTOM_DATA)) {
			CompoundTag tag = Objects.requireNonNull(itemStack.get(DataComponents.CUSTOM_DATA)).getUnsafe();
			String UsedFormItem = tag.getString("slot_tex" + slot);
			String UsedFormItemOld = tag.getString("slot_tex_old" + slot);
			//System.err.println(UsedFormItem+"_"+UsedFormItemOld);
			return !UsedFormItem.equals(UsedFormItemOld);
		}
		return false;
	}


	public UltraRiserItem CanChangeTexture() {
		UltraCraftCore.CHANGE_CHANGER_TEXTURE.add(this);
		return this;
	}

	@Override
	public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {

		if (Has_basic_belt_info) {
			if (Show_belt_form_info) {
				{
					Item formItem = this.get_Form_Item(stack, 1);
					if (formItem != null) {
						tooltipComponents.add(Component.translatable(formItem.toString() + ".form"));
					}
				}
			}
		}
		super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
	}

	public boolean HasCape(ItemStack itemstack) {
		for (int n = 0; n < Num_Base_Form_Item; n++) {
			if(get_Form_Item(itemstack, n + 1).get_has_cape())return true;
		}
		return false;
	}
}