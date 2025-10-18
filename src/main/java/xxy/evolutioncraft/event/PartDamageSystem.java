package xxy.evolutioncraft.event;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import xxy.evolutioncraft.entity.player.BodyHealth;

public class PartDamageSystem {
    private static final double ARM_WIDTH = 0.25;
    private static final double LEG_WIDTH = 0.3;
    private static final double HEAD_RADIUS = 0.3;

    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onLivingHurt(LivingHurtEvent event) {
        if (event.getEntity() instanceof Player) {
            Player p = (Player) event.getEntity();
            if (event.getSource().getSourcePosition() != null) {
                BodyPartDamageEvent.BodyPart part = detectBodyPart(p,event.getSource().getSourcePosition());
                BodyPartDamageEvent event1 = new BodyPartDamageEvent(p,event.getSource(),event.getAmount(),part,event.getSource().getSourcePosition());
                MinecraftForge.EVENT_BUS.post(event1);
                // 应用事件结果
                if (event1.isCanceled()) {
                    event.setCanceled(true);
                } else {
                    event.setAmount(event1.getAmount());
                }
            }
        }
    }

    private BodyPartDamageEvent.BodyPart detectBodyPart(Player player, Vec3 hitPos) {
        Vec3 relativePos = hitPos.subtract(player.position());
        Vec3 localPos = rotateToLocalSpace(player, relativePos);
        

        // 考虑玩家姿势
        boolean isSneaking = player.isShiftKeyDown();
        boolean isSwimming = player.isSwimming();

        // 头部检测
        if (localPos.y > player.getEyeHeight() - 0.1) {
            if (localPos.length() < HEAD_RADIUS) {
                return BodyPartDamageEvent.BodyPart.HEAD;
            }
        }

        // 手臂检测
        double armHeight = getArmHeight(player);
        if (Math.abs(localPos.y - armHeight) < 0.3) {
            double armThreshold = getArmThreshold(player);
            if (Math.abs(localPos.x) > armThreshold) {
                return localPos.x < 0 ? BodyPartDamageEvent.BodyPart.LEFT_ARM : BodyPartDamageEvent.BodyPart.RIGHT_ARM;
            }
        }

        // 腿部检测
        double legHeight = getLegHeight(player);
        if (localPos.y < legHeight + 0.25 && localPos.y > legHeight - 0.25) {
            double legThreshold = getLegThreshold(player);
            if (Math.abs(localPos.x) > legThreshold) {
                return localPos.x < 0 ? BodyPartDamageEvent.BodyPart.LEFT_LEG : BodyPartDamageEvent.BodyPart.RIGHT_LEG;
            }
        }
        return BodyPartDamageEvent.BodyPart.BODY;
    }

    private Vec3 rotateToLocalSpace(Player player, Vec3 worldPos) {
        float yaw = -player.yRotO;
        float pitch = -player.xRotO;

        // Y轴旋转(水平方向)
        double yawRad = Math.toRadians(yaw);
        double cosYaw = Math.cos(yawRad);
        double sinYaw = Math.sin(yawRad);
        double x = worldPos.x * cosYaw - worldPos.z * sinYaw;
        double z = worldPos.x * sinYaw + worldPos.z * cosYaw;

        // X轴旋转(垂直方向)
        double pitchRad = Math.toRadians(pitch);
        double cosPitch = Math.cos(pitchRad);
        double sinPitch = Math.sin(pitchRad);
        double y = worldPos.y * cosPitch - z * sinPitch;
        z = worldPos.y * sinPitch + z * cosPitch;

        return new Vec3(x, y, z);
    }
    private double getArmHeight(Player player) {
        float baseHeight = player.getEyeHeight() - 0.2f;
        if (player.isShiftKeyDown()) return baseHeight - 0.15;
        if (player.isSwimming()) return baseHeight - 0.1;
        return baseHeight;
    }

    private double getArmThreshold(Player player) {
        double base = player.getBbWidth() / 2 - ARM_WIDTH;
        if (player.isShiftKeyDown()) return base * 0.8;
        if (player.isSwimming()) return base * 0.6;
        return base;
    }

    private double getLegHeight(Player player) {
        return player.getBbHeight() * (player.isShiftKeyDown() ? 0.2 : 0.3);
    }

    private double getLegThreshold(Player player) {
        double base = player.getBbWidth() / 2 - LEG_WIDTH;
        if (player.isShiftKeyDown()) return base * 0.7;
        return base;
    }
}
