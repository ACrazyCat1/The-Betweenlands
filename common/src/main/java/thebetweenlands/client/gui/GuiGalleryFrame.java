package thebetweenlands.client.gui;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import thebetweenlands.common.registries.BlockRegistry;

public final class GuiGalleryFrame extends Screen {
    public record Entry(String url, String title, String author, String description, String sourceUrl,
                        String sha256, ResourceLocation texture, int width, int height) {
        boolean matches(String query) {
            return title.toLowerCase(Locale.ROOT).contains(query) || author.toLowerCase(Locale.ROOT).contains(query)
                    || description != null && description.replace('\n', ' ').toLowerCase(Locale.ROOT).contains(query)
                    || sourceUrl != null && sourceUrl.toLowerCase(Locale.ROOT).contains(query)
                    || sha256.toLowerCase(Locale.ROOT).contains(query);
        }
    }

    private static final ResourceLocation EMPTY = BlockRegistry.id("textures/entity/gallery_frame_empty_background.png");
    private final List<Entry> entries;
    private final Consumer<String> selectUrl;
    private Entry current;
    private EditBox search;
    private int left, top, size, controls, panelWidth;

    public GuiGalleryFrame(List<Entry> entries, String currentUrl, Consumer<String> selectUrl) {
        super(Component.translatable("gui.gallery.search"));
        this.entries = List.copyOf(entries);
        this.selectUrl = selectUrl;
        current = entries.stream().filter(entry -> entry.url().equals(currentUrl)).findFirst().orElse(null);
        if (currentUrl.isEmpty()) randomize();
    }

    @Override
    protected void init() {
        size = Math.min(200, Math.min(width / 2 - 16, height - 76));
        panelWidth = Math.min(200, width - size - 30);
        left = (width - size - panelWidth - 14) / 2;
        controls = left + size + 14;
        top = (height - size) / 2;
        String previous = search == null ? "" : search.getValue();
        search = addRenderableWidget(new EditBox(font, controls + 2, top + 14, panelWidth - 4, 20, title));
        search.setMaxLength(128);
        search.setValue(previous);
        search.setResponder(text -> cycle(0));
        addRenderableWidget(Button.builder(Component.translatable("gui.gallery.random"), button -> randomize())
                .bounds(controls, top + 40, panelWidth, 20).build());
        addRenderableWidget(Button.builder(Component.literal("<-"), button -> cycle(-1))
                .bounds(controls, top + 64, 30, 20).build());
        addRenderableWidget(Button.builder(Component.literal("->"), button -> cycle(1))
                .bounds(controls + panelWidth - 30, top + 64, 30, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> onClose())
                .bounds(controls, top + size - 20, panelWidth, 20).build());
    }

    private void randomize() {
        if (!entries.isEmpty()) select(entries.get(net.minecraft.client.Minecraft.getInstance().level.random.nextInt(entries.size())));
    }

    private void select(Entry entry) {
        current = entry;
        selectUrl.accept(entry.url());
    }

    private void cycle(int direction) {
        if (entries.isEmpty()) return;
        String query = search.getValue().toLowerCase(Locale.ROOT);
        var sorted = new ArrayList<>(entries);
        sorted.sort(Comparator.comparing((Entry entry) -> !entry.matches(query)).thenComparing(Entry::title));
        int index = sorted.indexOf(current);
        select(sorted.get(direction == 0 || index < 0 ? 0 : Math.floorMod(index + direction, sorted.size())));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, controls + panelWidth / 2, top, -1);
        if (current == null) {
            graphics.blit(EMPTY, left, top, 0, 0, size, size, size, size);
            graphics.drawWordWrap(font, Component.literal(Component.translatable("gui.gallery.not_found")
                    .getString().replace("\\n", "\n")), left + 6, top + 6, size - 12, -1);
            return;
        }
        int max = Math.max(1, Math.max(current.width(), current.height()));
        int w = Math.max(1, size * current.width() / max);
        int h = Math.max(1, size * current.height() / max);
        graphics.blit(current.texture(), left + (size - w) / 2, top + (size - h) / 2, 0, 0, w, h, w, h);
        graphics.drawCenteredString(font, Component.literal(current.title()).withStyle(ChatFormatting.BOLD,
                ChatFormatting.UNDERLINE), left + size / 2, top - 16, -1);
        graphics.drawString(font, Component.translatable("gui.gallery.author").append(" " + current.author()), left, top + size + 6, -1);
        if (current.description() != null) {
            graphics.drawWordWrap(font, Component.translatable("gui.gallery.description").append(" " + current.description()),
                    controls, top + 90, panelWidth, -1);
        }
        if (current.sourceUrl() != null) {
            graphics.drawString(font, Component.translatable("gui.gallery.source_url").append(" ")
                    .append(Component.translatable("gui.gallery.source_url_click")), left, top + size + 18, -1);
        }
    }

    @Override
    public boolean mouseClicked(double x, double y, int button) {
        if (button == 0 && current != null && current.sourceUrl() != null && x >= left && x < left + size
                && y >= top + size + 18 && y < top + size + 28) {
            return handleComponentClicked(Style.EMPTY.withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, current.sourceUrl())));
        }
        return super.mouseClicked(x, y, button);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
