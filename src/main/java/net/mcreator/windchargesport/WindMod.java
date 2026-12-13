package net.mcreator.windchargesport;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

public class WindMod implements ModInitializer {
    public static Item WIND_CHARGE, WIND_TRAP_ITEM, WIND_BOMB;
    public static SoundEvent BURST;
    public static EntityType<WindTrapEntity> WIND_TRAP;

    public static Identifier id(String path) {
        return new Identifier("wind_charges_port", path);
    }

    @Override
    public void onInitialize() {
        WIND_CHARGE = item("wind_charge", WindItem.Kind.CHARGE);
        WIND_TRAP_ITEM = item("wind_charge_2", WindItem.Kind.TRAP);
        WIND_BOMB = item("wind_bomb", WindItem.Kind.BOMB);
        BURST = Registry.register(Registry.SOUND_EVENT, id("windburstexplosion"), new SoundEvent(id("windburstexplosion")));
        WIND_TRAP = Registry.register(Registry.ENTITY_TYPE, id("wind_trap"),
                FabricEntityTypeBuilder.<WindTrapEntity>create(SpawnGroup.MISC, WindTrapEntity::new)
                        .dimensions(EntityDimensions.fixed(1F, 1F)).trackRangeBlocks(64).build());
    }

    private static Item item(String name, WindItem.Kind kind) {
        return Registry.register(Registry.ITEM, id(name), new WindItem(kind, new Item.Settings().group(ItemGroup.COMBAT)));
    }
}
