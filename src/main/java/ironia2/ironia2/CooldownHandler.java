package ironia2.ironia2;

import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.capabilities.magic.PlayerCooldowns;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Mod.EventBusSubscriber(modid = Ironia2.MODID)
public class CooldownHandler {

    private static final int COOLDOWN_PER_SECOND = 20; // 1秒で20ティック短縮
    private static final int RING_COOLDOWN_TICKS = 20; // 効果を1秒ごとに発動

    private static final Map<UUID, Long> ringCooldowns = new ConcurrentHashMap<>();

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (player.level().isClientSide) return;

        if (!hasCooldownRing(player)) return;

        long lastUseTick = ringCooldowns.getOrDefault(player.getUUID(), 0L);
        if (player.tickCount - lastUseTick < RING_COOLDOWN_TICKS) return;

        MagicData playerMagicData = MagicData.getPlayerMagicData(player);
        PlayerCooldowns playerCooldowns = playerMagicData.getPlayerCooldowns();
        ListTag cooldownNbtList = playerCooldowns.saveNBTData();

        if (cooldownNbtList.isEmpty()) return;

        boolean abilityActivated = false;
        ListTag newCooldownNbtList = new ListTag();

        for (int i = 0; i < cooldownNbtList.size(); i++) {
            CompoundTag cooldownEntry = cooldownNbtList.getCompound(i);
            int remainingTicks = cooldownEntry.getInt("cooldown");

            if (remainingTicks > 0) {
                int newTicks = Math.max(0, remainingTicks - COOLDOWN_PER_SECOND);
                cooldownEntry.putInt("cooldown", newTicks);
                abilityActivated = true;
            }
            newCooldownNbtList.add(cooldownEntry);
        }

        if (abilityActivated) {
            playerCooldowns.loadNBTData(newCooldownNbtList);
            ringCooldowns.put(player.getUUID(), (long) player.tickCount);
        }
    }

    private static boolean hasCooldownRing(Player player) {
        return player.getInventory().items.stream()
                .anyMatch(stack -> stack.is(ModItems.COOLDOWN_RING.get()));
    }
}
