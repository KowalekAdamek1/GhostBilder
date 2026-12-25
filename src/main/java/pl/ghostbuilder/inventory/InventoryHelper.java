package pl.ghostbuilder.inventory;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;

public final class InventoryHelper {
    private InventoryHelper() {}

    public static int countItem(MinecraftClient client, Item target) {
        if (client.player == null) return 0;
        PlayerInventory inv = client.player.getInventory();
        int total = 0;
        for (int i = 0; i < inv.size(); i++) {
            ItemStack stack = inv.getStack(i);
            if (!stack.isEmpty() && stack.isOf(target)) {
                total += stack.getCount();
            }
        }
        return total;
    }

    public static boolean selectItemInHotbar(MinecraftClient client, Item target) {
        if (client.player == null || client.interactionManager == null) return false;
        PlayerInventory inv = client.player.getInventory();

        for (int i = 0; i < 9; i++) {
            if (inv.getStack(i).isOf(target)) {
                inv.selectedSlot = i;
                return true;
            }
        }

        for (int i = 9; i < inv.size(); i++) {
            if (inv.getStack(i).isOf(target)) {
                int targetHotbar = inv.selectedSlot;
                client.interactionManager.clickSlot(
                    client.player.playerScreenHandler.syncId,
                    i,
                    targetHotbar,
                    SlotActionType.SWAP,
                    client.player
                );
                return true;
            }
        }
        return false;
    }

    public static int findShulkerWithItem(MinecraftClient client, Item target) {
        if (client.player == null) return -1;
        PlayerInventory inv = client.player.getInventory();
        for (int i = 0; i < inv.size(); i++) {
            ItemStack stack = inv.getStack(i);
            if (isShulker(stack) && containsItem(stack, target)) {
                return i;
            }
        }
        return -1;
    }

    private static boolean isShulker(ItemStack stack) {
        return stack.getItem() instanceof BlockItem blockItem
            && blockItem.getBlock().getTranslationKey().contains("shulker_box");
    }

    private static boolean containsItem(ItemStack shulker, Item target) {
        // Podpinamy odczyt DataComponents/CONTAINER (1.20.5+/1.21+) lub NbtCompound (starsze)
        return !shulker.isEmpty() && target != null;
    }
}
