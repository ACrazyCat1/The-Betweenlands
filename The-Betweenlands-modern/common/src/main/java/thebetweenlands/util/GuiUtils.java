package thebetweenlands.util;

import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.*;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.renderer.GameRenderer;

public class GuiUtils {
    private static final class Batch {
        private final PoseStack poses;
        private final BufferBuilder buffer;
        private final boolean textured, loop;
        private float u, v, firstX, firstY;
        private boolean started;

        Batch(PoseStack poses, VertexFormat.Mode mode, boolean textured) {
            this.poses = poses;
            this.textured = textured;
            loop = mode == VertexFormat.Mode.DEBUG_LINE_STRIP;
            buffer = Tesselator.getInstance().begin(mode, textured ? DefaultVertexFormat.POSITION_TEX : DefaultVertexFormat.POSITION);
        }

        void uv(double u, double v) {
            this.u = (float)u;
            this.v = (float)v;
        }

        void vertex(double x, double y) {
            if (!started) {
                firstX = (float)x;
                firstY = (float)y;
                started = true;
            }
            buffer.addVertex(poses.last().pose(), (float)x, (float)y, 0);
            if (textured) buffer.setUv(u, v);
        }

        void finish() {
            if (loop && started) vertex(firstX, firstY);
            var mesh = buffer.build();
            if (mesh == null) return;
            if (textured) RenderSystem.setShader(GameRenderer::getPositionTexShader);
            else RenderSystem.setShader(GameRenderer::getPositionShader);
            BufferUploader.drawWithShader(mesh);
        }
    }

    public static void drawLine(float xPos1, float yPos1, float xPos2, float yPos2, int colour) {
		PoseStack poses = new PoseStack();
		float[] colors = ColorUtils.getRGBA(colour);

		poses.pushPose();

		RenderSystem.setShaderColor(colors[0], colors[1], colors[2], colors[3]);

		Batch batch = new Batch(poses, VertexFormat.Mode.DEBUG_LINES, false);
		batch.vertex(xPos1, yPos1);
		batch.vertex(xPos2, yPos2);
		batch.finish();
		RenderSystem.setShaderColor(1, 1, 1, 1);

		poses.popPose();

	}

	public static void drawRect(float xPos1, float yPos1, float xPos2, float yPos2, int colour) {
		PoseStack poses = new PoseStack();
		float[] colors = ColorUtils.getRGBA(colour);

		RenderSystem.enableBlend();

		poses.pushPose();

		RenderSystem.setShaderColor(colors[0], colors[1], colors[2], colors[3]);

		Batch batch = new Batch(poses, VertexFormat.Mode.QUADS, false);
		batch.vertex(xPos1, yPos1);
		batch.vertex(xPos1, yPos2);
		batch.vertex(xPos2, yPos2);
		batch.vertex(xPos2, yPos1);
		batch.finish();
		RenderSystem.setShaderColor(1, 1, 1, 1);

		poses.popPose();
		RenderSystem.disableBlend();

	}

	public static void drawPartialCircle(int x, int y, double radius, int startAngle, int endAngle) {
		PoseStack poses = new PoseStack();

		Batch batch = new Batch(poses, VertexFormat.Mode.TRIANGLE_STRIP, false);
		startAngle -= 90;
		endAngle -= 90;
		for(int angle = startAngle; angle <= endAngle; angle++) {
			float rad = (float) (Math.PI * angle / 180F);
			float x2 = (float) (x + radius * Math.cos(rad));
			float y2 = (float) (y + radius * Math.sin(rad));
			batch.vertex(x2, y2);
			batch.vertex(x, y);
		}
		batch.finish();

	}

	public static void drawCircle(int x, int y, double radius) {
		PoseStack poses = new PoseStack();

		RenderSystem.enableBlend();
		Batch batch = new Batch(poses, VertexFormat.Mode.TRIANGLE_FAN, false);
		for(int i = 0; i <= 360; i++) {
			double sin = Math.sin(((double)i * Math.PI) / 180D) * radius;
			double cos = Math.cos(((double)i * Math.PI) / 180D) * radius;
			batch.vertex((double)x + sin, (double)y + cos);
		}
		batch.finish();

	}

