package ironia2.ironia2;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotResult;

import java.util.Optional;

public class PlayerBraceletHandler {
    public static Optional<ItemStack> findBracelet(Player player) {
        // オフハンド
        for (ItemStack stack : player.getInventory().offhand) {
            if (stack.is(ModItems.BRACELET.get())) return Optional.of(stack);
        }
        // メインハンド
        if (player.getMainHandItem().is(ModItems.BRACELET.get())) return Optional.of(player.getMainHandItem());

        // インベントリ全体
        for (ItemStack stack : player.getInventory().items) {
            if (stack.is(ModItems.BRACELET.get())) return Optional.of(stack);
        }

        // Curios スロット
        Optional<SlotResult> curiosResult = CuriosApi.getCuriosHelper().findFirstCurio(player, ModItems.BRACELET.get());
        if (curiosResult.isPresent()) {
            return Optional.of(curiosResult.get().stack());
        }

        return Optional.empty();
    }

    public static boolean isBraceletOn(Player player) {
        Optional<ItemStack> braceletStack = findBracelet(player);
        if (braceletStack.isPresent()) {
            return braceletStack.get().getOrCreateTag().getBoolean("isOn");
        }
        return false;
    }
}