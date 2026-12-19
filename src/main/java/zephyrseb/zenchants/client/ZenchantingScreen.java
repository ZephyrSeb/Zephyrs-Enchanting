package zephyrseb.zenchants.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.CyclingSlotBackground;
import net.minecraft.client.gui.screens.inventory.ItemCombinerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import zephyrseb.zenchants.ZenchantingScreenHandler;

import java.util.List;
import java.util.Optional;

@Environment(EnvType.CLIENT)
public class ZenchantingScreen extends ItemCombinerScreen<ZenchantingScreenHandler> {
    private static final Identifier ERROR_TEXTURE = Identifier.withDefaultNamespace("container/smithing/error");
    private static final Identifier EMPTY_SLOT_SWORD = Identifier.withDefaultNamespace("container/slot/sword");
    private static final Identifier EMPTY_SLOT_AXE = Identifier.withDefaultNamespace("container/slot/axe");
    private static final Identifier EMPTY_SLOT_PICKAXE = Identifier.withDefaultNamespace("container/slot/pickaxe");
    private static final Identifier EMPTY_SLOT_SHOVEL = Identifier.withDefaultNamespace("container/slot/shovel");
    private static final Identifier EMPTY_SLOT_HOE = Identifier.withDefaultNamespace("container/slot/hoe");
    private static final Identifier EMPTY_SLOT_HELMET = Identifier.withDefaultNamespace("container/slot/helmet");
    private static final Identifier EMPTY_SLOT_CHESTPLATE = Identifier.withDefaultNamespace("container/slot/chestplate");
    private static final Identifier EMPTY_SLOT_LEGGINGS = Identifier.withDefaultNamespace("container/slot/leggings");
    private static final Identifier EMPTY_SLOT_BOOTS = Identifier.withDefaultNamespace("container/slot/boots");
    private static final Identifier EMPTY_SLOT_LAPIS = Identifier.withDefaultNamespace("container/slot/lapis_lazuli");
    private static final Component ERROR_TOOLTIP = Component.translatable("container.zenchants.tooltip_error");
    private static final Component LEVEL_TOOLTIP = Component.translatable("container.zenchants.tooltip_level");
    private static final Component EXCLUSIVE_TOOLTIP = Component.translatable("container.zenchants.tooltip_exclusive");
    private static final Component XP_TOOLTIP = Component.translatable("container.zenchants.tooltip_xp");
    private static final List<Identifier> EMPTY_SLOT_TEXTURES = List.of(
            EMPTY_SLOT_SWORD, EMPTY_SLOT_AXE, EMPTY_SLOT_PICKAXE, EMPTY_SLOT_SHOVEL, EMPTY_SLOT_HOE, EMPTY_SLOT_HELMET, EMPTY_SLOT_CHESTPLATE, EMPTY_SLOT_LEGGINGS, EMPTY_SLOT_BOOTS
    );
    private static final List<Identifier> EMPTY_SLOT_LAPIS_LAZULI = List.of(
            EMPTY_SLOT_LAPIS
    );
    private final CyclingSlotBackground baseSlotIcon = new CyclingSlotBackground(0);
    private final CyclingSlotBackground additionSlotIcon = new CyclingSlotBackground(1);
    private final CyclingSlotBackground lapisSlotIcon = new CyclingSlotBackground(2);

    public ZenchantingScreen(ZenchantingScreenHandler handler, Inventory playerInventory, Component ignoredTitle) {
        super(handler, playerInventory, Component.translatable("container.zenchants.enchant"), Identifier.fromNamespaceAndPath("zenchants", "textures/gui/zenchanting.png"));
        this.titleLabelX = 44;
        this.titleLabelY = 15;
    }

    @Override
    public void containerTick() {
        super.containerTick();
        this.baseSlotIcon.tick(EMPTY_SLOT_TEXTURES);
        this.lapisSlotIcon.tick(EMPTY_SLOT_LAPIS_LAZULI);
    }

    //Draws a GUI, including slot icons to show what goes into which slot
    @Override
    public void extractBackground(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta) {
        super.extractBackground(context, mouseX, mouseY, delta);
        this.renderSlotTooltip(context, mouseX, mouseY);
        this.baseSlotIcon.extractRenderState(this.menu, context, delta, this.leftPos, this.topPos);
        this.additionSlotIcon.extractRenderState(this.menu, context, delta, this.leftPos, this.topPos);
        this.lapisSlotIcon.extractRenderState(this.menu, context, delta, this.leftPos, this.topPos);
    }

    //Adds an arrow when an incorrect recipe is loaded into the table
    @Override
    protected void extractErrorIcon(GuiGraphicsExtractor context, int x, int y) {
        if (this.hasInvalidRecipe()) {
            context.blitSprite(RenderPipelines.GUI_TEXTURED, ERROR_TEXTURE, x + 65 + 24, y + 46, 28, 21);
        }
    }

    //Tooltip that appears when you hover over the invalid recipe arrow
    private void renderSlotTooltip(GuiGraphicsExtractor context, int mouseX, int mouseY) {
        Optional<Component> optional = Optional.empty();
        if (this.hasInvalidRecipe() && this.isHovering(65 + 24, 46, 28, 21, mouseX, mouseY)) {
            optional = switch (this.menu.getErrorCode()) {
                case 2 -> Optional.of(LEVEL_TOOLTIP);
                case 3 -> Optional.of(XP_TOOLTIP);
                case 4 -> Optional.of(EXCLUSIVE_TOOLTIP);
                default -> Optional.of(ERROR_TOOLTIP);
            };

        }

        optional.ifPresent(text -> context.setTooltipForNextFrame(this.font, this.font.split(text, 115), mouseX, mouseY));
    }

    //Draws the text displaying how many levels an operation costs
    @Override
    protected void extractSlots(GuiGraphicsExtractor context, int mouseX, int mouseY) {
        super.extractSlots(context, mouseX, mouseY);
        int levelCost = this.menu.getLevelCost();
        if (levelCost >= 0) {
            int j = -8323296;
            Component text;
            if (!this.menu.getSlot(3).hasItem()) {
                text = null;
                j = -40864;
            } else {
                text = Component.translatable("container.repair.cost", levelCost);
                if (!this.menu.getSlot(2).mayPickup(this.menu.getPlayer())) {
                    j = -40864;
                }
            }

            if (text != null) {
                int k = this.imageWidth - 8 - this.font.width(text) - 2;
                context.fill(k - 2, 67, this.imageWidth - 8, 79, 1325400064);
                context.centeredText(this.font, text, k + this.font.width(text) / 2, 69, j);
            }
        }
    }

    private boolean hasInvalidRecipe() {
        return this.menu.getSlot(0).hasItem()
                && this.menu.getSlot(1).hasItem()
                && this.menu.getSlot(2).hasItem()
                && !this.menu.getSlot(this.menu.getResultSlot()).hasItem();
    }
}
