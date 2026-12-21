package thebetweenlands.client;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.GraphicsStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;
import thebetweenlands.common.block.plant.ConnectedBushBlock;

public final class ConnectedBushGeometry {
    private static final Direction[] AXES = {
        Direction.WEST, Direction.EAST, Direction.DOWN, Direction.UP, Direction.NORTH, Direction.SOUTH
    };
    private static final int VERTEX_STRIDE = DefaultVertexFormat.BLOCK.getVertexSize() / Integer.BYTES;
    private final TextureAtlasSprite foliage;
    private final TextureAtlasSprite twigs;
    private final int tint;
    private final List<List<BakedQuad>> shapes;
    private final List<BakedQuad> overlays;

    public ConnectedBushGeometry(TextureAtlasSprite foliage, TextureAtlasSprite twigs, boolean tinted) {
        this.foliage = foliage;
        this.twigs = twigs;
        tint = tinted ? 0 : -1;
        List<List<BakedQuad>> boxes = new ArrayList<>(64);
        for (int mask = 0; mask < 64; mask++) {
            boxes.add(outside(mask));
        }
        shapes = List.copyOf(boxes);
        overlays = overlays();
    }

    public List<BakedQuad> quads(BlockState state, RandomSource random) {
        int mask = 0;
        if (state != null && state.getBlock() instanceof ConnectedBushBlock) {
            for (int i = 0; i < AXES.length; i++) {
                if (state.getValue(ConnectedBushBlock.CONNECTIONS.get(AXES[i]))) {
                    mask |= 1 << i;
                }
            }
        }
        List<BakedQuad> base = shapes.get(mask);
        if (Minecraft.getInstance().options.graphicsMode().get() == GraphicsStatus.FAST) {
            return base;
        }
        List<BakedQuad> quads = new ArrayList<>(base.size() + overlays.size() + 10);
        quads.addAll(base);
        quads.addAll(overlays);
        addTwigs(quads, state == null ? RandomSource.create(0) : random);
        return quads;
    }

