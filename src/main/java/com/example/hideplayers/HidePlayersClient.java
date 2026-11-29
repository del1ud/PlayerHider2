package com.example.hideplayers;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class HidePlayersClient implements ClientModInitializer {
	/** true = inni gracze ukryci i "przezroczyści" dla celownika */
	public static boolean hidden = false;

	private static KeyBinding toggleKey;

	@Override
	public void onInitializeClient() {
		toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.hideplayers.toggle",
				InputUtil.Type.KEYSYM,
				GLFW.GLFW_KEY_H,
				"category.hideplayers"
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (toggleKey.wasPressed()) {
				hidden = !hidden;
				if (client.player != null) {
					client.player.sendMessage(Text.literal(
							"Ukrywanie graczy: " + (hidden ? "§aWŁ" : "§cWYŁ")), true);
				}
			}
		});
	}
}
