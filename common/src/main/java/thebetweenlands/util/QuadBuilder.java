package thebetweenlands.util;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import org.jetbrains.annotations.Nullable;

import com.google.common.collect.ImmutableList;

import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Transformation;
import org.joml.Vector3f;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

public class QuadBuilder {
	static class Vertex {
		public final Vec3 pos;
		public final float u;
		public final float v;
		public final TextureAtlasSprite sprite;
		public final boolean switchUV;
		public final Transformation transformation;
		public final float[] color;
		public final Vec3 normal;
		public final int blockLight, skyLight;
		public final int tintIndex;
		public final Direction cullFace, orientation;
		public final boolean diffuse;

		private Vertex(Vec3 pos, float u, float v, TextureAtlasSprite sprite, boolean switchUV, Transformation transformation,
				float[] color, Vec3 normal, int blockLight, int skyLight, int tintIndex, Direction cullFace, Direction orientation, boolean diffuse) {
			this.pos = pos;
			this.u = u;
			this.v = v;
			this.sprite = sprite;
			this.switchUV = switchUV;
			this.transformation = transformation;
			this.color = color;
			this.normal = normal;
			this.blockLight = blockLight;
			this.skyLight = skyLight;
			this.tintIndex = tintIndex;
			this.cullFace = cullFace;
			this.orientation = orientation;
			this.diffuse = diffuse;
		}
	}

	public final VertexFormat format;
	private TextureAtlasSprite sprite;
	private boolean switchUV = false;
	private Transformation transformation;
	private float[] color = new float[]{1f, 1f, 1f, 1f};
	private Vec3 normal;
	private int tintIndex = -1;
	private Direction cullFace, orientation;
	private boolean diffuseLighting = true;

	private final List<Vertex> vertices;

	private int blockLight = -1, skyLight = -1;

	public QuadBuilder(VertexFormat format) {
		this(50, format);
	}

	public QuadBuilder(int vertices, VertexFormat format) {
		this.vertices = new ArrayList<Vertex>(vertices);
		this.format = format;
	}

	/**
	 * Sets the quad's cull face
	 * @return
	 */
	public QuadBuilder setCullFace(@Nullable Direction cullFace) {
		this.cullFace = cullFace;
		return this;
	}

	/**
	 * Sets the quad's orientation. If null, the orientation that matches the normal
	 * the most is used.
	 * @param orientation
	 * @return
	 */
	public QuadBuilder setOrientation(@Nullable Direction orientation) {
		this.orientation = orientation;
		return this;
	}

	/**
	 * Sets whether the quad should use diffuse lighting
	 * @param diffuseLighting
	 * @return
	 */
	public QuadBuilder setDiffuseLighting(boolean diffuseLighting) {
		this.diffuseLighting = diffuseLighting;
		return this;
	}

	/**
	 * Sets the tint index
	 * @param index
	 * @return
	 */
	public QuadBuilder setTintIndex(int index) {
		this.tintIndex = index;
		return this;
	}

	/**
	 * Sets the lightmap values
	 * @param blockLight
	 * @param skyLight
	 * @return
	 */
	public QuadBuilder setLightmap(int blockLight, int skyLight) {
		this.blockLight = blockLight;
		this.skyLight = skyLight;
		return this;
	}

	/**
	 * Removes the lightmap values and uses the default ones
	 * @return
	 */
	public QuadBuilder removeLightmap() {
		this.blockLight = -1;
		this.skyLight = -1;
		return this;
	}

	/**
	 * Sets the normal.
	 * Set to null for cross product normal.
	 * @param normal
	 * @return
	 */
	public QuadBuilder setNormal(Vec3 normal) {
		this.normal = normal;
		return this;
	}

	/**
	 * Returns the normal
	 * @return
	 */
	public Vec3 getNormal() {
		return this.normal;
	}

	/**
	 * Sets the color
	 * @param r
	 * @param g
	 * @param b
	 * @param a
	 * @return
	 */
	public QuadBuilder setColor(float r, float g, float b, float a) {
		this.color = new float[4];
		this.color[0] = r;
		this.color[1] = g;
		this.color[2] = b;
		this.color[3] = a;
		return this;
	}

	/**
	 * Returns the current color
	 * @return
	 */
	public float[] getColor() {
		return this.color;
	}

	/**
	 * Sets the transformation
	 * @param transformation
	 * @return
	 */
	public QuadBuilder setTransformation(Transformation transformation) {
		this.transformation = transformation;
		return this;
	}