	public static void drawCircleOutline(int x, int y, double radius) {
		PoseStack poses = new PoseStack();

		RenderSystem.enableBlend();
		float rotation = (float)(Math.PI * 2D / 360D);
		float moveX = (float)Math.cos(rotation);
		float moveY = (float)Math.sin(rotation);
		float xOffset = (float)radius;
		float yOffset = 0.0F;
		Batch batch = new Batch(poses, VertexFormat.Mode.DEBUG_LINE_STRIP, false);
		for(int i = 0; i < 360; i++) {
			batch.vertex(x + xOffset, y + yOffset);
			float prevXOffset = xOffset;
			xOffset = moveX * xOffset - moveY * yOffset;
			yOffset = moveY * prevXOffset + moveX * yOffset;
		}
		batch.finish();

	}

	public static void drawCircleOutline(int x, int y, double radius, int corners) {
		PoseStack poses = new PoseStack();

		RenderSystem.enableBlend();
		float rotation = (float)(Math.PI * 2D / (double)corners);
		float moveX = (float)Math.cos(rotation);
		float moveY = (float)Math.sin(rotation);
		float xOffset = (float)radius;
		float yOffset = 0.0F;
		Batch batch = new Batch(poses, VertexFormat.Mode.DEBUG_LINE_STRIP, false);
		for(int i = 0; i < corners; i++) {
			batch.vertex(x + xOffset, y + yOffset);
			float prevXOffset = xOffset;
			xOffset = moveX * xOffset - moveY * yOffset;
			yOffset = moveY * prevXOffset + moveX * yOffset;
		}
		batch.finish();

	}

	public static void renderTexturedCircleSegment(int segments, double maxAngle, double wrapAngle, double radius, double innerRadius, double minU, double maxU, double minV, double maxV) {
		PoseStack poses = new PoseStack();
		RenderSystem.disableCull();
		Batch batch = new Batch(poses, VertexFormat.Mode.QUADS, true);
		for(int i = 0; i < segments; i++) {
			double angle = i * (maxAngle / segments);
			double nextAngle = (i + 1) * (maxAngle / segments);
			double sin = Math.sin((angle * Math.PI) / 180D) * radius;
			double cos = Math.cos((angle * Math.PI) / 180D) * radius;
			double len = Math.sqrt(sin*sin+cos*cos);
			double nextSin = Math.sin((nextAngle * Math.PI) / 180D) * radius;
			double nextCos = Math.cos((nextAngle * Math.PI) / 180D) * radius;
			double nextLen = Math.sqrt(nextSin*nextSin+nextCos*nextCos);

			double wrapCircumference = Math.PI * wrapAngle * 2.0D;
			double circumference = Math.PI * angle * 2.0D;
			double nextCircumference = Math.PI * nextAngle * 2.0D;

			double diffU = maxU - minU;

			double textureU = minU + (diffU / wrapCircumference * circumference);
			double nextTextureU = minU + (diffU / wrapCircumference * nextCircumference);

			if(textureU % diffU > nextTextureU % diffU) {
				double diffToLimit = maxU - textureU % diffU;

				double interpolatedAngle = angle + (nextAngle - angle) / (nextTextureU - textureU) * diffToLimit;
				double interpolatedSin = Math.sin((interpolatedAngle * Math.PI) / 180D) * radius;
				double interpolatedCos = Math.cos((interpolatedAngle * Math.PI) / 180D) * radius;
				double interpolatedLen = Math.sqrt(interpolatedSin*interpolatedSin+interpolatedCos*interpolatedCos);

				textureU %= diffU;
				nextTextureU %= diffU;

				batch.uv(textureU, maxV);
				batch.vertex(sin, cos);
				batch.uv(maxU, maxV);
				batch.vertex(interpolatedSin, interpolatedCos);
				batch.uv(maxU, minV);
				batch.vertex(interpolatedSin / interpolatedLen * innerRadius, interpolatedCos / interpolatedLen * innerRadius);
				batch.uv(textureU, minV);
				batch.vertex(sin / interpolatedLen * innerRadius, cos / interpolatedLen * innerRadius);

				batch.uv(minU, maxV);
				batch.vertex(interpolatedSin, interpolatedCos);
				batch.uv(nextTextureU, maxV);
				batch.vertex(nextSin, nextCos);
				batch.uv(nextTextureU, minV);
				batch.vertex(nextSin / nextLen * innerRadius, nextCos / nextLen * innerRadius);
				batch.uv(minU, minV);
				batch.vertex(interpolatedSin / interpolatedLen * innerRadius, interpolatedCos / interpolatedLen * innerRadius);
			} else {
				textureU %= diffU;
				if(nextTextureU % diffU == textureU && nextTextureU > textureU) {
					nextTextureU = maxU;
				} else {
					nextTextureU %= diffU;
				}
				batch.uv(textureU, maxV);
				batch.vertex(sin, cos);
				batch.uv(nextTextureU, maxV);
				batch.vertex(nextSin, nextCos);
				batch.uv(nextTextureU, minV);
				batch.vertex(nextSin / nextLen * innerRadius, nextCos / nextLen * innerRadius);
				batch.uv(textureU, minV);
				batch.vertex(sin / len * innerRadius, cos / len * innerRadius);
			}
		}
		batch.finish();
		RenderSystem.enableCull();
	}

