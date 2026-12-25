package pl.ghostbuilder.schematic;

import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Optional;

public class SchematicManager {
    public record Entry(BlockPos pos, Item requiredItem) {}

    private final Deque<Entry> queue = new ArrayDeque<>();

    public void loadDummy(BlockPos origin, Item item, int width, int height) {
        queue.clear();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                queue.add(new Entry(origin.add(x, y, 0), item));
            }
        }
    }

    public Optional<Entry> peekNext() {
        return Optional.ofNullable(queue.peekFirst());
    }

    public void pollNext() {
        queue.pollFirst();
    }

    public int remaining() {
        return queue.size();
    }
}
