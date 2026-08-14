package net.skeleton.notebot.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.skeleton.notebot.client.gui.NotebotScreen;
import net.skeleton.notebot.client.song.SongLibrary;
import org.lwjgl.glfw.GLFW;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class NotebotClient implements ClientModInitializer {
	public static final String MOD_ID = "notebot";
	public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

	private static NotebotController controller;

	@Override
	public void onInitializeClient() {
		NotebotConfig config = NotebotConfig.load();
		SongLibrary library = new SongLibrary();
		controller = new NotebotController(config, library);

		String category = "key.category.notebot.controls";
		KeyMapping open = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.notebot.open", GLFW.GLFW_KEY_N, category));
		KeyMapping toggle = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.notebot.toggle", GLFW.GLFW_KEY_P, category));
		KeyMapping record = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.notebot.record", GLFW.GLFW_KEY_O, category));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (open.consumeClick()) client.setScreen(new NotebotScreen(controller));
			while (toggle.consumeClick()) controller.toggle();
			while (record.consumeClick()) controller.toggleRecording();
			controller.tick();
		});

		LOGGER.info("NoteBot v1.0 initialized for Minecraft 1.14.4");
	}

	public static NotebotController controller() {
		return controller;
	}
}
