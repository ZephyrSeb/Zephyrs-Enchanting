package zephyrseb.zenchants.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.book.BookModel;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import zephyrseb.zenchants.ZenchantingTableBlockEntity;

@Environment(EnvType.CLIENT)
public class ZenchantingTableBlockEntityRenderer implements BlockEntityRenderer<ZenchantingTableBlockEntity, EnchantTableRenderState> {
    public static final SpriteId BOOK_TEXTURE;
    private final SpriteGetter spriteHolder;
    private final BookModel book;

    public ZenchantingTableBlockEntityRenderer(BlockEntityRendererProvider.Context ctx) {
        this.spriteHolder = ctx.sprites();
        this.book = new BookModel(ctx.bakeLayer(ModelLayers.BOOK));
    }

    @Override
    public EnchantTableRenderState createRenderState() {
        return new EnchantTableRenderState();
    }

    @Override
    public void submit(EnchantTableRenderState state, PoseStack matrixStack, SubmitNodeCollector queue, CameraRenderState cameraRenderState) {
        matrixStack.pushPose();
        matrixStack.translate(0.5F, 0.75F, 0.5F);
        matrixStack.translate(0.0F, 0.1F + Mth.sin(state.time * 0.1F) * 0.01F, 0.0F);
        float f = state.yRot;
        matrixStack.mulPose(Axis.YP.rotation(-f));
        matrixStack.mulPose(Axis.ZP.rotationDegrees(80.0F));
        float g = Mth.frac(state.flip + 0.25F) * 1.6F - 0.3F;
        float h = Mth.frac(state.flip + 0.75F) * 1.6F - 0.3F;
        BookModel.State bookModelState = BookModel.State.forAnimation(state.time, Mth.clamp(g, 0.0F, 1.0F), Mth.clamp(h, 0.0F, 1.0F), state.open);
        queue.submitModel(this.book, bookModelState, matrixStack, BOOK_TEXTURE.renderType(RenderTypes::entitySolid), state.lightCoords, OverlayTexture.NO_OVERLAY, -1, this.spriteHolder.get(BOOK_TEXTURE), 0, state.breakProgress);
        matrixStack.popPose();
    }

    public void extractRenderState(ZenchantingTableBlockEntity enchantingTableBlockEntity, EnchantTableRenderState enchantingTableBlockEntityRenderState, float f, Vec3 vec3d, @Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlayCommand) {
        BlockEntityRenderer.super.extractRenderState(enchantingTableBlockEntity, enchantingTableBlockEntityRenderState, f, vec3d, crumblingOverlayCommand);
        enchantingTableBlockEntityRenderState.flip = Mth.lerp(f, enchantingTableBlockEntity.pageAngle, enchantingTableBlockEntity.nextPageAngle);
        enchantingTableBlockEntityRenderState.open = Mth.lerp(f, enchantingTableBlockEntity.pageTurningSpeed, enchantingTableBlockEntity.nextPageTurningSpeed);
        enchantingTableBlockEntityRenderState.time = (float)enchantingTableBlockEntity.ticks + f;

        float g = enchantingTableBlockEntity.bookRotation - enchantingTableBlockEntity.lastBookRotation;
        while (g >= (float)Math.PI) {
            g -= ((float) Math.PI * 2F);
        }

        while(g < -(float)Math.PI) {
            g += ((float)Math.PI * 2F);
        }

        enchantingTableBlockEntityRenderState.yRot = enchantingTableBlockEntity.lastBookRotation + g * f;
    }

    static {
        BOOK_TEXTURE = Sheets.BLOCK_ENTITIES_MAPPER.defaultNamespaceApply("enchantment/enchanting_table_book");
    }
}
