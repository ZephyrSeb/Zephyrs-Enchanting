package zephyrseb.zenchants.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import zephyrseb.zenchants.registry;


@Environment(EnvType.CLIENT)
public class ZenchantsClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		MenuScreens.register(registry.ENCHANTING_SCREEN_HANDLER, ZenchantingScreen::new);
		BlockEntityRenderers.register(registry.ENCHANTING_TABLE_ENTITY, ZenchantingTableBlockEntityRenderer::new);
	}
}