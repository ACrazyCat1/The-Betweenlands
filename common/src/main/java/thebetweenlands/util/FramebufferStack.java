package thebetweenlands.util;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.pipeline.RenderTarget;

public class FramebufferStack {
	public static final class State implements AutoCloseable {
		private final int prevFboId;
		private final int[] viewport = new int[4];
		private final RenderTarget minecraftFbo;

		private State(int prevFboId, RenderTarget minecraftFbo) {
			this.prevFboId = prevFboId;
			GL11.glGetIntegerv(GL11.GL_VIEWPORT, viewport);
			this.minecraftFbo = minecraftFbo;
		}

		@Override
		public void close() {
			this.pop();
		}

		public int getPreviousFboId() {
			return this.prevFboId;
		}

		public RenderTarget getMinecraftFbo() {
			return this.minecraftFbo;
		}

		public void pop() {
			if(this.prevFboId >= 0) {
				GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, this.prevFboId);
			} else {
				this.minecraftFbo.bindWrite(false);
			}
			com.mojang.blaze3d.systems.RenderSystem.viewport(viewport[0], viewport[1], viewport[2], viewport[3]);
		}
	}

	public static State push() {
        return new State(GL11.glGetInteger(GL30.GL_FRAMEBUFFER_BINDING), Minecraft.getInstance().getMainRenderTarget());
    }
}
