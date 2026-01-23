package com.hyschematics.pages;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.protocol.packets.interface_.CustomUIEventBindingType;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.pages.InteractiveCustomUIPage;
import com.hypixel.hytale.server.core.ui.builder.EventData;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.ui.builder.UIEventBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import javax.annotation.Nonnull;

/**
 * HySchematicsPage - A page with a list of schematics.
 *
 * Features:
 *   - Left click on a schematic item to select it
 *   - Right click on a schematic item to edit its parameters (future feature)
 */
public class HySchematicsPage extends InteractiveCustomUIPage<HySchematicsPage.SchematicEventData> {

    /**
     * SchematicEventData - Contains data from schematic item clicks.
     *
     * Fields:
     *   - action: The action type ("Select" for left click, "Edit" for right click)
     *   - schematicId: The ID of the schematic that was clicked
     */
    public static class SchematicEventData {
        public String action;        // Action identifier ("Select" or "Edit")
        public String schematicId;   // ID of the schematic item

        /**
         * Codec for serializing/deserializing the event data.
         */
        public static final BuilderCodec<SchematicEventData> CODEC = BuilderCodec.builder(SchematicEventData.class, SchematicEventData::new)
            .append(new KeyedCodec<>("Action", Codec.STRING), (SchematicEventData o, String v) -> o.action = v, (SchematicEventData o) -> o.action)
            .add()
            .append(new KeyedCodec<>("SchematicId", Codec.STRING), (SchematicEventData o, String v) -> o.schematicId = v, (SchematicEventData o) -> o.schematicId)
            .add()
            .build();
    }

    public HySchematicsPage(@Nonnull PlayerRef playerRef) {
        super(playerRef, CustomPageLifetime.CanDismissOrCloseThroughInteraction, SchematicEventData.CODEC);
    }

    @Override
    public void build(
        @Nonnull Ref<EntityStore> ref,
        @Nonnull UICommandBuilder commandBuilder,
        @Nonnull UIEventBuilder eventBuilder,
        @Nonnull Store<EntityStore> store
    ) {
        // Load the UI
        commandBuilder.append("Pages/HySchematicsPage.ui");

        // Bind left click (Activating) events for each schematic item - for selection
        eventBuilder.addEventBinding(
            CustomUIEventBindingType.Activating,
            "#SchematicItem1",
            new EventData()
                .append("Action", "Select")
                .append("SchematicId", "1")
        );

        eventBuilder.addEventBinding(
            CustomUIEventBindingType.Activating,
            "#SchematicItem2",
            new EventData()
                .append("Action", "Select")
                .append("SchematicId", "2")
        );

        eventBuilder.addEventBinding(
            CustomUIEventBindingType.Activating,
            "#SchematicItem3",
            new EventData()
                .append("Action", "Select")
                .append("SchematicId", "3")
        );

        eventBuilder.addEventBinding(
            CustomUIEventBindingType.Activating,
            "#SchematicItem4",
            new EventData()
                .append("Action", "Select")
                .append("SchematicId", "4")
        );

        eventBuilder.addEventBinding(
            CustomUIEventBindingType.Activating,
            "#SchematicItem5",
            new EventData()
                .append("Action", "Select")
                .append("SchematicId", "5")
        );
    }

    @Override
    public void handleDataEvent(
        @Nonnull Ref<EntityStore> ref,
        @Nonnull Store<EntityStore> store,
        @Nonnull SchematicEventData data
    ) {
        Player player = store.getComponent(ref, Player.getComponentType());

        // Handle different actions
        if ("Select".equals(data.action)) {
            // Left click - select the schematic
            String schematicId = data.schematicId != null ? data.schematicId : "unknown";
            playerRef.sendMessage(Message.raw("Schematic sélectionné: " + schematicId));
            // TODO: Update UI to show selected state
        } else if ("Edit".equals(data.action)) {
            // Right click - open edit UI (future feature)
            String schematicId = data.schematicId != null ? data.schematicId : "unknown";
            playerRef.sendMessage(Message.raw("Modification des paramètres du schematic: " + schematicId));
            // TODO: Open edit UI page
        }

        // Don't close the page on selection - only close on explicit close action
    }
}
