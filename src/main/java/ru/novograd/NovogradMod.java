package ru.novograd;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NovogradMod implements ModInitializer {

    public static final String MOD_ID = "novograd";
    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {

        LOGGER.info("НОВОГРАД: мод загружается!");

        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) -> {

                    dispatcher.register(
                            CommandManager.literal("ng")

                                    .then(CommandManager.literal("help")
                                            .executes(context -> {
                                                context.getSource().sendFeedback(
                                                        () -> Text.literal(
                                                                "§6§lНОВОГРАД — команды города"
                                                        ),
                                                        false
                                                );

                                                context.getSource().sendFeedback(
                                                        () -> Text.literal(
                                                                "§e/ng balance §7— баланс"
                                                        ),
                                                        false
                                                );

                                                context.getSource().sendFeedback(
                                                        () -> Text.literal(
                                                                "§e/ng info §7— информация о городе"
                                                        ),
                                                        false
                                                );

                                                return 1;
                                            })
                                    )

                                    .then(CommandManager.literal("balance")
                                            .executes(context -> {
                                                context.getSource().sendFeedback(
                                                        () -> Text.literal(
                                                                "§6НОВОГРАД: §fсистема экономики готовится."
                                                        ),
                                                        false
                                                );
                                                return 1;
                                            })
                                    )

                                    .then(CommandManager.literal("info")
                                            .executes(context -> {
                                                context.getSource().sendFeedback(
                                                        () -> Text.literal(
                                                                "§6§lНОВОГРАД"
                                                        ),
                                                        false
                                                );

                                                context.getSource().sendFeedback(
                                                        () -> Text.literal(
                                                                "§fРоссий