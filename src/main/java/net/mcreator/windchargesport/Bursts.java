package net.mcreator.windchargesport;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.explosion.Explosion;

import java.util.List;

public final class Bursts {
    private static Box area(Vec3d c, double r) {
        return new Box(c.x - r, c.y - r, c.z - r, c.x + r, c.y + r, c.z + r);
    }

    /** Throws nearby entities upwards. Returns false if there was nothing to launch. */
    public static boolean launch(ServerWorld world, Vec3d pos, Entity except) {
        List<Entity> targets = world.getOtherEntities(except, area(pos, 2.0),
                e -> !e.isSpectator() && !(e instanceof WindTrapEntity) && !(e instanceof WindProjectile));
        // A trap waits for a creature; a charge bursts even if nothing is there.
        if (except != null && targets.stream().noneMatch(e -> e instanceof LivingEntity)) return false;
        for (Entity target : targets) {
            Vec3d v = target.getVelocity();
            target.setVelocity(v.x, 2.0, v.z);
            target.velocityModified = true;
            target.fallDistance = 0F;
        }
        world.playSound(null, pos.x, pos.y, pos.z, WindMod.BURST, SoundCategory.NEUTRAL, 1F, 1F);
        world.spawnParticles(ParticleTypes.CLOUD, pos.x, pos.y, pos.z, 50, 2.0, 2.0, 2.0, 0.6);
        return true;
    }

    /** Damages entities without breaking blocks. */
    public static void bomb(ServerWorld world, Vec3d pos) {
        world.playSound(null, pos.x, pos.y, pos.z, WindMod.BURST, SoundCategory.NEUTRAL, 1F, 0.5F);
        world.createExplosion(null, pos.x, pos.y, pos.z, 4.0F, Explosion.DestructionType.NONE);
        world.spawnParticles(ParticleTypes.FLAME, pos.x, pos.y, pos.z, 50, 2.0, 2.0, 2.0, 0.6);
    }
}
