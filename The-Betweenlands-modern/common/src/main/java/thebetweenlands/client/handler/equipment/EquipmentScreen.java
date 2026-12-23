package thebetweenlands.client.handler.equipment;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import thebetweenlands.client.network.RecruitmentKeys;
import thebetweenlands.common.capability.equipment.EnumEquipmentInventory;
import thebetweenlands.common.capability.equipment.EquipmentInventory;
import thebetweenlands.common.item.EquipmentItem;
import thebetweenlands.common.network.serverbound.PlayerActionPayload;
import thebetweenlands.common.network.serverbound.PlayerActionPayload.Action;
import thebetweenlands.common.registries.BlockRegistry;
import thebetweenlands.util.GuiUtils;

public final class EquipmentScreen extends Screen {
    private static final ResourceLocation TEXTURE = BlockRegistry.id("textures/gui/radial_menu.png");
    private static final int PAGE_SIZE = 11;
    private record Entry(ItemStack stack, Component label, PlayerActionPayload request) {}
    private final List<Entry> entries = new ArrayList<>();
    private int page;

    public EquipmentScreen() {
        super(Component.translatable("key.radial_menu"));
    }

    @Override
    protected void init() {
        refresh();
    }

    @Override
    public void tick() {
        if (minecraft.player == null || !minecraft.player.isAlive() || minecraft.player.isSpectator()) onClose();
        else refresh();
    }

    private void refresh() {
        var player = minecraft.player;
        var inventory = player.getInventory();
        var equipment = EquipmentInventory.of(player);
        entries.clear();
        for (var type : EnumEquipmentInventory.values()) {
            for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
                var stack = inventory.getItem(slot);
                if (stack.getItem() instanceof EquipmentItem item && item.category() == type && equipment.canEquip(player, stack)) {
                    entries.add(new Entry(stack, Component.translatable("equipment.menu.equip", stack.getHoverName()),
                            new PlayerActionPayload(Action.EQUIP, slot)));
                }
            }
        }
        for (var type : EnumEquipmentInventory.values()) {
            for (int slot = 0; slot < equipment.size(type); slot++) {
                var stack = equipment.get(type, slot);
                if (!stack.isEmpty()) {
                    entries.add(new Entry(stack, Component.translatable("equipment.menu.unequip", stack.getHoverName()),
                            new PlayerActionPayload(Action.UNEQUIP, slot, type.id)));
                }
            }
        }
        page = Math.min(page, Math.max(0, (entries.size() - 1) / PAGE_SIZE));
        if (page > 0) entries.subList(0, page * PAGE_SIZE).clear();
        if (entries.size() > PAGE_SIZE) {
            entries.subList(PAGE_SIZE, entries.size()).clear();
            entries.add(new Entry(ItemStack.EMPTY, Component.translatable("equipment.menu.page", page + 2), null));
        }
    }

    private int selection(double x, double y) {
        double dx = x - width / 2, dy = y - height / 2;
        double distance = Math.hypot(dx, dy);
        int count = entries.size();
        if (count == 0 || distance < 10 + count * 2 || distance > 50 + count * 2) return -1;
        double angle = (Math.toDegrees(Math.atan2(dx, -dy)) + 360) % 360;
        return (int) (angle * count / 360);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partial) {
        int x = width / 2, y = height / 2;
        int count = entries.size();
        if (count == 0) {
            graphics.drawCenteredString(font, Component.translatableWithFallback("equipment.menu.empty",
                    "No equipment available"), x, y - 4, 0xFFFFFF);
            return;
        }
        int selected = selection(mouseX, mouseY);
        double angle = 360D / count;
        graphics.flush();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderTexture(0, TEXTURE);
        for (int i = 0; i < count; i++) {
            double mid = Math.toRadians((i + 0.5) * angle);
            var matrix = RenderSystem.getModelViewStack();
            matrix.pushMatrix();
            matrix.translate((float) (x + Math.sin(mid) * count * 2.8), (float) (y - Math.cos(mid) * count * 2.8), 0);
            matrix.rotateZ((float) Math.toRadians(180 + (i + 1) * angle));
            RenderSystem.applyModelViewMatrix();
            segment(angle, count, selected == i ? 55 : 50);
            matrix.popMatrix();
            RenderSystem.applyModelViewMatrix();
        }
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        if (page > 0) graphics.drawCenteredString(font, "↶", x, y - 4, 0xFFFFFF);
        for (int i = 0; i < count; i++) {
            double mid = Math.toRadians((i + 0.5) * angle);
            int px = x + (int) (Math.sin(mid) * (28.5 + count * 2.8));
            int py = y - (int) (Math.cos(mid) * (28.5 + count * 2.8));
            var entry = entries.get(i);
            if (entry.request == null) graphics.drawCenteredString(font, "→", px, py - 4, 0xFFFFFF);
            else graphics.renderItem(entry.stack, px - 8, py - 8);
            if (i == selected || count == 1) {
                int color = entry.request == null ? 0xEE202020 : entry.request.action() == Action.EQUIP ? 0xDD10AA10 : 0xDDAA1010;
                int half = font.width(entry.label) / 2;
                int top = Math.max(2, y - 65 - count * 3);
                graphics.fill(x - half - 3, top - 2, x + half + 3, top + 10, color);
                graphics.drawCenteredString(font, entry.label, x, top, 0xFFFFFF);
            }
        }
    }

    private static void segment(double angle, int count, double radius) {
        double w = 160, h = 64;
        GuiUtils.renderMappedCircleSegmentWrapped((int) (angle / 10), angle, 90 * 50 / radius, 27,
                radius, Math.max(10, 15 - count * 2.5), 8,
                0, 100 / w, 10 / h, 47 / h,
                111 / w, 120 / w, 10 / h, 47 / h,
                0, 100 / w, 0, 9 / h,
                121 / w, 130 / w, 10 / h, 47 / h,
                0, 100 / w, 48 / h, 57 / h,
                102 / w, 110 / w, 1 / h, 9 / h,
                102 / w, 110 / w, 11 / h, 19 / h,
                102 / w, 110 / w, 21 / h, 29 / h,
                102 / w, 110 / w, 31 / h, 39 / h);
    }

    @Override
    public boolean mouseClicked(double x, double y, int button) {
        int selected = selection(x, y);
        if (selected < 0) {
            if (page == 0 || Math.hypot(x - width / 2, y - height / 2) > 13) return false;
            page--;
            refresh();
        } else {
            var entry = entries.get(selected);
            if (entry.request == null) {
                page++;
                refresh();
            } else {
                entry.request.send();
                if (button == 0) onClose();
            }
        }
        minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1));
        return true;
    }

    @Override
    public boolean keyPressed(int key, int scan, int modifiers) {
        if (!RecruitmentKeys.MENU.matches(key, scan)) return super.keyPressed(key, scan, modifiers);
        onClose();
        return true;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