    private List<BakedQuad> outside(int mask) {
        double west = offset(mask, 0, -0.25);
        double east = offset(mask, 1, 0.25);
        double down = offset(mask, 2, -0.25);
        double up = offset(mask, 3, 0.25);
        double north = offset(mask, 4, -0.25);
        double south = offset(mask, 5, 0.25);
        List<BakedQuad> result = new ArrayList<>(26);
        // Right Side
        leaves(result, 0, 0.25 + down, 0.75 + south,
                0, 0.75 + up, 0.75 + south,
                0, 0.75 + up, 0.25 + north,
                0, 0.25 + down, 0.25 + north);
        // Right-Top Side
        leaves(result, 0, 0.75, 0.75 + south,
                0.25, 1, 0.75 + south,
                0.25, 1, 0.25 + north,
                0, 0.75, 0.25 + north);
        // Right-Bottom Side
        leaves(result, 0.25, 0.0, 0.75 + south,
                0.0, 0.25, 0.75 + south,
                0.0, 0.25, 0.25 + north,
                0.25, 0.0, 0.25 + north);
        // Left Side
        leaves(result, 1, 0.25 + down, 0.25 + north,
                1, 0.75 + up, 0.25 + north,
                1, 0.75 + up, 0.75 + south,
                1, 0.25 + down, 0.75 + south);
        // Left-Top Side
        leaves(result, 0.75, 1, 0.75 + south,
                1, 0.75, 0.75 + south,
                1, 0.75, 0.25 + north,
                0.75, 1, 0.25 + north);
        // Left-Bottom Side
        leaves(result, 1, 0.25, 0.75 + south,
                0.75, 0.0, 0.75 + south,
                0.75, 0.0, 0.25 + north,
                1, 0.25, 0.25 + north);
        // Front Side
        leaves(result, 0.25 + west, 0.25 + down, 0,
                0.25 + west, 0.75 + up, 0,
                0.75 + east, 0.75 + up, 0,
                0.75 + east, 0.25 + down, 0);
        // Front-Right Side
        leaves(result, 0.0, 0.25 + down, 0.25,
                0.0, 0.75 + up, 0.25,
                0.25, 0.75 + up, 0,
                0.25, 0.25 + down, 0);
        // Front-Left Side
        leaves(result, 0.75, 0.25 + down, 0.0,
                0.75, 0.75 + up, 0.0,
                1, 0.75 + up, 0.25,
                1, 0.25 + down, 0.25);
        // Front-Top Side
        leaves(result, 0.25 + west, 0.75, 0,
                0.25 + west, 1, 0.25,
                0.75 + east, 1, 0.25,
                0.75 + east, 0.75, 0);
        // Front-Bottom Side
        leaves(result, 0.25 + west, 0.0, 0.25,
                0.25 + west, 0.25, 0.0,
                0.75 + east, 0.25, 0.0,
                0.75 + east, 0.0, 0.25);
        // Back Side
        leaves(result, 0.75 + east, 0.25 + down, 1,
                0.75 + east, 0.75 + up, 1,
                0.25 + west, 0.75 + up, 1,
                0.25 + west, 0.25 + down, 1);
        // Back-Top Side
        leaves(result, 0.25 + west, 0.75, 1,
                0.75 + east, 0.75, 1,
                0.75 + east, 1, 0.75,
                0.25 + west, 1, 0.75);
        // Back-Left Side
        leaves(result, 1, 0.25 + down, 0.75,
                1, 0.75 + up, 0.75,
                0.75, 0.75 + up, 1,
                0.75, 0.25 + down, 1);
        // Back-Right Side
        leaves(result, 0.25, 0.25 + down, 1,
                0.25, 0.75 + up, 1,
                0, 0.75 + up, 0.75,
                0, 0.25 + down, 0.75);
        // Back-Bottom Side
        leaves(result, 0.25 + west, 0, 0.75,
                0.75 + east, 0, 0.75,
                0.75 + east, 0.25, 1,
                0.25 + west, 0.25, 1);
        // Top Side
        leaves(result, 0.25 + west, 1, 0.75 + south,
                0.75 + east, 1, 0.75 + south,
                0.75 + east, 1, 0.25 + north,
                0.25 + west, 1, 0.25 + north);
        // Bottom Side
        leaves(result, 0.75 + east, 0.0, 0.75 + south,
                0.25 + west, 0.0, 0.75 + south,
                0.25 + west, 0.0, 0.25 + north,
                0.75 + east, 0.0, 0.25 + north);
        // Corners
        leaves(result, 1, 0.25, 0.25,
                0.75, 0.0, 0.25,
                0.75, 0.25, 0.0,
                0.75, 0.25, 0.0);
        leaves(result, 0.75, 0.25, 1,
                0.75, 0.0, 0.75,
                1, 0.25, 0.75,
                1, 0.25, 0.75);
        leaves(result, 0.75, 1, 0.75,
                0.75, 0.75, 1,
                1, 0.75, 0.75,
                1, 0.75, 0.75);
        leaves(result, 0.75, 0.75, 0,
                0.75, 1, 0.25,
                1, 0.75, 0.25,
                0.75, 0.75, 0);
        leaves(result, 0.0, 0.25, 0.25,
                0.25, 0.25, 0.0,
                0.25, 0.0, 0.25,
                0.25, 0.0, 0.25);
        leaves(result, 0.25, 1, 0.75,
                0.0, 0.75, 0.75,
                0.25, 0.75, 1,
                0.25, 0.75, 1);
        leaves(result, 0.25, 0.25, 1,
                0.0, 0.25, 0.75,
                0.25, 0.0, 0.75,
                0.25, 0.0, 0.75);
        leaves(result, 0.25, 1, 0.25,
                0.25, 0.75, 0.0,
                0.0, 0.75, 0.25,
                0.0, 0.75, 0.25);
        return List.copyOf(result);
    }

    private static double offset(int mask, int index, double extension) {
        return (mask & 1 << index) != 0 ? extension : 0;
    }

    private List<BakedQuad> overlays() {
        List<BakedQuad> result = new ArrayList<>(6);
        overlay(result, 0.1, 0.5, -0.1,
                0.5, 1.1, 0.5,
                0.9, 0.5, 1.1,
                0.5, -0.1, 0.5);
        overlay(result, 0.9, 0.5, 1.1,
                0.5, 1.1, 0.5,
                0.1, 0.5, -0.1,
                0.5, -0.1, 0.5);
        overlay(result, 0.1, 0.5, 0.7,
                0.5, 1.1, 0.5,
                0.9, 0.5, 0.3,
                0.5, -0.1, 0.5);
        overlay(result, 0.9, 0.5, 0.3,
                0.3, 1.1, 0.5,
                0.1, 0.5, 0.7,
                0.5, -0.1, 0.5);
        overlay(result, 0.3, 0.5, 1.1,
                0.5, 1.1, 0.5,
                0.9, 0.5, -0.1,
                0.5, -0.1, 0.5);
        overlay(result, 0.9, 0.5, -0.1,
                0.5, 1.1, 0.5,
                0.3, 0.5, 1.1,
                0.5, -0.1, 0.5);
        return List.copyOf(result);
    }

