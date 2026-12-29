package org.browsit.conversations.fabric.mixin;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.dedicated.DedicatedServer;
import org.browsit.conversations.fabric.FabricConversations;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(DedicatedServer.class)
public abstract class ConsoleInputMixin {

    @Redirect(method = "handleConsoleInputs", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/commands/Commands;performPrefixedCommand(Lnet/minecraft/commands/CommandSourceStack;Ljava/lang/String;)V"))
    private void conversations$handleConsoleInput(Commands commands, CommandSourceStack source, String command) {
        if (FabricConversations.handleConsoleInput(commands, command)) {
            return;
        }
        commands.performPrefixedCommand(source, command);
    }
}
