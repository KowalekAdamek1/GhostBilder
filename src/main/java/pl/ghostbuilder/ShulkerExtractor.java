package pl.ghostbuilder;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.item.Item;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import pl.ghostbuilder.inventory.InventoryHelper;

public class ShulkerExtractor {
    private enum State { IDLE, WAITING_OPEN, EXTRACTING, VERIFYING }

    private State state = State.IDLE;
    private Item wantedItem;
    private int countBefore;
    private int ticksWaited;
    private int retriesLeft;

    public boolean isBusy() {
        return state != State.IDLE;
    }

    public void start(MinecraftClient client, Item item, int retries) {
        this.wantedItem = item;
        this.countBefore = InventoryHelper.countItem(client, item);
        this.retriesLeft = retries;
        this.ticksWaited = 0;
        this.state = State.EXTRACTING;
    }

    public void tick(MinecraftClient client, int verifyTicks, boolean pauseOnFail, Runnable onBotStop) {
        if (state == State.IDLE || client.player == null || client.interactionManager == null) return;

        switch (state) {
            case EXTRACTING -> {
                if (client.player.currentScreenHandler instanceof ShulkerBoxScreenHandler handler) {
                    int containerSlots = handler.slots.size() - 36;
                    for (int i = 0; i < containerSlots; i++) {
                        if (handler.getSlot(i).getStack().isOf(wantedItem)) {
                            client.interactionManager.clickSlot(
                                handler.syncId, i, 0, SlotActionType.QUICK_MOVE, client.player
                            );
                            break;
                        }
                    }
                    ticksWaited = 0;
                    state = State.VERIFYING;
                } else {
                    ticksWaited++;
                    if (ticksWaited > 40) {
                        failOrRetry(client, verifyTicks, pauseOnFail, onBotStop);
                    }
                }
            }
            case VERIFYING -> {
                ticksWaited++;
                int now = InventoryHelper.countItem(client, wantedItem);
                if (now > countBefore) {
                    client.player.closeHandledScreen();
                    reset();
                } else if (ticksWaited >= verifyTicks) {
                    failOrRetry(client, verifyTicks, pauseOnFail, onBotStop);
                }
            }
            default -> {}
        }
    }

    private void failOrRetry(MinecraftClient client, int verifyTicks, boolean pauseOnFail, Runnable onBotStop) {
        if (retriesLeft > 0) {
            retriesLeft--;
            ticksWaited = 0;
            state = State.EXTRACTING;
            return;
        }
        reset();
        if (onBotStop != null) onBotStop.run();
        if (pauseOnFail && client.currentScreen == null) {
            client.setScreen(new GameMenuScreen(true));
        }
    }

    private void reset() {
        state = State.IDLE;
        wantedItem = null;
        ticksWaited = 0;
    }
}