	/**
	 * Returns the current transformation
	 * @return
	 */
	public Transformation getTransformation() {
		return this.transformation;
	}

	/**
	 * Sets the sprite
	 * @param sprite
	 * @return
	 */
	public QuadBuilder setSprite(TextureAtlasSprite sprite) {
		this.sprite = sprite;
		return this;
	}

	/**
	 * Returns the current sprite
	 * @return
	 */
	public TextureAtlasSprite getSprite() {
		return this.sprite;
	}

	/**
	 * Sets whether the UV coordinates should be switched (U -> V, V -> U)
	 * @return
	 */
	public QuadBuilder setSwitchUV(boolean switchUV) {
		this.switchUV = switchUV;
		return this;
	}

	/**
	 * Returns whether the UV coordinates are currently switched
	 * @return
	 */
	public boolean getSwitchUV() {
		return this.switchUV;
	}

	/**
	 * Adds a vertex with UV coordinates
	 * @param x
	 * @param y
	 * @param z
	 * @param u
	 * @param v
	 * @return
	 */
	public QuadBuilder addVertex(double x, double y, double z, float u, float v) {
		return this.addVertex(new Vec3(x, y, z), u, v);
	}

	/**
	 * Adds a vertex
	 * @param x
	 * @param y
	 * @param z
	 * @return
	 */
	public QuadBuilder addVertex(double x, double y, double z) {
		return this.addVertex(new Vec3(x, y, z));
	}

	/**
	 * Adds a vertex with UV coordinates
	 * @param pos
	 * @param u
	 * @param v
	 * @return
	 */
	public QuadBuilder addVertex(Vec3 pos, float u, float v) {
		this.vertices.add(new Vertex(pos, u, v, this.sprite, this.switchUV, this.transformation, this.color, this.normal, this.blockLight, this.skyLight, this.tintIndex, this.cullFace, this.orientation, this.diffuseLighting));
		return this;
	}

	/**
	 * Adds a vertex
	 * @param pos
	 * @return
	 */
	public QuadBuilder addVertex(Vec3 pos) {
		this.vertices.add(new Vertex(pos, 0.0F, 0.0F, this.sprite, this.switchUV, this.transformation, this.color, this.normal, this.blockLight, this.skyLight, this.tintIndex, this.cullFace, this.orientation, this.diffuseLighting));
		return this;
	}

	/**
	 * Adds a vertex and infers the UV coordinates from the vertex index
	 * @param x
	 * @param y
	 * @param z
	 * @return
	 */
	public QuadBuilder addVertexInferUV(double x, double y, double z) {
		return this.addVertexInferUV(new Vec3(x, y, z));
	}

	/**
	 * Adds a vertex and infers the UV coordinates from the vertex index
	 * @param pos
	 * @return
	 */
	public QuadBuilder addVertexInferUV(Vec3 pos) {
		int relIndex = this.vertices.size() % 4;
		float u = 0.0F;
		float v = 0.0F;
		switch(relIndex) {
		default:
		case 0:
			break;
		case 1:
			v = 16.0F;
			break;
		case 2:
			u = 16.0F;
			v = 16.0F;
			break;
		case 3:
			u = 16.0F;
			break;
		}
		this.vertices.add(new Vertex(pos, u, v, this.sprite, this.switchUV, this.transformation, this.color, this.normal, this.blockLight, this.skyLight, this.tintIndex, this.cullFace, this.orientation, this.diffuseLighting));
		return this;
	}

	public static final class Quads {
		public final Map<Direction, ImmutableList<BakedQuad>> culledQuads;
		public final ImmutableList<BakedQuad> nonCulledQuads;

		private Quads(Map<Direction, ImmutableList<BakedQuad>> culledQuads, ImmutableList<BakedQuad> nonCulledQuads) {
			this.culledQuads = culledQuads;
			this.nonCulledQuads = nonCulledQuads;
		}
	}

