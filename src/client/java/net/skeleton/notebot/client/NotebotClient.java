package net.skeleton.notebot.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.ResourceLocation;
import net.skeleton.notebot.client.gui.NotebotScreen;
import net.skeleton.notebot.client.song.SongLibrary;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class NotebotClient implements ClientModInitializer {
	public static final String MOD_ID = "notebot";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static NotebotController controller;

	@Override
	public void onInitializeClient() {
		NotebotConfig config = NotebotConfig.load();
		SongLibrary library = new SongLibrary();
		controller = new NotebotController(config, library);

		KeyMapping.Category category = KeyMapping.Category.register(ResourceLocation.fromNamespaceAndPath(MOD_ID, "controls"));
		KeyMapping open = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.notebot.open", GLFW.GLFW_KEY_N, category));
		KeyMapping toggle = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.notebot.toggle", GLFW.GLFW_KEY_P, category));
		KeyMapping record = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.notebot.record", GLFW.GLFW_KEY_O, category));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (open.consumeClick()) client.setScreen(new NotebotScreen(controller));
			while (toggle.consumeClick()) controller.toggle();
			while (record.consumeClick()) controller.toggleRecording();
			controller.tick();
		});

		ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) -> dispatcher.register(
				ClientCommandManager.literal("notebot")
						.executes(command -> {
							command.getSource().getClient().execute(() ->
									command.getSource().getClient().setScreen(new NotebotScreen(controller)));
							return 1;
						})
						.then(ClientCommandManager.literal("toggle").executes(command -> {
							controller.toggle();
							command.getSource().sendFeedback(controller.status());
							return 1;
						}))
						.then(ClientCommandManager.literal("record").executes(command -> {
							controller.toggleRecording();
							command.getSource().sendFeedback(controller.status());
							return 1;
						}))
						.then(ClientCommandManager.literal("folder").executes(command -> {
							controller.library().openDirectory();
							return 1;
						}))
		));

		LOGGER.info("NoteBot v1.0 initialized for Minecraft 1.21.10");
	}

	public static NotebotController controller() {
		return controller;
	}
}
