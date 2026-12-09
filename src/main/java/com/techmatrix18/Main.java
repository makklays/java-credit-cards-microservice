package com.techmatrix18;

import com.techmatrix18.service.TelegramService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main class to run the Spring Boot application.
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @version 0.0.1
 * @since 25.12.2025
 */

@SpringBootApplication
@EnableScheduling
public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        System.out.println("Hello world from 'Credit Card' microservice!");
        ConfigurableApplicationContext context = SpringApplication.run(Main.class, args);

        TelegramService telegramService = context.getBean(TelegramService.class);
        Long adminChatId = context.getEnvironment().getProperty("telegram.bot.admin-chat-id", Long.class);

        try {
            telegramService.sendMessage(adminChatId, "🚀 Микросервис успешно запущен!");
            log.info("Уведомление о запуске успешно отправлено в Telegram (chatId={})", adminChatId);
        } catch (Exception e) {
            log.warn("Не удалось отправить уведомление о запуске в Telegram: {}", e.getMessage());
        }
    }
}

