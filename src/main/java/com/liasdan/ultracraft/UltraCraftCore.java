package com.liasdan.ultracraft;

import com.liasdan.ultracraft.attachments.AttachmentTypes;
import com.liasdan.ultracraft.blocks.UltraBlocks;
import com.liasdan.ultracraft.blocks.entity.ModBlockEntities;
import com.liasdan.ultracraft.client.renderer.entity.AlienEmperaRenderer;
import com.liasdan.ultracraft.client.renderer.entity.BasicEntityRenderer;
import com.liasdan.ultracraft.client.renderer.entity.IblisRenderer;
import com.liasdan.ultracraft.client.renderer.entity.InpelaizerRenderer;
import com.liasdan.ultracraft.effect.EffectCore;
import com.liasdan.ultracraft.entity.MobsCore;
import com.liasdan.ultracraft.entity.footsoldier.BaseFootsoldierEntity;
import com.liasdan.ultracraft.events.ModClientEvents;
import com.liasdan.ultracraft.events.ModCommonEvents;
import com.liasdan.ultracraft.items.*;
import com.liasdan.ultracraft.items.heisei.*;
import com.liasdan.ultracraft.items.new_gen.*;
import com.liasdan.ultracraft.items.others.*;
import com.liasdan.ultracraft.items.showa.ShowaUltramanItems;
import com.liasdan.ultracraft.level.ModGameRules;
import com.liasdan.ultracraft.world.attribute.UCAttributes;
import com.mojang.logging.LogUtils;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RenderLivingEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Mod(UltraCraftCore.MODID)
public class UltraCraftCore {

	public static final String MODID="ultracraft";
	private static final Logger LOGGER = LogUtils.getLogger();

	private static final ResourceLocation BLOCKING_PROPERTY_RESLOC = ResourceLocation.parse("blocking");

	public static List<Item> SWORD_GUN_ITEM= new ArrayList<Item>();

	public static List<Item> SHIELD_ITEM= new ArrayList<Item>();

	public static List<Item> MULTI_WEAPON_ITEM= new ArrayList<Item>();

	public static List<Item> CHARGED_WEAPON= new ArrayList<Item>();

	public static List<Item> FORM_WEAPON_ITEM= new ArrayList<Item>();

	public static List<Item> CHANGE_CHANGER_TEXTURE= new ArrayList<Item>();

	public UltraCraftCore(ModContainer modContainer, IEventBus modEventBus, Dist dist) {
		UCAttributes.REGISTRY.register(modEventBus);
		// Register the commonSetup method for modloading

		NeoForge.EVENT_BUS.register(new ModClientEvents.ClientEvents());
		NeoForge.EVENT_BUS.register(new ModCommonEvents.CommonEvents());

		// Register ourselves for server and other game events we are interested in.
		// Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
		// Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
		NeoForge.EVENT_BUS.register(this);
		EffectCore.register(modEventBus);

		OtherItems.register(modEventBus);

		ShowaUltramanItems.register(modEventBus);
		TigaItems.register(modEventBus);
		DynaItems.register(modEventBus);
		GaiaItems.register(modEventBus);
		NeosItems.register(modEventBus);
		CosmosItems.register(modEventBus);
		NexusItems.register(modEventBus);
		MaxItems.register(modEventBus);
		MebiusItems.register(modEventBus);
		ZeroItems.register(modEventBus);
		//GingaItems.register(modEventBus);
		//XItems.register(modEventBus);
		//OrbItems.register(modEventBus);
		//GeedItems.register(modEventBus);
		//RBItems.register(modEventBus);
		//TaigaItems.register(modEventBus);
		//ZItems.register(modEventBus);
		//TriggerItems.register(modEventBus);
		//DeckerItems.register(modEventBus);
		//BlazarItems.register(modEventBus);
		//ArcItems.register(modEventBus);
		//OmegaItems.register(modEventBus);
		//TeoItems.register(modEventBus);
		//AnimeItems.register(modEventBus);
		//MovieItems.register(modEventBus);

		UltraBlocks.register(modEventBus);
		ModBlockEntities.register(modEventBus);
		ModGameRules.register(modEventBus);

		MobsCore.register(modEventBus);
		MobsCore.MOBLIST.register(modEventBus);
		UltraTabs.register(modEventBus);

		AttachmentTypes.register(modEventBus);

		// Register the item to a creative tab
		modEventBus.addListener(this::addCreative);
		modEventBus.addListener(ModCommonEvents::registerLayers);
		modEventBus.addListener(ModCommonEvents::entityAttributeEvent);
		modEventBus.addListener(ModCommonEvents::entitySpawnRestriction);

		// Register our mod's ModConfigSpec so that FML can create and load the config file for us
		modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
	}

	private void commonSetup(final FMLCommonSetupEvent event)
	{
	}

	// Add the example block item to the building blocks tab
	private void addCreative(BuildCreativeModeTabContentsEvent event)
	{
		UltraTabs.AddItemsToTabs(event);
	}

