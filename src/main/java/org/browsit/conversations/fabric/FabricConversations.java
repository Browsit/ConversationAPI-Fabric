package org.browsit.conversations.fabric;

import java.util.UUID;
import org.browsit.conversations.api.Conversations;
import org.browsit.conversations.api.audience.ConversationAudience;
import org.browsit.conversations.api.data.Conversation;
import org.browsit.conversations.impl.provider.AdventureConversationsProvider;
import net.kyori.adventure.platform.modcommon.MinecraftServerAudiences;
import net.minecraft.commands.Commands;
import net.minecraft.server.MinecraftServer;

/**
 * @author Illusion
 * created on 2/22/2023
 * <p>
 * Fabric wrapper for {@link Conversations}.
 */
public class FabricConversations {

    public static final UUID CONSOLE_UUID = Conversations.CONSOLE_UUID;

    private static boolean initialized;

    /**
     * Initalizes the Conversations API.
     */
    public static void init(MinecraftServer server) {
        if (initialized) throw new IllegalStateException("ConversationsAPI (Fabric) already initialized");

        Conversations.init(AdventureConversationsProvider.create(MinecraftServerAudiences.of(server)));
        initialized = true;
    }

    /**
     * Cleans up the Conversations API.
     */
    public static void cleanUp() {
        if (!initialized)
            throw new IllegalStateException("ConversationsAPI (Fabric) not initialized");

        Conversations.cleanUp();
        initialized = false;
    }

    public static Conversation createConsoleConversation(ConversationAudience audience) {
        return Conversations.createConsole(audience);
    }

    public static boolean handleConsoleInput(Commands commands, String rawInput) {
        if (!initialized) {
            return false;
        }
        return Conversations.handleConsoleInput(rawInput,
                root -> commands != null && commands.getDispatcher().getRoot().getChild(root) != null);
    }

}
