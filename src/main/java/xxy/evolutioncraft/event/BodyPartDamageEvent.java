package xxy.evolutioncraft.event;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingDamageEvent;

public class BodyPartDamageEvent extends LivingDamageEvent {
    public enum BodyPart{
        HEAD,
        BODY,
        LEFT_ARM,
        RIGHT_ARM,
        LEFT_LEG,
        RIGHT_LEG
    }
    private final DamageSource source;
    private final BodyPart body_part;
    private float amount;
    private final Vec3 hitPosition;
    public BodyPartDamageEvent(LivingEntity entity, DamageSource source, float amount, BodyPart body_part, Vec3 hitPosition) {
        super(entity, source, amount);
        this.amount = amount;
        this.body_part = body_part;
        this.source = source;
        this.hitPosition = hitPosition;
    }
    public BodyPart getBody_part() {
        return body_part;
    }
    @Override
    public DamageSource getSource() {
        return source;
    }

    @Override
    public float getAmount() {
        return amount;
    }

    @Override
    public void setAmount(float amount) {
        this.amount = amount;
    }

    public Vec3 getHitPosition() {
        return hitPosition;
    }
}