	// You can use SubscribeEvent and let the Event Bus discover methods to call
	@SubscribeEvent
	public void onServerStarting(ServerStartingEvent event)
	{
	}

	@SubscribeEvent
	public void addRenderLivingEvent(RenderLivingEvent.Pre<?, ?> event) {
		if (event.getRenderer().getModel() instanceof HumanoidModel<?> model) {
			if (event.getEntity().getItemBySlot(EquipmentSlot.FEET).getItem() instanceof UltraRiserItem belt && belt.isTransformed(event.getEntity())) {
				double tf = belt.getHenshinTick(event.getEntity().getItemBySlot(EquipmentSlot.FEET), event.getEntity());
				double tag = belt.getRenderType(event.getEntity().getItemBySlot(EquipmentSlot.FEET), tf, event.getEntity());

				if (tag != 0&!(event.getEntity() instanceof ArmorStand)) {
					model.setAllVisible(false);
					if (tag != 1) {
						model.head.visible = true;
					} else if (event.getEntity() instanceof BaseFootsoldierEntity) {
						model.head.visible = false;
					}
					if (tag == 3) {
						model.leftLeg.visible = true;
						model.rightLeg.visible = true;
						model.leftArm.visible = true;
						model.rightArm.visible = true;
						model.body.visible = true;
					} else if (event.getEntity() instanceof BaseFootsoldierEntity) {
						model.leftLeg.visible = false;
						model.rightLeg.visible = false;
						model.leftArm.visible = false;
						model.rightArm.visible = false;
						model.body.visible = false;
					}
					if (tag == 4) {
						model.head.visible = true;
						model.hat.visible = true;
					} else if (event.getEntity() instanceof BaseFootsoldierEntity) {
						model.head.visible = false;
						model.hat.visible = false;
					}
				} else {
					model.setAllVisible(true);
				}
			} else if (!event.getEntity().getItemBySlot(EquipmentSlot.FEET).toString().contains("supersentaicraft") &&
					!event.getEntity().getItemBySlot(EquipmentSlot.FEET).toString().contains("powerrangerscraft") &&
					!event.getEntity().getItemBySlot(EquipmentSlot.FEET).toString().contains("kamenridercraft") &&
					!event.getEntity().getItemBySlot(EquipmentSlot.FEET).toString().contains("tmntcraft")) {
				model.setAllVisible(true);
			}
		}
		float sizeX = (float) Objects.requireNonNull(event.getEntity().getAttribute(UCAttributes.PLAYER_SIZE_X)).getValue();
		float sizeY = (float) Objects.requireNonNull(event.getEntity().getAttribute(UCAttributes.PLAYER_SIZE_Y)).getValue();
		float sizeZ = (float) Objects.requireNonNull(event.getEntity().getAttribute(UCAttributes.PLAYER_SIZE_Z)).getValue();
		event.getPoseStack().scale(sizeX, sizeY, sizeZ);
	}
	@SubscribeEvent
	public void addRenderPlayerEvent(RenderPlayerEvent.Pre event) {

	}

	// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
	@EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
	public static class ClientModEvents {

		@SubscribeEvent
		public static void entityRenderers(EntityRenderersEvent.RegisterRenderers event) {
			event.registerEntityRenderer(MobsCore.ZETTON.get(), BasicEntityRenderer::new);
			event.registerEntityRenderer(MobsCore.YAPOOL.get(), BasicEntityRenderer::new);
			event.registerEntityRenderer(MobsCore.BALTAN.get(), BasicEntityRenderer::new);
			event.registerEntityRenderer(MobsCore.ALIEN_MAGMA.get(), BasicEntityRenderer::new);
			event.registerEntityRenderer(MobsCore.SHADOW.get(), BasicEntityRenderer::new);

			event.registerEntityRenderer(MobsCore.DARRAMB.get(), BasicEntityRenderer::new);
			event.registerEntityRenderer(MobsCore.HUDRA.get(), BasicEntityRenderer::new);
			event.registerEntityRenderer(MobsCore.TIGA_DARK.get(), BasicEntityRenderer::new);
			event.registerEntityRenderer(MobsCore.CAMEARRA.get(), BasicEntityRenderer::new);

			event.registerEntityRenderer(MobsCore.IBLIS.get(), IblisRenderer::new);
			event.registerEntityRenderer(MobsCore.CHAOS_ULTRAMAN.get(), BasicEntityRenderer::new);

			event.registerEntityRenderer(MobsCore.DARK_ZAGI.get(), BasicEntityRenderer::new);

			event.registerEntityRenderer(MobsCore.INPELAIZER.get(), InpelaizerRenderer::new);
			event.registerEntityRenderer(MobsCore.ALIEN_EMPERA.get(), AlienEmperaRenderer::new);
			event.registerEntityRenderer(MobsCore.TSURUGI.get(), BasicEntityRenderer::new);

			event.registerEntityRenderer(MobsCore.DARKLOPS_ZERO.get(), BasicEntityRenderer::new);
			event.registerEntityRenderer(MobsCore.BELIAL.get(), BasicEntityRenderer::new);
		}
	}
}