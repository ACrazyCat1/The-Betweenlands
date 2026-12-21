package thebetweenlands.client.render.fog;

import java.util.Arrays;

import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.synth.SimplexNoise;

final class FogGenerator {
    private static final int REGION_SIZE = 16;
    private static final double SCALE = 0.003D;

    private final SimplexNoise[] octaves = new SimplexNoise[4];
    private final double[] noise = new double[REGION_SIZE * REGION_SIZE];
    private int lastRegionX;
    private int lastRegionZ;

    FogGenerator(long seed) {
        RandomSource random = RandomSource.create(seed);
        for (int octave = 0; octave < octaves.length; octave++) {
            octaves[octave] = new SimplexNoise(random);
        }
    }

    Range sample(double x, double z, float min, float max) {
        int localX = (int) Math.floor(x) & (REGION_SIZE - 1);
        int localZ = (int) Math.floor(z) & (REGION_SIZE - 1);
        // Keep the legacy truncation and X-region offset.
        int regionX = (int) ((x - localX) / REGION_SIZE) - 1;
        int regionZ = (int) ((z - localZ) / REGION_SIZE);
        if (regionX != lastRegionX || regionZ != lastRegionZ) {
            lastRegionX = regionX;
            lastRegionZ = regionZ;
            fillRegion(regionX * REGION_SIZE, regionZ * REGION_SIZE);
        }

        double magnitude = Math.abs(noise[localZ * REGION_SIZE + localX]);
        float end = (float) Math.max(min, min + (max - min) * (1.0F - magnitude));
        float halfRange = (end - min) / 2.0F;
        float start = (float) (magnitude < 0.75F ? min + halfRange / 2.0F
                : min + halfRange / 2.0F * (1.0F - (magnitude - 0.75F) * 2.0F));
        return new Range(start, end);
    }

    private void fillRegion(int regionX, int regionZ) {
        double frequency = 1.0D;
        double octaveAmplitude = 1.0D;
        Arrays.fill(noise, 0.0D);
        for (SimplexNoise octave : octaves) {
            double scale = SCALE * frequency * octaveAmplitude;
            double amplitude = 0.55D / octaveAmplitude;
            for (int z = 0; z < REGION_SIZE; z++) {
                double sampleZ = (regionZ + (double) z) * scale + octave.yo;
                for (int x = 0; x < REGION_SIZE; x++) {
                    double sampleX = (regionX + (double) x) * scale + octave.xo;
                    noise[z * REGION_SIZE + x] += octave.getValue(sampleX, sampleZ) * amplitude;
                }
            }
            frequency *= SCALE;
            octaveAmplitude *= 0.5D;
        }
    }

    record Range(float start, float end) {
    }
}
