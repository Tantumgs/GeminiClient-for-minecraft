package com.example.geminiclient;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;

public class Main implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, dedicated, environment) -> {
            dispatcher.register(CommandManager.literal("hello").executes(context -> {
                context.getSource().sendFeedback(() -> net.minecraft.text.Text.of("Hello, world!"), false);
                return 1;
            }));
        });
    }
}
