package com.example.data

object LegalTemplates {

    val templates = listOf(
        TemplateItem(
            id = "ijara",
            title = "Turar joy ijara shartnomasi",
            category = "Ko'chmas mulk",
            description = "Turar joyni ijaraga berish va olish bo'yicha standart shartnoma loyihasi",
            fields = listOf(
                TemplateField("owner", "Ijaraga beruvchi (F.I.O.)", "Aliyev Vali"),
                TemplateField("tenant", "Ijaraga oluvchi (F.I.O.)", "Karimov Umar"),
                TemplateField("address", "Turar joy manzili", "Toshkent sh., Chilonzor tumani, 9-mavze, 12-uy"),
                TemplateField("price", "Oylik ijara haqi (so'mda)", "4 000 000"),
                TemplateField("date", "Shartnoma tuzilgan sana", "15.06.2026")
            ),
            generator = { fields ->
                val owner = fields["owner"] ?: "Aliyev Vali"
                val tenant = fields["tenant"] ?: "Karimov Umar"
                val address = fields["address"] ?: "Toshkent sh., Chilonzor"
                val price = fields["price"] ?: "4 000 000"
                val date = fields["date"] ?: "15.06.2026"
                """
                TURAR JOYNI IJARAGA BERISH SHARTNOMASI
                
                Tuzilgan sana: $date                                Toshkent shahri
                
                Bizki, bundan buyon "Ijaraga beruvchi" deb yuritiluvchi - $owner, bir tomondan, va bundan buyon "Ijarachi" deb yuritiluvchi - $tenant, ikkinchi tomondan, ushbu shartnomani quyidagilar haqida tuzdik:
                
                1. SHARTNOMA MAVZUSI
                1.1. Ijaraga beruvchi o'ziga xususiy mulk huquqi asosida tegishli bo'lgan, quyidagi manzilda joylashgan turar joyni Ijarachiga vaqtincha yashash uchun ijaraga beradi:
                Manzil: $address
                
                2. IJARA HAQI VA HISOB-KITOB TARTIBI
                2.1. Tomonlarning kelishuviga ko'ra turar joy uchun oylik ijara haqi miqdori $price (to'rt million) O'zbekiston so'mi etib belgilandi.
                2.2. To'lov har oyning 5-kunidan kechiktirilmagan holda naqd yoki bank kartasiga o'tkazish yo'li bilan to'lanadi.
                
                3. TOMONLARNING HUQUQ VA MAJBURIYATLARI
                3.1. Ijarachi turar joydan faqat yashash maqsadida foydalanishi, kommunal xizmatlar haqini o'z vaqtida to'lashi shart.
                3.2. Ijaraga beruvchi turar joyni yashash uchun yaroqli va barcha sharoitlari mavjud holatda topshirishi shart.
                
                4. NIZOLARINI HAL ETISH
                4.1. Ushbu shartnoma bo'yicha yuzaga keladigan nizolar muzokaralar yo'li bilan, kelishuvga erishilmasa, O'zbekiston Respublikasining amaldagi qonunchiligiga muvofiq sud tartibida hal etiladi.
                
                TOMONLARNING IMZOLARI:
                
                Ijaraga beruvchi: _________________ ($owner)
                
                Ijarachi: _________________ ($tenant)
                """.trimIndent()
            }
        ),
        TemplateItem(
            id = "nikoh",
            title = "Nikoh shartnomasi loyihasi",
            category = "Oila huquqi",
            description = "Nikohlanuvchilar yoki er-xotinning mulkiy huquq va majburiyatlarini belgilovchi shartnoma",
            fields = listOf(
                TemplateField("husband", "Erning ismi-sharifi", "Rahimov Sardor"),
                TemplateField("wife", "Xotinning ismi-sharifi", "Karimova Laylo"),
                TemplateField("notaryCity", "Notarius tasdiqlovchi shahar", "Samarqand shahri"),
                TemplateField("agreement", "Mulk haqida maxsus shart", "Nikoh davomida sotib olingan har qanday ko'chmas mulk rasmiylashtirilgan shaxsning shaxsiy mulki hisoblanadi"),
                TemplateField("date", "Shartnoma tuzilgan sana", "15.06.2026")
            ),
            generator = { fields ->
                val husband = fields["husband"] ?: "Rahimov Sardor"
                val wife = fields["wife"] ?: "Karimova Laylo"
                val notaryCity = fields["notaryCity"] ?: "Samarqand"
                val agreement = fields["agreement"] ?: "Nikoh davomida barcha mulklar xususiy mulk bo'ladi"
                val date = fields["date"] ?: "15.06.2026"
                """
                NIKOH SHARTNOMASI (LOYIHA)
                
                Tuzilgan sana: $date                                $notaryCity
                
                Bizki, bundan buyon "Er" deb yuritiluvchi fuqaro - $husband, va bundan buyon "Xotin" deb yuritiluvchi fuqaro - $wife, quyidagilar haqida ushbu ushbu shartnomani tuzdik:
                
                1. UMUMIY QOIDALAR
                1.1. Er-xotin ushbu shartnoma bilan nikohda bo'lgan davrlarida va u bekor qilingan taqdirda o'zlarining mulkiy huquq va majburiyatlarini belgilaydilar.
                
                2. MULKNING HUQUQIY REJIMY
                2.1. Tomonlar kelishuviga ko'ra mulkiy rejim o'zgartiriladi va quyidagicha belgilanadi:
                $agreement.
                2.2. Nikohdan oldin har bir tomon nomiga olingan mulklar ularning shaxsiy xususiy mulki hisoblanadi va bo'linishga kirmaydi.
                
                3. NOTARIAL TASDIQLASH
                3.1. Ushbu shartnoma O'zbekiston Respublikasi Oila Kodeksining 31-moddasiga asosan tuzildi hamda notarial tasdiqlangan paytdan boshlab qonuniy kuchga kiradi.
                
                TOMONLARNING IMZOLARI:
                
                Er: _________________ ($husband)
                
                Xotin: _________________ ($wife)
                """.trimIndent()
            }
        ),
        TemplateItem(
            id = "yuridik_xizmat",
            title = "Yuridik xizmat ko'rsatish shartnomasi",
            category = "Biznes",
            description = "Yuridik maslahat va vakillik xizmatlarini ko'rsatish bo'yicha ikki tomonlama shartnoma",
            fields = listOf(
                TemplateField("client", "Buyurtmachi kompaniya/shaxs", "Smart Tech LLC"),
                TemplateField("lawyer", "Yurist / Advokat", "Diyorbek Nematov"),
                TemplateField("scope", "Xizmatlarning aniq sohasi", "Tadbirkorlik faoliyatidagi barcha shartnomalarni huquqiy ekspertizadan o'tkazish"),
                TemplateField("fee", "Xizmat xaqi summasi (so'mda/oyiga)", "5 000 000"),
                TemplateField("date", "Shartnoma tuzilgan sana", "15.06.2026")
            ),
            generator = { fields ->
                val client = fields["client"] ?: "Smart Tech LLC"
                val lawyer = fields["lawyer"] ?: "Diyorbek Nematov"
                val scope = fields["scope"] ?: "Tadbirkorlik faoliyati maslahatlari"
                val fee = fields["fee"] ?: "5 000 000"
                val date = fields["date"] ?: "15.06.2026"
                """
                YURIDIK XIZMAT KO'RSATISH SHARTNOMASI
                
                Tuzilgan sana: $date                                Toshkent shahri
                
                Bundan buyon "Buyurtmachi" deb yuritiluvchi - $client, yuridik shaxs nomidan rahbar bir tomondan, va bundan buyon "Ijrochi" deb yuritiluvchi professional yurist/advokat - $lawyer, ikkinchi tomondan, ushbu shartnomani quyidagilar haqida tuzdik:
                
                1. SHARTNOMA MAVZUSI
                1.1. Buyurtmachi topshiriq beradi, Ijrochi esa quyidagi yuridik xizmatlarni o'z zimmasiga oladi:
                $scope.
                
                2. TOMONLARNING HUQUQ VA MAJBURIYATLARI
                2.1. Ijrochi xizmatlarni professional darajada, sifatli va o'z vaqtida O'zbekiston Respublikasi qonunchiligiga muvofiq bajarishi shart.
                2.2. Buyurtmachi ijro etilgan xizmatlar uchun o'z vaqtida haq to'lashi va zarur ma'lumotlarni taqdim etishi shart.
                
                3. TO'LOV MIKDORI VA SHARTLARI
                3.1. Ushbu shartnomaga muvofiq, ko'rsatilgan professional yuridik xizmatlar uchun oylik to'lov $fee so'm miqdorida belgilanadi.
                
                4. MAXFIYLIK QOIDALARI
                4.1. Ijrochi faoliyati davomida olingan barcha tijorat va shaxsiy sirlarni maxfiy saqlashga kafolat beradi.
                
                TOMONLARNING IMZOLARI:
                
                Buyurtmachi: _________________ ($client)
                
                Yurist (Ijrochi): _________________ ($lawyer)
                """.trimIndent()
            }
        )
    )
}

data class TemplateItem(
    val id: String,
    val title: String,
    val category: String,
    val description: String,
    val fields: List<TemplateField>,
    val generator: (Map<String, String>) -> String
)

data class TemplateField(
    val key: String,
    val label: String,
    val placeholder: String
)
