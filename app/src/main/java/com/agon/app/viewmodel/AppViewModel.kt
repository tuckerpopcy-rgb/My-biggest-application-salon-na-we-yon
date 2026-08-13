package com.agon.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.agon.app.data.ChatMessage
import com.agon.app.data.MarketItem
import com.agon.app.data.News
import com.agon.app.data.Notification
import com.agon.app.data.Post
import com.agon.app.data.PrefsManager
import com.agon.app.data.QuizQuestion
import com.agon.app.data.QuizScore
import com.agon.app.data.Repository
import com.agon.app.data.Room
import com.agon.app.data.SalonAI
import com.agon.app.data.Subscription
import com.agon.app.data.User
import com.agon.app.ui.theme.PremiumTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val repo: Repository = Repository.getInstance(application)
    private val prefs: PrefsManager = PrefsManager(application)
    val ai = SalonAI()

    // Reactive state
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts.asStateFlow()

    private val _marketItems = MutableStateFlow<List<MarketItem>>(emptyList())
    val marketItems: StateFlow<List<MarketItem>> = _marketItems.asStateFlow()

    private val _news = MutableStateFlow<List<News>>(emptyList())
    val news: StateFlow<List<News>> = _news.asStateFlow()

    private val _rooms = MutableStateFlow<List<Room>>(emptyList())
    val rooms: StateFlow<List<Room>> = _rooms.asStateFlow()

    private val _notifications = MutableStateFlow<List<Notification>>(emptyList())
    val notifications: StateFlow<List<Notification>> = _notifications.asStateFlow()

    private val _subscriptions = MutableStateFlow<List<Subscription>>(emptyList())
    val subscriptions: StateFlow<List<Subscription>> = _subscriptions.asStateFlow()

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users.asStateFlow()

    private val _chatHistory = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatHistory: StateFlow<List<ChatMessage>> = _chatHistory.asStateFlow()

    private val _tutorialShown = MutableStateFlow(false)
    val tutorialShown: StateFlow<Boolean> = _tutorialShown.asStateFlow()

    private val _loggedInUserId = MutableStateFlow(0L)
    val loggedInUserId: StateFlow<Long> = _loggedInUserId.asStateFlow()

    private val _premiumTheme = MutableStateFlow(PremiumTheme.DEFAULT.name)
    val premiumTheme: StateFlow<String> = _premiumTheme.asStateFlow()

    private val _hapticEnabled = MutableStateFlow(true)
    val hapticEnabled: StateFlow<Boolean> = _hapticEnabled.asStateFlow()

    private val _clickSoundEnabled = MutableStateFlow(true)
    val clickSoundEnabled: StateFlow<Boolean> = _clickSoundEnabled.asStateFlow()

    private val _notificationsEnabled = MutableStateFlow(true)
    val notificationsEnabled: StateFlow<Boolean> = _notificationsEnabled.asStateFlow()

    private val _darkMode = MutableStateFlow("system")
    val darkMode: StateFlow<String> = _darkMode.asStateFlow()

    private val _language = MutableStateFlow("English")
    val language: StateFlow<String> = _language.asStateFlow()

    private val _tribe = MutableStateFlow("")
    val tribe: StateFlow<String> = _tribe.asStateFlow()

    private val _devImageUri = MutableStateFlow<String?>(null)
    val devImageUri: StateFlow<String?> = _devImageUri.asStateFlow()

    private val _systemUpdateAvailable = MutableStateFlow(false)
    val systemUpdateAvailable: StateFlow<Boolean> = _systemUpdateAvailable.asStateFlow()

    init {
        // Listen for database changes
        viewModelScope.launch {
            com.agon.app.data.DatabaseHelper.dbChangeSignal.collect {
                refreshAll()
            }
        }
        loadInitialPrefs()
        refreshAll()
        // Simulate an automatic update notification if enabled
        viewModelScope.launch {
            val autoUpdate = prefs.autoUpdate.first()
            if (autoUpdate) {
                // Show a system update notification if developer has set one
                val updateMsg = repo.getDevConfig("system_update_message")
                if (!updateMsg.isNullOrEmpty()) {
                    repo.createNotification(
                        Notification(
                            title = "Update from Henry Tucker",
                            body = updateMsg,
                            user = "",
                            type = "update",
                            timestamp = System.currentTimeMillis()
                        )
                    )
                }
            }
        }
    }

    private fun loadInitialPrefs() {
        viewModelScope.launch {
            _tutorialShown.value = prefs.tutorialShown.first()
            _loggedInUserId.value = prefs.loggedInUserId.first()
            _premiumTheme.value = prefs.premiumTheme.first()
            _hapticEnabled.value = prefs.hapticEnabled.first()
            _clickSoundEnabled.value = prefs.clickSoundEnabled.first()
            _notificationsEnabled.value = prefs.notificationsEnabled.first()
            _darkMode.value = prefs.darkMode.first()
            _language.value = prefs.language.first()
            _tribe.value = prefs.tribe.first()
            _devImageUri.value = repo.getDevConfig("dev_image_uri")

            if (_loggedInUserId.value > 0L) {
                _currentUser.value = repo.getUserById(_loggedInUserId.value)
            }
        }
    }

    fun refreshAll() {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                _posts.value = repo.getAllPosts()
                _marketItems.value = repo.getMarketItems()
                _news.value = repo.getAllNews()
                _rooms.value = repo.getAllRooms()
                _notifications.value = repo.getAllNotifications()
                _subscriptions.value = repo.getAllSubscriptions()
                _users.value = repo.getAllUsers()
                val user = _currentUser.value
                if (user != null) {
                    _chatHistory.value = repo.getChatHistory(user.name)
                }
            }
        }
    }

    // ============== AUTH ==============
    fun registerUser(name: String, email: String, phone: String, password: String, tribe: String, language: String, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                if (repo.getUserByEmail(email) != null) {
                    onResult(false, "Email already registered. Please login.")
                    return@withContext
                }
                val user = User(name = name, email = email, phone = phone, password = password, tribe = tribe, language = language)
                val id = repo.registerUser(user)
                prefs.setLoggedInUserId(id)
                _loggedInUserId.value = id
                _currentUser.value = user.copy(id = id)
                onResult(true, "Account created successfully!")
            }
        }
    }

    fun login(email: String, password: String, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val user = repo.loginUser(email, password)
                if (user != null) {
                    prefs.setLoggedInUserId(user.id)
                    _loggedInUserId.value = user.id
                    _currentUser.value = user
                    onResult(true, "Welcome back, ${user.name}!")
                } else {
                    onResult(false, "Invalid email or password.")
                }
            }
        }
    }

    fun loginAsDeveloper(onResult: (Boolean, String) -> Unit) {
        login("developer@salon.sL", "dev2024", onResult)
    }

    fun logout() {
        viewModelScope.launch {
            prefs.logout()
            _currentUser.value = null
            _loggedInUserId.value = 0L
        }
    }

    fun updateProfile(name: String, phone: String, tribe: String, language: String, imageUri: String?) {
        val u = _currentUser.value ?: return
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val updated = u.copy(name = name, phone = phone, tribe = tribe, language = language, profileImage = imageUri)
                repo.updateUserProfile(updated)
                _currentUser.value = repo.getUserById(u.id)
                prefs.setTribe(tribe)
                prefs.setLanguage(language)
            }
        }
    }

    // ============== POSTS ==============
    fun createPost(content: String, imageUri: String? = null) {
        val u = _currentUser.value ?: return
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.createPost(Post(userName = u.name, content = content, imageUri = imageUri))
            }
        }
    }

    fun likePost(postId: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.likePost(postId)
            }
        }
    }

    fun incrementPostComments(postId: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.incrementPostComments(postId)
            }
        }
    }

    fun deletePost(postId: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.deletePost(postId)
            }
        }
    }

    // ============== MARKET ==============
    fun createMarketItem(title: String, description: String, price: String, category: String, phone: String, imageUri: String? = null) {
        val u = _currentUser.value ?: return
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.createMarketItem(MarketItem(
                    seller = u.name, title = title, description = description,
                    price = price, category = category, phone = phone, imageUri = imageUri
                ))
            }
        }
    }

    fun deleteMarketItem(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.deleteMarketItem(id)
            }
        }
    }

    // ============== NEWS ==============
    fun createNews(title: String, content: String, category: String, source: String) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.createNews(News(title = title, content = content, category = category, source = source))
            }
        }
    }

    fun deleteNews(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.deleteNews(id)
            }
        }
    }

    // ============== AI CHAT ==============
    fun askAI(message: String, onResult: (String) -> Unit) {
        val u = _currentUser.value ?: return
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val response = ai.respond(message)
                repo.saveChatMessage(u.name, message, response)
                onResult(response)
            }
        }
    }

    fun clearChat() {
        val u = _currentUser.value ?: return
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.clearChatHistory(u.name)
            }
        }
    }

    // ============== SUBSCRIPTIONS ==============
    fun applyForSubscription(subjects: String, phone: String, transactionId: String, onResult: (Boolean, String, String) -> Unit) {
        val u = _currentUser.value ?: return
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val existing = repo.getUserSubscription(u.name)
                if (existing != null && existing.status != "rejected") {
                    onResult(false, "You already have a subscription on record.", existing.status)
                    return@withContext
                }
                val sub = Subscription(
                    userName = u.name,
                    userEmail = u.email,
                    subjects = subjects,
                    phone = phone,
                    transactionId = transactionId,
                    amount = "1000 L",
                    status = "pending"
                )
                repo.applyForSubscription(sub)
                onResult(true, "Application submitted! Please pay 1000 L to Orange Money +23278005188. Wait for Henry Tucker to approve.", "pending")
            }
        }
    }

    fun approveSubscription(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.updateSubscriptionStatus(id, "approved")
                val sub = repo.getAllSubscriptions().find { it.id == id }
                if (sub != null) {
                    repo.createNotification(Notification(
                        title = "Subscription Approved!",
                        body = "Hi ${sub.userName}, your application for ${sub.subjects} has been approved by Henry Tucker. You now have full access to the AI classes!",
                        user = sub.userName,
                        type = "subscription",
                        timestamp = System.currentTimeMillis()
                    ))
                }
            }
        }
    }

    fun rejectSubscription(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.updateSubscriptionStatus(id, "rejected")
                val sub = repo.getAllSubscriptions().find { it.id == id }
                if (sub != null) {
                    repo.createNotification(Notification(
                        title = "Subscription Update",
                        body = "Hi ${sub.userName}, your application for ${sub.subjects} was not approved. Please contact Henry Tucker for more information.",
                        user = sub.userName,
                        type = "subscription",
                        timestamp = System.currentTimeMillis()
                    ))
                }
            }
        }
    }

    fun deleteSubscription(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.deleteSubscription(id)
            }
        }
    }

    fun getUserSubscription(): Subscription? {
        val u = _currentUser.value ?: return null
        return _subscriptions.value.find { it.userName == u.name }
    }

    fun isSubscriptionApproved(): Boolean {
        return getUserSubscription()?.status == "approved"
    }

    // ============== QUIZ ==============
    fun saveQuizResult(score: Int, total: Int, category: String) {
        val u = _currentUser.value ?: return
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.saveQuizScore(QuizScore(userName = u.name, score = score, total = total, category = category))
            }
        }
    }

    fun getQuizQuestions(): List<QuizQuestion> = ai.generateQuizQuestions()

    fun getUserQuizScores(): List<QuizScore> {
        val u = _currentUser.value ?: return emptyList()
        val all = mutableListOf<QuizScore>()
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                all.addAll(repo.getUserQuizScores(u.name))
            }
        }
        return all
    }

    // ============== ROOMS ==============
    fun createRoom(name: String, type: String, topic: String) {
        val u = _currentUser.value ?: return
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.createRoom(Room(name = name, type = type, host = u.name, topic = topic, participants = 1))
            }
        }
    }

    fun deleteRoom(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.deleteRoom(id)
            }
        }
    }

    fun joinRoom(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.updateRoomParticipants(id, 1)
            }
        }
    }

    fun leaveRoom(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.updateRoomParticipants(id, -1)
            }
        }
    }

    // ============== NOTIFICATIONS ==============
    fun markNotificationRead(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.markNotificationRead(id)
            }
        }
    }

    fun deleteNotification(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.deleteNotification(id)
            }
        }
    }

    fun createNotification(title: String, body: String, type: String = "general") {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.createNotification(Notification(title = title, body = body, type = type))
            }
        }
    }

    // ============== PREFS ==============
    fun setHaptic(enabled: Boolean) {
        viewModelScope.launch {
            prefs.setHapticEnabled(enabled)
            _hapticEnabled.value = enabled
        }
    }

    fun setClickSound(enabled: Boolean) {
        viewModelScope.launch {
            prefs.setClickSoundEnabled(enabled)
            _clickSoundEnabled.value = enabled
        }
    }

    fun setNotifications(enabled: Boolean) {
        viewModelScope.launch {
            prefs.setNotificationsEnabled(enabled)
            _notificationsEnabled.value = enabled
        }
    }

    fun setDarkMode(mode: String) {
        viewModelScope.launch {
            prefs.setDarkMode(mode)
            _darkMode.value = mode
        }
    }

    fun setLanguage(language: String) {
        viewModelScope.launch {
            prefs.setLanguage(language)
            _language.value = language
        }
    }

    fun setTribe(tribe: String) {
        viewModelScope.launch {
            prefs.setTribe(tribe)
            _tribe.value = tribe
        }
    }

    fun setPremiumTheme(theme: PremiumTheme) {
        viewModelScope.launch {
            prefs.setPremiumTheme(theme)
            _premiumTheme.value = theme.name
        }
    }

    fun markTutorialShown() {
        viewModelScope.launch {
            prefs.setTutorialShown(true)
            _tutorialShown.value = true
        }
    }

    // ============== DEVELOPER ==============
    fun setDevImage(uri: String?) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.setDevConfig("dev_image_uri", uri ?: "")
                _devImageUri.value = uri
            }
        }
    }

    fun setSystemUpdate(message: String) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.setDevConfig("system_update_message", message)
                _systemUpdateAvailable.value = message.isNotEmpty()
            }
        }
    }

    // ============== MESSAGES ==============
    fun sendRoomMessage(roomId: String, content: String) {
        val u = _currentUser.value ?: return
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.sendMessage(from = u.name, to = "", roomId = roomId, content = content)
            }
        }
    }

    fun getRoomMessages(roomId: String): List<Map<String, String>> {
        val messages = mutableListOf<Map<String, String>>()
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                messages.addAll(repo.getRoomMessages(roomId))
            }
        }
        return messages
    }
}
