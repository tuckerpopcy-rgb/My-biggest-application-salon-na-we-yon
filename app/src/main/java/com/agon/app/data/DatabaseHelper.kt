package com.agon.app.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Authentic SQLite database for Salon Na We Yon.
 * Handles persistent storage of users, posts, market items, news, chat, quizzes, etc.
 */
class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "salon_na_we_yon.db"
        private const val DATABASE_VERSION = 1

        // Users table
        const val TABLE_USERS = "users"
        const val COL_USER_ID = "id"
        const val COL_USER_NAME = "name"
        const val COL_USER_EMAIL = "email"
        const val COL_USER_PHONE = "phone"
        const val COL_USER_PASSWORD = "password"
        const val COL_USER_TRIBE = "tribe"
        const val COL_USER_LANGUAGE = "language"
        const val COL_USER_IS_DEVELOPER = "is_developer"
        const val COL_USER_PROFILE_IMAGE = "profile_image"
        const val COL_USER_CREATED_AT = "created_at"

        // Posts (social feed)
        const val TABLE_POSTS = "posts"
        const val COL_POST_ID = "id"
        const val COL_POST_USER = "user_name"
        const val COL_POST_CONTENT = "content"
        const val COL_POST_IMAGE = "image_uri"
        const val COL_POST_LIKES = "likes"
        const val COL_POST_COMMENTS = "comments_count"
        const val COL_POST_CREATED_AT = "created_at"

        // Market
        const val TABLE_MARKET = "market_items"
        const val COL_MARKET_ID = "id"
        const val COL_MARKET_SELLER = "seller"
        const val COL_MARKET_TITLE = "title"
        const val COL_MARKET_DESC = "description"
        const val COL_MARKET_PRICE = "price"
        const val COL_MARKET_CATEGORY = "category"
        const val COL_MARKET_IMAGE = "image_uri"
        const val COL_MARKET_PHONE = "phone"
        const val COL_MARKET_CREATED_AT = "created_at"

        // News
        const val TABLE_NEWS = "news"
        const val COL_NEWS_ID = "id"
        const val COL_NEWS_TITLE = "title"
        const val COL_NEWS_CONTENT = "content"
        const val COL_NEWS_CATEGORY = "category"
        const val COL_NEWS_SOURCE = "source"
        const val COL_NEWS_CREATED_AT = "created_at"

        // AI Chat messages
        const val TABLE_AI_CHAT = "ai_chat"
        const val COL_AI_ID = "id"
        const val COL_AI_USER = "user_name"
        const val COL_AI_MESSAGE = "message"
        const val COL_AI_RESPONSE = "response"
        const val COL_AI_CREATED_AT = "created_at"

        // Class subscriptions
        const val TABLE_SUBSCRIPTIONS = "subscriptions"
        const val COL_SUB_ID = "id"
        const val COL_SUB_USER = "user_name"
        const val COL_SUB_USER_EMAIL = "user_email"
        const val COL_SUB_SUBJECTS = "subjects"
        const val COL_SUB_PHONE = "phone"
        const val COL_SUB_TRANSACTION = "transaction_id"
        const val COL_SUB_AMOUNT = "amount"
        const val COL_SUB_STATUS = "status" // pending, approved, rejected
        const val COL_SUB_APPLIED_AT = "applied_at"
        const val COL_SUB_DECIDED_AT = "decided_at"

        // Quiz questions
        const val TABLE_QUIZ_SCORES = "quiz_scores"
        const val COL_QUIZ_ID = "id"
        const val COL_QUIZ_USER = "user_name"
        const val COL_QUIZ_SCORE = "score"
        const val COL_QUIZ_TOTAL = "total"
        const val COL_QUIZ_CATEGORY = "category"
        const val COL_QUIZ_CREATED_AT = "created_at"

        // Voice/video rooms
        const val TABLE_ROOMS = "rooms"
        const val COL_ROOM_ID = "id"
        const val COL_ROOM_NAME = "name"
        const val COL_ROOM_TYPE = "type" // voice or video
        const val COL_ROOM_HOST = "host"
        const val COL_ROOM_TOPIC = "topic"
        const val COL_ROOM_PARTICIPANTS = "participants"
        const val COL_ROOM_CREATED_AT = "created_at"

        // Developer settings
        const val TABLE_DEV_CONFIG = "dev_config"
        const val COL_CONFIG_KEY = "key"
        const val COL_CONFIG_VALUE = "value"

        // Notifications
        const val TABLE_NOTIFICATIONS = "notifications"
        const val COL_NOTIF_ID = "id"
        const val COL_NOTIF_TITLE = "title"
        const val COL_NOTIF_BODY = "body"
        const val COL_NOTIF_USER = "user_name"
        const val COL_NOTIF_TYPE = "type"
        const val COL_NOTIF_READ = "is_read"
        const val COL_NOTIF_CREATED_AT = "created_at"

        // Messages
        const val TABLE_MESSAGES = "messages"
        const val COL_MSG_ID = "id"
        const val COL_MSG_FROM = "sender"
        const val COL_MSG_TO = "receiver"
        const val COL_MSG_CONTENT = "content"
        const val COL_MSG_ROOM = "room_id"
        const val COL_MSG_CREATED_AT = "created_at"

        @Volatile
        private var INSTANCE: DatabaseHelper? = null
        private val _dbChangeSignal = MutableStateFlow(0L)
        val dbChangeSignal: StateFlow<Long> = _dbChangeSignal.asStateFlow()

        fun getInstance(context: Context): DatabaseHelper {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: DatabaseHelper(context.applicationContext).also { INSTANCE = it }
            }
        }

        fun notifyChanged() {
            _dbChangeSignal.value = System.currentTimeMillis()
        }
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE $TABLE_USERS (
                $COL_USER_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_USER_NAME TEXT NOT NULL,
                $COL_USER_EMAIL TEXT UNIQUE NOT NULL,
                $COL_USER_PHONE TEXT,
                $COL_USER_PASSWORD TEXT NOT NULL,
                $COL_USER_TRIBE TEXT,
                $COL_USER_LANGUAGE TEXT DEFAULT 'English',
                $COL_USER_IS_DEVELOPER INTEGER DEFAULT 0,
                $COL_USER_PROFILE_IMAGE TEXT,
                $COL_USER_CREATED_AT INTEGER NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_POSTS (
                $COL_POST_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_POST_USER TEXT NOT NULL,
                $COL_POST_CONTENT TEXT NOT NULL,
                $COL_POST_IMAGE TEXT,
                $COL_POST_LIKES INTEGER DEFAULT 0,
                $COL_POST_COMMENTS INTEGER DEFAULT 0,
                $COL_POST_CREATED_AT INTEGER NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_MARKET (
                $COL_MARKET_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_MARKET_SELLER TEXT NOT NULL,
                $COL_MARKET_TITLE TEXT NOT NULL,
                $COL_MARKET_DESC TEXT,
                $COL_MARKET_PRICE TEXT,
                $COL_MARKET_CATEGORY TEXT,
                $COL_MARKET_IMAGE TEXT,
                $COL_MARKET_PHONE TEXT,
                $COL_MARKET_CREATED_AT INTEGER NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_NEWS (
                $COL_NEWS_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NEWS_TITLE TEXT NOT NULL,
                $COL_NEWS_CONTENT TEXT NOT NULL,
                $COL_NEWS_CATEGORY TEXT,
                $COL_NEWS_SOURCE TEXT,
                $COL_NEWS_CREATED_AT INTEGER NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_AI_CHAT (
                $COL_AI_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_AI_USER TEXT NOT NULL,
                $COL_AI_MESSAGE TEXT NOT NULL,
                $COL_AI_RESPONSE TEXT NOT NULL,
                $COL_AI_CREATED_AT INTEGER NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_SUBSCRIPTIONS (
                $COL_SUB_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_SUB_USER TEXT NOT NULL,
                $COL_SUB_USER_EMAIL TEXT NOT NULL,
                $COL_SUB_SUBJECTS TEXT NOT NULL,
                $COL_SUB_PHONE TEXT NOT NULL,
                $COL_SUB_TRANSACTION TEXT,
                $COL_SUB_AMOUNT TEXT DEFAULT '1000 L',
                $COL_SUB_STATUS TEXT DEFAULT 'pending',
                $COL_SUB_APPLIED_AT INTEGER NOT NULL,
                $COL_SUB_DECIDED_AT INTEGER DEFAULT 0
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_QUIZ_SCORES (
                $COL_QUIZ_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_QUIZ_USER TEXT NOT NULL,
                $COL_QUIZ_SCORE INTEGER NOT NULL,
                $COL_QUIZ_TOTAL INTEGER NOT NULL,
                $COL_QUIZ_CATEGORY TEXT,
                $COL_QUIZ_CREATED_AT INTEGER NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_ROOMS (
                $COL_ROOM_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_ROOM_NAME TEXT NOT NULL,
                $COL_ROOM_TYPE TEXT NOT NULL,
                $COL_ROOM_HOST TEXT NOT NULL,
                $COL_ROOM_TOPIC TEXT,
                $COL_ROOM_PARTICIPANTS INTEGER DEFAULT 1,
                $COL_ROOM_CREATED_AT INTEGER NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_DEV_CONFIG (
                $COL_CONFIG_KEY TEXT PRIMARY KEY,
                $COL_CONFIG_VALUE TEXT
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_NOTIFICATIONS (
                $COL_NOTIF_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NOTIF_TITLE TEXT NOT NULL,
                $COL_NOTIF_BODY TEXT NOT NULL,
                $COL_NOTIF_USER TEXT,
                $COL_NOTIF_TYPE TEXT,
                $COL_NOTIF_READ INTEGER DEFAULT 0,
                $COL_NOTIF_CREATED_AT INTEGER NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_MESSAGES (
                $COL_MSG_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_MSG_FROM TEXT NOT NULL,
                $COL_MSG_TO TEXT,
                $COL_MSG_CONTENT TEXT NOT NULL,
                $COL_MSG_ROOM TEXT,
                $COL_MSG_CREATED_AT INTEGER NOT NULL
            )
        """.trimIndent())

        // Seed with the developer account
        val now = System.currentTimeMillis()
        db.execSQL(
            "INSERT INTO $TABLE_USERS ($COL_USER_NAME, $COL_USER_EMAIL, $COL_USER_PHONE, $COL_USER_PASSWORD, $COL_USER_TRIBE, $COL_USER_LANGUAGE, $COL_USER_IS_DEVELOPER, $COL_USER_CREATED_AT) " +
            "VALUES ('Henry Tucker', 'developer@salon.sL', '+23278005188', 'dev2024', 'Krio', 'English', 1, $now)"
        )

        // Seed initial data
        seedNews(db, now)
        seedMarket(db, now)
        seedPosts(db, now)
        seedRooms(db, now)
        seedNotifications(db, now)
    }

    private fun seedNews(db: SQLiteDatabase, now: Long) {
        val newsTitles = listOf(
            Triple("President Bio Launches New Education Initiative",
                "His Excellency President Julius Maada Bio has launched a new education initiative aimed at improving literacy and numeracy across primary schools in Sierra Leone. The program will train 5,000 teachers over the next two years.",
                Pair("Politics", "State House")),
            Triple("Sierra Leone National Football Team Qualifies",
                "The Leone Stars have qualified for the next round of the Africa Cup of Nations qualifiers after a thrilling 2-1 victory at the Siaka Stevens Stadium in Freetown.",
                Pair("Sports", "SLFA")),
            Triple("Tech Hub Opens in Freetown",
                "A new innovation hub has opened in the heart of Freetown to support young entrepreneurs in technology and digital skills. The hub offers free training in coding, design, and digital marketing.",
                Pair("Technology", "Tech Salon")),
            Triple("Salon Na We Yon Reaches 100k Users",
                "The popular Sierra Leonean social platform Salon Na We Yon has officially crossed 100,000 active users, marking a milestone for local digital innovation.",
                Pair("Tech", "Salon Press")),
            Triple("Lumley Beach Revitalization Project",
                "The government has announced a major revitalization project for Lumley Beach, including new restaurants, cultural centers, and improved infrastructure for tourists and locals.",
                Pair("Tourism", "Ministry of Tourism")),
            Triple("Market Women Receive Microfinance Support",
                "Over 2,000 market women across Sierra Leone have received microfinance support through a partnership between local banks and international development partners.",
                Pair("Business", "Daily News")),
            Triple("Traditional Chiefs Meet in Makeni",
                "Paramount Chiefs from all 16 districts gathered in Makeni for the annual traditional leaders conference to discuss peace, unity, and development.",
                Pair("Culture", "Tribune Times")),
            Triple("New Mining Regulations Announced",
                "The Ministry of Mineral Resources has introduced new regulations to ensure fairer distribution of mining revenues and protect the rights of local communities.",
                Pair("Economy", "Reuters"))
        )
        var daysAgo = 1L
        for ((title, content, meta) in newsTitles) {
            val cv = ContentValues().apply {
                put(COL_NEWS_TITLE, title)
                put(COL_NEWS_CONTENT, content)
                put(COL_NEWS_CATEGORY, meta.first)
                put(COL_NEWS_SOURCE, meta.second)
                put(COL_NEWS_CREATED_AT, now - daysAgo * 86400000L)
            }
            db.insert(TABLE_NEWS, null, cv)
            daysAgo++
        }
    }

    private fun seedMarket(db: SQLiteDatabase, now: Long) {
        val items = listOf(
            listOf("Aminata K.", "Fresh Cassava - 50kg bag", "Premium quality cassava from the provinces. Perfect for fufu or garri.", "Le 80,000", "Food", "+23278005100"),
            listOf("Mohamed S.", "Samsung Galaxy A54", "Used but in excellent condition. Box and accessories included.", "Le 3,500,000", "Electronics", "+23278005101"),
            listOf("Fatima B.", "African Print Dress", "Handmade traditional dress with matching head tie. Size M.", "Le 250,000", "Fashion", "+23278005102"),
            listOf("Ibrahim T.", "Palm Oil - 5 liters", "Pure red palm oil from local producers. No additives.", "Le 120,000", "Food", "+23278005103"),
            listOf("Marie J.", "Laptop - HP EliteBook", "HP EliteBook 840 G5, 16GB RAM, 256GB SSD. Perfect for business.", "Le 6,800,000", "Electronics", "+23278005104"),
            listOf("Junior K.", "Sneakers - Nike Air Force", "Brand new Nike Air Force 1. Size 42. Original.", "Le 450,000", "Fashion", "+23278005105"),
            listOf("Hawa M.", "Rice - 50kg bag", "Local parboiled rice, fresh from the North.", "Le 350,000", "Food", "+23278005106"),
            listOf("David F.", "Sofa Set - 5 pieces", "Modern leather sofa set in excellent condition.", "Le 4,500,000", "Furniture", "+23278005107")
        )
        var hoursAgo = 1L
        for (item in items) {
            val cv = ContentValues().apply {
                put(COL_MARKET_SELLER, item[0])
                put(COL_MARKET_TITLE, item[1])
                put(COL_MARKET_DESC, item[2])
                put(COL_MARKET_PRICE, item[3])
                put(COL_MARKET_CATEGORY, item[4])
                put(COL_MARKET_IMAGE, null as String?)
                put(COL_MARKET_PHONE, item[5])
                put(COL_MARKET_CREATED_AT, now - hoursAgo * 3600000L)
            }
            db.insert(TABLE_MARKET, null, cv)
            hoursAgo += 2
        }
    }

    private fun seedPosts(db: SQLiteDatabase, now: Long) {
        val posts = listOf(
            listOf("Aminata K.", "Just opened my new salon in Congo Town! We specialize in braiding, weaving, and natural hair care. Come visit us!", "42", "5"),
            listOf("Mohamed S.", "Beautiful sunset at Lumley Beach tonight", "89", "12"),
            listOf("Fatima B.", "Learned to make the best cassava leaves today! My grandmother would be proud.", "35", "8"),
            listOf("Ibrahim T.", "Salon Na We Yon is the future of Sierra Leone tech!", "156", "23"),
            listOf("Marie J.", "Just finished my Microsoft Office certification thanks to the classes on this platform. Highly recommended!", "67", "15"),
            listOf("David F.", "Salon AI helped me learn about forex trading. Made my first profitable trade today!", "94", "19")
        )
        var hoursAgo = 1L
        for (post in posts) {
            val cv = ContentValues().apply {
                put(COL_POST_USER, post[0])
                put(COL_POST_CONTENT, post[1])
                put(COL_POST_IMAGE, null as String?)
                put(COL_POST_LIKES, post[2].toInt())
                put(COL_POST_COMMENTS, post[3].toInt())
                put(COL_POST_CREATED_AT, now - hoursAgo * 3600000L)
            }
            db.insert(TABLE_POSTS, null, cv)
            hoursAgo += 2
        }
    }

    private fun seedRooms(db: SQLiteDatabase, now: Long) {
        val rooms = listOf(
            listOf("Krio Language Practice", "voice", "Aminata K.", "Practice speaking Krio with friends", "7"),
            listOf("Tech Talk Friday", "voice", "Mohamed S.", "Weekly discussion about tech in Sierra Leone", "12"),
            listOf("Marketplace Showcase", "video", "Fatima B.", "Show off your products and services", "5"),
            listOf("Makeup Tutorial", "video", "Marie J.", "Live makeup tutorial with professional tips", "23"),
            listOf("Music & Vibes", "voice", "Ibrahim T.", "Sing-along and share music", "18")
        )
        var hoursAgo = 2L
        for (room in rooms) {
            val cv = ContentValues().apply {
                put(COL_ROOM_NAME, room[0])
                put(COL_ROOM_TYPE, room[1])
                put(COL_ROOM_HOST, room[2])
                put(COL_ROOM_TOPIC, room[3])
                put(COL_ROOM_PARTICIPANTS, room[4].toInt())
                put(COL_ROOM_CREATED_AT, now - hoursAgo * 3600000L)
            }
            db.insert(TABLE_ROOMS, null, cv)
            hoursAgo += 2
        }
    }

    private fun seedNotifications(db: SQLiteDatabase, now: Long) {
        val notifs = listOf(
            listOf("Welcome to Salon Na We Yon!", "Thank you for joining the community. Explore everything we have to offer.", "system", "welcome"),
            listOf("New Class Available", "Forex Trading class is now available for approved users!", "classes", "class"),
            listOf("Update v1.0", "Initial release. More features coming soon.", "update", "update")
        )
        var hoursAgo = 0L
        for (n in notifs) {
            val cv = ContentValues().apply {
                put(COL_NOTIF_TITLE, n[0])
                put(COL_NOTIF_BODY, n[1])
                put(COL_NOTIF_USER, n[2])
                put(COL_NOTIF_TYPE, n[3])
                put(COL_NOTIF_READ, 0)
                put(COL_NOTIF_CREATED_AT, now - hoursAgo * 3600000L)
            }
            db.insert(TABLE_NOTIFICATIONS, null, cv)
            hoursAgo += 1
        }
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // For future versions
    }

    fun triggerChange() {
        notifyChanged()
    }
}
