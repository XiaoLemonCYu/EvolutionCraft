package xxy.evolutioncraft.net.packet;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;
import xxy.evolutioncraft.entity.corpse.CorpseLootCapability;
import xxy.evolutioncraft.entity.player.DiseaseProvider;

import java.util.UUID;
import java.util.function.Supplier;

public class PacketCorpseLoot {
    private final UUID uuid;
    private final NonNullList<ItemStack> itemStacks;

    public PacketCorpseLoot(UUID uuid, NonNullList<ItemStack> itemStacks) {
        this.uuid = uuid;
        this.itemStacks = itemStacks;
    }

    public static void encode(PacketCorpseLoot packet, FriendlyByteBuf buf) {
        buf.writeUUID(packet.uuid);
        buf.writeInt(packet.itemStacks.size());
        for (ItemStack itemStack:packet.itemStacks) {
            buf.writeItem(itemStack);
        }
    }

    public static PacketCorpseLoot decode(FriendlyByteBuf buf) {
        NonNullList<ItemStack> itemStacks = NonNullList.withSize(buf.readInt(),ItemStack.EMPTY);
        for (int i = 0;i<itemStacks.size();i++) {
            itemStacks.set(i, buf.readItem());
        }PacketCorpseLoot packetCorpseLoot = new PacketCorpseLoot(buf.readUUID(),itemStacks);
        return packetCorpseLoot;
    }

    public static void handle(PacketCorpseLoot msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            LocalPlayer player = Minecraft.getInstance().player;
            if (player != null && player.getUUID().equals(msg.uuid)) {
                player.getCapability(CorpseLootCapability.capability).ifPresent(data -> {
                    // 将数据存入capability
                    data.setItems(msg.itemStacks);
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
