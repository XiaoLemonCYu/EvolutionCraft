package xxy.evolutioncraft.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import xxy.evolutioncraft.EvolutionCraft;

public class Items {
    // 创建物品注册器
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, EvolutionCraft.MODID);

    // 注册自定义物品
    public static final RegistryObject<Item> EXAMPLE_ITEM = ITEMS.register("leaf",
            () -> new ItemEC(new Item.Properties(),0.25f));

    // 注册到事件总线
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
