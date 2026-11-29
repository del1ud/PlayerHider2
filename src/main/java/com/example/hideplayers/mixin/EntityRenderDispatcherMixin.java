package com.example.hideplayers.mixin;

import com.example.hideplayers.HidePlayersClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {
	// Nie renderuj innych graczy (model, nick, cienie itd.)
	@Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
	private <E extends Entity> void hideplayers$shouldRender(E entity, Frustum frustum,
			double x, double y, double z, CallbackInfoReturnable<Boolean> cir) {
		if (HidePlayersClient.hidden
				&& entity instanceof AbstractClientPlayerEntity
				&& entity != MinecraftClient.getInstance().player) {
			cir.setReturnValue(false);
		}
	}
}
