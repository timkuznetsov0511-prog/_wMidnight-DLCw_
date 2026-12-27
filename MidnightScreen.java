package com.hexobro.midnight;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

public final class MidnightScreen extends Screen {
    private static final int PURPLE = 0xFFB34CFF;
    private static final int PANEL = 0xE8171025;
    private static final int ROW = 0xA82A2038;
    private int scroll = 0;

    public MidnightScreen() { super(Text.literal("Midnight DLC")); }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0x5505000D);
        int columns = ModuleManager.CATEGORIES.size();
        int gap = 7;
        int totalWidth = Math.min(width - 24, 900);
        int colW = (totalWidth - gap * (columns - 1)) / columns;
        int left = (width - totalWidth) / 2;
        int top = Math.max(48, (height - 430) / 2);
        int bottom = Math.min(height - 35, top + 430);

        ctx.fill(left - 9, top - 48, left + totalWidth + 9, bottom + 8, 0xC9090711);
        ctx.fill(left - 9, top - 48, left + totalWidth + 9, top - 46, PURPLE);
        ctx.drawCenteredTextWithShadow(textRenderer, "☾  MIDNIGHT DLC  •  CLIENT MENU", width / 2, top - 34, 0xFFE8D3FF);

        for (int c = 0; c < columns; c++) {
            String category = ModuleManager.CATEGORIES.get(c);
            int x = left + c * (colW + gap);
            ctx.fill(x, top, x + colW, bottom, PANEL);
            ctx.fill(x, top, x + colW, top + 27, 0xFF261536);
            ctx.fill(x, top, x + colW, top + 2, PURPLE);
            ctx.drawTextWithShadow(textRenderer, category, x + 9, top + 9, 0xFFEAD8FF);

            List<Module> list = ModuleManager.MODULES.stream().filter(m -> m.category.equals(category)).toList();
            int visibleRows = Math.max(1, (bottom - top - 36) / 19);
            for (int r = scroll; r < Math.min(list.size(), scroll + visibleRows); r++) {
                Module module = list.get(r);
                int y = top + 32 + (r - scroll) * 19;
                ctx.fill(x + 4, y, x + colW - 4, y + 17, ROW);
                ctx.drawText(textRenderer, module.name, x + 9, y + 5, 0xFFE4DDF0, false);
                int toggleX = x + colW - 27;
                int color = module.enabled ? PURPLE : 0xFF51475E;
                ctx.fill(toggleX, y + 4, toggleX + 17, y + 13, color);
                ctx.fill(toggleX + (module.enabled ? 9 : 1), y + 5, toggleX + (module.enabled ? 15 : 7), y + 12, 0xFFFFFFFF);
            }
        }
        ctx.drawCenteredTextWithShadow(textRenderer, "Right Shift: close  •  Click a module to toggle  •  Scroll: module list", width / 2, bottom + 14, 0xFFC9B4DF);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int columns = ModuleManager.CATEGORIES.size();
            int gap = 7;
            int totalWidth = Math.min(width - 24, 900);
            int colW = (totalWidth - gap * (columns - 1)) / columns;
            int left = (width - totalWidth) / 2;
            int top = Math.max(48, (height - 430) / 2);
            int bottom = Math.min(height - 35, top + 430);
            int visibleRows = Math.max(1, (bottom - top - 36) / 19);
            for (int c = 0; c < columns; c++) {
                String category = ModuleManager.CATEGORIES.get(c);
                int x = left + c * (colW + gap);
                List<Module> list = ModuleManager.MODULES.stream().filter(m -> m.category.equals(category)).toList();
                for (int r = scroll; r < Math.min(list.size(), scroll + visibleRows); r++) {
                    int y = top + 32 + (r - scroll) * 19;
                    if (mouseX >= x + 3 && mouseX <= x + colW - 3 && mouseY >= y && mouseY <= y + 17) {
                        list.get(r).enabled = !list.get(r).enabled;
                        return true;
                    }
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        scroll = Math.max(0, Math.min(5, scroll - (int)Math.signum(verticalAmount)));
        return true;
    }

    @Override
    public boolean shouldPause() { return false; }
}
