package com.example.data

data class FAQItem(
    val id: String,
    val question: String,
    val answer: String,
    val category: String,
    val articleNumber: String
)

object FAQData {
    val items = listOf(
        FAQItem(
            id = "oila_1",
            question = "Nikoh shartnomasi qanday tuziladi va u majburiymi?",
            answer = "Nikoh shartnomasi nikohlanuvchi shaxslarning nikohda bo'lgan davridagi mulkiy huquq va majburiyatlarini belgilaydi. O'zbekistonda u majburiy emas, ixtiyoriy hisoblanadi. Shartnoma yozma shaklda tuziladi va majburiy ravishda davlat notarial idorasi tomonidan tasdiqlanishi shart. Uni nikoh davlat ro'yxatiga olingunga qadar ham, nikoh davomida ham tuzish mumkin.",
            category = "Oila huquqi",
            articleNumber = "Oila kodeksi, 29-32-moddalar"
        ),
        FAQItem(
            id = "oila_2",
            question = "Aliment miqdori qanday belgilanadi?",
            answer = "Voyaga yetmagan bolalar uchun ota-onadan undiriladigan aliment miqdorini sud har bir bola yoki farzand uchun belgilaydi: 1 ta bola uchun - ota-ona daromadining 1/4 (25%) qismi; 2 ta bola uchun - 1/3 (33.3%) qismi; 3 va undan ortiq bola uchun - daromadning yarmi (50%) miqdorida undiriladi.",
            category = "Oila huquqi",
            articleNumber = "Oila kodeksi, 99-modda"
        ),
        FAQItem(
            id = "oila_3",
            question = "Er-xotinning birgalikdagi umumiy mulki qanday bo'linadi?",
            answer = "Er va xotinning nikoh davomida orttirgan mulklari ularning umumiy birgalikdagi mulki hisoblanadi. Mulkni bo'lishda, agar nikoh shartnomasida boshqacha kelishilmagan bo'lsa, er va xotinning ulushlari teng (50/50) deb hisoblanadi. Sud voyaga yetmagan bolalar manfaatlaridan kelib chiqib, ulushlar tengligidan chekinishi mumkin.",
            category = "Oila huquqi",
            articleNumber = "Oila kodeksi, 23-28-moddalar"
        ),
        FAQItem(
            id = "mehnat_1",
            question = "Mehnat shartnomasini xodim o'z tashabbusi bilan qanday bekor qiladi?",
            answer = "Xodim mehnat shartnomasini o'z tashabbusi bilan bekor qilish haqida ish beruvchini kamida 2 hafta (14 kun) oldin yozma ravishda ogohlantirishi shart. Ogohlantirish muddati tugagandan so'ng xodim ishni to'xtatishga haqli va oxirgi kuni ish beruvchi unga mehnat daftarchasini hamda barcha to'lovlarni to'liq hisob-kitob qilib berishi shart.",
            category = "Mehnat huquqi",
            articleNumber = "Mehnat kodeksi, 160-modda"
        ),
        FAQItem(
            id = "mehnat_2",
            question = "Yillik asosiy mehnat ta'tili muddati eng kamida necha kun?",
            answer = "Yangi Mehnat kodeksiga ko'ra, xodimlarga beriladigan yillik asosiy eng kam mehnat ta'tili muddati 21 kalendar kunidan kam bo'lishi mumkin emas. Ushbu muddat davomida xodimning ish joyi (lavozimi) va o'rtacha ish haqi saqlanadi.",
            category = "Mehnat huquqi",
            articleNumber = "Mehnat kodeksi, 216-modda"
        ),
        FAQItem(
            id = "mulk_1",
            question = "Uyni ijaraga berish shartnomasini soliqda ro'yxatdan o'tkazish shartmi?",
            answer = "Ha, O'zbekiston Respublikasi qonunlariga ko'ra jismoniy shaxslar o'rtasida tuzilgan turar joy ijara shartnomasi soliq organlarida (ijara.soliq.uz davlat portalida) majburiy tartibda onlayn ro'yxatdan o'tkazilishi shart. Buning uchun hech qanday boj undirilmaydi. Ro'yxatdan o'tkazmaslik jarimaga sabab bo'ladi.",
            category = "Ko'chmas mulk",
            articleNumber = "Soliq kodeksi va Ma'muriy javobgarlik to'g'risidagi kodeks"
        ),
        FAQItem(
            id = "mulk_2",
            question = "Uy-joy oldi-sotdi shartnomasini rasmiylashtirishda kim soliq to'laydi?",
            answer = "O'zbekistonda uy-joy oldi-sotdi shartnomasi notarial tasdiqlanishi va Kadastr agentligida davlat ro'yxatidan o'tkazilishi shart. Sotuvchi o'zining shaxsiy uy-joyini sotganda, agar u uyda 36 kalendar oyidan ortiq vaqt davomida yashagan bo'lsa, foyda solig'idan ozod qilinadi. Boshqa hollarda notarius to'lovi va kadastr ro'yxatga olish bojlari undiriladi.",
            category = "Ko'chmas mulk",
            articleNumber = "Fuqarolik kodeksi, Kadastr qonunchiligi"
        ),
        FAQItem(
            id = "biznes_1",
            question = "MChJ ochish uchun hujjat topshirish tartibi qanday?",
            answer = "MChJ (Mas'uliyati cheklangan jamiyat) ochish O'zbekistonda nihoyatda osonlashgan. Uni Yagona interaktiv davlat xizmatlari portali (my.gov.uz) yoki Davlat xizmatlari markaziga shaxsan borib 15-20 daqiqa ichida onlayn ro'yxatdan o'tkazish mumkin. Ariza bilan birga ustav loyihasi va ta'sis qarori kiritiladi yoki davlat standart namunalaridan foydalaniladi.",
            category = "Biznes",
            articleNumber = "Tadbirkorlik faoliyati erkinligining kafolatlari to'g'risidagi qonun"
        ),
        FAQItem(
            id = "biznes_2",
            question = "YaTT (Yakka tartibdagi tadbirkor) xodim yollashi mumkinmi?",
            answer = "Ha, O'zbekiston Respublikasi qonunchiligiga muvofiq, Yakka tartibdagi tadbirkor bir vaqtning o'zida 5 nafargacha xodimni yollab mehnat shartnomasi tuzish asosida faoliyat yuritishi va ularni soliq idorasida hisobga qo'yishi mumkin.",
            category = "Biznes",
            articleNumber = "Vazirlar Mahkamasining qarorlari"
        )
    )
}
