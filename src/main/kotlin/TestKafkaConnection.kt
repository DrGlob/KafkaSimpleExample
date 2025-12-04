package org.example

import org.apache.kafka.clients.admin.AdminClient
import org.apache.kafka.clients.admin.ListTopicsOptions
import java.util.*

fun main() {
    println("🔍 Тестируем подключение к Kafka...")

    val props = Properties().apply {
        put("bootstrap.servers", "localhost:9092")
        put("request.timeout.ms", "5000")
        put("connections.max.idle.ms", "10000")
    }

    try {
        val adminClient = AdminClient.create(props)

        println("Пробую подключиться к localhost:9092...")

        // Пробуем получить список топиков
        val topics = adminClient.listTopics(ListTopicsOptions().timeoutMs(5000)).names().get()

        if (topics.isEmpty()) {
            println("✅ Подключение успешно! Топиков пока нет.")
        } else {
            println("✅ Подключение успешно! Найдено топиков: ${topics.size}")
            topics.forEach { println("   - $it") }
        }

        adminClient.close()

        // Теперь пробуем создать producer
        println("\n🔧 Тестируем Producer...")
        testProducer()

    } catch (e: Exception) {
        println("❌ Ошибка подключения: ${e.message}")
        println("\nВозможные решения:")
        println("1. Kafka не запущена: docker-compose -f docker-compose-simple.yml up -d")
        println("2. Проверь порт 9092: lsof -i :9092")
        println("3. Попробуй перезапустить Docker")
    }
}

fun testProducer() {
    val props = Properties().apply {
        put("bootstrap.servers", "localhost:9092")
        put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer")
        put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer")
        put("max.block.ms", "5000")
    }

    try {
        val producer = org.apache.kafka.clients.producer.KafkaProducer<String, String>(props)

        // Просто создаем producer, не отправляем ничего
        println("✅ Producer создан успешно!")

        producer.close()

    } catch (e: Exception) {
        println("❌ Ошибка создания Producer: ${e.message}")
    }
}