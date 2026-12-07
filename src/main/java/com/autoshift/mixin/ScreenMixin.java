package com.autoshift.mixin;

import com.autoshift.AutoShiftClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Screen.class)
public class ScreenMixin {
	@Inject(method = "hasShiftDown", at = @At("HEAD"), cancellable = true)
	private static void autoshift$forceShift(CallbackInfoReturnable<Boolean> cir) {
		if (!AutoShiftClient.enabled) return;
		Screen s = MinecraftClient.getInstance().currentScreen;
		if (s instanceof InventoryScreen || s instanceof CreativeInventoryScreen) {
			cir.setReturnValue(true);
		}
	}
}
