package com.agon.app.data

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: Long = 0,
    val name: String,
    val email: String,
    val phone: String = "",
    val password: String,
    val tribe: String = "",
    val language: String = "English",
    val isDeveloper: Boolean = false,
    val profileImage: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

@Serializable
data class Post(
    val id: Long = 0,
    val userName: String,
    val content: String,
    val imageUri: String? = null,
    val likes: Int = 0,
    val comments: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)

@Serializable
data class MarketItem(
    val id: Long = 0,
    val seller: String,
    val title: String,
    val description: String,
    val price: String,
    val category: String,
    val imageUri: String? = null,
    val phone: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Serializable
data class News(
    val id: Long = 0,
    val title: String,
    val content: String,
    val category: String,
    val source: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Serializable
data class ChatMessage(
    val id: Long = 0,
    val userName: String,
    val message: String,
    val response: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Serializable
data class Subscription(
    val id: Long = 0,
    val userName: String,
    val userEmail: String,
    val subjects: String,
    val phone: String,
    val transactionId: String = "",
    val amount: String = "1000 L",
    val status: String = "pending", // pending, approved, rejected
    val appliedAt: Long = System.currentTimeMillis(),
    val decidedAt: Long = 0
)

@Serializable
data class QuizScore(
    val id: Long = 0,
    val userName: String,
    val score: Int,
    val total: Int,
    val category: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Serializable
data class Room(
    val id: Long = 0,
    val name: String,
    val type: String, // voice or video
    val host: String,
    val topic: String,
    val participants: Int = 1,
    val timestamp: Long = System.currentTimeMillis()
)

@Serializable
data class Notification(
    val id: Long = 0,
    val title: String,
    val body: String,
    val user: String = "",
    val type: String = "general",
    val isRead: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

@Serializable
data class SierraTribe(
    val name: String,
    val region: String,
    val greeting: String = ""
)

object SierraLeoneTribes {
    val all = listOf(
        SierraTribe("Mende", "Southern & Eastern Province", "Bawu!"),
        SierraTribe("Temne", "Northern Province", "Ɓa kəŋ!"),
        SierraTribe("Krio", "Western Area (Freetown)", "Kushe!"),
        SierraTribe("Susu", "Coastal North", "An sare!"),
        SierraTribe("Limba", "Northern Province", "Kulipa!"),
        SierraTribe("Kono", "Eastern Province", "Kaiku!"),
        SierraTribe("Fula", "All over Sierra Leone", "Jam tan!"),
        SierraTribe("Mandingo", "Eastern Province", "I ni ce!"),
        SierraTribe("Sherbro", "Southern Province", "A bu kis!"),
        SierraTribe("Loko", "Northern Province", "A jaga!"),
        SierraTribe("Kissi", "Eastern Province", "A lo!"),
        SierraTribe("Gola", "Border regions", "Gbo!"),
        SierraTribe("Vai", "South East", "Woi!"),
        SierraTribe("Kru", "Coastal areas", "Mai!"),
        SierraTribe("Yalunka", "Northern Province", "Taa!"),
        SierraTribe("Koranko", "Northern Province", "A she!"),
        SierraTribe("Sitemu", "Northern Province", "An to!"),
        SierraTribe("Banta", "Southern Province", "Ba wo!"),
        SierraTribe("Dei", "Southern Province", "Ai!"),
        SierraTribe("Gbandi", "Eastern Province", "Ma!"),
        SierraTribe("Other", "Various", "Hello!")
    )
}

object SierraLeoneLanguages {
    val all = listOf(
        "English (Official)",
        "Krio (Sierra Leonean)",
        "Mende",
        "Temne",
        "Limba",
        "Kono",
        "Susu",
        "Fula",
        "Mandingo",
        "Sherbro",
        "Loko",
        "Kissi",
        "French",
        "Arabic"
    )
}
