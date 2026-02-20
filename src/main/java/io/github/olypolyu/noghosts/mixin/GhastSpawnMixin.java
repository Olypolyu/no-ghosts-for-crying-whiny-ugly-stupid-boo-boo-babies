package io.github.olypolyu.noghosts.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.entity.monster.MobGhast;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(MobGhast.class)
public class GhastSpawnMixin {

	@WrapMethod(method = "canSpawnHere")
	boolean no(Operation<Boolean> original) {
		original.call();
		return false;
	}
}
