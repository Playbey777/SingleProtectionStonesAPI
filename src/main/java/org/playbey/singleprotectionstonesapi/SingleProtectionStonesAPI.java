package org.playbey.singleprotectionstonesapi;

import org.bukkit.plugin.java.JavaPlugin;
import org.playbey.singleprotectionstonesapi.managers.PSAPIHandler;

public class SingleProtectionStonesAPI extends JavaPlugin {

    private static volatile SingleProtectionStonesAPI instance;
    private static volatile PSAPIHandler implementation;

    @Override
    public void onEnable() {
        instance = this;
        getLogger().info("SingleProtectionStonesAPI enabled!");
        getLogger().info("Waiting for implementation registration...");
    }

    @Override
    public void onDisable() {
        implementation = null;
        instance = null;
    }

    public static SingleProtectionStonesAPI getInstance() {
        return instance;
    }

    public static boolean isAvailable() {
        return implementation != null;
    }

    public static PSAPIHandler getAPI() {
        PSAPIHandler handler = implementation;
        if (handler == null) {
            throw new IllegalStateException("SingleProtectionStones core plugin is not loaded or hasn't registered the API yet!");
        }
        return handler;
    }

    public static void registerImplementation(PSAPIHandler handler) {
        implementation = handler;
        SingleProtectionStonesAPI plugin = instance;
        if (plugin != null && handler != null) {
            plugin.getLogger().info("API Implementation registered successfully!");
        }
    }

    public static void unregisterImplementation() {
        implementation = null;
    }
}
