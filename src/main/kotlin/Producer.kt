package org.example

import org.apache.kafka.clients.producer.KafkaProducer
import org.apache.kafka.clients.producer.ProducerRecord
import java.util.*

fun main() {
    println("🚀 Запуск простого Producer...")

    // Настройки
    val props = Properties().apply {
        put("bootstrap.servers", "localhost:9092")
        put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer")
        put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer")
    }

    // Создаем producer
    val producer = KafkaProducer<String, String>(props)

    // Топик для отправки
    val topic = "test-topic"

    // Отправляем 10 сообщений
    for (i in 1..10) {
        val message = "Сообщение номер $i"
        val record = ProducerRecord(topic, "key-$i", message)

        producer.send(record) { metadata, exception ->
            if (exception == null) {
                println("✅ Отправлено: '$message' в partition ${metadata.partition()}")
            } else {
                println("❌ Ошибка: ${exception.message}")
            }
        }

        // Ждем 1 секунду
        Thread.sleep(1000)
    }

    // Закрываем producer
    producer.close()
    println("👋 Producer завершил работу")
}