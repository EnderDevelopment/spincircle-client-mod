package com.enderdev.derpmod.mixin;

import com.enderdev.derpmod.DerpState;
import net.minecraft.client.Camera;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Applies the client-side spin to the camera rotation. This only changes what
 * the local player sees; nothing is sent to the server.
 */
@Mixin(Camera.class)
public abstract class CameraMixin {

    @Shadow
    protected abstract void setRotation(float yaw, float pitch);

    @Inject(method = "setup", at = @At("RETURN"))
    private void derpmod$applySpin(Level level, Entity entity, boolean detached, boolean mirror, CallbackInfo ci) {
        if (DerpState.speed().degreesPerTick() <= 0.0f) {
            return;
        }
        Camera self = (Camera) (Object) this;
        float partial = self.getPartialTickTime();
        float spin = DerpState.angle(partial);
        this.setRotation(self.yRot() + spin, self.xRot());
    }
}
