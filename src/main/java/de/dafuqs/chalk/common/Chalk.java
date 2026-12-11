package de.dafuqs.chalk.common;

import de.dafuqs.chalk.config.ChalkConfig;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Chalk implements ModInitializer {
	
	public static final String MOD_ID = "chalk";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	
	public static ChalkConfig CONFIG;
	
	@Override
	public void onInitialize() {
		CONFIG = ChalkConfig.load();
		ChalkRegistry.init();
	}
	
	@Contract(value = "_ -> new", pure = true)
	public static @NotNull Identifier id(String name) {
		return Identifier.fromNamespaceAndPath(MOD_ID, name);
	}
}
