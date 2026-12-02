package dev.maglevrailsfix;

import dev.maglevrailsfix.mixin.AbstractMinecartAccessor;
import dev.maglevrailsfix.mixin.EntityInvoker;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

/**
 * Alex's Caves cancels the whole AbstractMinecart#tick while a cart is over a
 * magnetic levitation rail - on the client too. That skips the client's
 * "move towards the position the server sent" step, so the cart (and you in it)
 * freezes on screen while the server keeps moving it. Getting off then snaps you
 * to the real spot ("launched") and the frozen cart stays behind.
 *
 * Fix: on the client, if the cart's tick ran but its pending server move was not
 * applied (the tick was cancelled), apply that step here.
 */
@Mod("maglevrailsfix")
public class MaglevRailsFix {
    private static Entity pending;
    private static int pendingSteps;

    public MaglevRailsFix() {
        NeoForge.EVENT_BUS.addListener(EntityTickEvent.Pre.class, MaglevRailsFix::pre);
        NeoForge.EVENT_BUS.addListener(EntityTickEvent.Post.class, MaglevRailsFix::post);
    }

    private static void pre(EntityTickEvent.Pre event) {
        Entity e = event.getEntity();
        if (e instanceof AbstractMinecart && e.level().isClientSide) {
            pending = e;
            pendingSteps = ((AbstractMinecartAccessor) e).maglevrailsfix$getLerpSteps();
        }
    }

    private static void post(EntityTickEvent.Post event) {
        Entity e = event.getEntity();
        if (e != pending) return;
        pending = null;
        AbstractMinecartAccessor cart = (AbstractMinecartAccessor) e;
        int steps = cart.maglevrailsfix$getLerpSteps();
        // vanilla would have counted this down by one; unchanged means the tick was cancelled
        if (pendingSteps > 0 && steps == pendingSteps) {
            ((EntityInvoker) e).maglevrailsfix$lerpStep(steps, cart.maglevrailsfix$getLerpX(), cart.maglevrailsfix$getLerpY(),
                    cart.maglevrailsfix$getLerpZ(), cart.maglevrailsfix$getLerpYRot(), cart.maglevrailsfix$getLerpXRot());
            cart.maglevrailsfix$setLerpSteps(steps - 1);
        }
    }
}
