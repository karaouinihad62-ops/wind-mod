package net.mcreator.windchargesport;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendereregistry.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.util.Identifier;

public class WindClient implements ClientModInitializer {
    private static class Invisible extends EntityRenderer<WindTrapEntity> {
        Invisible(EntityRenderDispatcher dispatcher) {
            super(dispatcher);
        }

        @Override
        public Identifier getTexture(WindTrapEntity entity) {
            return WindMod.id("textures/item/windtrap.png");
        }
    }

    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.INSTANCE.register(WindMod.WIND_TRAP, (dispatcher, context) -> new Invisible(dispatcher));
    }
}
