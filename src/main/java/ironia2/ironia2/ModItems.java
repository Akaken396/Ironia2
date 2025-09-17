package ironia2.ironia2;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Ironia2.MODID);

    // ブレスレットアイテム
    public static final RegistryObject<Item> BRACELET =
            ITEMS.register("mana_bracelet", () ->
                    new ManaBraceletItem(new Item.Properties()));

    // クールダウン短縮リングを追加
    public static final RegistryObject<Item> COOLDOWN_RING =
            ITEMS.register("cooldown_ring", () ->
                    new Item(new Item.Properties().stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}