package org.browsit.conversations.fabric;

import java.util.Optional;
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

    public static final UUID CONSOLE_UUID = new UUID(0L, 0L);

    private static boolean initialized;

    /**
     * Initalizes the Conversations API.
     */
    public static void init(MinecraftServer server) {
        if (initialized) throw new IllegalStateException("Conversations(Fabric) API already initialized");

        Conversations.init(AdventureConversationsProvider.create(MinecraftServerAudiences.of(server)));
        initialized = true;
    }

    /**
     * Cleans up the Conversations API.
     */
    public static void cleanUp() {
        if (!initialized)
            throw new IllegalStateException("Conversations(Fabric) API not initialized");

        Conversations.cleanUp();
        initialized = false;
    }

    public static Conversation createConsoleConversation(ConversationAudience audience) {
        return Conversations.create(CONSOLE_UUID, audience);
    }

    public static boolean handleConsoleInput(Commands commands, String rawInput) {
        if (!initialized || rawInput == null) {
            return false;
        }
        final String input = rawInput.trim();
        if (input.isEmpty()) {
            return false;
        }
        final Optional<Conversation> conversation = Conversations.getConversationOf(CONSOLE_UUID);
        if (conversation.isEmpty()) {
            return false;
        }
        final String candidate = input.startsWith("/") ? input.substring(1).trim() : input;
        if (candidate.isEmpty()) {
            return false;
        }
        final String root = candidate.split("\\s+", 2)[0];
        if (commands != null && commands.getDispatcher().getRoot().getChild(root) != null) {
            return false;
        }
        conversation.get().handleInput(candidate);
        return true;
    }

}
