package com.autoshift;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public class AutoShiftClient implements ClientModInitializer {
	public static boolean enabled = false;

	private static void say(boolean on) {
		MinecraftClient mc = MinecraftClient.getInstance();
		if (mc.player != null) {
			mc.player.sendMessage(Text.literal("AutoShift: " + (on ? "açık" : "kapalı")), true);
		}
	}

	@Override
	public void onInitializeClient() {
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
			dispatcher.register(ClientCommandManager.literal("autoshift")
				.executes(ctx -> {
					enabled = !enabled;
					say(enabled);
					return Command.SINGLE_SUCCESS;
				})
				.then(ClientCommandManager.literal("on").executes(ctx -> {
					enabled = true;
					say(true);
					return Command.SINGLE_SUCCESS;
				}))
				.then(ClientCommandManager.literal("off").executes(ctx -> {
					enabled = false;
					say(false);
					return Command.SINGLE_SUCCESS;
				}))
			)
		);
	}
}
