package thebetweenlands.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import thebetweenlands.client.audio.SwarmAttackSound;
import thebetweenlands.common.capability.swarmed.SwarmedCapability;
import thebetweenlands.common.registries.BlockRegistry;

public final class SwarmOverlayRenderer {
    private static final ResourceLocation OVERLAY = BlockRegistry.id("textures/gui/overlay/swarm_indicator_overlay.png");
    private final List<GuiCrawler> crawlers = new ArrayList<>();
    private final Random rand = new Random();
    private float prevSwarmStrength;
    private float swarmStrength;
    private int activeCrawlers;
    private int hurtTicks;
    private SwarmAttackSound sound;

    public void update(Minecraft client) {
        if (!(client.getCameraEntity() instanceof Player player)) {
            crawlers.clear();
            activeCrawlers = hurtTicks = 0;
            swarmStrength = prevSwarmStrength = 0;
            return;
        }
        var swarm = SwarmedCapability.of(player);
        prevSwarmStrength = swarmStrength;
        swarmStrength = swarm.strength();
        if (swarmStrength > 0.05F && (sound == null || !client.getSoundManager().isActive(sound))) {
            sound = new SwarmAttackSound();
            client.getSoundManager().play(sound);
        }
        if (hurtTicks == -1 && swarm.hurtTimer() > 0) hurtTicks = 10;

        int maxAge = 80;

        int maxSpawns = (int)((this.swarmStrength <= 0.5f ? 2 * 1.0f / ((0.5f - this.swarmStrength) / 0.5f * 20 + 1) : 0.5f * ((this.swarmStrength - 0.5f) / 0.5f * 20 + 1)) * maxAge);

        int prevActiveCrawlers = this.activeCrawlers;
        this.activeCrawlers = 0;

        int exceeding = prevActiveCrawlers - maxSpawns;

        Iterator<GuiCrawler> crawlersIt = this.crawlers.iterator();
        while(crawlersIt.hasNext()) {
            GuiCrawler crawler = crawlersIt.next();

            crawler.update(this.hurtTicks);

            if(crawler.dead) {
                crawlersIt.remove();
            } else if(!crawler.dropping) {
                this.activeCrawlers++;

                if(crawler.updateCounter < 70 && this.rand.nextInt(20) == 0 && exceeding-- > 0) {
                    crawler.dropping = true;
                }
            }
        }

        if(this.swarmStrength > 0.01f) {
            int numSpawns = this.swarmStrength <= 0.5f ? (this.rand.nextInt((int)((0.5f - this.swarmStrength) / 0.5f * 20 + 1)) == 0 ? 1 : 0) : (int)(this.rand.nextFloat() * (this.swarmStrength - 0.5f) / 0.5f * 20) + 1;

            for(int i = 0; i < numSpawns; i++) {
                if(this.crawlers.size() < maxSpawns) {
                    var resolution = client.getWindow();

                    float margin = 20;

                    float speed = (1.0f + this.rand.nextFloat() * 3.0f) * 0.002f;

                    switch(this.rand.nextInt(4)) {
                    case 0:
                        this.crawlers.add(new GuiCrawler(-margin, this.rand.nextFloat() * resolution.getGuiScaledHeight(), speed * resolution.getGuiScaledWidth(), 0));
                        break;
                    case 1:
                        this.crawlers.add(new GuiCrawler(resolution.getGuiScaledWidth() + margin, this.rand.nextFloat() * resolution.getGuiScaledHeight(), -speed * resolution.getGuiScaledWidth(), 0));
                        break;
                    case 2:
                        this.crawlers.add(new GuiCrawler(this.rand.nextFloat() * resolution.getGuiScaledWidth(), -margin, 0, speed * resolution.getGuiScaledHeight()));
                        break;
                    case 3:
                        this.crawlers.add(new GuiCrawler(this.rand.nextFloat() * resolution.getGuiScaledWidth(), resolution.getGuiScaledHeight() + margin, 0, -speed * resolution.getGuiScaledHeight()));
                        break;
                    }
                }
            }
        }

        if(this.hurtTicks > -1) {
            this.hurtTicks--;
        }
    }

    public void render(GuiGraphics graphics, float partialTick) {
        if (crawlers.isEmpty()) return;
        int width = graphics.guiWidth();
        int height = graphics.guiHeight();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor(1, 1, 1, Mth.lerp(partialTick, prevSwarmStrength, swarmStrength) * 0.4F);
        graphics.blit(OVERLAY, 0, 0, 0, 0, width, height, width, height);
        for (var crawler : crawlers) crawler.render(graphics, partialTick);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
    }
}
