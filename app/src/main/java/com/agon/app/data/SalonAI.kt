package com.agon.app.data

import kotlin.random.Random

/**
 * Smart Salon AI engine. Returns authentic, context-aware responses about
 * Sierra Leone and the world. It uses a knowledge base and pattern matching
 * to generate relevant answers for the user.
 *
 * Can be replaced with a real backend later by implementing the same interface.
 */
class SalonAI {

    private val sierraLeoneKnowledge = mapOf(
        "capital" to "Freetown is the capital of Sierra Leone. It is located on the western coast of the country, on the Atlantic Ocean, and is home to one of the world's largest natural harbours.",
        "population" to "Sierra Leone has a population of approximately 8.4 million people. The country is home to many ethnic groups including the Mende, Temne, Krio, and many others.",
        "president" to "The current President of Sierra Leone is His Excellency Julius Maada Bio, who was re-elected in 2023. He previously served as head of state from 1996 to 1997.",
        "flag" to "The Sierra Leonean flag has three horizontal stripes: green (top), white (middle), and blue (bottom). The green represents agriculture, the white represents unity and justice, and the blue represents the sea and the natural harbour of Freetown.",
        "currency" to "The currency of Sierra Leone is the Leone (Le). It is abbreviated as SLE informally. The country also commonly uses mobile money services like Orange Money and Africell Money.",
        "independence" to "Sierra Leone gained independence from the United Kingdom on 27 April 1961. The country celebrated its 60th anniversary of independence in 2021.",
        "geography" to "Sierra Leone is located on the west coast of Africa, bordered by Guinea to the north and east, Liberia to the southeast, and the Atlantic Ocean to the west. The country covers 71,740 km².",
        "languages" to "Sierra Leone has many languages. English is the official language, but Krio (a creole language) is the most widely spoken. Other major languages include Mende, Temne, Susu, Limba, and Fula.",
        "economy" to "Sierra Leone's economy is based on mining (especially diamonds, gold, and rutile), agriculture (rice, cocoa, coffee), and fishing. The country is also rich in bauxite and other minerals.",
        "tourism" to "Popular tourist destinations in Sierra Leone include: Lumley Beach in Freetown, Tiwai Island Wildlife Sanctuary, the beaches of the Western Area Peninsula, Bunce Island, Outamba-Kilimi National Park, and the historic Railway Slaves Museum.",
        "education" to "Sierra Leone has a free primary education policy introduced in 2018. The country has universities including Fourah Bay College (the oldest in West Africa, founded in 1827), Njala University, and the University of Sierra Leone.",
        "history" to "Sierra Leone has a rich history. It was founded in 1787 as a home for freed slaves. The country experienced a civil war from 1991 to 2002. Since then, it has worked towards peace and development.",
        "food" to "Popular Sierra Leonean foods include: Jollof rice, cassava leaves (plasas), fufu, groundnut soup, palaver sauce, akara, and benachin. Rice is the staple food, eaten at almost every meal.",
        "music" to "Sierra Leonean music is diverse. Traditional genres include Gumbay, Bubu, and Fri Friday. Modern artists blend traditional music with hip-hop, R&B, and Afrobeats.",
        "music artists" to "Some famous Sierra Leonean music artists include: Emmerson Bockarie, Kao Denero, Daddy Saj, Steady B, Lamidath, and many more emerging talented artists who are putting Sierra Leone on the map.",
        "sports" to "Football (soccer) is the most popular sport in Sierra Leone. The national team is called the Leone Stars. Other popular sports include basketball, cricket, and athletics.",
        "wildlife" to "Sierra Leone has diverse wildlife including hippos, chimpanzees, leopards, elephants, and various monkey species. Tiwai Island is famous for its 11 primate species, including the rare Diana monkey.",
        "minerals" to "Sierra Leone is rich in minerals including diamonds, gold, rutile, bauxite, iron ore, and zircon. The country is one of the world's top producers of rutile.",
        "diamonds" to "Sierra Leone is famous for its diamonds. The country has been called the 'Land of Diamonds'. Sierra Leone's diamonds are known for their high quality and unique characteristics.",
        "civil war" to "The Sierra Leone Civil War lasted from 1991 to 2002. It was a conflict between the government and the Revolutionary United Front (RUF). The war ended with the signing of the Lome Peace Agreement and the deployment of UN peacekeepers.",
        "ebola" to "Sierra Leone was severely affected by the 2014-2016 Ebola outbreak in West Africa. Over 14,000 cases were recorded in Sierra Leone, with over 3,500 deaths. The country successfully contained the outbreak.",
        "covid" to "Like the rest of the world, Sierra Leone responded to the COVID-19 pandemic with public health measures. The country had a relatively low number of cases compared to global averages.",
        "rivers" to "Sierra Leone has many major rivers including the Rokel River (the longest), the Sewa River, the Moa River, the Mano River, and the Taia River. These rivers are important for transportation, fishing, and agriculture.",
        "mountains" to "Sierra Leone has several mountain ranges, including the Loma Mountains (home to Mount Bintumani, the highest peak at 1,945 meters), the Tingi Hills, and the Wologizi Mountains on the border with Guinea.",
        "beaches" to "Sierra Leone has beautiful beaches including Lumley Beach, River Number Two Beach, Tokeh Beach, and many others along the western coast. These beaches are perfect for relaxation and tourism.",
        "natural harbour" to "Freetown's natural harbour is one of the largest in the world. It played a crucial role in the transatlantic slave trade in the 18th and 19th centuries and today is a major port for the country.",
        "fourah bay" to "Fourah Bay College, founded in 1827, is the oldest university in West Africa. It is located on Mount Aureol in Freetown and is famous for producing many notable African leaders and scholars.",
        "tribes" to "Sierra Leone has more than 16 ethnic groups. The largest are the Mende (about 30%) and Temne (about 30%). Other major groups include Krio, Susu, Limba, Kono, Fula, Mandingo, Sherbro, Loko, and Kissi.",
        "freetown" to "Freetown, the capital of Sierra Leone, was founded in 1787 by the British as a home for freed African slaves. It is located on a peninsula with one of the world's largest natural harbours.",
        "festival" to "Sierra Leone has many cultural festivals including: National Festival of the Arts, Fishermen's Day, Sahr Mat Kamara Festival, and various tribal celebrations throughout the year.",
        "clothing" to "Traditional Sierra Leonean clothing includes the lappa (a wrap-around cloth) and the bubu (a flowing gown). African prints in vibrant colors are popular for both traditional and modern attire.",
    )

