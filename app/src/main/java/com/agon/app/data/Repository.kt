package com.agon.app.data

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import com.agon.app.data.DatabaseHelper.Companion.COL_AI_CREATED_AT
import com.agon.app.data.DatabaseHelper.Companion.COL_AI_ID
import com.agon.app.data.DatabaseHelper.Companion.COL_AI_MESSAGE
import com.agon.app.data.DatabaseHelper.Companion.COL_AI_RESPONSE
import com.agon.app.data.DatabaseHelper.Companion.COL_AI_USER
import com.agon.app.data.DatabaseHelper.Companion.COL_CONFIG_KEY
import com.agon.app.data.DatabaseHelper.Companion.COL_CONFIG_VALUE
import com.agon.app.data.DatabaseHelper.Companion.COL_MARKET_CATEGORY
import com.agon.app.data.DatabaseHelper.Companion.COL_MARKET_CREATED_AT
import com.agon.app.data.DatabaseHelper.Companion.COL_MARKET_DESC
import com.agon.app.data.DatabaseHelper.Companion.COL_MARKET_ID
import com.agon.app.data.DatabaseHelper.Companion.COL_MARKET_IMAGE
import com.agon.app.data.DatabaseHelper.Companion.COL_MARKET_PHONE
import com.agon.app.data.DatabaseHelper.Companion.COL_MARKET_PRICE
import com.agon.app.data.DatabaseHelper.Companion.COL_MARKET_SELLER
import com.agon.app.data.DatabaseHelper.Companion.COL_MARKET_TITLE
import com.agon.app.data.DatabaseHelper.Companion.COL_MSG_CONTENT
import com.agon.app.data.DatabaseHelper.Companion.COL_MSG_CREATED_AT
import com.agon.app.data.DatabaseHelper.Companion.COL_MSG_FROM
import com.agon.app.data.DatabaseHelper.Companion.COL_MSG_ID
import com.agon.app.data.DatabaseHelper.Companion.COL_MSG_ROOM
import com.agon.app.data.DatabaseHelper.Companion.COL_MSG_TO
import com.agon.app.data.DatabaseHelper.Companion.COL_NEWS_CATEGORY
import com.agon.app.data.DatabaseHelper.Companion.COL_NEWS_CONTENT
import com.agon.app.data.DatabaseHelper.Companion.COL_NEWS_CREATED_AT
import com.agon.app.data.DatabaseHelper.Companion.COL_NEWS_ID
import com.agon.app.data.DatabaseHelper.Companion.COL_NEWS_SOURCE
import com.agon.app.data.DatabaseHelper.Companion.COL_NEWS_TITLE
import com.agon.app.data.DatabaseHelper.Companion.COL_NOTIF_BODY
import com.agon.app.data.DatabaseHelper.Companion.COL_NOTIF_CREATED_AT
import com.agon.app.data.DatabaseHelper.Companion.COL_NOTIF_ID
import com.agon.app.data.DatabaseHelper.Companion.COL_NOTIF_READ
import com.agon.app.data.DatabaseHelper.Companion.COL_NOTIF_TITLE
import com.agon.app.data.DatabaseHelper.Companion.COL_NOTIF_TYPE
import com.agon.app.data.DatabaseHelper.Companion.COL_NOTIF_USER
import com.agon.app.data.DatabaseHelper.Companion.COL_POST_COMMENTS
import com.agon.app.data.DatabaseHelper.Companion.COL_POST_CONTENT
import com.agon.app.data.DatabaseHelper.Companion.COL_POST_CREATED_AT
import com.agon.app.data.DatabaseHelper.Companion.COL_POST_ID
import com.agon.app.data.DatabaseHelper.Companion.COL_POST_IMAGE
import com.agon.app.data.DatabaseHelper.Companion.COL_POST_LIKES
import com.agon.app.data.DatabaseHelper.Companion.COL_POST_USER
import com.agon.app.data.DatabaseHelper.Companion.COL_QUIZ_CATEGORY
import com.agon.app.data.DatabaseHelper.Companion.COL_QUIZ_CREATED_AT
import com.agon.app.data.DatabaseHelper.Companion.COL_QUIZ_ID
import com.agon.app.data.DatabaseHelper.Companion.COL_QUIZ_SCORE
import com.agon.app.data.DatabaseHelper.Companion.COL_QUIZ_TOTAL
import com.agon.app.data.DatabaseHelper.Companion.COL_QUIZ_USER
import com.agon.app.data.DatabaseHelper.Companion.COL_ROOM_CREATED_AT
import com.agon.app.data.DatabaseHelper.Companion.COL_ROOM_HOST
import com.agon.app.data.DatabaseHelper.Companion.COL_ROOM_ID
import com.agon.app.data.DatabaseHelper.Companion.COL_ROOM_NAME
import com.agon.app.data.DatabaseHelper.Companion.COL_ROOM_PARTICIPANTS
import com.agon.app.data.DatabaseHelper.Companion.COL_ROOM_TOPIC
import com.agon.app.data.DatabaseHelper.Companion.COL_ROOM_TYPE
import com.agon.app.data.DatabaseHelper.Companion.COL_SUB_AMOUNT
import com.agon.app.data.DatabaseHelper.Companion.COL_SUB_APPLIED_AT
import com.agon.app.data.DatabaseHelper.Companion.COL_SUB_DECIDED_AT
import com.agon.app.data.DatabaseHelper.Companion.COL_SUB_ID
import com.agon.app.data.DatabaseHelper.Companion.COL_SUB_PHONE
import com.agon.app.data.DatabaseHelper.Companion.COL_SUB_STATUS
import com.agon.app.data.DatabaseHelper.Companion.COL_SUB_SUBJECTS
import com.agon.app.data.DatabaseHelper.Companion.COL_SUB_TRANSACTION
import com.agon.app.data.DatabaseHelper.Companion.COL_SUB_USER
import com.agon.app.data.DatabaseHelper.Companion.COL_SUB_USER_EMAIL
import com.agon.app.data.DatabaseHelper.Companion.COL_USER_CREATED_AT
import com.agon.app.data.DatabaseHelper.Companion.COL_USER_EMAIL
import com.agon.app.data.DatabaseHelper.Companion.COL_USER_ID
import com.agon.app.data.DatabaseHelper.Companion.COL_USER_IS_DEVELOPER
import com.agon.app.data.DatabaseHelper.Companion.COL_USER_LANGUAGE
import com.agon.app.data.DatabaseHelper.Companion.COL_USER_NAME
import com.agon.app.data.DatabaseHelper.Companion.COL_USER_PASSWORD
import com.agon.app.data.DatabaseHelper.Companion.COL_USER_PHONE
import com.agon.app.data.DatabaseHelper.Companion.COL_USER_PROFILE_IMAGE
import com.agon.app.data.DatabaseHelper.Companion.COL_USER_TRIBE
import com.agon.app.data.DatabaseHelper.Companion.TABLE_AI_CHAT
import com.agon.app.data.DatabaseHelper.Companion.TABLE_DEV_CONFIG
import com.agon.app.data.DatabaseHelper.Companion.TABLE_MARKET
import com.agon.app.data.DatabaseHelper.Companion.TABLE_MESSAGES
import com.agon.app.data.DatabaseHelper.Companion.TABLE_NEWS
import com.agon.app.data.DatabaseHelper.Companion.TABLE_NOTIFICATIONS
import com.agon.app.data.DatabaseHelper.Companion.TABLE_POSTS
import com.agon.app.data.DatabaseHelper.Companion.TABLE_QUIZ_SCORES
import com.agon.app.data.DatabaseHelper.Companion.TABLE_ROOMS
import com.agon.app.data.DatabaseHelper.Companion.TABLE_SUBSCRIPTIONS
import com.agon.app.data.DatabaseHelper.Companion.TABLE_USERS

