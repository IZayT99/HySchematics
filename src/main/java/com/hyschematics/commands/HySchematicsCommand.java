package com.hyschematics.commands;

import com.hyschematics.pages.HySchematicsPage;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import javax.annotation.Nonnull;

public class HySchematicsCommand extends AbstractPlayerCommand {

    public HySchematicsCommand() {
        super("HySchematics", "Opens HySchematics ui");
    }

    @Override
    protected void execute(
        @Nonnull CommandContext context,
        @Nonnull Store<EntityStore> store,
        @Nonnull Ref<EntityStore> ref,
        @Nonnull PlayerRef playerRef,
        @Nonnull World world
    ) {
        Player player = (Player) store.getComponent(ref, Player.getComponentType());
        HySchematicsPage page = new HySchematicsPage(playerRef);
        player.getPageManager().openCustomPage(ref, store, page);
    }
}