	public static void renderTexturedCircleSegment(int segments, double maxAngle, double wrapAngle, double wrapRadius, double radius, double innerRadius, double minU, double maxU, double minV, double maxV) {
		double segmentWidth = (radius - innerRadius);
		double requiredSegments = segmentWidth / wrapRadius;
		double diffV = maxV - minV;
		double vPerSegment = Mth.clamp(diffV * requiredSegments, 0.0D, diffV);
		for(int i = 0; i < Mth.ceil(requiredSegments); i++) {
			double renderInnerRadius = segmentWidth / requiredSegments * i;
			double renderOuterRadius = segmentWidth / requiredSegments * (i+1);
			double segmentLength = renderOuterRadius - renderInnerRadius;
			if(renderInnerRadius > segmentWidth)
				break;
			if(renderOuterRadius > segmentWidth) {
				renderOuterRadius = segmentWidth;
			}

			double textureV = minV;
			double textureVOuter = minV + vPerSegment / segmentLength * (renderOuterRadius - renderInnerRadius);

			if(vPerSegment < diffV) {
				textureVOuter = minV + diffV / segmentLength * (renderOuterRadius - renderInnerRadius);
			}

			renderTexturedCircleSegment(segments, maxAngle, wrapAngle, renderOuterRadius + innerRadius, renderInnerRadius + innerRadius, minU, maxU, textureV, textureVOuter);
		}
	}

