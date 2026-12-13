package net.mcreator.windchargesport;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class WindItem extends Item {
    public enum Kind { CHARGE, TRAP, BOMB }

    private final Kind kind;

    public WindItem(Kind kind, Settings settings) {
        super(settings);
        this.kind = kind;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            WindProjectile projectile = new WindProjectile(world, user, kind);
            ItemStack shown = stack.copy();
            shown.setCount(1);
            projectile.setItem(shown);
            projectile.setProperties(user, user.pitch, user.yaw, 0F, 2.0F, 0F);
            world.spawnEntity(projectile);
        }
        if (!user.abilities.creativeMode) stack.decrement(1);
        return TypedActionResult.success(stack, world.isClient);
    }
}
