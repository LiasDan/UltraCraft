package com.liasdan.ultracraft.entity.boss;

import com.liasdan.ultracraft.entity.footsoldier.BaseFootsoldierEntity;
import com.liasdan.ultracraft.items.*;
import com.liasdan.ultracraft.items.heisei.NexusItems;
import com.liasdan.ultracraft.items.new_gen.ZeroItems;
import com.liasdan.ultracraft.items.others.UltraRiserItem;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.Random;
import java.util.Set;

public class BelialEntity extends BaseFootsoldierEntity {

    private final ServerBossEvent bossEvent = (ServerBossEvent)(new ServerBossEvent(Component.translatable(getDisplayName().getString()).withStyle(ChatFormatting.GRAY), BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.PROGRESS));

    public BelialEntity(EntityType<? extends BaseFootsoldierEntity> type, Level level) {
        super(type, level);
        NAME="dr_belial";
        this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(OtherItems.ULTRAMAN_HELMET.get()));
        this.setItemSlot(EquipmentSlot.CHEST, new ItemStack(OtherItems.ULTRAMAN_CHESTPLATE.get()));
        this.setItemSlot(EquipmentSlot.LEGS, new ItemStack(OtherItems.ULTRAMAN_LEGGINGS.get()));
        this.setItemSlot(EquipmentSlot.FEET, new ItemStack(ZeroItems.COLOR_TIMER_BELIAL.get()));
        //this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(MobsItems.CYBERVILLAIN_BLAZE_SWORD.get()));
    }

    protected void customServerAiStep() {
        super.customServerAiStep();
        this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
    }


    public void readAdditionalSaveData(CompoundTag p_31474_) {
        super.readAdditionalSaveData(p_31474_);
        if (this.hasCustomName()) {
            this.bossEvent.setName(this.getDisplayName());
        }
    }

    public void setCustomName(@Nullable Component p_31476_) {
        super.setCustomName(p_31476_);
        this.bossEvent.setName(this.getDisplayName());
    }

    public void startSeenByPlayer(ServerPlayer p_31483_) {
        super.startSeenByPlayer(p_31483_);
        this.bossEvent.addPlayer(p_31483_);
    }

    public void stopSeenByPlayer(ServerPlayer p_31488_) {
        super.stopSeenByPlayer(p_31488_);
        this.bossEvent.removePlayer(p_31488_);
    }

    @Override
    public void actuallyHurt(DamageSource source, float amount) {
        super.actuallyHurt(source, amount);
        ItemStack stack = this.getItemBySlot(EquipmentSlot.FEET);
        if(!this.level().isClientSide()
                && source.getEntity() instanceof Player playerIn
                && this.getHealth()<25
                && stack.is(ZeroItems.COLOR_TIMER_BELIAL.get()) && UltraRiserItem.get_Form_Item(stack,1) != ZeroItems.KAISER_EMERAL_MANTLE.get()) {

            Inventory Inventory = playerIn.getInventory();
            boolean hasEnergy = Inventory.hasAnyOf(Set.of(
                    NexusItems.NEXUS_ANPHANS_ENERGY.get(),
                    NexusItems.NEXUS_JUNIS_ENERGY.get(),
                    NexusItems.NEXUS_JUNIS_BLUE_ENERGY.get(),
                    NexusItems.NOA_ENERGY.get()
            ));

            if (hasEnergy) {
                UltraRiserItem.set_Form_Item(this.getItemBySlot(EquipmentSlot.FEET), ZeroItems.KAISER_EMERAL_MANTLE.get(), 1);
                this.bossEvent.setName(Component.translatable("entity.ultracraft.belial_kaiser").withStyle(ChatFormatting.GOLD));
                this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.4);
                this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(10.0D);
                this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(150.0D);
                this.heal(125);
            }
        }
    }

    public void remove(Entity.RemovalReason p_149847_) {

        if (this.isDeadOrDying()) {
            if (!this.level().isClientSide() && this.getItemBySlot(EquipmentSlot.FEET).getItem() == ZeroItems.COLOR_TIMER_BELIAL.get()) {
                if (UltraRiserItem.get_Form_Item(this.getItemBySlot(EquipmentSlot.FEET), 1) == ZeroItems.KAISER_EMERAL_MANTLE.get())
                {
                    ItemEntity brace = new ItemEntity(level(), getX(), getY(), getZ(), new ItemStack(ZeroItems.ULTIMATE_BRACE.get(), 1), 0, 0, 0);
                    brace.setPickUpDelay(0);
                    level().addFreshEntity(brace);

                    ItemEntity emeral = new ItemEntity(level(), getX(), getY(), getZ(), new ItemStack(ZeroItems.KAISER_EMERAL.get(), 1), 0, 0, 0);
                    emeral.setPickUpDelay(0);
                    level().addFreshEntity(emeral);
                }
            }
        }
        super.remove(p_149847_);
    }

        public static AttributeSupplier.Builder setAttributes () {

            return Monster.createMonsterAttributes()
                    .add(Attributes.FOLLOW_RANGE, 35.0D)
                    .add(Attributes.MOVEMENT_SPEED, (double) 0.2F)
                    .add(Attributes.ATTACK_DAMAGE, 15.0D)
                    .add(Attributes.ARMOR, 4.0D)
                    .add(Attributes.MAX_HEALTH, 100.0D);
        }
    }