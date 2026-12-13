package net.mcreator.windchargesport;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/** Looks like a snowball entity to the client, so it shows the item texture with no custom packets. */
public class WindProjectile extends SnowballEntity {
    private final WindItem.Kind kind;

    public WindProjectile(World world, LivingEntity owner, WindItem.Kind kind) {
        super(world, owner);
        this.kind = kind;
    }

    @Override
    protected void onCollision(HitResult hit) {
        if (!(world instanceof ServerWorld)) return;
        ServerWorld server = (ServerWorld) world;
        Vec3d pos = hit.getPos();
        if (kind == WindItem.Kind.CHARGE) {
            Bursts.launch(server, pos, null);
        } else if (kind == WindItem.Kind.BOMB) {
            Bursts.bomb(server, pos);
        } else {
            WindTrapEntity trap = new WindTrapEntity(WindMod.WIND_TRAP, server);
            trap.updatePosition(pos.x, pos.y + 0.1, pos.z);
            server.spawnEntity(trap);
        }
        remove();
    }
}
