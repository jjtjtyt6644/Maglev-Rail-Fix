package dev.maglevrailsfix.mixin;

import net.minecraft.world.entity.vehicle.AbstractMinecart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractMinecart.class)
public interface AbstractMinecartAccessor {
    @Accessor("lerpSteps") int maglevrailsfix$getLerpSteps();
    @Accessor("lerpSteps") void maglevrailsfix$setLerpSteps(int steps);
    @Accessor("lerpX") double maglevrailsfix$getLerpX();
    @Accessor("lerpY") double maglevrailsfix$getLerpY();
    @Accessor("lerpZ") double maglevrailsfix$getLerpZ();
    @Accessor("lerpYRot") double maglevrailsfix$getLerpYRot();
    @Accessor("lerpXRot") double maglevrailsfix$getLerpXRot();
}
