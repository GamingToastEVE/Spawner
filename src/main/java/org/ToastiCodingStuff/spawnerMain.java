package org.ToastiCodingStuff;

import org.bukkit.plugin.java.JavaPlugin;

public class spawnerMain extends JavaPlugin {
    @Override
    public void onEnable() {
        getLogger().info("SpawnerPlugin is enabled!");
        getServer().getPluginManager().registerEvents(new spawnerBreakEventListener(this), this);
    }
    @Override
    public void onDisable() {
        getLogger().info("SpawnerPlugin is disabled!");
    }
}
