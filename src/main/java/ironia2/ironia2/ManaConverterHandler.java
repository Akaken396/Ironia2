package ironia2.ironia2;

import com.mojang.logging.LogUtils;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import vazkii.botania.api.mana.ManaItemHandler;

@Mod.EventBusSubscriber(modid = Ironia2.MODID)
public class ManaConverterHandler {

    private static final Logger LOGGER = LogUtils.getLogger();

    private static final int BOTANIA_PER_IRON = 50;
    private static final int MAX_IRON_PER_TICK = 5;

    // 4ティックに1回実行するためのカウンター
    private static int tickCounter = 0;

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (player.level().isClientSide) return;

        // ブレスレットがオンかチェック
        if (!PlayerBraceletHandler.isBraceletOn(player)) return;

        // プレイヤーのMagicDataインスタンスを取得
        MagicData playerMagicData = MagicData.getPlayerMagicData(player);

        // プレイヤーの最大マナ属性を取得
        AttributeInstance maxManaAttribute = player.getAttribute(AttributeRegistry.MAX_MANA.get());
        if (maxManaAttribute == null) {
            return; // 最大マナ属性がない場合は処理を終了
        }

        float maxMana = (float) maxManaAttribute.getValue();

        // 現在のマナが最大マナよりも少ない場合のみ、マナ変換処理を実行
        if (playerMagicData.getMana() < maxMana) {

            tickCounter++;
            if (tickCounter % 2 != 0) {
                return;
            }

            int manaToDrain = BOTANIA_PER_IRON * MAX_IRON_PER_TICK;
            int manaDrained = ManaProvider.drainMana(player, manaToDrain);

            if (manaDrained <= 0) return;

            int ironToAdd = manaDrained / BOTANIA_PER_IRON;

            // マナの最大値を超えないように調整
            if (playerMagicData.getMana() + ironToAdd > maxMana) {
                ironToAdd = (int) (maxMana - playerMagicData.getMana());
            }

            if (ironToAdd > 0) {
                playerMagicData.addMana(ironToAdd);
            }
        }
    }
}