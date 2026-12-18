package net.umbra.spearpvp.mixin;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Minecraft.class)
public interface MinecraftAccessor {
    /** Minecraft#startAttack (left click action). */
    @Invoker(value = "method_1536", remap = false)
    boolean umbra$startAttack();

    /** The delay the game forces after an attack in the air. */
    @Accessor(value = "field_1771", remap = false)
    int umbra$getMissTime();

    @Accessor(value = "field_1771", remap = false)
    void umbra$setMissTime(int value);
}
