package de.dafuqs.chalk.config;

import de.dafuqs.chalk.common.Chalk;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Chalk's settings, kept in config/chalk.properties so no config library is needed.
 * The file is created with the defaults the first time the game starts.
 */
public final class ChalkConfig {

	private static final String FILE_NAME = "chalk.properties";
	private static final String EMIT_PARTICLES_KEY = "emitParticles";

	public final boolean emitParticles;

	private ChalkConfig(boolean emitParticles) {
		this.emitParticles = emitParticles;
	}

	public static ChalkConfig load() {
		Path configFile = FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
		Properties settings = new Properties();
		settings.setProperty(EMIT_PARTICLES_KEY, "true");

		if (Files.exists(configFile)) {
			try (Reader reader = Files.newBufferedReader(configFile)) {
				settings.load(reader);
			} catch (IOException readError) {
				Chalk.LOGGER.warn("Could not read {}, using the defaults", configFile, readError);
			}
		} else {
			try (Writer writer = Files.newBufferedWriter(configFile)) {
				settings.store(writer, "Chalk settings. emitParticles: puff of dust when drawing or wiping a mark (true/false)");
			} catch (IOException writeError) {
				Chalk.LOGGER.warn("Could not write {}", configFile, writeError);
			}
		}

		return new ChalkConfig(Boolean.parseBoolean(settings.getProperty(EMIT_PARTICLES_KEY, "true").trim()));
	}
}
