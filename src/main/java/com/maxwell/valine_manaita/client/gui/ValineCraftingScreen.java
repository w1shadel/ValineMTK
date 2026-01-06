package com.maxwell.valine_manaita.client.gui;

import com.maxwell.valine_manaita.menu.ValineCraftingMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;

import java.math.BigInteger;

public class ValineCraftingScreen extends AbstractContainerScreen<ValineCraftingMenu> {
    private static final ResourceLocation CRAFTING_TABLE_LOCATION = new ResourceLocation("textures/gui/container/crafting_table.png");

    public ValineCraftingScreen(ValineCraftingMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void init() {
        super.init();
        this.titleLabelX = 10;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;
        graphics.blit(CRAFTING_TABLE_LOCATION, x, y, 0, 0, this.imageWidth, this.imageHeight);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
        drawHugeStackCount(graphics);
    }

    private void drawHugeStackCount(GuiGraphics graphics) {
        Slot resultSlot = this.menu.getSlot(0);
        if (resultSlot.hasItem()) {
            int power = this.menu.getPower();
            BigInteger totalCount = BigInteger.valueOf(3).pow(power);
            String text = totalCount.toString();
            int x = this.leftPos + resultSlot.x;
            int y = this.topPos + resultSlot.y;
            graphics.pose().pushPose();
            graphics.pose().translate(0.0F, 0.0F, 400.0F);
            int textWidth = this.font.width(text);
            int drawX = (x + 16) - textWidth;
            int drawY = (y + 16) - 9;
            graphics.drawString(this.font, text, drawX, drawY, 0xFFFFFF, true);
            graphics.pose().popPose();
        }
    }
}