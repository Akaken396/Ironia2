package ironia2.ironia2;

import net.minecraft.world.entity.player.Player;
import vazkii.botania.api.mana.ManaItemHandler;

public class ManaProvider {
    public static int drainMana(Player player, int amount) {
        if (ManaItemHandler.instance().requestManaExactForTool(
                player.getMainHandItem(),
                player,
                amount,
                true // シミュレーション
        )) {
            boolean success = ManaItemHandler.instance().requestManaExactForTool(
                    player.getMainHandItem(),
                    player,
                    amount,
                    false // 実際の消費
            );
            if (success) {
                return amount;
            }
        }
        return 0;
    }
}