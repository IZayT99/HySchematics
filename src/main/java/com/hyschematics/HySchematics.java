package com.hyschematics;

import com.hyschematics.commands.*;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import javax.annotation.Nonnull;
import java.util.logging.Level;

public class HySchematics extends JavaPlugin {

    public HySchematics(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        getLogger().at(Level.INFO).log("HySchematics loaded!");

        // Register all commands
        getCommandRegistry().registerCommand(new HySchematicsCommand());

        getLogger().at(Level.INFO).log("Commands registered: /HySchematics");
    }
}
