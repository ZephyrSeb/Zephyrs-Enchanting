package zephyrseb.zenchants.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.WritableRegistry;
import zephyrseb.zenchants.registry;

@Environment(EnvType.CLIENT)
public class ZenchantsClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>)BuiltInClientRegistries.MENU_SCREEN, registry.ENCHANTING_SCREEN_HANDLER, ZenchantingScreen::new);
		BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?, ?>>)BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, registry.ENCHANTING_TABLE_ENTITY, ZenchantingTableBlockEntityRenderer::new);
	}
}