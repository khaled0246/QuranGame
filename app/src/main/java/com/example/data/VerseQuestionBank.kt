package com.example.data

enum class QuestionCategory(val arabicLabel: String) {
    COMPLETE_AYAH("أكمل الآية"),
    WHICH_SURAH("في أي سورة وردت؟"),
    SURAH_INFO("معلومات السور"),
    SURAH_ORDER("ترتيب المصحف"),
    OPENING_WORDS("مفتتح السورة"),
    MEANINGS_THEMES("معاني ومقاصد")
}

data class CuratedQuestionSeed(
    val id: String,
    val levelGroup: Int, // 1..12
    val category: QuestionCategory,
    val prompt: String,
    val verseSnippet: String?,
    val correctOption: String,
    val distractors: List<String>,
    val hint: String,
    val reference: String
)

object VerseQuestionBank {

    val curatedQuestions: List<CuratedQuestionSeed> = listOf(
        // ==================== المستوى 1: قصار السور (93..114) ====================
        CuratedQuestionSeed(
            id = "c1_1", levelGroup = 1, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة العصر:",
            verseSnippet = "وَالْعَصْرِ ۝ إِنَّ الْإِنسَانَ لَفِي خُسْرٍ ۝ إِلَّا الَّذِينَ آمَنُوا وَعَمِلُوا الصَّالِحَاتِ وَتَوَاصَوْا بِالْحَقِّ ...",
            correctOption = "وَتَوَاصَوْا بِالصَّبْرِ",
            distractors = listOf("وَتَوَاصَوْا بِالْمَرْحَمَةِ", "وَبَشِّرِ الصَّابِرِينَ", "وَتَوَكَّلُوا عَلَى اللَّهِ"),
            hint = "تختتم السورة بالتواصي بفضيلة الصبر",
            reference = "سورة العصر: الآية 3"
        ),
        CuratedQuestionSeed(
            id = "c1_2", levelGroup = 1, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "فَصَلِّ لِرَبِّكَ وَانْحَرْ",
            correctOption = "الكوثر",
            distractors = listOf("الماعون", "قريش", "النصر"),
            hint = "هي أقصر سورة في القرآن الكريم",
            reference = "سورة الكوثر: الآية 2"
        ),
        CuratedQuestionSeed(
            id = "c1_3", levelGroup = 1, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الشرح:",
            verseSnippet = "فَإِنَّ مَعَ الْعُسْرِ يُسْرًا ۝ ...",
            correctOption = "إِنَّ مَعَ الْعُسْرِ يُسْرًا",
            distractors = listOf("لَا يُكَلِّفُ اللَّهُ نَفْسًا", "وَرَفَعْنَا لَكَ ذِكْرَكَ", "فَإِذَا فَرَغْتَ فَانصَبْ"),
            hint = "تكررت البشارة باليسر مرتين متتاليتين",
            reference = "سورة الشرح: الآية 6"
        ),
        CuratedQuestionSeed(
            id = "c1_4", levelGroup = 1, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "لَقَدْ خَلَقْنَا الْإِنسَانَ فِي أَحْسَنِ تَقْوِيمٍ",
            correctOption = "التين",
            distractors = listOf("العلق", "البلد", "الشمس"),
            hint = "أقسم الله فيها بالتين والزيتون وطور سينين",
            reference = "سورة التين: الآية 4"
        ),
        CuratedQuestionSeed(
            id = "c1_5", levelGroup = 1, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الإخلاص:",
            verseSnippet = "قُلْ هُوَ اللَّهُ أَحَدٌ ۝ اللَّهُ الصَّمَدُ ۝ لَمْ يَلِدْ وَلَمْ يُولَدْ ۝ ...",
            correctOption = "وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ",
            distractors = listOf("وَهُوَ السَّمِيعُ الْعَلِيمُ", "لَيْسَ كَمِثْلِهِ شَيْءٌ", "وَهُوَ عَلَىٰ كُلِّ شَيْءٍ قَدِيرٌ"),
            hint = "الآية الرابعة والأخيرة من السورة التي تعدل ثلث القرآن",
            reference = "سورة الإخلاص: الآية 4"
        ),
        CuratedQuestionSeed(
            id = "c1_6", levelGroup = 1, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "فَمَن يَعْمَلْ مِثْقَالَ ذَرَّةٍ خَيْرًا يَرَهُ",
            correctOption = "الزلزلة",
            distractors = listOf("القارعة", "العاديات", "التكاثر"),
            hint = "تتحدث عن زلزلة الأرض وإخراج أثقالها",
            reference = "سورة الزلزلة: الآية 7"
        ),
        CuratedQuestionSeed(
            id = "c1_7", levelGroup = 1, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة القدر:",
            verseSnippet = "لَيْلَةُ الْقَدْرِ خَيْرٌ مِّنْ ...",
            correctOption = "أَلْفِ شَهْرٍ",
            distractors = listOf("أَلْفِ سَنَةٍ", "مِائَةِ شَهْرٍ", "أَلْفِ لَيْلَةٍ"),
            hint = "تُضاعف فيها الأعمال الصالحة بما يفوق ثلاثاً وثمانين سنة",
            reference = "سورة القدر: الآية 3"
        ),
        CuratedQuestionSeed(
            id = "c1_8", levelGroup = 1, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "أَلَا يَعْلَمُ مَنْ خَلَقَ... لا، بل: فَأَمَّا الْيَتِيمَ فَلَا تَقْهَرْ",
            correctOption = "الضحى",
            distractors = listOf("الماعون", "الليل", "البلد"),
            hint = "نزلت تسليةً للنبي ﷺ وفيها وصايا لليتيم والسائل",
            reference = "سورة الضحى: الآية 9"
        ),
        CuratedQuestionSeed(
            id = "c1_9", levelGroup = 1, category = QuestionCategory.MEANINGS_THEMES,
            prompt = "ما هي السورة التي تعدل قراءتها ثلث القرآن الكريم؟",
            verseSnippet = null,
            correctOption = "سورة الإخلاص",
            distractors = listOf("سورة الكافرون", "سورة الفلق", "سورة النصر"),
            hint = "سورة قصيرة مكية من أربع آيات في التوحيد الخالص",
            reference = "الحديث النبوي الشريف عن سورة الإخلاص"
        ),
        CuratedQuestionSeed(
            id = "c1_10", levelGroup = 1, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "فَلْيَعْبُدُوا رَبَّ هَٰذَا الْبَيْتِ ۝ الَّذِي أَطْعَمَهُم مِّن جُوعٍ وَآمَنَهُم مِّنْ خَوْفٍ",
            correctOption = "قريش",
            distractors = listOf("الفيل", "الهمزة", "الكافرون"),
            hint = "تُذكر فيها رحلة الشتاء والصيف",
            reference = "سورة قريش: الآيتان 3-4"
        ),
        CuratedQuestionSeed(
            id = "c1_11", levelGroup = 1, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل أول آية نزلت من القرآن الكريم في سورة العلق:",
            verseSnippet = "اقْرَأْ بِاسْمِ رَبِّكَ الَّذِي خَلَقَ ۝ خَلَقَ الْإِنسَانَ ...",
            correctOption = "مِنْ عَلَقٍ",
            distractors = listOf("مِن طِينٍ", "مِن نُّطْفَةٍ", "مِن صَلْصَالٍ"),
            hint = "سُمّيت السورة بهذه الكلمة الكريمة",
            reference = "سورة العلق: الآية 2"
        ),
        CuratedQuestionSeed(
            id = "c1_12", levelGroup = 1, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "تَنَزَّلُ الْمَلَائِكَةُ وَالرُّوحُ فِيهَا بِإِذْنِ رَبِّهِم مِّن كُلِّ أَمْرٍ",
            correctOption = "القدر",
            distractors = listOf("الدخان", "البينة", "العلق"),
            hint = "تتحدث عن الليلة المباركة في شهر رمضان",
            reference = "سورة القدر: الآية 4"
        ),

        // ==================== المستوى 2: أوائل جزء عمّ (78..92) ====================
        CuratedQuestionSeed(
            id = "c2_1", levelGroup = 2, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "قَدْ أَفْلَحَ مَن زَكَّاهَا ۝ وَقَدْ خَابَ مَن دَسَّاهَا",
            correctOption = "الشمس",
            distractors = listOf("الليل", "الأعلى", "البلد"),
            hint = "بدأت بقسم الله بالشمس وضحاها والقمر إذا تلاها",
            reference = "سورة الشمس: الآيتان 9-10"
        ),
        CuratedQuestionSeed(
            id = "c2_2", levelGroup = 2, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الفجر:",
            verseSnippet = "يَا أَيَّتُهَا النَّفْسُ الْمُطْمَئِنَّةُ ۝ ارْجِعِي إِلَىٰ رَبِّكِ ...",
            correctOption = "رَاضِيَةً مَّرْضِيَّةً",
            distractors = listOf("آيِبَةً تَائِبَةً", "حَامِدَةً شَاكِرَةً", "سَالِمَةً غَانِمَةً"),
            hint = "الآية الثامنة والعشرون من سورة الفجر",
            reference = "سورة الفجر: الآيتان 27-28"
        ),
        CuratedQuestionSeed(
            id = "c2_3", levelGroup = 2, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "قَدْ أَفْلَحَ مَن تَزَكَّىٰ ۝ وَذَكَرَ اسْمَ رَبِّهِ فَصَلَّىٰ",
            correctOption = "الأعلى",
            distractors = listOf("الغاشية", "الشمس", "الطارق"),
            hint = "تبدأ بالأمر بتسبيح اسم الرب الأعلى",
            reference = "سورة الأعلى: الآيتان 14-15"
        ),
        CuratedQuestionSeed(
            id = "c2_4", levelGroup = 2, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "يَوْمَ يَفِرُّ الْمَرْءُ مِنْ أَخِيهِ ۝ وَأُمِّهِ وَأَبِيهِ",
            correctOption = "عبس",
            distractors = listOf("التكوير", "الانفطار", "النازعات"),
            hint = "في آخرها: وجوه يومئذ مسفرة ضاحكة مستبشرة",
            reference = "سورة عبس: الآيتان 34-35"
        ),
        CuratedQuestionSeed(
            id = "c2_5", levelGroup = 2, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الانفطار:",
            verseSnippet = "يَا أَيُّهَا الْإِنسَانُ مَا غَرَّكَ بِرَبِّكَ ...",
            correctOption = "الْكَرِيمِ",
            distractors = listOf("الرَّحِيمِ", "الْعَظِيمِ", "الْحَكِيمِ"),
            hint = "وصف الله تعالى في هذا النداء بالكرم",
            reference = "سورة الانفطار: الآية 6"
        ),
        CuratedQuestionSeed(
            id = "c2_6", levelGroup = 2, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "خِتَامُهُ مِسْكٌ ۚ وَفِي ذَٰلِكَ فَلْيَتَنَافَسِ الْمُتَنَافِسُونَ",
            correctOption = "المطففين",
            distractors = listOf("الانشقاق", "البروج", "النبأ"),
            hint = "تبدأ بالويل للمطففين في المكيال والميزان",
            reference = "سورة المطففين: الآية 26"
        ),
        CuratedQuestionSeed(
            id = "c2_7", levelGroup = 2, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت قصة أصحاب الأخدود؟",
            verseSnippet = "قُتِلَ أَصْحَابُ الْأُخْدُودِ ۝ النَّارِ ذَاتِ الْوَقُودِ",
            correctOption = "البروج",
            distractors = listOf("الطارق", "الفجر", "البلد"),
            hint = "تبدأ بالسماء ذات البروج وتختم باللوح المحفوظ",
            reference = "سورة البروج: الآيتان 4-5"
        ),
        CuratedQuestionSeed(
            id = "c2_8", levelGroup = 2, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الغاشية:",
            verseSnippet = "أَفَلَا يَنظُرُونَ إِلَى الْإِبِلِ كَيْفَ خُلِقَتْ ۝ وَإِلَى السَّمَاءِ كَيْفَ ...",
            correctOption = "رُفِعَتْ",
            distractors = listOf("بُنِيَتْ", "سُطِحَتْ", "نُصِبَتْ"),
            hint = "أول الآيات الأربع عن الإبل والسماء والجبال والأرض",
            reference = "سورة الغاشية: الآيتان 17-18"
        ),
        CuratedQuestionSeed(
            id = "c2_9", levelGroup = 2, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَأَمَّا مَنْ خَافَ مَقَامَ رَبِّهِ وَنَهَى النَّفْسَ عَنِ الْهَوَىٰ ۝ فَإِنَّ الْجَنَّةَ هِيَ الْمَأْوَىٰ",
            correctOption = "النازعات",
            distractors = listOf("النبأ", "عبس", "الانشقاق"),
            hint = "ثاني سورة في جزء عمّ",
            reference = "سورة النازعات: الآيتان 40-41"
        ),
        CuratedQuestionSeed(
            id = "c2_10", levelGroup = 2, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة البلد:",
            verseSnippet = "لَقَدْ خَلَقْنَا الْإِنسَانَ فِي ...",
            correctOption = "كَبَدٍ",
            distractors = listOf("تَعَبٍ", "نَصَبٍ", "كَدْحٍ"),
            hint = "أي في مشقة ومكابدة في الدنيا",
            reference = "سورة البلد: الآية 4"
        ),

        // ==================== المستوى 3: جزء تبارك (67..77) ====================
        CuratedQuestionSeed(
            id = "c3_1", levelGroup = 3, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الملك:",
            verseSnippet = "الَّذِي خَلَقَ الْمَوْتَ وَالْحَيَاةَ لِيَبْلُوَكُمْ أَيُّكُمْ ...",
            correctOption = "أَحْسَنُ عَمَلًا",
            distractors = listOf("أَكْثَرُ عَمَلًا", "أَصْدَقُ قَوْلًا", "أَتْقَى لِلَّهِ"),
            hint = "الآية الثانية في سورة الملك",
            reference = "سورة الملك: الآية 2"
        ),
        CuratedQuestionSeed(
            id = "c3_2", levelGroup = 3, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَإِنَّكَ لَعَلَىٰ خُلُقٍ عَظِيمٍ",
            correctOption = "القلم",
            distractors = listOf("المزمل", "المدثر", "الجن"),
            hint = "بدأت بحرف النون والقلم",
            reference = "سورة القلم: الآية 4"
        ),
        CuratedQuestionSeed(
            id = "c3_3", levelGroup = 3, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة المزمل:",
            verseSnippet = "أَوْ زِدْ عَلَيْهِ وَرَتِّلِ الْقُرْآنَ ...",
            correctOption = "تَرْتِيلًا",
            distractors = listOf("تَجْوِيدًا", "تَدَبُّرًا", "تَنزِيلًا"),
            hint = "الأمر بتجويد القراءة والتمهل فيها",
            reference = "سورة المزمل: الآية 4"
        ),
        CuratedQuestionSeed(
            id = "c3_4", levelGroup = 3, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "فَقُلْتُ اسْتَغْفِرُوا رَبَّكُمْ إِنَّهُ كَانَ غَفَّارًا ۝ يُرْسِلِ السَّمَاءَ عَلَيْكُم مِّدْرَارًا",
            correctOption = "نوح",
            distractors = listOf("الجن", "هود", "الشعراء"),
            hint = "وردت على لسان نبي الله الذي لبث في قومه ألف سنة إلا خمسين عاماً",
            reference = "سورة نوح: الآيتان 10-11"
        ),
        CuratedQuestionSeed(
            id = "c3_5", levelGroup = 3, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَيُطْعِمُونَ الطَّعَامَ عَلَىٰ حُبِّهِ مِسْكِينًا وَيَتِيمًا وَأَسِيرًا",
            correctOption = "الإنسان",
            distractors = listOf("القيامة", "المدثر", "البلد"),
            hint = "السورة المدنية الوحيدة في جزء تبارك",
            reference = "سورة الإنسان: الآية 8"
        ),
        CuratedQuestionSeed(
            id = "c3_6", levelGroup = 3, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة المدثر:",
            verseSnippet = "كُلُّ نَفْسٍ بِمَا كَسَبَتْ ...",
            correctOption = "رَهِينَةٌ",
            distractors = listOf("مَجْزِيَّةٌ", "مَسْؤُولَةٌ", "مُحَاسَبَةٌ"),
            hint = "تليها آية: إلا أصحاب اليمين",
            reference = "سورة المدثر: الآية 38"
        ),
        CuratedQuestionSeed(
            id = "c3_7", levelGroup = 3, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "فَأَمَّا مَنْ أُوتِيَ كِتَابَهُ بِيَمِينِهِ فَيَقُولُ هَاؤُمُ اقْرَءُوا كِتَابِيَهْ",
            correctOption = "الحاقة",
            distractors = listOf("المعارج", "القيامة", "الانشقاق"),
            hint = "السورة التاسعة والستون في المصحف الشريف",
            reference = "سورة الحاقة: الآية 19"
        ),
        CuratedQuestionSeed(
            id = "c3_8", levelGroup = 3, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة تكررت عبارة (وَيْلٌ يَوْمَئِذٍ لِّلْمُكَذِّبِينَ) عشر مرات؟",
            verseSnippet = null,
            correctOption = "المرسلات",
            distractors = listOf("القيامة", "الحاقة", "المطففين"),
            hint = "هي خاتمة الجزء التاسع والعشرين",
            reference = "سورة المرسلات"
        ),
        CuratedQuestionSeed(
            id = "c3_9", levelGroup = 3, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الملك:",
            verseSnippet = "هُوَ الَّذِي جَعَلَ لَكُمُ الْأَرْضَ ذَلُولًا فَامْشُوا فِي مَنَاكِبِهَا وَكُلُوا ...",
            correctOption = "مِن رِّزْقِهِ ۖ وَإِلَيْهِ النُّشُورُ",
            distractors = listOf("مِن طَيِّبَاتِ مَا رَزَقْنَاكُمْ", "وَاشْكُرُوا لَهُ", "مِن فَضْلِهِ لَعَلَّكُمْ تُفْلِحُونَ"),
            hint = "تنتهي بـ: وإليه النشور",
            reference = "سورة الملك: الآية 15"
        ),
        CuratedQuestionSeed(
            id = "c3_10", levelGroup = 3, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَأَنَّ الْمَسَاجِدَ لِلَّهِ فَلَا تَدْعُوا مَعَ اللَّهِ أَحَدًا",
            correctOption = "الجن",
            distractors = listOf("النور", "التوبة", "الحج"),
            hint = "سورة في جزء تبارك تبدأ بـ قل أوحي إلي أنه استمع نفر من الجن",
            reference = "سورة الجن: الآية 18"
        ),

        // ==================== المستوى 4: سور المفصل (49..66) ====================
        CuratedQuestionSeed(
            id = "c4_1", levelGroup = 4, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الحجرات:",
            verseSnippet = "إِنَّ أَكْرَمَكُمْ عِندَ اللَّهِ ...",
            correctOption = "أَتْقَاكُمْ",
            distractors = listOf("أَعْلَمُكُمْ", "أَصْدَقُكُمْ", "أَحْسَنُكُمْ خُلُقًا"),
            hint = "ميزان التفاضل الحقيقي بين الناس عند الله",
            reference = "سورة الحجرات: الآية 13"
        ),
        CuratedQuestionSeed(
            id = "c4_2", levelGroup = 4, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "يَا أَيُّهَا الَّذِينَ آمَنُوا إِن جَاءَكُمْ فَاسِقٌ بِنَبَإٍ فَتَبَيَّنُوا",
            correctOption = "الحجرات",
            distractors = listOf("النور", "الممتحنة", "الأحزاب"),
            hint = "سورة الآداب الاجتماعية والتثبت من الأخبار",
            reference = "سورة الحجرات: الآية 6"
        ),
        CuratedQuestionSeed(
            id = "c4_3", levelGroup = 4, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَمَن يَتَّقِ اللَّهَ يَجْعَل لَّهُ مَخْرَجًا ۝ وَيَرْزُقْهُ مِنْ حَيْثُ لَا يَحْتَسِبُ",
            correctOption = "الطلاق",
            distractors = listOf("التحريم", "التغابن", "المجادلة"),
            hint = "تتحدث عن أحكام العدة والفرج بالتقوى",
            reference = "سورة الطلاق: الآيتان 2-3"
        ),
        CuratedQuestionSeed(
            id = "c4_4", levelGroup = 4, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الحشر:",
            verseSnippet = "لَوْ أَنزَلْنَا هَٰذَا الْقُرْآنَ عَلَىٰ جَبَلٍ لَّرَأَيْتَهُ خَاشِعًا ...",
            correctOption = "مُّتَصَدِّعًا مِّنْ خَشْيَةِ اللَّهِ",
            distractors = listOf("مُنْشَقًّا مِّن عَظَمَةِ اللَّهِ", "سَاجِدًا لِجَلَالِ اللَّهِ", "مُهْتَزًّا مِّن ذِكْرِ اللَّهِ"),
            hint = "الآية الحادية والعشرون من سورة الحشر",
            reference = "سورة الحشر: الآية 21"
        ),
        CuratedQuestionSeed(
            id = "c4_5", levelGroup = 4, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "يَا أَيُّهَا الَّذِينَ آمَنُوا إِذَا نُودِيَ لِلصَّلَاةِ مِن يَوْمِ الْجُمُعَةِ فَاسْعَوْا إِلَىٰ ذِكْرِ اللَّهِ",
            correctOption = "الجمعة",
            distractors = listOf("المنافقون", "الصف", "الحشر"),
            hint = "اسمها مشتق من اليوم المبارك المذكور فيها",
            reference = "سورة الجمعة: الآية 9"
        ),
        CuratedQuestionSeed(
            id = "c4_6", levelGroup = 4, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الصف:",
            verseSnippet = "يَا أَيُّهَا الَّذِينَ آمَنُوا لِمَ تَقُولُونَ مَا ...",
            correctOption = "لَا تَفْعَلُونَ",
            distractors = listOf("لَا تَعْلَمُونَ", "لَا تُطِيقُونَ", "لَا تَسْتَطِيعُونَ"),
            hint = "النهي عن مخالفة القول للعمل",
            reference = "سورة الصف: الآية 2"
        ),
        CuratedQuestionSeed(
            id = "c4_7", levelGroup = 4, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "لَّا يَنْهَاكُمُ اللَّهُ عَنِ الَّذِينَ لَمْ يُقَاتِلُوكُمْ فِي الدِّينِ وَلَمْ يُخْرِجُوكُم مِّن دِيَارِكُمْ أَن تَبَرُّوهُمْ وَتُقْسِطُوا إِلَيْهِمْ",
            correctOption = "الممتحنة",
            distractors = listOf("المجادلة", "الحجرات", "الفتح"),
            hint = "تقرر العدل والبر مع غير المحاربين",
            reference = "سورة الممتحنة: الآية 8"
        ),
        CuratedQuestionSeed(
            id = "c4_8", levelGroup = 4, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَالسَّابِقُونَ السَّابِقُونَ ۝ أُولَٰئِكَ الْمُقَرَّبُونَ",
            correctOption = "الواقعة",
            distractors = listOf("الرحمن", "الحديد", "المطففين"),
            hint = "تُقسّم الناس يوم القيامة إلى ثلاثة أصناف",
            reference = "سورة الواقعة: الآيتان 10-11"
        ),
        CuratedQuestionSeed(
            id = "c4_9", levelGroup = 4, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الرحمن:",
            verseSnippet = "هَلْ جَزَاءُ الْإِحْسَانِ إِلَّا ...",
            correctOption = "الْإِحْسَانُ",
            distractors = listOf("الرِّضْوَانُ", "الْغُفْرَانُ", "الْجِنَانُ"),
            hint = "الآية الستون من سورة الرحمن",
            reference = "سورة الرحمن: الآية 60"
        ),
        CuratedQuestionSeed(
            id = "c4_10", levelGroup = 4, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَلَقَدْ يَسَّرْنَا الْقُرْآنَ لِلذِّكْرِ فَهَلْ مِن مُّدَّكِرٍ",
            correctOption = "القمر",
            distractors = listOf("النجم", "الطور", "الذاريات"),
            hint = "تكررت هذه الآية أربع مرات في السورة التي تبدأ بانشقاق القمر",
            reference = "سورة القمر: الآية 17"
        ),

        // ==================== المستوى 5: النورانية والتسبيح (45..52) & (47..51) ====================
        CuratedQuestionSeed(
            id = "c5_1", levelGroup = 5, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الذاريات:",
            verseSnippet = "وَمَا خَلَقْتُ الْجِنَّ وَالْإِنسَ إِلَّا ...",
            correctOption = "لِيَعْبُدُونِ",
            distractors = listOf("لِيَعْرِفُونِ", "لِيَشْكُرُونِ", "لِيُطِيعُونِ"),
            hint = "تبين الغاية العظمى من خلق الثقلين",
            reference = "سورة الذاريات: الآية 56"
        ),
        CuratedQuestionSeed(
            id = "c5_2", levelGroup = 5, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "مَّا يَلْفِظُ مِن قَوْلٍ إِلَّا لَدَيْهِ رَقِيبٌ عَتِيدٌ",
            correctOption = "ق",
            distractors = listOf("الذاريات", "الحجرات", "الجاثية"),
            hint = "سورة تبدأ بحرف القاف والقرآن المجيد",
            reference = "سورة ق: الآية 18"
        ),
        CuratedQuestionSeed(
            id = "c5_3", levelGroup = 5, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "مُّحَمَّدٌ رَّسُولُ اللَّهِ ۚ وَالَّذِينَ مَعَهُ أَشِدَّاءُ عَلَى الْكُفَّارِ رُحَمَاءُ بَيْنَهُمْ",
            correctOption = "الفتح",
            distractors = listOf("محمد", "الحجرات", "الأحزاب"),
            hint = "الآية الأخيرة في السورة التي نزلت بعد صلح الحديبية",
            reference = "سورة الفتح: الآية 29"
        ),
        CuratedQuestionSeed(
            id = "c5_4", levelGroup = 5, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة محمد:",
            verseSnippet = "أَفَلَا يَتَدَبَّرُونَ الْقُرْآنَ أَمْ عَلَىٰ قُلُوبٍ ...",
            correctOption = "أَقْفَالُهَا",
            distractors = listOf("أَغْلَالُهَا", "أَكِنَّتُهَا", "أَسْتَارُهَا"),
            hint = "الآية الرابعة والعشرون من سورة محمد",
            reference = "سورة محمد: الآية 24"
        ),
        CuratedQuestionSeed(
            id = "c5_5", levelGroup = 5, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "أَلَمْ يَأْنِ لِلَّذِينَ آمَنُوا أَن تَخْشَعَ قُلُوبُهُمْ لِذِكْرِ اللَّهِ",
            correctOption = "الحديد",
            distractors = listOf("الحشر", "ق", "التغابن"),
            hint = "سورة مدنية سميت بأحد المعادن",
            reference = "سورة الحديد: الآية 16"
        ),
        CuratedQuestionSeed(
            id = "c5_6", levelGroup = 5, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَمَا يَنطِقُ عَنِ الْهَوَىٰ ۝ إِنْ هُوَ إِلَّا وَحْيٌ يُوحَىٰ",
            correctOption = "النجم",
            distractors = listOf("التكوير", "ق", "الطور"),
            hint = "بدأت بالقسم بالنجم إذا هوى",
            reference = "سورة النجم: الآيتان 3-4"
        ),
        CuratedQuestionSeed(
            id = "c5_7", levelGroup = 5, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الأحقاف:",
            verseSnippet = "إِنَّ الَّذِينَ قَالُوا رَبُّنَا اللَّهُ ثُمَّ اسْتَقَامُوا فَلَا خَوْفٌ عَلَيْهِمْ ...",
            correctOption = "وَلَا هُمْ يَحْزَنُونَ",
            distractors = listOf("وَلَا هُمْ يُظْلَمُونَ", "وَهُمْ فِي الْجَنَّةِ خَالِدُونَ", "وَبَشِّرِ الْمُؤْمِنِينَ"),
            hint = "الآية الثالثة عشرة من سورة الأحقاف",
            reference = "سورة الأحقاف: الآية 13"
        ),
        CuratedQuestionSeed(
            id = "c5_8", levelGroup = 5, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَفِي السَّمَاءِ رِزْقُكُمْ وَمَا تُوعَدُونَ",
            correctOption = "الذاريات",
            distractors = listOf("الطور", "الواقعة", "الملك"),
            hint = "أول سورة في الجزء السابع والعشرين في بداياتها هذا القسم",
            reference = "سورة الذاريات: الآية 22"
        ),
        CuratedQuestionSeed(
            id = "c5_9", levelGroup = 5, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الفتح:",
            verseSnippet = "هُوَ الَّذِي أَنزَلَ السَّكِينَةَ فِي قُلُوبِ الْمُؤْمِنِينَ لِيَزْدَادُوا ...",
            correctOption = "إِيمَانًا مَّعَ إِيمَانِهِمْ",
            distractors = listOf("يَقِينًا مَّعَ يَقِينِهِمْ", "ثَبَاتًا عَلَىٰ دِينِهِمْ", "هُدًى وَرَحْمَةً"),
            hint = "الآية الرابعة من سورة الفتح",
            reference = "سورة الفتح: الآية 4"
        ),
        CuratedQuestionSeed(
            id = "c5_10", levelGroup = 5, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "قُلْ كَفَىٰ بِاللَّهِ شَهِيدًا بَيْنِي وَبَيْنَكُمْ ۚ قُلْ مَا كُنتُ بِدْعًا مِّنَ الرُّسُلِ",
            correctOption = "الأحقاف",
            distractors = listOf("فصلت", "الشورى", "محمد"),
            hint = "خاتمة الحواميم السبع",
            reference = "سورة الأحقاف: الآية 9"
        ),

        // ==================== المستوى 6: سور القلوب والخشوع (39..45) ====================
        CuratedQuestionSeed(
            id = "c6_1", levelGroup = 6, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الزمر:",
            verseSnippet = "قُلْ يَا عِبَادِيَ الَّذِينَ أَسْرَفُوا عَلَىٰ أَنفُسِهِمْ لَا تَقْنَطُوا مِن رَّحْمَةِ اللَّهِ ۚ إِنَّ اللَّهَ يَغْفِرُ ...",
            correctOption = "الذُّنُوبَ جَمِيعًا",
            distractors = listOf("لِمَن يَتُوبُ إِلَيْهِ", "الْخَطَايَا كُلَّهَا", "مَا تَقَدَّمَ مِن ذَنبِهِمْ"),
            hint = "الآية الثالثة والخمسون من سورة الزمر",
            reference = "سورة الزمر: الآية 53"
        ),
        CuratedQuestionSeed(
            id = "c6_2", levelGroup = 6, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "ادْفَعْ بِالَّتِي هِيَ أَحْسَنُ فَإِذَا الَّذِي بَيْنَكَ وَبَيْنَهُ عَدَاوَةٌ كَأَنَّهُ وَلِيٌّ حَمِيمٌ",
            correctOption = "فصلت",
            distractors = listOf("الشورى", "المؤمنون", "الفرقان"),
            hint = "من الحواميم السبع وتعرف أيضاً بـ حم السجدة",
            reference = "سورة فصلت: الآية 34"
        ),
        CuratedQuestionSeed(
            id = "c6_3", levelGroup = 6, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "الْأَخِلَّاءُ يَوْمَئِذٍ بَعْضُهُمْ لِبَعْضٍ عَدُوٌّ إِلَّا الْمُتَّقِينَ",
            correctOption = "الزخرف",
            distractors = listOf("الدخان", "الجاثية", "غافر"),
            hint = "تسبق سورة الدخان في الترتيب",
            reference = "سورة الزخرف: الآية 67"
        ),
        CuratedQuestionSeed(
            id = "c6_4", levelGroup = 6, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الشورى:",
            verseSnippet = "لَيْسَ كَمِثْلِهِ شَيْءٌ ۖ وَهُوَ ...",
            correctOption = "السَّمِيعُ الْبَصِيرُ",
            distractors = listOf("الْعَلِيمُ الْخَبِيرُ", "الْعَزِيزُ الْحَكِيمُ", "الْغَفُورُ الرَّحِيمُ"),
            hint = "آية جامعة في تنزيه الله تعالى",
            reference = "سورة الشورى: الآية 11"
        ),
        CuratedQuestionSeed(
            id = "c6_5", levelGroup = 6, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَقَالَ رَبُّكُمُ ادْعُونِي أَسْتَجِبْ لَكُمْ",
            correctOption = "غافر",
            distractors = listOf("الزمر", "فصلت", "الدخان"),
            hint = "أول سورة من سور الحواميم",
            reference = "سورة غافر: الآية 60"
        ),
        CuratedQuestionSeed(
            id = "c6_6", levelGroup = 6, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "إِنَّا أَنزَلْنَاهُ فِي لَيْلَةٍ مُّبَارَكَةٍ ۚ إِنَّا كُنَّا مُنذِرِينَ",
            correctOption = "الدخان",
            distractors = listOf("القدر", "الجاثية", "فصلت"),
            hint = "تبدأ بحم والكتاب المبين",
            reference = "سورة الدخان: الآية 3"
        ),
        CuratedQuestionSeed(
            id = "c6_7", levelGroup = 6, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الزمر:",
            verseSnippet = "قُلْ هَلْ يَسْتَوِي الَّذِينَ يَعْلَمُونَ وَالَّذِينَ ...",
            correctOption = "لَا يَعْلَمُونَ",
            distractors = listOf("لَا يَفْقَهُونَ", "لَا يُبْصِرُونَ", "لَا يَتَفَكَّرُونَ"),
            hint = "آية شهيرة في فضل العلم وأهله",
            reference = "سورة الزمر: الآية 9"
        ),
        CuratedQuestionSeed(
            id = "c6_8", levelGroup = 6, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَأَمْرُهُمْ شُورَىٰ بَيْنَهُمْ وَمِمَّا رَزَقْنَاهُمْ يُنفِقُونَ",
            correctOption = "الشورى",
            distractors = listOf("آل عمران", "المجادلة", "النور"),
            hint = "سميت السورة بهذا المبدأ القرآني",
            reference = "سورة الشورى: الآية 38"
        ),
        CuratedQuestionSeed(
            id = "c6_9", levelGroup = 6, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة غافر:",
            verseSnippet = "وَأُفَوِّضُ أَمْرِي إِلَى اللَّهِ ۚ إِنَّ اللَّهَ ...",
            correctOption = "بَصِيرٌ بِالْعِبَادِ",
            distractors = listOf("عَلِيمٌ بِمَا يَعْمَلُونَ", "لَطِيفٌ بِعِبَادِهِ", "حَفِيظٌ عَلَيْهِمْ"),
            hint = "قالها مؤمن آل فرعون",
            reference = "سورة غافر: الآية 44"
        ),
        CuratedQuestionSeed(
            id = "c6_10", levelGroup = 6, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "سَنُرِيهِمْ آيَاتِنَا فِي الْآفَاقِ وَفِي أَنفُسِهِمْ حَتَّىٰ يَتَبَيَّنَ لَهُمْ أَنَّهُ الْحَقُّ",
            correctOption = "فصلت",
            distractors = listOf("الذاريات", "الجاثية", "غافر"),
            hint = "ختامها بيان أن الله على كل شيء شهيد",
            reference = "سورة فصلت: الآية 53"
        ),

        // ==================== المستوى 7: الحواميم والمثاني (33..38) ====================
        CuratedQuestionSeed(
            id = "c7_1", levelGroup = 7, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة يس:",
            verseSnippet = "سَلَامٌ قَوْلًا مِّن رَّبٍّ ...",
            correctOption = "رَّحِيمٍ",
            distractors = listOf("عَظِيمٍ", "كَرِيمٍ", "حَكِيمٍ"),
            hint = "تحية أهل الجنة في سورة يس",
            reference = "سورة يس: الآية 58"
        ),
        CuratedQuestionSeed(
            id = "c7_2", levelGroup = 7, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "إِنَّ اللَّهَ وَمَلَائِكَتَهُ يُصَلُّونَ عَلَى النَّبِيِّ ۚ يَا أَيُّهَا الَّذِينَ آمَنُوا صَلُّوا عَلَيْهِ وَسَلِّمُوا تَسْلِيمًا",
            correctOption = "الأحزاب",
            distractors = listOf("الفتح", "الحجرات", "محمد"),
            hint = "تليها سورة سبأ وتسبقها سورة السجدة",
            reference = "سورة الأحزاب: الآية 56"
        ),
        CuratedQuestionSeed(
            id = "c7_3", levelGroup = 7, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "إِنَّمَا يَخْشَى اللَّهَ مِنْ عِبَادِهِ الْعُلَمَاءُ",
            correctOption = "فاطر",
            distractors = listOf("سبأ", "يس", "الزمر"),
            hint = "السورة الخامسة والثلاثون في المصحف",
            reference = "سورة فاطر: الآية 28"
        ),
        CuratedQuestionSeed(
            id = "c7_4", levelGroup = 7, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الصافات:",
            verseSnippet = "فَلَوْلَا أَنَّهُ كَانَ مِنَ الْمُسَبِّحِينَ ۝ لَلَبِثَ فِي بَطْنِهِ إِلَىٰ ...",
            correctOption = "يَوْمِ يُبْعَثُونَ",
            distractors = listOf("يَوْمِ الْقِيَامَةِ", "أَجَلٍ مُّسَمًّى", "حِينٍ"),
            hint = "في قصة نبي الله يونس عليه السلام",
            reference = "سورة الصافات: الآيتان 143-144"
        ),
        CuratedQuestionSeed(
            id = "c7_5", levelGroup = 7, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "كِتَابٌ أَنزَلْنَاهُ إِلَيْكَ مُبَارَكٌ لِّيَدَّبَّرُوا آيَاتِهِ وَلِيَتَذَكَّرَ أُولُو الْأَلْبَابِ",
            correctOption = "ص",
            distractors = listOf("يس", "القمر", "ق"),
            hint = "بدأت بحرف ص والقرآن ذي الذكر",
            reference = "سورة ص: الآية 29"
        ),
        CuratedQuestionSeed(
            id = "c7_6", levelGroup = 7, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَقَلِيلٌ مِّنْ عِبَادِيَ الشَّكُورُ",
            correctOption = "سبأ",
            distractors = listOf("فاطر", "النمل", "إبراهيم"),
            hint = "بعد قصة نبي الله داود وسليمان عليهما السلام",
            reference = "سورة سبأ: الآية 13"
        ),
        CuratedQuestionSeed(
            id = "c7_7", levelGroup = 7, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة يس:",
            verseSnippet = "إِنَّمَا أَمْرُهُ إِذَا أَرَادَ شَيْئًا أَن يَقُولَ لَهُ ...",
            correctOption = "كُن فَيَكُونُ",
            distractors = listOf("فَسُبْحَانَ الَّذِي بِيَدِهِ", "وَإِلَيْهِ تُرْجَعُونَ", "أَلَا لَهُ الْخَلْقُ"),
            hint = "الآية الثانية والثمانون قبل ختام سورة يس",
            reference = "سورة يس: الآية 82"
        ),
        CuratedQuestionSeed(
            id = "c7_8", levelGroup = 7, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "لَّقَدْ كَانَ لَكُمْ فِي رَسُولِ اللَّهِ أُسْوَةٌ حَسَنَةٌ لِّمَن كَانَ يَرْجُو اللَّهَ وَالْيَوْمَ الْآخِرَ",
            correctOption = "الأحزاب",
            distractors = listOf("الممتحنة", "آل عمران", "الحشر"),
            hint = "في سياق غزوة الخندق (الأحزاب)",
            reference = "سورة الأحزاب: الآية 21"
        ),

        // ==================== المستوى 8: قصص الأنبياء في الوسط (28..32) ====================
        CuratedQuestionSeed(
            id = "c8_1", levelGroup = 8, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت وصايا لقمان الحكيم لابنه؟",
            verseSnippet = "يَا بُنَيَّ أَقِمِ الصَّلَاةَ وَأْمُرْ بِالْمَعْرُوفِ وَانْهَ عَنِ الْمُنكَرِ وَاصْبِرْ عَلَىٰ مَا أَصَابَكَ",
            correctOption = "لقمان",
            distractors = listOf("السجدة", "الروم", "العنكبوت"),
            hint = "سورة مكية سُمّيت باسم الحكيم صاحب الوصايا",
            reference = "سورة لقمان: الآية 17"
        ),
        CuratedQuestionSeed(
            id = "c8_2", levelGroup = 8, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة العنكبوت:",
            verseSnippet = "وَالَّذِينَ جَاهَدُوا فِينَا لَنَهْدِيَنَّهُمْ ...",
            correctOption = "سُبُلَنَا",
            distractors = listOf("طَرِيقَنَا", "دِينَنَا", "رَحْمَتَنَا"),
            hint = "آخر آية في سورة العنكبوت",
            reference = "سورة العنكبوت: الآية 69"
        ),
        CuratedQuestionSeed(
            id = "c8_3", levelGroup = 8, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "تَتَجَافَىٰ جُنُوبُهُمْ عَنِ الْمَضَاجِعِ يَدْعُونَ رَبَّهُمْ خَوْفًا وَطَمَعًا",
            correctOption = "السجدة",
            distractors = listOf("المزمل", "لقمان", "فاطر"),
            hint = "السورة الثانية والثلاثون في المصحف وتُسن قراءتها فجر الجمعة",
            reference = "سورة السجدة: الآية 16"
        ),
        CuratedQuestionSeed(
            id = "c8_4", levelGroup = 8, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَمِنْ آيَاتِهِ أَنْ خَلَقَ لَكُم مِّنْ أَنفُسِكُمْ أَزْوَاجًا لِّتَسْكُنُوا إِلَيْهَا وَجَعَلَ بَيْنَكُم مَّوَدَّةً وَرَحْمَةً",
            correctOption = "الروم",
            distractors = listOf("النساء", "النور", "لقمان"),
            hint = "سورة تسبق سورة لقمان مباشرة",
            reference = "سورة الروم: الآية 21"
        ),
        CuratedQuestionSeed(
            id = "c8_5", levelGroup = 8, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة القصص:",
            verseSnippet = "إِنَّ خَيْرَ مَنِ اسْتَأْجَرْتَ ...",
            correctOption = "الْقَوِيُّ الْأَمِينُ",
            distractors = listOf("الصَّادِقُ الْأَمِينُ", "الْعَالِمُ الْحَكِيمُ", "التَّقِيُّ النَّقِيُّ"),
            hint = "قالتها إحدى ابنتي شعيب عن نبي الله موسى عليه السلام",
            reference = "سورة القصص: الآية 26"
        ),
        CuratedQuestionSeed(
            id = "c8_6", levelGroup = 8, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت قصة قارون وكنوزه؟",
            verseSnippet = "إِنَّ قَارُونَ كَانَ مِن قَوْمِ مُوسَىٰ فَبَغَىٰ عَلَيْهِمْ",
            correctOption = "القصص",
            distractors = listOf("غافر", "طه", "الأعراف"),
            hint = "فيها: وابتغ فيما آتاك الله الدار الآخرة",
            reference = "سورة القصص: الآية 76"
        ),
        CuratedQuestionSeed(
            id = "c8_7", levelGroup = 8, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة لقمان:",
            verseSnippet = "وَاغْضُضْ مِن صَوْتِكَ ۚ إِنَّ أَنكَرَ الْأَصْوَاتِ لَصَوْتُ ...",
            correctOption = "الْحَمِيرِ",
            distractors = listOf("الْكِلَابِ", "الْغِرْبَانِ", "الْأُسُودِ"),
            hint = "من آداب الكلام والوقار في وصايا لقمان",
            reference = "سورة لقمان: الآية 19"
        ),
        CuratedQuestionSeed(
            id = "c8_8", levelGroup = 8, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "أَحَسِبَ النَّاسُ أَن يُتْرَكُوا أَن يَقُولُوا آمَنَّا وَهُمْ لَا يُفْتَنُونَ",
            correctOption = "العنكبوت",
            distractors = listOf("آل عمران", "التوبة", "الحج"),
            hint = "أولى آياتها تتحدث عن سنة الابتلاء",
            reference = "سورة العنكبوت: الآية 2"
        ),

        // ==================== المستوى 9: البصائر والمؤمنون (22..27) ====================
        CuratedQuestionSeed(
            id = "c9_1", levelGroup = 9, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت آية النور العظيمة؟",
            verseSnippet = "اللَّهُ نُورُ السَّمَاوَاتِ وَالْأَرْضِ ۚ مَثَلُ نُورِهِ كَمِشْكَاةٍ فِيهَا مِصْبَاحٌ",
            correctOption = "النور",
            distractors = listOf("الفرقان", "المؤمنون", "الأنوار"),
            hint = "السورة الرابعة والعشرون في المصحف",
            reference = "سورة النور: الآية 35"
        ),
        CuratedQuestionSeed(
            id = "c9_2", levelGroup = 9, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الفرقان:",
            verseSnippet = "وَعِبَادُ الرَّحْمَٰنِ الَّذِينَ يَمْشُونَ عَلَى الْأَرْضِ ...",
            correctOption = "هَوْنًا",
            distractors = listOf("سَكِينَةً", "تَوَاضُعًا", "خُشُوعًا"),
            hint = "أي بسكينة ووقار وتواضع",
            reference = "سورة الفرقان: الآية 63"
        ),
        CuratedQuestionSeed(
            id = "c9_3", levelGroup = 9, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة توجد بسملتان (في أولها وفي آية من وسطها)؟",
            verseSnippet = "إِنَّهُ مِن سُلَيْمَانَ وَإِنَّهُ بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
            correctOption = "النمل",
            distractors = listOf("التوبة", "الشعراء", "سبأ"),
            hint = "سُمّيت السورة باسم الحشرة التي خاطبت قومها حين مر جيش سليمان",
            reference = "سورة النمل: الآية 30"
        ),
        CuratedQuestionSeed(
            id = "c9_4", levelGroup = 9, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "أَمَّن يُجِيبُ الْمُضْطَرَّ إِذَا دَعَاهُ وَيَكْشِفُ السُّوءَ",
            correctOption = "النمل",
            distractors = listOf("الشعراء", "الأنبياء", "غافر"),
            hint = "السورة السابعة والعشرون في المصحف",
            reference = "سورة النمل: الآية 62"
        ),
        CuratedQuestionSeed(
            id = "c9_5", levelGroup = 9, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الشعراء على لسان إبراهيم عليه السلام:",
            verseSnippet = "يَوْمَ لَا يَنفَعُ مَالٌ وَلَا بَنُونَ ۝ إِلَّا مَنْ أَتَى اللَّهَ ...",
            correctOption = "بِقَلْبٍ سَلِيمٍ",
            distractors = listOf("بِعَمَلٍ صَالِحٍ", "بِإِيمَانٍ صَادِقٍ", "بِنَفْسٍ مُطْمَئِنَّةٍ"),
            hint = "الآيتان 88-89 من سورة الشعراء",
            reference = "سورة الشعراء: الآيتان 88-89"
        ),
        CuratedQuestionSeed(
            id = "c9_6", levelGroup = 9, category = QuestionCategory.WHICH_SURAH,
            prompt = "ما هي السورة الوحيدة في القرآن الكريم التي تحتوي على سجدتي تلاوة؟",
            verseSnippet = null,
            correctOption = "الحج",
            distractors = listOf("السجدة", "الأعراف", "النجم"),
            hint = "السورة الثانية والعشرون في المصحف الشريف",
            reference = "سورة الحج: الآيتان 18 و 77"
        ),
        CuratedQuestionSeed(
            id = "c9_7", levelGroup = 9, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "قَدْ أَفْلَحَ الْمُؤْمِنُونَ ۝ الَّذِينَ هُمْ فِي صَلَاتِهِمْ خَاشِعُونَ",
            correctOption = "المؤمنون",
            distractors = listOf("المعارج", "الأنفال", "النور"),
            hint = "اسم السورة مأخوذ من أول آية فيها",
            reference = "سورة المؤمنون: الآيتان 1-2"
        ),
        CuratedQuestionSeed(
            id = "c9_8", levelGroup = 9, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل دعاء عباد الرحمن في سورة الفرقان:",
            verseSnippet = "رَبَّنَا هَبْ لَنَا مِنْ أَزْوَاجِنَا وَذُرِّيَّاتِنَا قُرَّةَ أَعْيُنٍ وَاجْعَلْنَا ...",
            correctOption = "لِلْمُتَّقِينَ إِمَامًا",
            distractors = listOf("مِنَ الصَّالِحِينَ", "هُدَاةً مُّهْتَدِينَ", "فِي جَنَّاتِ النَّعِيمِ"),
            hint = "الآية الرابعة والسبعون من سورة الفرقان",
            reference = "سورة الفرقان: الآية 74"
        ),

        // ==================== المستوى 10: الأنوار والفرقان / الأنبياء إلى الإسراء (16..21) ====================
        CuratedQuestionSeed(
            id = "c10_1", levelGroup = 10, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الأنبياء:",
            verseSnippet = "وَمَا أَرْسَلْنَاكَ إِلَّا ...",
            correctOption = "رَحْمَةً لِّلْعَالَمِينَ",
            distractors = listOf("بَشِيرًا وَنَذِيرًا", "دَاعِيًا إِلَى اللَّهِ", "شَاهِدًا وَمُبَشِّرًا"),
            hint = "الآية 107 من سورة الأنبياء",
            reference = "سورة الأنبياء: الآية 107"
        ),
        CuratedQuestionSeed(
            id = "c10_2", levelGroup = 10, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة ورد تسبيح ذي النون يونس عليه السلام في الظلمات؟",
            verseSnippet = "لَّا إِلَٰهَ إِلَّا أَنتَ سُبْحَانَكَ إِنِّي كُنتُ مِنَ الظَّالِمِينَ",
            correctOption = "الأنبياء",
            distractors = listOf("يونس", "الصافات", "القلم"),
            hint = "تجمع هذه السورة قصصاً عديدة للأنبياء واستجابات الدعاء",
            reference = "سورة الأنبياء: الآية 87"
        ),
        CuratedQuestionSeed(
            id = "c10_3", levelGroup = 10, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "قَالَ رَبِّ اشْرَحْ لِي صَدْرِي ۝ وَيَسِّرْ لِي أَمْرِي",
            correctOption = "طه",
            distractors = listOf("الشعراء", "القصص", "مريم"),
            hint = "دعا بها موسى عليه السلام عند تكليفه بالرسالة",
            reference = "سورة طه: الآيتان 25-26"
        ),
        CuratedQuestionSeed(
            id = "c10_4", levelGroup = 10, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة مريم:",
            verseSnippet = "قَالَ إِنِّي عَبْدُ اللَّهِ آتَانِيَ الْكِتَابَ وَجَعَلَنِي ...",
            correctOption = "نَبِيًّا",
            distractors = listOf("رَسُولًا", "مُبَارَكًا", "صَالِحًا"),
            hint = "نطق بها عيسى عليه السلام في المهد",
            reference = "سورة مريم: الآية 30"
        ),
        CuratedQuestionSeed(
            id = "c10_5", levelGroup = 10, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَقَضَىٰ رَبُّكَ أَلَّا تَعْبُدُوا إِلَّا إِيَّاهُ وَبِالْوَالِدَيْنِ إِحْسَانًا",
            correctOption = "الإسراء",
            distractors = listOf("لقمان", "الأنعام", "النحل"),
            hint = "تبدأ بـ: سبحان الذي أسرى بعبده ليلاً",
            reference = "سورة الإسراء: الآية 23"
        ),
        CuratedQuestionSeed(
            id = "c10_6", levelGroup = 10, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة النحل:",
            verseSnippet = "ادْعُ إِلَىٰ سَبِيلِ رَبِّكَ بِالْحِكْمَةِ وَالْمَوْعِظَةِ ...",
            correctOption = "الْحَسَنَةِ",
            distractors = listOf("الطَّيِّبَةِ", "الْحَكِيمَةِ", "الصَّادِقَةِ"),
            hint = "الآية 125 من سورة النحل",
            reference = "سورة النحل: الآية 125"
        ),
        CuratedQuestionSeed(
            id = "c10_7", levelGroup = 10, category = QuestionCategory.WHICH_SURAH,
            prompt = "ما هي السورة التي تُعرف بـ «سورة النِّعم» لكثرة ما عُدِّد فيها من نعم الله؟",
            verseSnippet = null,
            correctOption = "النحل",
            distractors = listOf("الرحمن", "إبراهيم", "فاطر"),
            hint = "السورة السادسة عشرة في المصحف الشريف",
            reference = "سورة النحل"
        ),
        CuratedQuestionSeed(
            id = "c10_8", levelGroup = 10, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَمَن كَانَ يَرْجُو لِقَاءَ رَبِّهِ فَلْيَعْمَلْ عَمَلًا صَالِحًا وَلَا يُشْرِكْ بِعِبَادَةِ رَبِّهِ أَحَدًا",
            correctOption = "الكهف",
            distractors = listOf("مريم", "المؤمنون", "الفرقان"),
            hint = "هي الآية الأخيرة من سورة الكهف",
            reference = "سورة الكهف: الآية 110"
        ),

        // ==================== المستوى 11: أمهات القصص والأحكام (7..15) ====================
        CuratedQuestionSeed(
            id = "c11_1", levelGroup = 11, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الحجر:",
            verseSnippet = "إِنَّا نَحْنُ نَزَّلْنَا الذِّكْرَ وَإِنَّا لَهُ ...",
            correctOption = "لَحَافِظُونَ",
            distractors = listOf("لَنَاصِرُونَ", "لَشَاهِدُونَ", "لَقَادِرُونَ"),
            hint = "وعد الله الصادق بحفظ القرآن الكريم من التحريف",
            reference = "سورة الحجر: الآية 9"
        ),
        CuratedQuestionSeed(
            id = "c11_2", levelGroup = 11, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "الَّذِينَ آمَنُوا وَلَمْ يَلْبِسُوا إِيمَانَهُم... لا، بل: أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ",
            correctOption = "الرعد",
            distractors = listOf("يونس", "إبراهيم", "طه"),
            hint = "السورة الثالثة عشرة وتُسمى باسم ظاهرة كونية",
            reference = "سورة الرعد: الآية 28"
        ),
        CuratedQuestionSeed(
            id = "c11_3", levelGroup = 11, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة إبراهيم:",
            verseSnippet = "لَئِن شَكَرْتُمْ لَأَزِيدَنَّكُمْ ۖ وَلَئِن كَفَرْتُمْ ...",
            correctOption = "إِنَّ عَذَابِي لَشَدِيدٌ",
            distractors = listOf("إِنَّ اللَّهَ غَنِيٌّ حَمِيدٌ", "فَإِنَّ عِقَابِي أَلِيمٌ", "لَأُبَدِّلَنَّ نِعْمَتِي"),
            hint = "الآية السابعة من سورة إبراهيم",
            reference = "سورة إبراهيم: الآية 7"
        ),
        CuratedQuestionSeed(
            id = "c11_4", levelGroup = 11, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَمَا أُبَرِّئُ نَفْسِي ۚ إِنَّ النَّفْسَ لَأَمَّارَةٌ بِالسُّوءِ إِلَّا مَا رَحِمَ رَبِّي",
            correctOption = "يوسف",
            distractors = listOf("هود", "القصص", "مريم"),
            hint = "تُلقب بأحسن القصص",
            reference = "سورة يوسف: الآية 53"
        ),
        CuratedQuestionSeed(
            id = "c11_5", levelGroup = 11, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة هود:",
            verseSnippet = "فَاسْتَقِمْ كَمَا أُمِرْتَ وَمَن تَابَ مَعَكَ وَلَا ...",
            correctOption = "تَطْغَوْا",
            distractors = listOf("تَخَافُوا", "تَحْزَنُوا", "تَفْرَحُوا"),
            hint = "الآية 112 من سورة هود",
            reference = "سورة هود: الآية 112"
        ),
        CuratedQuestionSeed(
            id = "c11_6", levelGroup = 11, category = QuestionCategory.SURAH_INFO,
            prompt = "ما هي السورة الوحيدة في القرآن الكريم التي لا تبدأ بالبسملة؟",
            verseSnippet = null,
            correctOption = "التوبة",
            distractors = listOf("الأنفال", "النمل", "الأنعام"),
            hint = "تبدأ بـ: براءة من الله ورسوله",
            reference = "سورة التوبة"
        ),
        CuratedQuestionSeed(
            id = "c11_7", levelGroup = 11, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "إِنَّ الْحَسَنَاتِ يُذْهِبْنَ السَّيِّئَاتِ ۚ ذَٰلِكَ ذِكْرَىٰ لِلذَّاكِرِينَ",
            correctOption = "هود",
            distractors = listOf("يونس", "الرعد", "الفرقان"),
            hint = "الآية 114 من السورة التي تلي سورة يونس",
            reference = "سورة هود: الآية 114"
        ),
        CuratedQuestionSeed(
            id = "c11_8", levelGroup = 11, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الأعراف:",
            verseSnippet = "وَرَحْمَتِي وَسِعَتْ كُلَّ شَيْءٍ ۚ فَسَأَكْتُبُهَا لِلَّذِينَ ...",
            correctOption = "يَتَّقُونَ وَيُؤْتُونَ الزَّكَاةَ",
            distractors = listOf("آمَنُوا وَعَمِلُوا الصَّالِحَاتِ", "يَخْشَوْنَ رَبَّهُم", "يَسْتَغْفِرُونَ بِالْأَسْحَارِ"),
            hint = "الآية 156 من سورة الأعراف",
            reference = "سورة الأعراف: الآية 156"
        ),

        // ==================== المستوى 12: السبع الطوال والمتشابهات (1..6) ====================
        CuratedQuestionSeed(
            id = "c12_1", levelGroup = 12, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل آية الكرسي من سورة البقرة:",
            verseSnippet = "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ ...",
            correctOption = "سِنَةٌ وَلَا نَوْمٌ",
            distractors = listOf("غَفْلَةٌ وَلَا نِسْيَانٌ", "شُرْكَةٌ وَلَا ظَهِيرٌ", "رَيْبٌ وَلَا شَكٌّ"),
            hint = "أعظم آية في كتاب الله (البقرة: 255)",
            reference = "سورة البقرة: الآية 255"
        ),
        CuratedQuestionSeed(
            id = "c12_2", levelGroup = 12, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "وَعَسَىٰ أَن تَكْرَهُوا شَيْئًا وَهُوَ خَيْرٌ لَّكُمْ ۖ وَعَسَىٰ أَن تُحِبُّوا شَيْئًا وَهُوَ شَرٌّ لَّكُمْ",
            correctOption = "البقرة",
            distractors = listOf("آل عمران", "النساء", "المائدة"),
            hint = "أطول سورة في القرآن الكريم",
            reference = "سورة البقرة: الآية 216"
        ),
        CuratedQuestionSeed(
            id = "c12_3", levelGroup = 12, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة آل عمران:",
            verseSnippet = "لَن تَنَالُوا الْبِرَّ حَتَّىٰ تُنفِقُوا مِمَّا ...",
            correctOption = "تُحِبُّونَ",
            distractors = listOf("تَمْلِكُونَ", "رُزِقْتُمْ", "تَدَّخِرُونَ"),
            hint = "أول آية في الجزء الرابع",
            reference = "سورة آل عمران: الآية 92"
        ),
        CuratedQuestionSeed(
            id = "c12_4", levelGroup = 12, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "الْيَوْمَ أَكْمَلْتُ لَكُمْ دِينَكُمْ وَأَتْمَمْتُ عَلَيْكُمْ نِعْمَتِي وَرَضِيتُ لَكُمُ الْإِسْلَامَ دِينًا",
            correctOption = "المائدة",
            distractors = listOf("البقرة", "النساء", "التوبة"),
            hint = "نزلت في حجة الوداع يوم عرفة",
            reference = "سورة المائدة: الآية 3"
        ),
        CuratedQuestionSeed(
            id = "c12_5", levelGroup = 12, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة الأنعام:",
            verseSnippet = "قُلْ إِنَّ صَلَاتِي وَنُسُكِي وَمَحْيَايَ وَمَمَاتِي لِلَّهِ ...",
            correctOption = "رَبِّ الْعَالَمِينَ",
            distractors = listOf("الْوَاحِدِ الْقَهَّارِ", "الْعَزِيزِ الْحَكِيمِ", "مَالِكِ يَوْمِ الدِّينِ"),
            hint = "من أواخر سورة الأنعام",
            reference = "سورة الأنعام: الآية 162"
        ),
        CuratedQuestionSeed(
            id = "c12_6", levelGroup = 12, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت هذه الآية الكريمة؟",
            verseSnippet = "يَا أَيُّهَا الَّذِينَ آمَنُوا كُونُوا قَوَّامِينَ بِالْقِسْطِ شُهَدَاءَ لِلَّهِ وَلَوْ عَلَىٰ أَنفُسِكُمْ",
            correctOption = "النساء",
            distractors = listOf("المائدة", "الأنعام", "آل عمران"),
            hint = "تأمر بالشهادة بالعدل ولو على النفس أو الوالدين والأقربين",
            reference = "سورة النساء: الآية 135"
        ),
        CuratedQuestionSeed(
            id = "c12_7", levelGroup = 12, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الكريمة من سورة آل عمران:",
            verseSnippet = "وَسَارِعُوا إِلَىٰ مَغْفِرَةٍ مِّن رَّبِّكُمْ وَجَنَّةٍ عَرْضُهَا السَّمَاوَاتُ وَالْأَرْضُ أُعِدَّتْ ...",
            correctOption = "لِلْمُتَّقِينَ",
            distractors = listOf("لِلْمُؤْمِنِينَ", "لِلصَّابِرِينَ", "لِلْمُحْسِنِينَ"),
            hint = "الآية 133 من سورة آل عمران",
            reference = "سورة آل عمران: الآية 133"
        ),
        CuratedQuestionSeed(
            id = "c12_8", levelGroup = 12, category = QuestionCategory.COMPLETE_AYAH,
            prompt = "أكمل الآية الأخيرة من سورة البقرة:",
            verseSnippet = "لَا يُكَلِّفُ اللَّهُ نَفْسًا إِلَّا ...",
            correctOption = "وُسْعَهَا",
            distractors = listOf("طَاقَتَهَا", "قُدْرَتَهَا", "مَا آتَاهَا"),
            hint = "الآية 286 من سورة البقرة",
            reference = "سورة البقرة: الآية 286"
        ),
        CuratedQuestionSeed(
            id = "c12_9", levelGroup = 12, category = QuestionCategory.WHICH_SURAH,
            prompt = "أي من السور التالية تُلقب بـ «أم الكتاب» و«السبع المثاني»؟",
            verseSnippet = null,
            correctOption = "الفاتحة",
            distractors = listOf("البقرة", "الإخلاص", "الكهف"),
            hint = "أول سورة في المصحف الشريف",
            reference = "سورة الفاتحة"
        ),
        CuratedQuestionSeed(
            id = "c12_10", levelGroup = 12, category = QuestionCategory.WHICH_SURAH,
            prompt = "في أي سورة وردت أطول آية في القرآن الكريم (آية الدَّين)؟",
            verseSnippet = null,
            correctOption = "البقرة",
            distractors = listOf("النساء", "المائدة", "آل عمران"),
            hint = "الآية رقم 282 في المصحف الشريف",
            reference = "سورة البقرة: الآية 282"
        )
    )
}
