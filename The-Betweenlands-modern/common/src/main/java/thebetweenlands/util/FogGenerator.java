package thebetweenlands.util;

import net.minecraft.world.level.levelgen.LegacyRandomSource;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.levelgen.synth.SimplexNoise;

public class FogGenerator {
	private int lastCX, lastCZ;
	private SimplexNoise[] fogNoiseGen;
	private double[] fogChunkNoise = new double[256];
	private double scaleX;
	private double scaleZ;
	private double octaveScale;
	private long seed;

	public FogGenerator(int octaves, double scaleX, double scaleZ, double octaveScale, long seed) {
		this.seed = seed;
		LegacyRandomSource rnd = new LegacyRandomSource(seed);
        fogNoiseGen = new SimplexNoise[octaves];
        for (int i = 0; i < octaves; i++) fogNoiseGen[i] = new SimplexNoise(rnd);
		this.scaleX = scaleX;
		this.scaleZ = scaleZ;
		this.octaveScale = octaveScale;
	}

	public FogGenerator(long seed) {
		this(4, 0.003D, 0.003D, 0.003D, seed);
	}

	public long getSeed() {
		return this.seed;
	}

	/**
	 * Returns the fog range based on the player position.
	 * @return
	 */
	public float[] getFogRange(float min, float max) {
		if(Minecraft.getInstance().player == null)
			return new float[]{min, max};
		double x = Minecraft.getInstance().player.getX();
		double z = Minecraft.getInstance().player.getZ();
		int cx = (int)((x - ((int)(Math.floor(x)) & 15)) / 16) - 1;
		int cz = (int)((z - ((int)(Math.floor(z)) & 15)) / 16);
		if(this.fogChunkNoise == null || this.lastCX != cx || this.lastCZ != cz) {
			this.lastCX = cx;
			this.lastCZ = cz;
			java.util.Arrays.fill(fogChunkNoise, 0);
            double frequency = 1, amplitude = 1;
            for (SimplexNoise octave : fogNoiseGen) {
                for (int i = 0; i < 256; i++) {
                    double ox = (cx * 16 + i % 16) * scaleX * frequency * amplitude + octave.xo;
                    double oz = (cz * 16 + i / 16) * scaleZ * frequency * amplitude + octave.yo;
                    fogChunkNoise[i] += octave.getValue(ox, oz) * 0.55 / amplitude;
                }
                frequency *= octaveScale;
                amplitude *= 0.5;
            }
		}
		int ix = (int)(Math.floor(x)) & 15;
		int iz = (int)(Math.floor(z)) & 15;

		double noise = (Math.abs(this.fogChunkNoise[iz * 16 + ix]));

		float diff = max - min;

		float newMax = (float) Math.max(min, min + diff * (1.0F - noise));

		diff = (newMax - min) / 2.0F;

		float newMin = (float) (noise < 0.75F ? min + diff / 2.0F : (min + diff / 2.0F * (1.0F - (noise - 0.75F) * 2.0F)));

		return new float[]{newMin, newMax};
	}
}