	/**
	 * Renders a texture mapped circle segment with wrapping textures.
	 * UVs in the range [0,1][0,1]
	 * @param segments Number of sub segments to render
	 * @param maxAngle Circle segment angle
	 * @param wrapAngle Texture wrapping angle
	 * @param wrapRadius Texture wrapping radius
	 * @param radius Circle segment radius
	 * @param innerRadius Inner circle segment radius
	 * @param borderWidth Border width
	 */
	public static void renderMappedCircleSegmentWrapped(int segments, double maxAngle, double wrapAngle, double wrapRadius,
			double radius, double innerRadius, double borderWidth,
			double sminU, double smaxU, double sminV, double smaxV,
			double b1minU, double b1maxU, double b1minV, double b1maxV,
			double b2minU, double b2maxU, double b2minV, double b2maxV,
			double b3minU, double b3maxU, double b3minV, double b3maxV,
			double b4minU, double b4maxU, double b4minV, double b4maxV,
			double c1minU, double c1maxU, double c1minV, double c1maxV,
			double c2minU, double c2maxU, double c2minV, double c2maxV,
			double c3minU, double c3maxU, double c3minV, double c3maxV,
			double c4minU, double c4maxU, double c4minV, double c4maxV) {
		PoseStack poses = new PoseStack();
		double borderAngle = borderWidth / (Math.PI * innerRadius * 2.0D / 360.0D);
		double initialMaxAngle = maxAngle;
		maxAngle = maxAngle + borderAngle*2;
		innerRadius = innerRadius - borderWidth;
		double innerSegmentMaxAngle = maxAngle - 2.0D * borderAngle;
		double wrapAngleInner = wrapAngle * (Math.PI * radius * 2.0D) / (Math.PI * innerRadius * 2.0D);

		poses.pushPose();

		//Inner segment
		poses.pushPose();
		renderTexturedCircleSegment(segments, innerSegmentMaxAngle, wrapAngle, wrapRadius, radius - borderWidth, innerRadius + borderWidth, sminU, smaxU, sminV, smaxV);
		poses.popPose();

		//Border 1
		if(initialMaxAngle < 360.0D) {
			poses.pushPose();
			poses.mulPose(com.mojang.math.Axis.ZP.rotationDegrees((float)(-maxAngle+borderAngle*2)));
			poses.translate(0, innerRadius + borderWidth, 0);
			RenderSystem.disableCull();
			Batch batch = new Batch(poses, VertexFormat.Mode.QUADS, true);

			double borderLength = (radius - innerRadius);
			double requiredSegments = borderLength / wrapRadius;
			double diffV = b1maxV - b1minV;
			double vPerSegment = Mth.clamp(diffV * requiredSegments, 0.0D, diffV);
			for(int i = 0; i < Mth.ceil(requiredSegments); i++) {
				double renderInnerRadius = borderLength / requiredSegments * i;
				double renderOuterRadius = borderLength / requiredSegments * (i+1);
				double segmentLength = renderOuterRadius - renderInnerRadius;
				if(renderInnerRadius > borderLength - borderWidth * 2)
					break;
				if(renderOuterRadius > borderLength - borderWidth * 2) {
					renderOuterRadius = borderLength - borderWidth * 2;
				}

				double textureV = b1minV;
				double textureVOuter = b1minV + vPerSegment / segmentLength * (renderOuterRadius - renderInnerRadius);

				if(vPerSegment < diffV) {
					textureVOuter = b1minV + diffV / segmentLength * (renderOuterRadius - renderInnerRadius);
				}

				batch.uv(b1maxU, textureV);
				batch.vertex(0, renderInnerRadius);
				batch.uv(b1minU, textureV);
				batch.vertex(borderWidth, renderInnerRadius);
				batch.uv(b1minU, textureVOuter);
				batch.vertex(borderWidth, renderOuterRadius);
				batch.uv(b1maxU, textureVOuter);
				batch.vertex(0, renderOuterRadius);
			}

			batch.finish();
			poses.popPose();
		}

		//Border 2
		poses.pushPose();
		renderTexturedCircleSegment(segments, innerSegmentMaxAngle, wrapAngle, radius, radius - borderWidth, b2minU, b2maxU, b2maxV, b2minV);
		poses.popPose();

		//Border 3
		if(initialMaxAngle < 360.0D) {
			poses.pushPose();
			poses.translate(0.05D, innerRadius + borderWidth, 0);
			Batch batch = new Batch(poses, VertexFormat.Mode.QUADS, true);

			double borderLength = (radius - innerRadius);
			double requiredSegments = borderLength / wrapRadius;
			double diffV = b3maxV - b3minV;
			double vPerSegment = Mth.clamp(diffV * requiredSegments, 0.0D, diffV);
			for(int i = 0; i < Mth.ceil(requiredSegments); i++) {
				double renderInnerRadius = borderLength / requiredSegments * i;
				double renderOuterRadius = borderLength / requiredSegments * (i+1);
				double segmentLength = renderOuterRadius - renderInnerRadius;
				if(renderInnerRadius > borderLength - borderWidth * 2)
					break;
				if(renderOuterRadius > borderLength - borderWidth * 2) {
					renderOuterRadius = borderLength - borderWidth * 2;
				}

				double textureV = b3minV;
				double textureVOuter = b3minV + vPerSegment / segmentLength * (renderOuterRadius - renderInnerRadius);

				if(vPerSegment < diffV) {
					textureVOuter = b1minV + diffV / segmentLength * (renderOuterRadius - renderInnerRadius);
				}

				batch.uv(b3minU, textureV);
				batch.vertex(0, renderInnerRadius);
				batch.uv(b3maxU, textureV);
				batch.vertex(-borderWidth, renderInnerRadius);
				batch.uv(b3maxU, textureVOuter);
				batch.vertex(-borderWidth, renderOuterRadius);
				batch.uv(b3minU, textureVOuter);
				batch.vertex(0, renderOuterRadius);
			}

			batch.finish();
			poses.popPose();
		}

		//Border 4
		poses.pushPose();
		renderTexturedCircleSegment(segments, innerSegmentMaxAngle, wrapAngleInner, innerRadius + borderWidth + 0.05D, innerRadius, b4minU, b4maxU, b4maxV, b4minV);
		poses.popPose();

		if(initialMaxAngle < 360.0D) {
			//Corner 1
			poses.pushPose();
			poses.mulPose(com.mojang.math.Axis.ZP.rotationDegrees((float)(-maxAngle+borderAngle*2)));
			poses.translate(0, innerRadius, 0);

			Batch batch = new Batch(poses, VertexFormat.Mode.QUADS, true);
			batch.uv(c1maxU, c1maxV);
			batch.vertex(0, borderWidth);
			batch.uv(c1minU, c1maxV);
			batch.vertex(borderWidth, borderWidth);
			batch.uv(c1minU, c1minV);
			batch.vertex(borderWidth, 0);
			batch.uv(c1maxU, c1minV);
			batch.vertex(0, 0);
			batch.finish();

			poses.popPose();

			//Corner 2
			poses.pushPose();
			poses.mulPose(com.mojang.math.Axis.ZP.rotationDegrees((float)(-maxAngle+borderAngle*2)));
			poses.translate(0, innerRadius, 0);

			batch = new Batch(poses, VertexFormat.Mode.QUADS, true);
			batch.uv(c2maxU, c2minV);
			batch.vertex(0, radius-innerRadius);
			batch.uv(c2minU, c2minV);
			batch.vertex(borderWidth, radius-innerRadius);
			batch.uv(c2minU, c2maxV);
			batch.vertex(borderWidth, radius-innerRadius-borderWidth);
			batch.uv(c2maxU, c2maxV);
			batch.vertex(0, radius-innerRadius-borderWidth);
			batch.finish();

			poses.popPose();

			//Corner 3
			poses.pushPose();
			poses.translate(-borderWidth, innerRadius, 0);

			batch = new Batch(poses, VertexFormat.Mode.QUADS, true);
			batch.uv(c3minU, c3minV);
			batch.vertex(0, radius-innerRadius);
			batch.uv(c3maxU, c3minV);
			batch.vertex(borderWidth, radius-innerRadius);
			batch.uv(c3maxU, c3maxV);
			batch.vertex(borderWidth, radius-innerRadius-borderWidth);
			batch.uv(c3minU, c3maxV);
			batch.vertex(0, radius-innerRadius-borderWidth);
			batch.finish();

			poses.popPose();

			//Corner 4
			poses.pushPose();
			poses.translate(-borderWidth, innerRadius, 0);

			batch = new Batch(poses, VertexFormat.Mode.QUADS, true);
			batch.uv(c4minU, c4maxV);
			batch.vertex(0, borderWidth);
			batch.uv(c4maxU, c4maxV);
			batch.vertex(borderWidth, borderWidth);
			batch.uv(c4maxU, c4minV);
			batch.vertex(borderWidth, 0);
			batch.uv(c4minU, c4minV);
			batch.vertex(0, 0);
			batch.finish();

			poses.popPose();
		}

		poses.popPose();
	}
}
