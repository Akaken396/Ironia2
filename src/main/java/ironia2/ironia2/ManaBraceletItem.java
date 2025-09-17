package ironia2.ironia2;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ManaBraceletItem extends Item {
    public ManaBraceletItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pUsedHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pUsedHand);

        if (pLevel.isClientSide) {
            return InteractionResultHolder.pass(itemstack);
        }

        if (pPlayer.isShiftKeyDown()) {
            boolean isOn = itemstack.getOrCreateTag().getBoolean("isOn");
            itemstack.getOrCreateTag().putBoolean("isOn", !isOn);

            if (!isOn) {
                pPlayer.sendSystemMessage(Component.translatable("item.ironia2.mana_bracelet.on"));
            } else {
                pPlayer.sendSystemMessage(Component.translatable("item.ironia2.mana_bracelet.off"));
            }
            return InteractionResultHolder.success(itemstack);
        }

        return InteractionResultHolder.pass(itemstack);
    }
}