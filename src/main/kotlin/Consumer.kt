package org.example

import org.apache.kafka.clients.consumer.KafkaConsumer
import java.time.Duration
import java.util.*

fun main() {
    println("📥 Запуск простого Consumer...")

    // Настройки
    val props = Properties().apply {
        put("bootstrap.servers", "localhost:9092")
        put("group.id", "simple-consumer-group")
        put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")
        put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")
        put("auto.offset.reset", "earliest") // читать с начала
    }

    // Создаем consumer
    val consumer = KafkaConsumer<String, String>(props)

    // Подписываемся на топик
    consumer.subscribe(listOf("test-topic"))

    println("🔄 Ожидание сообщений... (Ctrl+C для остановки)")

    // Бесконечный цикл чтения сообщений
    try {
        while (true) {
            // Получаем сообщения (ждем до 1 секунды)
            val records = consumer.poll(Duration.ofMillis(1000))

            // Обрабатываем каждое сообщение
            records.forEach { record ->
                println("=".repeat(40))
                println("📨 Получено сообщение:")
                println("   Ключ: ${record.key()}")
                println("   Значение: ${record.value()}")
                println("   Топик: ${record.topic()}")
                println("   Partition: ${record.partition()}")
                println("   Offset: ${record.offset()}")
            }
        }
    } catch (e: Exception) {
        println("⚠️ Ошибка: ${e.message}")
    } finally {
        consumer.close()
        println("👋 Consumer завершил работу")
    }
}