package dev.kuylar.minebeat.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;

@Mixin(EntityType.class)
public class EntityTypeMixin {
	@Inject(method = "spawn", at = @At("TAIL"))
	public void spawn() {

	}
}
