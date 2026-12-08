package com.enderdevelopment.cobblemonservertools;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("hello").executes(context -> {
                context.getSource().sendSuccess(
                        () -> Component.literal("Hello from Cobblemon Server Tools!"), false);
                return Command.SINGLE_SUCCESS;
            }));
            dispatcher.register(Commands.literal("cobblemonhelp").executes(context -> {
                context.getSource().sendSuccess(
                        () -> Component.literal("Explore, battle, trade, and enjoy the Cobblemon server!"), false);
                context.getSource().sendSuccess(
                        () -> Component.literal("Server utility: /hello"), false);
                return Command.SINGLE_SUCCESS;
            }));
        });
    }
}