    private void leaves(List<BakedQuad> result, double ax, double ay, double az, double bx, double by, double bz,
                        double cx, double cy, double cz, double dx, double dy, double dz) {
        result.add(quad(foliage, tint, point(ax, ay, az), point(bx, by, bz), point(cx, cy, cz), point(dx, dy, dz), true));
    }

    private void overlay(List<BakedQuad> result, double ax, double ay, double az, double bx, double by, double bz,
                         double cx, double cy, double cz, double dx, double dy, double dz) {
        result.add(quad(foliage, tint, point(ax, ay, az), point(bx, by, bz), point(cx, cy, cz), point(dx, dy, dz), false));
    }

    private void addTwigs(List<BakedQuad> result, RandomSource random) {
        for (int i = 0; i < 5; i++) {
            double rotation = Math.PI * 2.0F / 5.0F * i;
            float x = (random.nextFloat() * 2 - 1) * 0.4F + 0.5F;
            float y = (random.nextFloat() * 2 - 1) * 0.4F;
            float z = (random.nextFloat() * 2 - 1) * 0.4F + 0.5F;
            Vector3f first = twigPoint(x, 0.8 + y, z, rotation);
            Vector3f second = twigPoint(x, 0.8 + y, z, rotation + Math.PI / 2);
            Vector3f third = twigPoint(x, 0.2 + y, z, rotation + Math.PI);
            Vector3f fourth = twigPoint(x, 0.2 + y, z, rotation + Math.PI + Math.PI / 2);
            result.add(quad(twigs, -1, first, second, third, fourth, false));
            result.add(quad(twigs, -1, first, fourth, third, second, true));
        }
    }

    private static Vector3f twigPoint(float x, double y, float z, double angle) {
        return point(x + Math.sin(angle) * 0.4F, y, z + Math.cos(angle) * 0.4F);
    }

    private static Vector3f point(double x, double y, double z) {
        return new Vector3f((float) x, (float) y, (float) z);
    }

    private static BakedQuad quad(TextureAtlasSprite sprite, int tint, Vector3f first, Vector3f second,
                                  Vector3f third, Vector3f fourth, boolean verticalUv) {
        Vector3f normal = second.sub(first, new Vector3f()).cross(third.sub(first, new Vector3f())).normalize();
        int packedNormal = ((byte) (normal.x * 127) & 255) | (((byte) (normal.y * 127) & 255) << 8)
                | (((byte) (normal.z * 127) & 255) << 16);
        int[] vertices = new int[4 * VERTEX_STRIDE];
        putVertex(vertices, 0, first, sprite.getU0(), sprite.getV0(), packedNormal);
        putVertex(vertices, 1, second, verticalUv ? sprite.getU0() : sprite.getU1(),
                verticalUv ? sprite.getV1() : sprite.getV0(), packedNormal);
        putVertex(vertices, 2, third, sprite.getU1(), sprite.getV1(), packedNormal);
        putVertex(vertices, 3, fourth, verticalUv ? sprite.getU1() : sprite.getU0(),
                verticalUv ? sprite.getV0() : sprite.getV1(), packedNormal);
        return new BakedQuad(vertices, tint, FaceBakery.calculateFacing(vertices), sprite, true);
    }

    private static void putVertex(int[] vertices, int index, Vector3f vertex, float u, float v, int normal) {
        int start = index * VERTEX_STRIDE;
        vertices[start] = Float.floatToRawIntBits(vertex.x);
        vertices[start + 1] = Float.floatToRawIntBits(vertex.y);
        vertices[start + 2] = Float.floatToRawIntBits(vertex.z);
        vertices[start + 3] = -1;
        vertices[start + 4] = Float.floatToRawIntBits(u);
        vertices[start + 5] = Float.floatToRawIntBits(v);
        vertices[start + 7] = normal;
    }
}
