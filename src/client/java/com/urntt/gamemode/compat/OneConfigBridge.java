package com.urntt.gamemode.compat;

import com.urntt.gamemode.config.GameModeSettings;
import java.util.Optional;
import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;

/**
 * Connects the mod to its optional OneConfig integration without referencing OneConfig classes. The integration in
 * {@code compat.oneconfig} registers itself here when OneConfig calls its entrypoint, so while OneConfig is not
 * installed nothing is registered and OneConfig mode is unavailable.
 */
public final class OneConfigBridge {
	/** OneConfig's mod id. */
	public static final String MOD_ID = "oneconfig";
	/**
	 * Names of the properties in OneConfig's config tree. OneConfig names each property after its field in
	 * {@code GameModeOneConfig}; they are also the keys in OneConfig's file.
	 */
	public static final String ENABLED_PROPERTY = "enabled";
	public static final String SWITCHER_KEY_PROPERTY = "switcherKey";
	public static final String FOLLOW_SERVER_CHANGES_PROPERTY = "followServerChanges";

	private static @Nullable Supplier<GameModeSettings> settings;
	private static @Nullable Runnable openOneConfig;

	private OneConfigBridge() {
	}

	/**
	 * Called by the OneConfig integration once its settings are registered with OneConfig.
	 *
	 * @param settings      the settings OneConfig currently applies
	 * @param openOneConfig opens OneConfig's screen on this mod's page
	 */
	public static void register(final Supplier<GameModeSettings> settings, final Runnable openOneConfig) {
		OneConfigBridge.settings = settings;
		OneConfigBridge.openOneConfig = openOneConfig;
	}

	/** Whether OneConfig is installed and holds this mod's settings. */
	public static boolean isAvailable() {
		return settings != null;
	}

	/** The settings OneConfig currently applies, if it is available. */
	public static Optional<GameModeSettings> settings() {
		return settings != null ? Optional.of(settings.get()) : Optional.empty();
	}

	/** Opens OneConfig's screen on this mod's page, if OneConfig is available. */
	public static void openOneConfig() {
		if (openOneConfig != null) {
			openOneConfig.run();
		}
	}
}
