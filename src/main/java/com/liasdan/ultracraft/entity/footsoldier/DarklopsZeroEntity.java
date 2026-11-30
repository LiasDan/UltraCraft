package com.liasdan.ultracraft.entity.footsoldier;

import com.liasdan.ultracraft.entity.MobsCore;
import com.liasdan.ultracraft.items.new_gen.ZeroItems;
import com.liasdan.ultracraft.level.ModGameRules;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class DarklopsZeroEntity extends BaseFootsoldierEntity {

    public DarklopsZeroEntity(EntityType<? extends BaseFootsoldierEntity> type, Level level) {
        super(type, level);
        NAME="darklops_zero";
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ZeroItems.ZERO_SLUGGER.get()));
        this.setItemSlot(EquipmentSlot.OFFHAND, new ItemStack(ZeroItems.ZERO_SLUGGER.get()));
    }

    public void remove(RemovalReason p_149847_) {
    	if ( this.isDeadOrDying()) {
    		if (this.random.nextDouble() * 100.0 <= this.level().getGameRules().getInt(ModGameRules.RULE_BOSS_SPAWN_PERCENTAGE)) {
    				BaseFootsoldierEntity boss = MobsCore.BELIAL.get().create(this.level());
    				if (boss != null) {
    					boss.moveTo(this.getX(), this.getY(), this.getZ(), this.getYRot(), 0.0F);
    					this.level().addFreshEntity(boss);

    					if (this.getLastAttacker()instanceof Player){
    						Player playerIn = (Player) this.getLastAttacker();

    					}
    			}
			}
		}
		super.remove(p_149847_);
	}
}