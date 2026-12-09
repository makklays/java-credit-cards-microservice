package com.techmatrix18.bot;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import com.pengrad.telegrambot.UpdatesListener;
import com.pengrad.telegrambot.model.Update;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

/**
 * Simple Telegram bot example that sends a message.
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @since 25-12-2025
 * @version 0.0.1
 */

@Component
public class MyTelegramBot {
    private final TelegramBot bot;

    public MyTelegramBot(TelegramBot bot) {
        this.bot = bot;
    }

    @PostConstruct
    public void start() {
        bot.setUpdatesListener(updates -> {
            for (Update update : updates) {
                if (update.message() != null && update.message().text() != null) {
                    long chatId = update.message().chat().id();
                    String messageText = update.message().text();

                    if ("/start".equals(messageText)) {
                        bot.execute(new SendMessage(
                                chatId,
                                "Привет! Бот микросервиса кредитных карт активен.\nВаш chat_id: " + chatId
                        ));
                    } else {
                        bot.execute(new SendMessage(chatId, "Вы сказали: " + messageText));
                    }
                }
            }
            return UpdatesListener.CONFIRMED_UPDATES_ALL;
        });
    }

    @PreDestroy
    public void stop() {
        bot.removeGetUpdatesListener();
    }
}

