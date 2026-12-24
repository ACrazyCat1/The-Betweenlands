package thebetweenlands.worldgen;
import static net.minecraft.util.LinearCongruentialGenerator.next;

// Seed progression used by the 1.12 GenLayer chain. Each tile gets its own chain.
abstract class GenLayer {
    protected GenLayer parent;
    private final long base;
    private long world, cell;

    GenLayer(long salt) {
        base = mix(salt, salt);
    }

    private static long mix(long value, long salt) {
        return next(next(next(value, salt), salt), salt);
    }

    void initWorldGenSeed(long seed) {
        if (parent != null) parent.initWorldGenSeed(seed);
        world = mix(seed, base);
    }

    void initChunkSeed(long x, long z) {
        cell = next(next(next(next(world, x), z), x), z);
    }

    int nextInt(int bound) {
        int result = Math.floorMod(cell >> 24, bound);
        cell = next(cell, world);
        return result;
    }

    int selectRandom(int a, int b) {
        return nextInt(2) == 0 ? a : b;
    }

    int selectModeOrRandom(int a, int b, int c, int d) {
        if (b == c && c == d) return b;
        if (a == b && (a == c || a == d || c != d)) return a;
        if (a == c && (a == d || b != d)) return a;
        if (a == d && b != c) return a;
        if (b == c && a != d || b == d && a != c) return b;
        if (c == d && a != b) return c;
        return switch (nextInt(4)) {
            case 0 -> a;
            case 1 -> b;
            case 2 -> c;
            default -> d;
        };
    }

    abstract int[] getInts(int x, int z, int width, int height);
}