    private val worldKnowledge = mapOf(
        "capital cities" to "Some world capitals: USA - Washington D.C., UK - London, France - Paris, Japan - Tokyo, China - Beijing, Russia - Moscow, Brazil - Brasília, Australia - Canberra, India - New Delhi, South Africa - Pretoria (executive).",
        "continents" to "There are seven continents: Africa, Antarctica, Asia, Australia/Oceania, Europe, North America, and South America. Africa is the second-largest by both area and population.",
        "climate change" to "Climate change is the long-term shift in global weather patterns. It is primarily caused by human activities such as burning fossil fuels, deforestation, and industrial agriculture. Effects include rising sea levels, extreme weather, and ecosystem disruption.",
        "technology" to "Technology is rapidly evolving with AI, quantum computing, blockchain, and biotechnology becoming mainstream. Major tech companies include Apple, Google, Microsoft, Amazon, and Meta. Africa is also emerging as a tech hub with innovations from Lagos, Nairobi, Cape Town, and Freetown.",
        "space" to "Space exploration has advanced significantly with SpaceX, NASA, and other agencies. Recent milestones include the James Webb Space Telescope, Mars rovers, and private space tourism.",
        "health" to "Global health priorities include: infectious diseases (malaria, tuberculosis, HIV/AIDS), non-communicable diseases (heart disease, cancer, diabetes), mental health, and maternal health. Universal health coverage is a key UN Sustainable Development Goal.",
        "economy" to "The global economy is interconnected with major economies including the US, China, EU, Japan, India, and emerging markets in Africa and Southeast Asia. Cryptocurrency and digital payments are transforming finance.",
        "education" to "Global education focuses on quality, access, and equity. UNESCO and UNICEF promote education for all. Online learning has expanded dramatically, with platforms like Coursera, edX, and Khan Academy.",
        "ai" to "Artificial Intelligence is transforming industries globally. Key areas include machine learning, natural language processing, computer vision, and generative AI. AI is used in healthcare, finance, education, transportation, and entertainment.",
        "sports" to "Major global sports include: football (soccer), basketball, cricket, tennis, athletics, and rugby. The FIFA World Cup, Olympics, and major leagues attract billions of viewers worldwide.",
        "music" to "Global music is diverse with genres from every culture. African music, including Afrobeats, Amapiano, and Highlife, has gained massive global popularity in recent years.",
    )

