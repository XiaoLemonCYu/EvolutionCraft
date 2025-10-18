package xxy.evolutioncraft.world;

import net.minecraft.world.level.Level;

public class TimeUtils {
    // 获取Minecraft格式的时间字符串（如 "Day 3, 08:00"）
    public static String getMinecraftTimeString(Level world) {
        long worldTime = world.getDayTime();
        long day = worldTime / 24000L;
        long timeOfDay = worldTime % 24000L;

        int hours = (int) ((timeOfDay / 1000 + 6) % 24);
        int minutes = (int) ((timeOfDay % 1000) * 60 / 1000);

        String period = timeOfDay < 12000 ? "Day" : "Night";
        return String.format("%s %d, %02d:%02d", period, day + 1, hours, minutes);
    }

    // 检查是否是白天
    public static boolean isDayTime(Level world) {
        long time = world.getDayTime() % 24000;
        return time >= 0 && time < 12000;
    }
}
