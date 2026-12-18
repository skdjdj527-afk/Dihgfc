package net.umbra.spearpvp.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MultiPlayerGameMode.class)
public interface MultiPlayerGameModeAccessor {
    /** Sends the currently selected hotbar slot to the server right now. */
    @Invoker(value = "method_2911", remap = false)
    void umbra$syncSelectedSlot();
}