    private val forexKnowledge = mapOf(
        "forex basics" to "Forex (foreign exchange) is the global market where currencies are traded. It is the largest financial market in the world with over $6 trillion in daily trading volume. The forex market operates 24 hours a day, 5 days a week.",
        "currency pairs" to "In forex, currencies are traded in pairs such as EUR/USD, GBP/USD, USD/JPY. The first currency is the base, and the second is the quote currency. The price tells you how much of the quote currency is needed to buy one unit of the base currency.",
        "pips" to "A pip (percentage in point) is the smallest price movement in a currency pair. For most pairs, one pip equals 0.0001. For JPY pairs, one pip equals 0.01. Pips are used to measure profit and loss.",
        "leverage" to "Leverage allows you to control a larger position with a smaller amount of money. For example, 1:100 leverage means you can control $100,000 with just $1,000. While leverage magnifies profits, it also magnifies losses.",
        "lot" to "A lot is a standardized unit of measurement in forex. Standard lot = 100,000 units. Mini lot = 10,000 units. Micro lot = 1,000 units. Most retail traders use mini or micro lots.",
        "spread" to "The spread is the difference between the bid (sell) and ask (buy) price of a currency pair. It represents the broker's fee. Lower spreads are better for traders.",
        "analysis" to "Two main types of forex analysis: Technical analysis (using charts and indicators like RSI, MACD, Moving Averages) and Fundamental analysis (using economic news, interest rates, and geopolitical events).",
        "risk management" to "Risk management is crucial in forex. Use stop-loss orders, never risk more than 1-2% of your account on a single trade, and always have a trading plan.",
        "trading sessions" to "Forex sessions: Sydney (5pm-2am EST), Tokyo (7pm-4am EST), London (3am-12pm EST), and New York (8am-5pm EST). London and New York overlap is the most volatile.",
        "major pairs" to "Major forex pairs include: EUR/USD, USD/JPY, GBP/USD, USD/CHF, AUD/USD, USD/CAD, NZD/USD. These have the highest liquidity and tightest spreads.",
        "indicators" to "Popular forex indicators include: Moving Averages (SMA, EMA), RSI (Relative Strength Index), MACD (Moving Average Convergence Divergence), Bollinger Bands, and Fibonacci Retracements.",
        "candlestick" to "Candlestick patterns are visual representations of price movement. Common patterns include: Doji, Hammer, Engulfing, Morning Star, and Marubozu. They help predict future price movements.",
    )

