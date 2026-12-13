package net.mcreator.windchargesport;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/** Invisible trap: launches the first creature that steps in. Swinging nearby pushes it. */
public class WindTrapEntity extends Entity {
    public WindTrapEntity(EntityType<? extends WindTrapEntity> type, World world) {
        super(type, world);
    }

    @Override
    public void tick() {
        super.tick();
        if (!(world instanceof ServerWorld)) return;
        ServerWorld server = (ServerWorld) world;
        for (PlayerEntity player : world.getPlayers()) {
            if (player.handSwinging && player.squaredDistanceTo(this) < 16) {
                Vec3d look = player.getRotationVector();
                setVelocity(look.x, getVelocity().y + 0.1, look.z);
            }
        }
        setVelocity(getVelocity().add(0, -0.08, 0));
        move(MovementType.SELF, getVelocity());
        setVelocity(getVelocity().multiply(0.6, 0.98, 0.6));
        if (age % 4 == 0) {
            server.spawnParticles(ParticleTypes.CLOUD, getX(), getY() + 0.5, getZ(), 1, 0.5, 0.3, 0.5, 0.0);
        }
        // one second to get out of the way after throwing it
        if (age > 20 && Bursts.launch(server, getPos(), this)) remove();
    }

    @Override protected void initDataTracker() { }
    @Override protected void readCustomDataFromNbt(NbtCompound tag) { }
    @Override protected void writeCustomDataToNbt(NbtCompound tag) { }

    @Override
    public Packet<?> createSpawnPacket() {
        return new EntitySpawnS2CPacket(this);
    }
}