	/**
	 * Builds the quads
	 * @param builderConsumer Called whenever a quad is baked
	 * @return
	 */
	public Quads build(@Nullable Consumer<BakedQuad> builderConsumer) {
		if(this.vertices.size() % 4 != 0)
			throw new RuntimeException("Invalid number of vertices");

		ImmutableList.Builder<BakedQuad> nonCulledBuilder = ImmutableList.builder();
		Map<Direction, ImmutableList.Builder<BakedQuad>> builders = new EnumMap<>(Direction.class);
		Map<Direction, ImmutableList<BakedQuad>> quads = new EnumMap<>(Direction.class);

		for(Direction face : Direction.values()) {
			builders.put(face, ImmutableList.<BakedQuad>builder());
		}

		for(int i = 0; i < this.vertices.size(); i += 4) {
			Vertex vert1 = this.vertices.get(i);
			Vertex vert2 = this.vertices.get(i + 1);
			Vertex vert3 = this.vertices.get(i + 2);
			Vertex vert4 = this.vertices.get(i + 3);
			BakedQuad quad = this.createQuad(this.format, vert1, vert2, vert3, vert4, builderConsumer);
			if(vert4.cullFace == null) {
				nonCulledBuilder.add(quad);
			} else {
				builders.get(quad.getDirection()).add(quad);
			}
		}
		this.vertices.clear();

		for(Direction face : Direction.values()) {
			quads.put(face, builders.get(face).build());
		}

		return new Quads(quads, nonCulledBuilder.build());
	}

	/**
	 * Builds the quads
	 * @return
	 */
	public Quads build() {
		return this.build(null);
	}

	private static void putVertex(int[] data, int offset, Vec3 faceNormal, Vertex vert) {
        Vector3f pos = vert.pos.toVector3f();
        Vector3f normal = (vert.normal == null ? faceNormal : vert.normal).toVector3f();
        if (vert.transformation != null) {
            var matrix = vert.transformation.getMatrix();
            matrix.transformPosition(pos);
            matrix.normal(new org.joml.Matrix3f()).transform(normal);
            if (normal.lengthSquared() > 0) normal.normalize();
        }
        data[offset] = Float.floatToRawIntBits(pos.x);
        data[offset + 1] = Float.floatToRawIntBits(pos.y);
        data[offset + 2] = Float.floatToRawIntBits(pos.z);
        for (int i = 0; i < 4; i++)
            data[offset + 3] |= (Math.round(vert.color[i] * 255) & 255) << (8 * i);
        float u = vert.u, v = vert.v;
        if (vert.sprite != null) {
            u = vert.sprite.getU((vert.switchUV ? vert.v : vert.u) / 16);
            v = vert.sprite.getV((vert.switchUV ? vert.u : vert.v) / 16);
        }
        data[offset + 4] = Float.floatToRawIntBits(u);
        data[offset + 5] = Float.floatToRawIntBits(v);
        if (vert.blockLight >= 0 && vert.skyLight >= 0)
            data[offset + 6] = net.minecraft.client.renderer.LightTexture.pack(vert.blockLight, vert.skyLight);
        data[offset + 7] = ((int)(normal.x * 127) & 255) | (((int)(normal.y * 127) & 255) << 8)
                | (((int)(normal.z * 127) & 255) << 16);
    }

    private BakedQuad createQuad(VertexFormat format, Vertex vert1, Vertex vert2, Vertex vert3, Vertex vert4, @Nullable Consumer<BakedQuad> quadConsumer) {
		Vec3 quadNormal = vert4.normal;
		if(quadNormal == null) {
			//Find 3 vertices that aren't at the exact same position to calculate the quad normal
			Vec3[] verts = new Vec3[] {vert1.pos, vert2.pos, vert3.pos, vert4.pos};
			for(int i = 0; i < 4; i++) {
				Vec3 prev = verts[i];
				Vec3 corner = verts[(i + 1) % 4];
				Vec3 next = verts[(i + 2) % 4];
				if(!corner.equals(next) && !corner.equals(prev)) {
					quadNormal = prev.subtract(corner).cross(next.subtract(corner)).scale(-1).normalize();
					break;
				}
			}
			if(quadNormal == null) {
				//What a bizarre quad we have here
				quadNormal = new Vec3(0, 0, 0);
			}
		}
		int[] data = new int[32];
        putVertex(data, 0, quadNormal, vert1);
        putVertex(data, 8, quadNormal, vert2);
        putVertex(data, 16, quadNormal, vert3);
        putVertex(data, 24, quadNormal, vert4);
        Direction face = vert4.orientation != null ? vert4.orientation
                : Direction.getNearest(quadNormal.x, quadNormal.y, quadNormal.z);
        BakedQuad quad = new BakedQuad(data, vert4.tintIndex, face, vert4.sprite, vert4.diffuse);
        if (quadConsumer != null) quadConsumer.accept(quad);
        return quad;
    }
}