/**
 * Repository for all database operations on Salon Na We Yon.
 * Provides a clean API for the UI/ViewModel to interact with persistent storage.
 */
class Repository(private val db: DatabaseHelper) {

    // ============== USERS ==============
    fun registerUser(user: User): Long {
        val cv = ContentValues().apply {
            put(COL_USER_NAME, user.name)
            put(COL_USER_EMAIL, user.email)
            put(COL_USER_PHONE, user.phone)
            put(COL_USER_PASSWORD, user.password)
            put(COL_USER_TRIBE, user.tribe)
            put(COL_USER_LANGUAGE, user.language)
            put(COL_USER_IS_DEVELOPER, if (user.isDeveloper) 1 else 0)
            put(COL_USER_PROFILE_IMAGE, user.profileImage)
            put(COL_USER_CREATED_AT, user.createdAt)
        }
        val id = db.writableDatabase.insert(TABLE_USERS, null, cv)
        db.triggerChange()
        return id
    }

    fun loginUser(email: String, password: String): User? {
        val cursor = db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_USERS WHERE $COL_USER_EMAIL = ? AND $COL_USER_PASSWORD = ?",
            arrayOf(email, password)
        )
        return cursor.use {
            if (it.moveToFirst()) {
                cursorToUser(it)
            } else null
        }
    }

    fun getUserByEmail(email: String): User? {
        val cursor = db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_USERS WHERE $COL_USER_EMAIL = ?",
            arrayOf(email)
        )
        return cursor.use {
            if (it.moveToFirst()) cursorToUser(it) else null
        }
    }

    fun getUserById(id: Long): User? {
        val cursor = db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_USERS WHERE $COL_USER_ID = ?",
            arrayOf(id.toString())
        )
        return cursor.use {
            if (it.moveToFirst()) cursorToUser(it) else null
        }
    }

    fun updateUserProfile(user: User) {
        val cv = ContentValues().apply {
            put(COL_USER_NAME, user.name)
            put(COL_USER_PHONE, user.phone)
            put(COL_USER_TRIBE, user.tribe)
            put(COL_USER_LANGUAGE, user.language)
            put(COL_USER_PROFILE_IMAGE, user.profileImage)
        }
        db.writableDatabase.update(TABLE_USERS, cv, "$COL_USER_ID = ?", arrayOf(user.id.toString()))
        db.triggerChange()
    }

    fun getAllUsers(): List<User> {
        val list = mutableListOf<User>()
        db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_USERS ORDER BY $COL_USER_CREATED_AT DESC", null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                list.add(cursorToUser(cursor))
            }
        }
        return list
    }

    private fun cursorToUser(c: Cursor): User {
        return User(
            id = c.getLong(c.getColumnIndexOrThrow(COL_USER_ID)),
            name = c.getString(c.getColumnIndexOrThrow(COL_USER_NAME)) ?: "",
            email = c.getString(c.getColumnIndexOrThrow(COL_USER_EMAIL)) ?: "",
            phone = c.getString(c.getColumnIndexOrThrow(COL_USER_PHONE)) ?: "",
            password = c.getString(c.getColumnIndexOrThrow(COL_USER_PASSWORD)) ?: "",
            tribe = c.getString(c.getColumnIndexOrThrow(COL_USER_TRIBE)) ?: "",
            language = c.getString(c.getColumnIndexOrThrow(COL_USER_LANGUAGE)) ?: "English",
            isDeveloper = c.getInt(c.getColumnIndexOrThrow(COL_USER_IS_DEVELOPER)) == 1,
            profileImage = c.getString(c.getColumnIndexOrThrow(COL_USER_PROFILE_IMAGE)),
            createdAt = c.getLong(c.getColumnIndexOrThrow(COL_USER_CREATED_AT))
        )
    }

    // ============== POSTS ==============
    fun createPost(post: Post): Long {
        val cv = ContentValues().apply {
            put(COL_POST_USER, post.userName)
            put(COL_POST_CONTENT, post.content)
            put(COL_POST_IMAGE, post.imageUri)
            put(COL_POST_LIKES, post.likes)
            put(COL_POST_COMMENTS, post.comments)
            put(COL_POST_CREATED_AT, post.timestamp)
        }
        val id = db.writableDatabase.insert(TABLE_POSTS, null, cv)
        db.triggerChange()
        return id
    }

    fun getAllPosts(): List<Post> {
        val list = mutableListOf<Post>()
        db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_POSTS ORDER BY $COL_POST_CREATED_AT DESC", null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                list.add(
                    Post(
                        id = cursor.getLong(cursor.getColumnIndexOrThrow(COL_POST_ID)),
                        userName = cursor.getString(cursor.getColumnIndexOrThrow(COL_POST_USER)),
                        content = cursor.getString(cursor.getColumnIndexOrThrow(COL_POST_CONTENT)),
                        imageUri = cursor.getString(cursor.getColumnIndexOrThrow(COL_POST_IMAGE)),
                        likes = cursor.getInt(cursor.getColumnIndexOrThrow(COL_POST_LIKES)),
                        comments = cursor.getInt(cursor.getColumnIndexOrThrow(COL_POST_COMMENTS)),
                        timestamp = cursor.getLong(cursor.getColumnIndexOrThrow(COL_POST_CREATED_AT))
                    )
                )
            }
        }
        return list
    }

    fun likePost(postId: Long) {
        db.writableDatabase.execSQL(
            "UPDATE $TABLE_POSTS SET $COL_POST_LIKES = $COL_POST_LIKES + 1 WHERE $COL_POST_ID = ?",
            arrayOf<Any?>(postId)
        )
        db.triggerChange()
    }

    fun incrementPostComments(postId: Long) {
        db.writableDatabase.execSQL(
            "UPDATE $TABLE_POSTS SET $COL_POST_COMMENTS = $COL_POST_COMMENTS + 1 WHERE $COL_POST_ID = ?",
            arrayOf<Any?>(postId)
        )
        db.triggerChange()
    }

    fun deletePost(postId: Long) {
        db.writableDatabase.delete(TABLE_POSTS, "$COL_POST_ID = ?", arrayOf(postId.toString()))
        db.triggerChange()
    }

    // ============== MARKET ==============
    fun createMarketItem(item: MarketItem): Long {
        val cv = ContentValues().apply {
            put(COL_MARKET_SELLER, item.seller)
            put(COL_MARKET_TITLE, item.title)
            put(COL_MARKET_DESC, item.description)
            put(COL_MARKET_PRICE, item.price)
            put(COL_MARKET_CATEGORY, item.category)
            put(COL_MARKET_IMAGE, item.imageUri)
            put(COL_MARKET_PHONE, item.phone)
            put(COL_MARKET_CREATED_AT, item.timestamp)
        }
        val id = db.writableDatabase.insert(TABLE_MARKET, null, cv)
        db.triggerChange()
        return id
    }

    fun getMarketItems(): List<MarketItem> {
        val list = mutableListOf<MarketItem>()
        db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_MARKET ORDER BY $COL_MARKET_CREATED_AT DESC", null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                list.add(
                    MarketItem(
                        id = cursor.getLong(cursor.getColumnIndexOrThrow(COL_MARKET_ID)),
                        seller = cursor.getString(cursor.getColumnIndexOrThrow(COL_MARKET_SELLER)),
                        title = cursor.getString(cursor.getColumnIndexOrThrow(COL_MARKET_TITLE)),
                        description = cursor.getString(cursor.getColumnIndexOrThrow(COL_MARKET_DESC)),
                        price = cursor.getString(cursor.getColumnIndexOrThrow(COL_MARKET_PRICE)),
                        category = cursor.getString(cursor.getColumnIndexOrThrow(COL_MARKET_CATEGORY)),
                        imageUri = cursor.getString(cursor.getColumnIndexOrThrow(COL_MARKET_IMAGE)),
                        phone = cursor.getString(cursor.getColumnIndexOrThrow(COL_MARKET_PHONE)),
                        timestamp = cursor.getLong(cursor.getColumnIndexOrThrow(COL_MARKET_CREATED_AT))
                    )
                )
            }
        }
        return list
    }

    fun deleteMarketItem(id: Long) {
        db.writableDatabase.delete(TABLE_MARKET, "$COL_MARKET_ID = ?", arrayOf(id.toString()))
        db.triggerChange()
    }

    // ============== NEWS ==============
    fun createNews(news: News): Long {
        val cv = ContentValues().apply {
            put(COL_NEWS_TITLE, news.title)
            put(COL_NEWS_CONTENT, news.content)
            put(COL_NEWS_CATEGORY, news.category)
            put(COL_NEWS_SOURCE, news.source)
            put(COL_NEWS_CREATED_AT, news.timestamp)
        }
        val id = db.writableDatabase.insert(TABLE_NEWS, null, cv)
        db.triggerChange()
        return id
    }

    fun getAllNews(): List<News> {
        val list = mutableListOf<News>()
        db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_NEWS ORDER BY $COL_NEWS_CREATED_AT DESC", null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                list.add(
                    News(
                        id = cursor.getLong(cursor.getColumnIndexOrThrow(COL_NEWS_ID)),
                        title = cursor.getString(cursor.getColumnIndexOrThrow(COL_NEWS_TITLE)),
                        content = cursor.getString(cursor.getColumnIndexOrThrow(COL_NEWS_CONTENT)),
                        category = cursor.getString(cursor.getColumnIndexOrThrow(COL_NEWS_CATEGORY)),
                        source = cursor.getString(cursor.getColumnIndexOrThrow(COL_NEWS_SOURCE)),
                        timestamp = cursor.getLong(cursor.getColumnIndexOrThrow(COL_NEWS_CREATED_AT))
                    )
                )
            }
        }
        return list
    }

    fun deleteNews(id: Long) {
        db.writableDatabase.delete(TABLE_NEWS, "$COL_NEWS_ID = ?", arrayOf(id.toString()))
        db.triggerChange()
    }

    // ============== AI CHAT ==============
    fun saveChatMessage(user: String, message: String, response: String): Long {
        val cv = ContentValues().apply {
            put(COL_AI_USER, user)
            put(COL_AI_MESSAGE, message)
            put(COL_AI_RESPONSE, response)
            put(COL_AI_CREATED_AT, System.currentTimeMillis())
        }
        val id = db.writableDatabase.insert(TABLE_AI_CHAT, null, cv)
        db.triggerChange()
        return id
    }

    fun getChatHistory(user: String): List<ChatMessage> {
        val list = mutableListOf<ChatMessage>()
        db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_AI_CHAT WHERE $COL_AI_USER = ? ORDER BY $COL_AI_CREATED_AT ASC",
            arrayOf(user)
        ).use { cursor ->
            while (cursor.moveToNext()) {
                list.add(
                    ChatMessage(
                        id = cursor.getLong(cursor.getColumnIndexOrThrow(COL_AI_ID)),
                        userName = cursor.getString(cursor.getColumnIndexOrThrow(COL_AI_USER)),
                        message = cursor.getString(cursor.getColumnIndexOrThrow(COL_AI_MESSAGE)),
                        response = cursor.getString(cursor.getColumnIndexOrThrow(COL_AI_RESPONSE)),
                        timestamp = cursor.getLong(cursor.getColumnIndexOrThrow(COL_AI_CREATED_AT))
                    )
                )
            }
        }
        return list
    }

    fun clearChatHistory(user: String) {
        db.writableDatabase.delete(TABLE_AI_CHAT, "$COL_AI_USER = ?", arrayOf(user))
        db.triggerChange()
    }

    // ============== SUBSCRIPTIONS ==============
    fun applyForSubscription(sub: Subscription): Long {
        val cv = ContentValues().apply {
            put(COL_SUB_USER, sub.userName)
            put(COL_SUB_USER_EMAIL, sub.userEmail)
            put(COL_SUB_SUBJECTS, sub.subjects)
            put(COL_SUB_PHONE, sub.phone)
            put(COL_SUB_TRANSACTION, sub.transactionId)
            put(COL_SUB_AMOUNT, sub.amount)
            put(COL_SUB_STATUS, sub.status)
            put(COL_SUB_APPLIED_AT, sub.appliedAt)
            put(COL_SUB_DECIDED_AT, sub.decidedAt)
        }
        val id = db.writableDatabase.insert(TABLE_SUBSCRIPTIONS, null, cv)
        db.triggerChange()
        return id
    }

    fun getAllSubscriptions(): List<Subscription> {
        val list = mutableListOf<Subscription>()
        db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_SUBSCRIPTIONS ORDER BY $COL_SUB_APPLIED_AT DESC", null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                list.add(cursorToSubscription(cursor))
            }
        }
        return list
    }

    fun getUserSubscription(userName: String): Subscription? {
        db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_SUBSCRIPTIONS WHERE $COL_SUB_USER = ? ORDER BY $COL_SUB_APPLIED_AT DESC LIMIT 1",
            arrayOf(userName)
        ).use { cursor ->
            if (cursor.moveToFirst()) return cursorToSubscription(cursor)
        }
        return null
    }

    fun updateSubscriptionStatus(id: Long, status: String) {
        val cv = ContentValues().apply {
            put(COL_SUB_STATUS, status)
            put(COL_SUB_DECIDED_AT, System.currentTimeMillis())
        }
        db.writableDatabase.update(TABLE_SUBSCRIPTIONS, cv, "$COL_SUB_ID = ?", arrayOf(id.toString()))
        db.triggerChange()
    }

    fun deleteSubscription(id: Long) {
        db.writableDatabase.delete(TABLE_SUBSCRIPTIONS, "$COL_SUB_ID = ?", arrayOf(id.toString()))
        db.triggerChange()
    }

    private fun cursorToSubscription(c: Cursor): Subscription {
        return Subscription(
            id = c.getLong(c.getColumnIndexOrThrow(COL_SUB_ID)),
            userName = c.getString(c.getColumnIndexOrThrow(COL_SUB_USER)),
            userEmail = c.getString(c.getColumnIndexOrThrow(COL_SUB_USER_EMAIL)),
            subjects = c.getString(c.getColumnIndexOrThrow(COL_SUB_SUBJECTS)),
            phone = c.getString(c.getColumnIndexOrThrow(COL_SUB_PHONE)),
            transactionId = c.getString(c.getColumnIndexOrThrow(COL_SUB_TRANSACTION)) ?: "",
            amount = c.getString(c.getColumnIndexOrThrow(COL_SUB_AMOUNT)) ?: "1000 L",
            status = c.getString(c.getColumnIndexOrThrow(COL_SUB_STATUS)) ?: "pending",
            appliedAt = c.getLong(c.getColumnIndexOrThrow(COL_SUB_APPLIED_AT)),
            decidedAt = c.getLong(c.getColumnIndexOrThrow(COL_SUB_DECIDED_AT))
        )
    }

    // ============== QUIZ ==============
    fun saveQuizScore(score: QuizScore): Long {
        val cv = ContentValues().apply {
            put(COL_QUIZ_USER, score.userName)
            put(COL_QUIZ_SCORE, score.score)
            put(COL_QUIZ_TOTAL, score.total)
            put(COL_QUIZ_CATEGORY, score.category)
            put(COL_QUIZ_CREATED_AT, score.timestamp)
        }
        val id = db.writableDatabase.insert(TABLE_QUIZ_SCORES, null, cv)
        db.triggerChange()
        return id
    }

    fun getUserQuizScores(user: String): List<QuizScore> {
        val list = mutableListOf<QuizScore>()
        db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_QUIZ_SCORES WHERE $COL_QUIZ_USER = ? ORDER BY $COL_QUIZ_CREATED_AT DESC",
            arrayOf(user)
        ).use { cursor ->
            while (cursor.moveToNext()) {
                list.add(
                    QuizScore(
                        id = cursor.getLong(cursor.getColumnIndexOrThrow(COL_QUIZ_ID)),
                        userName = cursor.getString(cursor.getColumnIndexOrThrow(COL_QUIZ_USER)),
                        score = cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUIZ_SCORE)),
                        total = cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUIZ_TOTAL)),
                        category = cursor.getString(cursor.getColumnIndexOrThrow(COL_QUIZ_CATEGORY)) ?: "",
                        timestamp = cursor.getLong(cursor.getColumnIndexOrThrow(COL_QUIZ_CREATED_AT))
                    )
                )
            }
        }
        return list
    }

    // ============== ROOMS ==============
    fun createRoom(room: Room): Long {
        val cv = ContentValues().apply {
            put(COL_ROOM_NAME, room.name)
            put(COL_ROOM_TYPE, room.type)
            put(COL_ROOM_HOST, room.host)
            put(COL_ROOM_TOPIC, room.topic)
            put(COL_ROOM_PARTICIPANTS, room.participants)
            put(COL_ROOM_CREATED_AT, room.timestamp)
        }
        val id = db.writableDatabase.insert(TABLE_ROOMS, null, cv)
        db.triggerChange()
        return id
    }

    fun getAllRooms(): List<Room> {
        val list = mutableListOf<Room>()
        db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_ROOMS ORDER BY $COL_ROOM_PARTICIPANTS DESC", null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                list.add(
                    Room(
                        id = cursor.getLong(cursor.getColumnIndexOrThrow(COL_ROOM_ID)),
                        name = cursor.getString(cursor.getColumnIndexOrThrow(COL_ROOM_NAME)),
                        type = cursor.getString(cursor.getColumnIndexOrThrow(COL_ROOM_TYPE)),
                        host = cursor.getString(cursor.getColumnIndexOrThrow(COL_ROOM_HOST)),
                        topic = cursor.getString(cursor.getColumnIndexOrThrow(COL_ROOM_TOPIC)),
                        participants = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ROOM_PARTICIPANTS)),
                        timestamp = cursor.getLong(cursor.getColumnIndexOrThrow(COL_ROOM_CREATED_AT))
                    )
                )
            }
        }
        return list
    }

    fun deleteRoom(id: Long) {
        db.writableDatabase.delete(TABLE_ROOMS, "$COL_ROOM_ID = ?", arrayOf(id.toString()))
        db.triggerChange()
    }

    fun updateRoomParticipants(id: Long, delta: Int) {
        db.writableDatabase.execSQL(
            "UPDATE $TABLE_ROOMS SET $COL_ROOM_PARTICIPANTS = MAX(0, $COL_ROOM_PARTICIPANTS + ?) WHERE $COL_ROOM_ID = ?",
            arrayOf<Any?>(delta, id)
        )
        db.triggerChange()
    }

    // ============== NOTIFICATIONS ==============
    fun createNotification(notif: Notification): Long {
        val cv = ContentValues().apply {
            put(COL_NOTIF_TITLE, notif.title)
            put(COL_NOTIF_BODY, notif.body)
            put(COL_NOTIF_USER, notif.user)
            put(COL_NOTIF_TYPE, notif.type)
            put(COL_NOTIF_READ, 0)
            put(COL_NOTIF_CREATED_AT, notif.timestamp)
        }
        val id = db.writableDatabase.insert(TABLE_NOTIFICATIONS, null, cv)
        db.triggerChange()
        return id
    }

    fun getAllNotifications(): List<Notification> {
        val list = mutableListOf<Notification>()
        db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_NOTIFICATIONS ORDER BY $COL_NOTIF_CREATED_AT DESC", null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                list.add(
                    Notification(
                        id = cursor.getLong(cursor.getColumnIndexOrThrow(COL_NOTIF_ID)),
                        title = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOTIF_TITLE)),
                        body = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOTIF_BODY)),
                        user = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOTIF_USER)) ?: "",
                        type = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOTIF_TYPE)) ?: "general",
                        isRead = cursor.getInt(cursor.getColumnIndexOrThrow(COL_NOTIF_READ)) == 1,
                        timestamp = cursor.getLong(cursor.getColumnIndexOrThrow(COL_NOTIF_CREATED_AT))
                    )
                )
            }
        }
        return list
    }

    fun markNotificationRead(id: Long) {
        val cv = ContentValues().apply {
            put(COL_NOTIF_READ, 1)
        }
        db.writableDatabase.update(TABLE_NOTIFICATIONS, cv, "$COL_NOTIF_ID = ?", arrayOf(id.toString()))
        db.triggerChange()
    }

    fun deleteNotification(id: Long) {
        db.writableDatabase.delete(TABLE_NOTIFICATIONS, "$COL_NOTIF_ID = ?", arrayOf(id.toString()))
        db.triggerChange()
    }

    // ============== MESSAGES ==============
    fun sendMessage(from: String, to: String, roomId: String, content: String): Long {
        val cv = ContentValues().apply {
            put(COL_MSG_FROM, from)
            put(COL_MSG_TO, to)
            put(COL_MSG_CONTENT, content)
            put(COL_MSG_ROOM, roomId)
            put(COL_MSG_CREATED_AT, System.currentTimeMillis())
        }
        val id = db.writableDatabase.insert(TABLE_MESSAGES, null, cv)
        db.triggerChange()
        return id
    }

    fun getRoomMessages(roomId: String): List<Map<String, String>> {
        val list = mutableListOf<Map<String, String>>()
        db.readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_MESSAGES WHERE $COL_MSG_ROOM = ? ORDER BY $COL_MSG_CREATED_AT ASC",
            arrayOf(roomId)
        ).use { cursor ->
            while (cursor.moveToNext()) {
                list.add(
                    mapOf(
                        "from" to (cursor.getString(cursor.getColumnIndexOrThrow(COL_MSG_FROM)) ?: ""),
                        "content" to (cursor.getString(cursor.getColumnIndexOrThrow(COL_MSG_CONTENT)) ?: ""),
                        "timestamp" to cursor.getLong(cursor.getColumnIndexOrThrow(COL_MSG_CREATED_AT)).toString()
                    )
                )
            }
        }
        return list
    }

    // ============== DEV CONFIG ==============
    fun setDevConfig(key: String, value: String) {
        val cv = ContentValues().apply {
            put(COL_CONFIG_KEY, key)
            put(COL_CONFIG_VALUE, value)
        }
        db.writableDatabase.insertWithOnConflict(TABLE_DEV_CONFIG, null, cv, android.database.sqlite.SQLiteDatabase.CONFLICT_REPLACE)
        db.triggerChange()
    }

    fun getDevConfig(key: String): String? {
        db.readableDatabase.rawQuery(
            "SELECT $COL_CONFIG_VALUE FROM $TABLE_DEV_CONFIG WHERE $COL_CONFIG_KEY = ?", arrayOf(key)
        ).use { cursor ->
            if (cursor.moveToFirst()) {
                return cursor.getString(0)
            }
        }
        return null
    }

    companion object {
        @Volatile
        private var INSTANCE: Repository? = null
        fun getInstance(context: Context): Repository {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Repository(DatabaseHelper.getInstance(context)).also { INSTANCE = it }
            }
        }
    }
}
