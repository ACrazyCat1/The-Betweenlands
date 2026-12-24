package thebetweenlands.util;

import java.io.File;
import java.io.IOException;
import java.util.List;

import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import com.mojang.blaze3d.pipeline.RenderTarget;

public class RenderUtils {
	private static int frameCounter = 0;
	private static int renderTickCounter = 0;

	public static int getRenderTickCounter() {
		return renderTickCounter;
	}

	public static int getFrameCounter() {
		return frameCounter;
	}

	public static void onRenderTick() {
		frameCounter++;
	}

	public static void onClientTick() {
		renderTickCounter++;
	}

	@SuppressWarnings("unchecked")
	public static <T extends RenderLayer<?, ?>> T getRenderLayer(LivingEntityRenderer<?, ?> renderer, Class<T> cls, boolean subclasses) {
		try {
			List<? extends RenderLayer<?, ?>> layers = ((thebetweenlands.mixin.client.RenderLayerAccessor) renderer).betweenlands$getLayers();
			for(RenderLayer<?, ?> layer : layers) {
				if(subclasses ? cls.isInstance(layer) : cls == layer.getClass()) {
					return (T) layer;
				}
			}
		} catch(Exception ex) {
			throw new RuntimeException(ex);
		}
		return null;
	}

	public static boolean doesRendererHaveLayer(LivingEntityRenderer<?, ?> renderer, Class<? extends RenderLayer<?, ?>> cls, boolean subclasses) {
		return getRenderLayer(renderer, cls, subclasses) != null;
	}

	/**
	 * Saves the texture of an FBO to the specified PNG file.
	 *
	 * @param file
	 * @param fbo
	 */
	public static void saveFboToFile(File file, RenderTarget fbo) {
        try (var image = net.minecraft.client.Screenshot.takeScreenshot(fbo)) {
            image.writeToFile(file);
        } catch (IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }
}
