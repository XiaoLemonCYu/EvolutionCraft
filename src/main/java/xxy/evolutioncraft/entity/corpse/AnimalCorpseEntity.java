package xxy.evolutioncraft.entity.corpse;

import net.minecraft.world.entity.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class AnimalCorpseEntity extends LivingEntity {
    protected AnimalCorpseEntity(EntityType<? extends LivingEntity> p_20966_, Level p_20967_) {
        super(p_20966_, p_20967_);
        this.setNoGravity(false); // 防止尸体掉落
        this.setInvulnerable(true); // 防止被攻击
        this.setSilent(true); // 静音
    }

    @Override
    public Iterable<ItemStack> getArmorSlots() {
        return null;
    }

    @Override
    public ItemStack getItemBySlot(EquipmentSlot p_21127_) {
        return null;
    }

    @Override
    public void setItemSlot(EquipmentSlot p_21036_, ItemStack p_21037_) {

    }

    @Override
    public HumanoidArm getMainArm() {
        return null;
    }

    @Override
    public boolean isPushable() {
        return true;
    }

    @Override
    public boolean isNoGravity() {
        return false;
    }
    @Override
    public void push(Entity entity) {
        if (!this.isNoGravity()) super.push(entity); // 只在有重力时允许推动
    }
}
