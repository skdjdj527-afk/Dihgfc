package net.umbra.spearpvp;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Tiny config file: config/umbra-spear-pvp.properties */
public final class Config {
    public static final int MIN_DELAY = 0;
    public static final int MAX_DELAY = 100;
    public static final int DEFAULT_DELAY = 0;

    /** Delay in ticks between every step (switch, jab, switch back). 0 = everything in the same tick. 1 tick = 0.05 s. */
    public static int delay = DEFAULT_DELAY;

    private Config() {}

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("umbra-spear-pvp.properties");
    }

    public static int clamp(int v) {
        return Math.max(MIN_DELAY, Math.min(MAX_DELAY, v));
    }

    public static void load() {
        Path f = file();
        if (!Files.exists(f)) {
            save();
            return;
        }
        try (InputStream in = Files.newInputStream(f)) {
            Properties p = new Properties();
            p.load(in);
            delay = clamp(Integer.parseInt(p.getProperty("delay_ticks", String.valueOf(DEFAULT_DELAY)).trim()));
        } catch (IOException | NumberFormatException e) {
            UmbraSpearClient.LOGGER.warn("Could not read config, using defaults", e);
            delay = DEFAULT_DELAY;
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("delay_ticks", String.valueOf(clamp(delay)));
        try (OutputStream out = Files.newOutputStream(file())) {
            p.store(out, "Umbra Spear PvP (delay in ticks, 0-100, 0 = same tick)");
        } catch (IOException e) {
            UmbraSpearClient.LOGGER.warn("Could not save config", e);
        }
    }
}
