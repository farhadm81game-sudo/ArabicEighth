
package com.farhad.arabiceighth

data class ArabicWord(
    val arabic: String,
    val meaning: String,
    val note: String = ""
)

data class ArabicLessonVocabulary(
    val lesson: Int,
    val title: String,
    val words: List<ArabicWord>
)

object VocabularyData {

    val lessons = listOf(

        // درس اول
        ArabicLessonVocabulary(1, "السؤال الأول", listOf(
            ArabicWord("بَسيط", "ساده"),
            ArabicWord("اَلثّامِن", "هشتم"),
            ArabicWord("حافِلَة", "اتوبوس"),
            ArabicWord("طَبّاخ", "آشپز"),
            ArabicWord("طَبَختُ", "پختم"),
            ArabicWord("كُرَةُ الْقَدَم", "فوتبال"),
            ArabicWord("مُراجَعَة", "دوره کردن"),
            ArabicWord("مُمَرِّض", "پرستار"),
            ArabicWord("مَوقِف", "ایستگاه"),
            ArabicWord("مُوَظَّف", "کارمند"),
            ArabicWord("نَجَحَ", "موفق شد"),
            ArabicWord("نُصوص", "متن‌ها", "مفرد: نَصّ"),
            ArabicWord("حَلْواني", "شیرینی‌فروش"),
            ArabicWord("رُزّ", "برنج"),
            ArabicWord("رَسائِل", "نامه‌ها", "مفرد: رِسالَة"),
            ArabicWord("زُمَلاء", "همکلاسی‌ها", "مفرد: زَميل"),
            ArabicWord("سَنَة دِراسِيَّة", "سال تحصیلی"),
            ArabicWord("شُرطي", "مأمور پلیس")
        )),

        // درس دوم
        ArabicLessonVocabulary(2, "السؤال الثاني", listOf(
            ArabicWord("أَسعار", "قیمت‌ها", "مفرد: سِعر یا قیمَة"),
            ArabicWord("فارِغ", "خالی"),
            ArabicWord("إيجار", "کرایه، اجاره"),
            ArabicWord("قَدَرَ", "توانست"),
            ArabicWord("بِطاقَةُ الْهُوِيَّة", "کارت شناسایی"),
            ArabicWord("كَأَنَّ", "گویا، انگار"),
            ArabicWord("تَخفيض", "تخفیف"),
            ArabicWord("كَتَمَ", "پنهان کرد"),
            ArabicWord("تَعَلُّم", "یاد گرفتن"),
            ArabicWord("كُلّ", "همه، هر"),
            ArabicWord("جَعَلَ", "قرار داد"),
            ArabicWord("لا بَأْسَ", "اشکالی ندارد"),
            ArabicWord("حَدّاد", "آهنگر"),
            ArabicWord("مُبين", "آشکار، آشکارکننده"),
            ArabicWord("حَسَناً", "بسیار خوب"),
            ArabicWord("مُحَدَّد", "مشخص"),
            ArabicWord("حَيّاكَ الله", "زنده باشی"),
            ArabicWord("مِصعَد", "آسانسور"),
            ArabicWord("اَلْخامِس", "پنجم"),
            ArabicWord("مُنَظَّمَة", "سازمان"),
            ArabicWord("خَبّاز", "نانوا"),
            ArabicWord("مَمزوج", "آمیخته"),
            ArabicWord("ذاتُ ثَلاثَةِ أَسِرَّة", "دارای سه تخت"),
            ArabicWord("مِن قِبَل", "از طرف"),
            ArabicWord("ساعَدَكَ الله", "خسته نباشی"),
            ArabicWord("طابِق", "طبقه", "جمع: طَوابِق"),
            ArabicWord("طَعام", "غذا", "جمع: أَطْعِمَة"),
            ArabicWord("نُريدُ", "می‌خواهیم"),
            ArabicWord("نُصوص", "متن‌ها", "مفرد: نَصّ"),
            ArabicWord("عالَم", "جهان"),
            ArabicWord("عالَميّ", "جهانی، بین‌المللی"),
            ArabicWord("عِندَكُم", "دارید، نزد شما"),
            ArabicWord("يُمكِنُ", "ممکن است")
        )),

        // درس سوم
        ArabicLessonVocabulary(3, "السؤال الثالث", listOf(
            ArabicWord("آخَرين", "دیگران"),
            ArabicWord("صارَ", "شد", "سوفَ أَصيرُ: خواهم شد"),
            ArabicWord("أَحَبَّ", "دوست داشت", "أُحِبُّ: دوست دارم"),
            ArabicWord("طِبُّ الْعُيون", "چشم‌پزشکی"),
            ArabicWord("عَمّ", "عمو"),
            ArabicWord("أُريدُ أَنْ أَذهَبَ", "می‌خواهم که بروم"),
            ArabicWord("عَن", "درباره، از"),
            ArabicWord("عَين", "چشم، چشمه", "جمع: عُيون"),
            ArabicWord("أَصحابُ الْمِهَن", "صاحبان شغل‌ها"),
            ArabicWord("فَحَصَ", "معاینه کرد"),
            ArabicWord("أَنصَحُكَ أَنْ تَذهَبَ", "تو را نصیحت می‌کنم که بروی"),
            ArabicWord("قاطِع", "بُرنده"),
            ArabicWord("بِلاد", "کشورها، شهرها", "مفرد: بَلَد"),
            ArabicWord("لا أَدري", "نمی‌دانم"),
            ArabicWord("بَيع", "فروش"),
            ArabicWord("مَتى", "چه وقت"),
            ArabicWord("تَقَدُّم", "پیشرفت"),
            ArabicWord("مَرضى", "بیماران", "مفرد: مَريض"),
            ArabicWord("تَهيِئَة", "تهیه"),
            ArabicWord("مَرَّة", "دفعه"),
            ArabicWord("خال", "دایی"),
            ArabicWord("مُستَقبَل", "آینده"),
            ArabicWord("خُبز", "نان"),
            ArabicWord("مِهنَة", "شغل", "جمع: مِهَن"),
            ArabicWord("رِياضَة", "ورزش"),
            ArabicWord("نَصِلُ", "می‌رسیم", "وَصَلَ: رسید"),
            ArabicWord("سَيّارَةُ الْأُجرَة", "تاکسی")
        )),

        // درس چهارم
        ArabicLessonVocabulary(4, "السؤال الرابع", listOf(
            ArabicWord("اِبنُ آدَم", "آدمیزاد، فرزند آدم"),
            ArabicWord("أَميشُ", "پیاده می‌روم، راه می‌روم"),
            ArabicWord("غَرِقَ | يَغرَقُ", "غرق شد | غرق می‌شود"),
            ArabicWord("غَضَب", "خشم"),
            ArabicWord("إِنَّما", "فقط"),
            ArabicWord("فَرَس", "اسب"),
            ArabicWord("جَدَل", "جرّ و بحث"),
            ArabicWord("فِضَّة", "نقره"),
            ArabicWord("خَطايا", "گناهان، خطاها", "مفرد: خَطيئَة"),
            ArabicWord("فِعل", "کار، انجام دادن"),
            ArabicWord("شاهَدَ | يُشاهِدُ", "دید | می‌بیند"),
            ArabicWord("قادِم", "آینده"),
            ArabicWord("شَعب", "ملت"),
            ArabicWord("قَصد", "منظور"),
            ArabicWord("شَكَرَ | يَشكُرُ", "تشکر کرد | تشکر می‌کند"),
            ArabicWord("قَول", "گفتار"),
            ArabicWord("صَدَقَ | يَصدُقُ", "راست گفت | راست می‌گوید"),
            ArabicWord("كَذَبَ | يَكذِبُ", "دروغ گفت | دروغ می‌گوید"),
            ArabicWord("ضِيافَة", "مهمانی"),
            ArabicWord("كَذلِكَ", "همچنین"),
            ArabicWord("طوبى لِـ", "خوشا به حال"),
            ArabicWord("مُحِبّون", "دوستداران"),
            ArabicWord("طَيِّب", "خوب"),
            ArabicWord("مُختَبَر", "آزمایشگاه"),
            ArabicWord("نَفس", "خود"),
            ArabicWord("مِضياف", "مهمان‌دوست"),
            ArabicWord("نَفَعَ | يَنفَعُ", "سود رساند | سود می‌رساند"),
            ArabicWord("عاشَ | يَعيشُ", "زندگی کرد | زندگی می‌کند")
        )),

        // درس پنجم
        ArabicLessonVocabulary(5, "السؤال الخامس", listOf(
            ArabicWord("أَبصار", "دیدگان", "مفرد: بَصَر"),
            ArabicWord("جِئتُم", "آمدید"),
            ArabicWord("أَتى | يَأتي", "آمد | می‌آید"),
            ArabicWord("جِئنا", "آمدیم"),
            ArabicWord("جَولَة", "گردش"),
            ArabicWord("إِحدى", "یکی از"),
            ArabicWord("حَبيب", "دوست", "جمع: أَحِبَّة و أَحِبّاء"),
            ArabicWord("أَعلَم", "داناتر، داناترین"),
            ArabicWord("حُرّ", "آزاد", "جمع: أَحرار"),
            ArabicWord("أَنفُسُهُم", "به خودشان", "مفرد: نَفس"),
            ArabicWord("حَرَسَ | يَحرُسُ", "نگهداری کرد | نگهداری می‌کند"),
            ArabicWord("خَزائِن", "گنجینه‌ها", "مفرد: خِزانَة"),
            ArabicWord("دَمع", "اشک", "جمع: دُموع"),
            ArabicWord("بِالتَّأكيد", "البته"),
            ArabicWord("ساحَة", "حیاط، میدان"),
            ArabicWord("بَعدَ ما", "پس از اینکه"),
            ArabicWord("شَرِبَ | يَشرَبُ", "نوشید | می‌نوشد"),
            ArabicWord("بَقِيَ", "ماند"),
            ArabicWord("عُصفور", "گنجشک", "جمع: عَصافير"),
            ArabicWord("بِكُلِّ سُرور", "با کمال میل"),
            ArabicWord("مِصباح", "چراغ", "جمع: مَصابيح"),
            ArabicWord("صَريفُ النُّقود", "تبدیل پول"),
            ArabicWord("مَكتوب", "نوشته‌شده"),
            ArabicWord("اَلثّالِث | اَلثّالِثَة", "سوم، سومین"),
            ArabicWord("مُهِمَّة إِدارِيَّة", "مأموریت اداری"),
            ArabicWord("جار", "همسایه", "جمع: جيران")
        )),

        // درس ششم
        ArabicLessonVocabulary(6, "السؤال السادس", listOf(
            ArabicWord("قافِلَة", "کاروان"),
            ArabicWord("أَربَعاً وَثَلاثين", "سی و چهار"),
            ArabicWord("كُرَةُ الْمِنضَدَة", "تنیس روی میز"),
            ArabicWord("أَربَعونَ | أَربَعينَ", "چهل"),
            ArabicWord("أَمَرَ | يَأمُرُ", "دستور داد | دستور می‌دهد"),
            ArabicWord("لِـ", "دارد، برای"),
            ArabicWord("اَلأُولى", "یکم، نخستین", "مؤنث: اَلأَوَّل"),
            ArabicWord("لا", "حرف نفی مضارع"),
            ArabicWord("حُبوب مُسَكِّنَة", "قرص‌های مسکن"),
            ArabicWord("ما بِكَ", "تو را چه می‌شود؟"),
            ArabicWord("خاتَم", "انگشتر"),
            ArabicWord("مَرَضُ السُّكَّر", "بیماری قند"),
            ArabicWord("سافَرَ | يُسافِرُ", "سفر کرد | سفر می‌کند"),
            ArabicWord("مَساء", "شب، بعد از ظهر"),
            ArabicWord("سَفرَة", "سفر، گردش"),
            ArabicWord("مُستَوصَف", "درمانگاه", "جمع: مُستَوصَفات"),
            ArabicWord("شَراب", "شربت، نوشیدنی"),
            ArabicWord("مَعاً", "با هم"),
            ArabicWord("صُداع", "سردرد"),
            ArabicWord("وَصفَة", "نسخه"),
            ArabicWord("ضَغطُ الدَّم", "فشار خون"),
            ArabicWord("طائِرَة", "هواپیما"),
            ArabicWord("تَخفى", "پنهان می‌ماند")
        )),

        // درس هفتم
        ArabicLessonVocabulary(7, "السؤال السابع", listOf(
            ArabicWord("آباء", "پدران", "مفرد: أَب"),
            ArabicWord("ضَحِكَ | يَضحَكُ", "خندید | می‌خندد"),
            ArabicWord("إِضاعَة", "تلف کردن"),
            ArabicWord("طائِر", "پرنده"),
            ArabicWord("أَلا", "هان، آگاه باش"),
            ArabicWord("عِندَما", "وقتی که"),
            ArabicWord("غابَة", "جنگل"),
            ArabicWord("جَلَبَ | يَجلِبُ", "آورد | می‌آورد"),
            ArabicWord("غِزلان", "آهوها", "مفرد: غَزال"),
            ArabicWord("حَطَب", "هیزم"),
            ArabicWord("فَرَح", "شادی"),
            ArabicWord("حَمامَة", "کبوتر"),
            ArabicWord("فَرخ", "جوجه", "جمع: فِراخ"),
            ArabicWord("حَوائِج", "نیازها", "مفرد: حاجَة"),
            ArabicWord("كَما", "همان‌طور که"),
            ArabicWord("ذِئاب", "گرگ‌ها", "مفرد: ذِئب"),
            ArabicWord("مُستَشفَى", "بیمارستان", "جمع: مُستَشفَيات"),
            ArabicWord("اَلرّابِع | اَلرّابِعَة", "چهارم"),
            ArabicWord("نَصر", "یاری"),
            ArabicWord("رَحِمَ اللهُ والِدَيكَ", "خدا پدر و مادرت را بیامرزد"),
            ArabicWord("هَجَمَ | يَهجُمُ", "حمله کرد | حمله می‌کند"),
            ArabicWord("صارَت عَلَيكُم زَحمَة", "برای شما زحمت شد"),
            ArabicWord("يَئِسَ | يَيأَسُ", "ناامید شد | ناامید می‌شود"),
            ArabicWord("صَيدَلِيَّة", "داروخانه")
        )),

        // درس هشتم
        ArabicLessonVocabulary(8, "السؤال الثامن", listOf(
            ArabicWord("أَقْرِباء", "خویشاوندان", "مفرد: قَريب"),
            ArabicWord("عُشّ", "لانه"),
            ArabicWord("قَمح", "گندم"),
            ArabicWord("تَسأَلُ فِراخَها", "از جوجه‌هایش می‌پرسد"),
            ArabicWord("كَوكَب", "ستاره"),
            ArabicWord("حَدَثَ | يَحدُثُ", "اتفاق افتاد | اتفاق می‌افتد"),
            ArabicWord("مائِدَة", "سفره غذا"),
            ArabicWord("حَضَرَ | يَحضُرُ", "حاضر شد | حاضر می‌شود"),
            ArabicWord("نَهار", "روز، روزهنگام"),
            ArabicWord("خَوف", "ترس، ترسیدن"),
            ArabicWord("يَعتَمِدُ", "اعتماد می‌کند، تکیه می‌کند"),
            ArabicWord("ساجِد", "سجده‌کننده"),
            ArabicWord("اَلاِعتِمادُ عَلَى النَّفس", "تکیه به خود"),
            ArabicWord("عِزَّة", "ارجمندی")
        )),

        // درس نهم
        ArabicLessonVocabulary(9, "السؤال التاسع", listOf(
            ArabicWord("أَزهار", "شکوفه‌ها، گل‌ها", "مفرد: زَهر یا زَهرَة"),
            ArabicWord("عَشاء", "شام"),
            ArabicWord("غَداء", "ناهار"),
            ArabicWord("غَفَرَ | يَغفِرُ", "آمرزید | می‌آمرزد"),
            ArabicWord("أَسنان", "دندان‌ها", "مفرد: سِنّ"),
            ArabicWord("فُرشاة", "مسواک"),
            ArabicWord("اَلَّذينَ", "کسانی که"),
            ArabicWord("فِضّيّ", "نقره‌ای"),
            ArabicWord("أَولياء", "یاران", "مفرد: وَلِيّ"),
            ArabicWord("فَطور", "صبحانه"),
            ArabicWord("بِماذا", "با چه چیزی"),
            ArabicWord("مُحافَظَة", "استان"),
            ArabicWord("حُسنى", "نیکوتر، نیکو"),
            ArabicWord("الأَسماءُ الحُسنى", "نام‌های نیکو"),
            ArabicWord("مَسموح", "مجاز", "متضاد: مَمنوع"),
            ArabicWord("ذَنب", "گناه", "جمع: ذُنوب"),
            ArabicWord("اَلسّابِع | اَلسّابِعَة", "هفتم"),
            ArabicWord("مَطعَم", "غذاخوری، رستوران", "جمع: مَطاعِم"),
            ArabicWord("اَلسّادِس | اَلسّادِسَة", "ششم"),
            ArabicWord("مَعجونُ أَسنان", "خمیر دندان"),
            ArabicWord("مَلعَب", "زمین بازی، ورزشگاه", "جمع: مَلاعِب"),
            ArabicWord("شاي", "چای"),
            ArabicWord("مِنشَفَة", "حوله"),
            ArabicWord("شَلّال", "آبشار", "جمع: شَلّالات")
        )),

        // درس دهم
        ArabicLessonVocabulary(10, "السؤال العاشر", listOf(
            ArabicWord("اَلتّاسِع | اَلتّاسِعَة", "نهم"),
            ArabicWord("اَلْحاديَةَ عَشرَة", "یازدهم"),
            ArabicWord("اَلعاشِر | اَلعاشِرَة", "دهم"),
            ArabicWord("اَلثّانِيَةَ عَشرَة", "دوازدهم"),
            ArabicWord("تَمر", "خرما")
        ))
    )

    fun getLesson(lessonNumber: Int): ArabicLessonVocabulary? {
        return lessons.find { it.lesson == lessonNumber }
    }

    fun getAllWords(): List<ArabicWord> {
        return lessons.flatMap { it.words }
    }

    fun search(query: String): List<ArabicWord> {
        val normalized = query.trim()
        if (normalized.isEmpty()) return emptyList()

        return getAllWords().filter {
            it.arabic.contains(normalized, ignoreCase = true) ||
            it.meaning.contains(normalized, ignoreCase = true)
        }
    }
}

