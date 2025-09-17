package ironia2.ironia2;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Ironia2.MODID);

    public static final RegistryObject<CreativeModeTab> IRONIA_TAB = CREATIVE_MODE_TABS.register("ironia_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.BRACELET.get()))
                    .title(Component.translatable("itemGroup.ironia_tab"))
                    .displayItems((displayParameters, output) -> {
                        output.accept(ModItems.BRACELET.get());
                        output.accept(ModItems.COOLDOWN_RING.get()); // リングを追加
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}