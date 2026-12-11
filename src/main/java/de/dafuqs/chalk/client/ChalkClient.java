package de.dafuqs.chalk.client;

import de.dafuqs.chalk.common.Chalk;
import de.dafuqs.chalk.common.ChalkRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;

public class ChalkClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        for (ChalkRegistry.ChalkVariant chalkVariant : ChalkRegistry.chalkVariants.values()) {
            chalkVariant.registerClient();
        }

        // Hand-drawn arrow marks, on by default. Turn off in Options > Resource Packs for the original look.
        FabricLoader.getInstance().getModContainer(Chalk.MOD_ID).ifPresent(chalkMod -> ResourceLoader.registerBuiltinPack(
                Chalk.id("hand_drawn_arrows"),
                chalkMod,
                Component.literal("Hand-drawn Chalk Arrows"),
                PackActivationType.DEFAULT_ENABLED));
    }
}