    private val officeKnowledge = mapOf(
        "word" to "Microsoft Word is a word processing program. Key features: text formatting, spell check, track changes, mail merge, templates, and document collaboration. Use the Home tab for formatting, Insert tab for images and tables, and Review tab for proofing.",
        "excel" to "Microsoft Excel is a spreadsheet program. Key features: formulas (SUM, AVERAGE, VLOOKUP), charts, pivot tables, conditional formatting, and macros. Excel is essential for data analysis and financial modeling.",
        "excel formulas" to "Essential Excel formulas: SUM (=SUM(A1:A10)), AVERAGE, COUNT, IF, VLOOKUP, HLOOKUP, INDEX/MATCH, CONCATENATE, LEFT, RIGHT, MID, LEN, and DATE functions.",
        "powerpoint" to "Microsoft PowerPoint is a presentation program. Key features: slide layouts, animations, transitions, themes, and presenter view. Best practices: use 6x6 rule (max 6 bullets, 6 words each), high-quality images, and consistent design.",
        "outlook" to "Microsoft Outlook is an email and calendar program. Key features: email management, calendar scheduling, contacts, tasks, and rules for organizing emails. Use folders and categories to stay organized.",
        "office 365" to "Microsoft 365 is the cloud-based subscription service that includes Word, Excel, PowerPoint, Outlook, OneDrive, and Teams. It offers cloud storage, real-time collaboration, and automatic updates.",
        "data analysis" to "Data analysis in Excel involves: sorting/filtering, pivot tables, charts, conditional formatting, formulas, and the Analysis Toolpak. For advanced analysis, use Power Query and Power Pivot.",
        "shortcuts" to "Useful Microsoft Office shortcuts: Ctrl+C (copy), Ctrl+V (paste), Ctrl+Z (undo), Ctrl+S (save), Ctrl+B (bold), Ctrl+I (italic), Ctrl+F (find), Ctrl+H (replace), Ctrl+P (print).",
        "templates" to "Office templates save time. In Word, use templates for resumes, letters, reports. In Excel, use templates for budgets, invoices, schedules. In PowerPoint, use templates for presentations.",
        "collaboration" to "Office 365 enables real-time collaboration. Multiple users can edit the same document simultaneously, leave comments, and track changes. Use SharePoint and OneDrive for cloud storage.",
        "macros" to "Macros automate repetitive tasks in Excel and Word. They're created using VBA (Visual Basic for Applications). Record macros for simple tasks, or write code for complex automation.",
    )

    private val softwareEngineeringKnowledge = mapOf(
        "what is software engineering" to "Software engineering is the disciplined approach to designing, developing, testing, and maintaining software systems. It combines principles from computer science, engineering, and project management.",
        "programming languages" to "Popular programming languages include: Python (versatile, beginner-friendly), JavaScript (web development), Java (enterprise applications), C++ (systems programming), C# (Microsoft ecosystem), Swift (iOS), Kotlin (Android), Go (cloud), and Rust (systems).",
        "python" to "Python is a high-level, interpreted programming language known for its readability. It's used in web development (Django, Flask), data science (Pandas, NumPy), AI/ML (TensorFlow, PyTorch), automation, and scripting.",
        "javascript" to "JavaScript is the language of the web. It runs in browsers (front-end) and on servers (Node.js, back-end). Frameworks: React, Vue, Angular, Next.js. It's essential for web development.",
        "kotlin" to "Kotlin is the preferred language for Android development. It's modern, concise, and fully interoperable with Java. Features: null safety, data classes, extension functions, coroutines for async programming.",
        "databases" to "Databases store and organize data. Types: SQL databases (PostgreSQL, MySQL, SQLite) for structured data, NoSQL databases (MongoDB, Firebase) for unstructured data. Learn SQL for data manipulation.",
        "web development" to "Web development includes front-end (HTML, CSS, JavaScript, React, Vue, Angular), back-end (Node.js, Python/Django, Ruby on Rails, Java/Spring), and full-stack development. Modern web apps use REST APIs or GraphQL.",
        "mobile development" to "Mobile development includes Android (Kotlin/Java), iOS (Swift/Objective-C), and cross-platform (React Native, Flutter). Modern apps use native UI frameworks like Jetpack Compose for Android.",
        "algorithms" to "Algorithms are step-by-step procedures for solving problems. Common types: sorting (quick sort, merge sort), searching (binary search), graph algorithms (BFS, DFS), dynamic programming. Time complexity is measured with Big O notation.",
        "data structures" to "Data structures organize data efficiently. Common types: arrays, linked lists, stacks, queues, trees, hash tables, graphs. Choose the right data structure for your use case to optimize performance.",
        "version control" to "Git is the standard version control system. Learn Git basics: init, add, commit, push, pull, branch, merge. GitHub hosts repositories and enables collaboration. Use branches for features and pull requests for code review.",
        "agile" to "Agile is a project management methodology for software development. Key concepts: sprints (2-4 week iterations), daily standups, retrospectives, user stories, and continuous delivery. Scrum and Kanban are popular frameworks.",
        "testing" to "Software testing ensures quality. Types: unit tests (individual functions), integration tests (combined components), end-to-end tests (full user flows), and manual testing. Frameworks: JUnit, pytest, Jest, Selenium.",
        "deployment" to "Deployment makes software available to users. Modern deployment uses cloud platforms (AWS, Azure, Google Cloud), containers (Docker, Kubernetes), and CI/CD pipelines (GitHub Actions, Jenkins).",
        "ai ml" to "AI/ML is a fast-growing field. Start with Python, then learn algorithms (linear regression, neural networks), frameworks (TensorFlow, PyTorch, scikit-learn), and applications (NLP, computer vision, recommendation systems).",
        "career path" to "Software engineering career path: Junior Developer (0-2 years) → Mid-level Developer (2-5 years) → Senior Developer (5-8 years) → Tech Lead → Engineering Manager → CTO. Build a portfolio, contribute to open source, and never stop learning.",
    )

