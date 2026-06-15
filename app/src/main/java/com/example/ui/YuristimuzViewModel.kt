package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class YuristimuzViewModel(private val repository: YuristimuzRepository) : ViewModel() {

    // Bottom Navigation tab: "home", "chat", "docs", "profile"
    private val _currentTab = MutableStateFlow("home")
    val currentTab: StateFlow<String> = _currentTab.asStateFlow()

    // Active Search Query in Home
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Filter Service Category in Home ("Oila huquqi", etc.)
    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory.asStateFlow()

    // Submitting a new Inquiry popup
    private val _showInquiryDialog = MutableStateFlow(false)
    val showInquiryDialog: StateFlow<Boolean> = _showInquiryDialog.asStateFlow()

    private val _inquiryInputText = MutableStateFlow("")
    val inquiryInputText: StateFlow<String> = _inquiryInputText.asStateFlow()

    private val _inquiryCategory = MutableStateFlow("Oila huquqi")
    val inquiryCategory: StateFlow<String> = _inquiryCategory.asStateFlow()

    // Counselor Typing simulation state
    private val _isLawyerTyping = MutableStateFlow(false)
    val isLawyerTyping: StateFlow<Boolean> = _isLawyerTyping.asStateFlow()

    // Active chosen legal template
    private val _selectedTemplate = MutableStateFlow<TemplateItem?>(null)
    val selectedTemplate: StateFlow<TemplateItem?> = _selectedTemplate.asStateFlow()

    // Form inputs for current custom templates
    private val _templateFieldValues = MutableStateFlow<Map<String, String>>(emptyMap())
    val templateFieldValues: StateFlow<Map<String, String>> = _templateFieldValues.asStateFlow()

    // Generated text of customized document
    private val _generatedDocumentText = MutableStateFlow<String?>(null)
    val generatedDocumentText: StateFlow<String?> = _generatedDocumentText.asStateFlow()

    // User Profile Details
    private val _userName = MutableStateFlow("Diyorbek Nematov")
    val userName: StateFlow<String> = _userName.asStateFlow()

    private val _userPhone = MutableStateFlow("+998 90 123-45-67")
    val userPhone: StateFlow<String> = _userPhone.asStateFlow()

    private val _userStatus = MutableStateFlow("Tadbirkor / Fuqaro")
    val userStatus: StateFlow<String> = _userStatus.asStateFlow()

    // Room Database flows
    val chatMessages: StateFlow<List<ChatMessage>> = repository.chatMessages
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val userInquiries: StateFlow<List<UserInquiry>> = repository.inquiries
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedDocuments: StateFlow<List<SavedDocument>> = repository.documents
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        // Pre-populate chat if empty
        viewModelScope.launch {
            repository.chatMessages.collect { messages ->
                if (messages.isEmpty()) {
                    repository.insertChatMessage(
                        ChatMessage(
                            sender = "lawyer",
                            messageText = "Assalomu alaykum! Men sizning shaxsiy yuridik maslahatchingiz Diyorbek Nematovman. O'zbekiston Respublikasi qonunchiligi doirasida xohlagan huquqiy savolingizni bera olasiz. Savol bering, darhol tahlil qilib maslahat beraman!"
                        )
                    )
                }
            }
        }
    }

    fun setTab(tab: String) {
        _currentTab.value = tab
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleCategory(category: String) {
        if (_selectedCategory.value == category) {
            _selectedCategory.value = null
        } else {
            _selectedCategory.value = category
        }
    }

    // Setters for New Inquiry
    fun setShowInquiryDialog(show: Boolean) {
        _showInquiryDialog.value = show
        if (!show) {
            _inquiryInputText.value = ""
        }
    }

    fun setInquiryInputText(text: String) {
        _inquiryInputText.value = text
    }

    fun setInquiryCategory(cat: String) {
        _inquiryCategory.value = cat
    }

    // Submit user inquiry
    fun submitInquiry() {
        val text = _inquiryInputText.value.trim()
        val cat = _inquiryCategory.value
        if (text.isEmpty()) return

        setShowInquiryDialog(false)

        viewModelScope.launch {
            val newInquiry = UserInquiry(
                category = cat,
                questionText = text
            )
            repository.insertInquiry(newInquiry)

            // Simulate beautiful async lawyer review and response inside local DB!
            delay(4000)
            val answer = getMockLawyerAnswer(cat, text)
            // Retrieve latest inquiries and update
            repository.inquiries.collect { list ->
                val matching = list.firstOrNull { it.questionText == text && it.category == cat && it.lawyerAnswer == null }
                if (matching != null) {
                    val updated = matching.copy(
                        status = "Javob berildi",
                        lawyerAnswer = answer
                    )
                    repository.updateInquiry(updated)
                }
            }
        }
    }

    // Chat logic
    fun sendChatMessage(text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return

        viewModelScope.launch {
            // Save User message
            val userMsg = ChatMessage(sender = "user", messageText = trimmed)
            repository.insertChatMessage(userMsg)

            // Simulate advisor typing
            _isLawyerTyping.value = true
            delay(1500)

            // Analyze message keywords in Uzbek to reply intelligently
            val keywordLowercase = trimmed.lowercase()
            val replyText = when {
                keywordLowercase.contains("salom") || keywordLowercase.contains("assalom") -> {
                    "Assalomu alaykum! Xush kelibsiz. Men sizning xizmatingizdaman. Oila, mehnat, ko'chmas mulk yoki biznes boshqaruvi sohalaridan birida savol bera olasizmi?"
                }
                keywordLowercase.contains("oila") || keywordLowercase.contains("nikoh") || 
                keywordLowercase.contains("aliment") || keywordLowercase.contains("ajrash") || 
                keywordLowercase.contains("er ") || keywordLowercase.contains("xotin") || 
                keywordLowercase.contains("meros") -> {
                    "Oila qonunchiligi (Oila kodeksi) bo'yicha masalangizni tushundim. Nikoh shartnomasi rasmiylashtirish mulriy nizolardan asraydi va ixtiyoriydir. Aliment esa sud tomonidan bir bola uchun ish haqining 25% qismi etib belgilanadi. Ushbu mavzuda aniqroq qanday hujjat kelishuvi talab etiladi?"
                }
                keywordLowercase.contains("mehnat") || keywordLowercase.contains("ish") || 
                keywordLowercase.contains("shartnoma") || keywordLowercase.contains("ta'til") || 
                keywordLowercase.contains("bo'shat") || keywordLowercase.contains("maosh") -> {
                    "Tushunarli, Mehnat munosabatlariga doir masala. Yangi Mehnat kodeksi xodimlarning kafolatlarini sezilarli oshirgan. Masalan, yillik eng kam asosiy mehnat ta'tili 21 kalendar kuni etib belgilangan. Agar ish beruvchi sizdan g'ayriqonuniy ravishda arizangizni talab qilayotgan bo'lsa, ushbu holat bo'yicha darhol shikoyat arizasi tayyorlashda yordam beraman."
                }
                keywordLowercase.contains("ijara") || keywordLowercase.contains("uy") || 
                keywordLowercase.contains("mulk") || keywordLowercase.contains("kadastr") || 
                keywordLowercase.contains("sotish") -> {
                    "Ko'chmas mulk va ijara huquqi masalalari juda dolzarb. O'zbekiston fuqarolariga uy-joy ijarasini majburiy ravishda ijara.soliq.uz'da ro'yxatdan o'tkazish belgilangan. Uni oson tuzish uchun 'Hujjatlar' bo'limimizda 'Turar joy ijara shartnomasi' loyihasini tayyorlab, saqlashingiz va notariusga taqdim etishingiz mumkin."
                }
                keywordLowercase.contains("biznes") || keywordLowercase.contains("firma") || 
                keywordLowercase.contains("mchj") || keywordLowercase.contains("soliq") || 
                keywordLowercase.contains("yatt") || keywordLowercase.contains("tadbirkor") -> {
                    "Biznes va startaplar uchun yuridik maslahatlarim o'z ichiga MChJ yoki YaTT ochish, ustavlarni shakllantirish, sheriklar bilan ta'sis kelishuvlari tuzishni oladi. Tadbirkorlik faoliyati kafolatlari to'g'risidagi qonunchilik sizga ko'plab soliq imtiyozlari berishi mumkin. Tafsilotlar bo'yicha savol bering."
                }
                else -> {
                    "Yuborgan savolingiz qonuniy nuqtai nazardan tahlil qilinmoqda. Men sizga O'zbekiston Respublikasi Fuqarolik va ma'muriy normalari doirasida eng xavfsiz va qulay yechimni tavsiya qilaman. Masala qachon va qanday sharoitda yuzaga keldi? Shu haqda batafsilroq ma'lumot kiritsangiz."
                }
            }

            // Save response
            val lawyerMsg = ChatMessage(sender = "lawyer", messageText = replyText)
            repository.insertChatMessage(lawyerMsg)
            _isLawyerTyping.value = false
        }
    }

    fun clearChat() {
        viewModelScope.launch {
            repository.clearChat()
        }
    }

    // Template selection and customize form
    fun selectTemplate(template: TemplateItem?) {
        _selectedTemplate.value = template
        _generatedDocumentText.value = null
        if (template != null) {
            val initial = template.fields.associate { it.key to it.placeholder }
            _templateFieldValues.value = initial
        } else {
            _templateFieldValues.value = emptyMap()
        }
    }

    fun updateTemplateFieldValue(key: String, value: String) {
        val current = _templateFieldValues.value.toMutableMap()
        current[key] = value
        _templateFieldValues.value = current
    }

    fun generateDocument() {
        val template = _selectedTemplate.value ?: return
        val fields = _templateFieldValues.value
        val generatedText = template.generator(fields)
        _generatedDocumentText.value = generatedText
    }

    fun saveGeneratedDocument() {
        val template = _selectedTemplate.value ?: return
        val content = _generatedDocumentText.value ?: return

        viewModelScope.launch {
            val savedDoc = SavedDocument(
                title = template.title,
                category = template.category,
                contentText = content
            )
            repository.insertDocument(savedDoc)
            // Go back to template index
            selectTemplate(null)
        }
    }

    fun deleteDocument(id: Int) {
        viewModelScope.launch {
            repository.deleteDocumentById(id)
        }
    }

    fun updateProfile(name: String, phone: String, status: String) {
        _userName.value = name
        _userPhone.value = phone
        _userStatus.value = status
    }

    // Helper mock answers for async ticket answering
    private fun getMockLawyerAnswer(category: String, question: String): String {
        return when (category) {
            "Oila huquqi" -> "Assalomu alaykum. Savolingiz yuzasidan Maslahat: O'zbekiston Oila kodeksiga muvofiq, ko'rsatilgan masalada sizning manfaatlaringiz to'liq kafolatlangan. Sud organlariga o'z vaqtida murojaat qilish hamda kerakli guvohlar va nikoh guvohnomalarini ilova qilish tavsiya etiladi. Qo'shimcha savollar bo'lsa chat orqali menga bevosita yozing."
            "Mehnat huquqi" -> "Assalomu alaykum. Mehnat nizosiga oid savolingiz o'rganildi. Mehnat kodeksi talablariga asosan har bir munosabat yozma ravishda qayd etilishi shart. Agar huquqlaringiz qo'pol tarzda buzilgan bo'lsa, Bandlik va mehnat munosabatlari vazirligi yoki tuman sudiga da'vo arizasi kiritishimiz mumkin. Menga hujjat nusxalarini topshiring."
            "Ko'chmas mulk" -> "Assalomu alaykum. Ko'chmas mulk masalasida maslahat: Shartnomalarni rasmiylashtirishda mulk egaligi to'g'risidagi kadastr pasporti, doimiy ro'yxatdagilar soni va notarius tasdiqini qonunan tekshirish kerak. Ijara shartnomasini albatta onlayn rasmiylashtiring. Bu keyingi nizolarda sizning asosiy himoyachingiz bo'ladi."
            "Biznes" -> "Hurmatli tadbirkor, siz yozgan biznes savoli bo'yicha tahlil: Savdo yoki hamkorlik shartnomalarida 'Fors-major' va 'Nizolarni hal qilish' bandomiga alohida ahamiyat beriladi. MChJ faoliyatini boshlashdan oldin ta'sis shartnomasi va ustavda har bir ta'sischining ulushi aniq tasvirlanishi darkor."
            else -> "Assalomu alaykum, siz topshirgan huquqiy ariza qabul qilindi va mutaxassis yurist tomonidan tekshirilib chiqildi. Xatti-harakatlarni to'g'ri rejalashtirish uchun da'vo muddati va tomonlarning imzolagan shartnomalarini o'rganib chiqish lozim. Chat bo'limiga kiring."
        }
    }
}

class YuristimuzViewModelFactory(private val repository: YuristimuzRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(YuristimuzViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return YuristimuzViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
