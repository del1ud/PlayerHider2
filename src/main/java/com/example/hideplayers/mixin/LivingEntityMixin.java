package com.example.hideplayers.mixin;

import com.example.hideplayers.HidePlayersClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
	// canHit() decyduje, czy celownik "trafia" w encję. Dla ukrytych graczy -> false,
	// więc raycast przechodzi przez nich i trafia w blok za nimi.
	@Inject(method = "canHit", at = @At("HEAD"), cancellable = true)
	private void hideplayers$canHit(CallbackInfoReturnable<Boolean> cir) {
		Object self = this;
		if (HidePlayersClient.hidden
				&& self instanceof AbstractClientPlayerEntity
				&& self != MinecraftClient.getInstance().player) {
			cir.setReturnValue(false);
		}
	}
}