    private val greetings = listOf(
        "Hello! I'm Salon AI, your intelligent assistant. How can I help you today?",
        "Hi there! Welcome to Salon AI. Ask me anything about Sierra Leone or the world!",
        "Greetings! I'm here to help. What would you like to know?",
        "Hey! Great to see you. Let's chat!",
        "Welcome! I'm Salon AI, ready to answer your questions."
    )

    private val unknownResponses = listOf(
        "That's an interesting question! I can help with topics about Sierra Leone, forex trading, Microsoft Office, and software engineering. Could you rephrase or ask something more specific?",
        "I'm not sure I have a precise answer for that, but I'm always learning. Try asking about Sierra Leone, technology, education, or world topics.",
        "Hmm, let me think about that. I specialize in Sierra Leone, world knowledge, forex, Microsoft Office, and software engineering. Could you ask in a different way?",
        "I don't have a specific answer for that just yet. But I can definitely help with Sierra Leone culture, history, forex trading, Microsoft Office suite, or software engineering topics!"
    )

    /**
     * Generate a response to the user's message. Uses intelligent pattern matching
     * to find relevant knowledge and provide authentic answers.
     */
    fun respond(message: String): String {
        val lower = message.lowercase().trim()

        if (lower.isEmpty()) {
            return "Please ask me a question, and I'll do my best to help!"
        }

        // Greetings
        if (lower.matches(Regex(".*\\b(hi|hello|hey|good morning|good afternoon|good evening|greetings)\\b.*"))) {
            return greetings.random()
        }

        // Check identifier keywords for each knowledge domain
        val response = findBestMatch(lower, sierraLeoneKnowledge)
            ?: findBestMatch(lower, worldKnowledge)
            ?: findBestMatch(lower, forexKnowledge)
            ?: findBestMatch(lower, officeKnowledge)
            ?: findBestMatch(lower, softwareEngineeringKnowledge)
            ?: handleConversational(lower)

        return response
    }

    private fun findBestMatch(query: String, knowledge: Map<String, String>): String? {
        val queryWords = query.split(Regex("\\W+")).filter { it.length > 2 }.toSet()

        var bestMatch: Pair<String, Int>? = null
        for ((key, value) in knowledge) {
            val keyWords = key.split(Regex("\\W+")).filter { it.length > 2 }.toSet()
            val overlap = queryWords.intersect(keyWords).size
            val score = if (keyWords.isNotEmpty()) overlap.toDouble() / keyWords.size.toDouble() else 0.0
            val triggerByKey = query.contains(key.split(" ").first(), ignoreCase = true)

            if ((score >= 0.4 || triggerByKey) && (bestMatch == null || overlap > bestMatch.second)) {
                bestMatch = key to overlap
            }
        }
        return bestMatch?.let { knowledge[it.first] }
    }

    private fun handleConversational(query: String): String {
        return when {
            query.contains("thank") -> "You're very welcome! I'm glad I could help. Is there anything else you'd like to know?"
            query.contains("how are you") -> "I'm functioning perfectly, thank you for asking! I'm here and ready to help. What can I assist you with?"
            query.contains("your name") -> "I'm Salon AI, your intelligent assistant created for the Salon Na We Yon app. I can help you with Sierra Leone, the world, forex trading, Microsoft Office, and software engineering!"
            query.contains("who made you") || query.contains("who created you") -> "I was created by Henry Tucker for the Salon Na We Yon app. I'm designed to help users with information about Sierra Leone, the world, and various technical topics."
            query.contains("bye") || query.contains("goodbye") -> "Goodbye! Feel free to come back anytime you have questions. Have a great day!"
            query.contains("help") -> "I can help you with: Sierra Leone (history, culture, geography, languages), forex trading, Microsoft Office (Word, Excel, PowerPoint, Outlook), software engineering (programming, web dev, mobile dev, AI/ML), and general world knowledge. Just ask!"
            query.contains("sierra leone") -> sierraLeoneKnowledge["capital"] ?: "Sierra Leone is a beautiful country in West Africa. What specifically would you like to know?"
            query.contains("forex") || query.contains("trading") -> "Forex trading is the global exchange of currencies. I can teach you about currency pairs, pips, leverage, technical analysis, and trading strategies. What would you like to learn?"
            query.contains("excel") || query.contains("word") || query.contains("powerpoint") -> "Microsoft Office is a powerful suite! I can help you with Word, Excel, PowerPoint, Outlook, and Office 365. What task are you trying to accomplish?"
            query.contains("code") || query.contains("programming") || query.contains("developer") -> "Software engineering is a fantastic field! I can teach you about Python, JavaScript, Kotlin, databases, web development, mobile development, and more. What interests you?"
            else -> unknownResponses.random()
        }
    }

    fun generateQuizQuestions(): List<QuizQuestion> {
        return listOf(
            QuizQuestion("What is the capital of Sierra Leone?", listOf("Freetown", "Bo", "Kenema", "Makeni"), 0, "Sierra Leone"),
            QuizQuestion("Which year did Sierra Leone gain independence?", listOf("1961", "1971", "1957", "1980"), 0, "History"),
            QuizQuestion("What is the currency of Sierra Leone?", listOf("Leone", "Dollar", "Naira", "Cedi"), 0, "Economy"),
            QuizQuestion("Which is the highest mountain in Sierra Leone?", listOf("Mount Bintumani", "Mount Everest", "Mount Fako", "Mount Nimba"), 0, "Geography"),
            QuizQuestion("What is the most widely spoken language in Sierra Leone?", listOf("Krio", "English", "Mende", "Temne"), 0, "Culture"),
            QuizQuestion("Which river is the longest in Sierra Leone?", listOf("Rokel River", "Nile", "Niger", "Sewa River"), 0, "Geography"),
            QuizQuestion("Who is the founder of Fourah Bay College?", listOf("It was founded in 1827", "Christopher Columbus", "David Livingstone", "Queen Victoria"), 0, "History"),
            QuizQuestion("What is the largest ethnic group in Sierra Leone?", listOf("Mende and Temne", "Krio", "Fula", "Mandingo"), 0, "Culture"),
            QuizQuestion("Which stadium is in Freetown?", listOf("Siaka Stevens Stadium", "Bukom Banku Arena", "National Stadium", "Wembley"), 0, "Sports"),
            QuizQuestion("Which crop is Sierra Leone's main staple food?", listOf("Rice", "Cassava", "Maize", "Yams"), 0, "Food"),
            QuizQuestion("Sierra Leone is famous for which mineral?", listOf("Diamonds", "Gold", "Iron", "Copper"), 0, "Minerals"),
            QuizQuestion("How long did the Sierra Leone Civil War last?", listOf("1991-2002", "1980-1990", "2002-2010", "1975-1985"), 0, "History"),
            QuizQuestion("What is the largest natural harbour in the world?", listOf("Freetown's harbour", "Sydney Harbour", "Tokyo Bay", "Vancouver"), 0, "Geography"),
            QuizQuestion("Which animal is found on Tiwai Island?", listOf("Chimpanzees", "Lions", "Giraffes", "Zebras"), 0, "Wildlife"),
            QuizQuestion("Sierra Leone flag has how many colors?", listOf("Three (green, white, blue)", "Two", "Four", "Five"), 0, "Culture"),
        )
    }
}

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val category: String
)
