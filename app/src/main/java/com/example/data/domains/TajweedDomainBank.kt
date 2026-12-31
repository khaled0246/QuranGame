package com.example.data.domains

import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.model.QuizQuestion

object TajweedDomainBank {

    private data class RuleEntry(
        val name: String,
        val chapter: String,
        val detail: String,
        val exampleOrLetters: String,
        val diff: QuestionDifficulty
    )

    private val entries = listOf(
        // أحكام النون الساكنة والتنوين
        RuleEntry("الإظهار الحلقي", "النون الساكنة والتنوين", "إخراج النون بوضوح بلا غنة زائدة قبل حروف الحلق", "ء هـ ع ح غ خ", QuestionDifficulty.EASY),
        RuleEntry("الإدغام بغنة", "النون الساكنة والتنوين", "دمج النون الساكنة مع غنة مقدار حركتين", "ي ن م و (ينمو)", QuestionDifficulty.EASY),
        RuleEntry("الإدغام بغير غنة", "النون الساكنة والتنوين", "دمج النون الساكنة كاملةً بلا غنة", "ل ر", QuestionDifficulty.EASY),
        RuleEntry("الإقلاب", "النون الساكنة والتنوين", "قلب النون الساكنة ميماً مخفاة بغنة حركتين", "الباء (ب)", QuestionDifficulty.EASY),
        RuleEntry("الإخفاء الحقيقي", "النون الساكنة والتنوين", "حالة بين الإظهار والإدغام مع غنة حركتين", "باقي الـ 15 حرفاً", QuestionDifficulty.EASY),
        RuleEntry("الإظهار المطلق", "النون الساكنة والتنوين", "إظهار النون رغم مجيء الواو أو الياء في كلمة واحدة", "دنيا، بنيان، قنوان، صنوان", QuestionDifficulty.HARD),
        RuleEntry("الغنة", "الغنة والمشدد", "صوت أغن يخرج من الخيشوم لا عمل للسان فيه", "مقدارها حركتان في النون والميم المشددتين", QuestionDifficulty.EASY),
        RuleEntry("النون المشددة", "الغنة والمشدد", "يجب إظهار الغنة فيها بمقدار حركتين دائماً", "إِنَّ، النَّاسِ، مِنَّا", QuestionDifficulty.EASY),
        RuleEntry("الميم المشددة", "الغنة والمشدد", "يجب إظهار الغنة فيها بمقدار حركتين دائماً", "ثُمَّ، عَمَّ، لَمَّا", QuestionDifficulty.EASY),

        // أحكام الميم الساكنة
        RuleEntry("الإخفاء الشفوي", "الميم الساكنة", "إخفاء الميم الساكنة بغنة حركتين عند الباء", "تَرْمِيهِم بِحِجَارَةٍ", QuestionDifficulty.EASY),
        RuleEntry("الإدغام الشفوي (المتماثلين)", "الميم الساكنة", "إدغام الميم الساكنة في ميم مثلها بغنة حركتين", "لَهُم مَّغْفِرَةٌ", QuestionDifficulty.EASY),
        RuleEntry("الإظهار الشفوي", "الميم الساكنة", "إظهار الميم الساكنة قبل باقي الحروف عدا الباء والميم", "أَنْتُمْ فِيهَا / عَلَيْهِمْ وَلَا", QuestionDifficulty.EASY),

        // المدود
        RuleEntry("المد الطبيعي (الأصلي)", "المدود", "يمد حركتين فقط ولا يتوقف على همز أو سكون", "قَالَ، يَقُولُ، قِيلَ", QuestionDifficulty.EASY),
        RuleEntry("المد الواجب المتصل", "المدود", "اجتماع حرف المد والهمز في كلمة واحدة ويمد 4 أو 5 حركات", "السَّمَاءُ، جَاءَ، سُوءَ", QuestionDifficulty.EASY),
        RuleEntry("المد الجائز المنفصل", "المدود", "حرف المد آخر كلمة والهمز أول التالية ويمد 4-5 حركات", "بِمَا أُنزِلَ، إِنَّا أَعْطَيْنَاكَ", QuestionDifficulty.EASY),
        RuleEntry("المد العارض للسكون", "المدود", "مجيء سكون عارض بسبب الوقف ويمد 2 أو 4 أو 6 حركات", "الْعَالَمِينَ، الرَّحِيمُ عند الوقف", QuestionDifficulty.EASY),
        RuleEntry("المد اللازم الكلمي المثقل", "المدود", "بعد حرف المد حرف مشدد في كلمة ويمد 6 حركات لزوماً", "الضَّالِّينَ، الْحَاقَّةُ", QuestionDifficulty.MEDIUM),
        RuleEntry("المد اللازم الكلمي المخفف", "المدود", "بعد حرف المد حرف ساكن غير مشدد في كلمة ويمد 6 حركات", "آلْآنَ في سورة يونس", QuestionDifficulty.HARD),
        RuleEntry("المد اللازم الحرفي المثقل", "المدود", "في فواتح السور إذا أدغم آخر الحرف فيما بعده (6 حركات)", "اللام في الم", QuestionDifficulty.HARD),
        RuleEntry("المد اللازم الحرفي المخفف", "المدود", "في فواتح السور بغير إدغام ويمد 6 حركات", "ص، ق، ن", QuestionDifficulty.HARD),
        RuleEntry("مد البدل", "المدود", "تقدم الهمز على حرف المد ويمد حركتين عند حفص", "آمَنُوا، إِيمَانًا، أُوتُوا", QuestionDifficulty.MEDIUM),
        RuleEntry("مد العوض", "المدود", "الوقف على تنوين الفتح بألف ممدودة حركتين", "عَلِيمًا ← عَلِيمَا", QuestionDifficulty.MEDIUM),
        RuleEntry("مد اللين", "المدود", "واو أو ياء ساكنتان مفتوح ما قبلهما عند الوقف (2 أو 4 أو 6)", "خَوْفٍ، الْبَيْتِ، قُرَيْشٍ", QuestionDifficulty.MEDIUM),
        RuleEntry("مد الصلة الصغرى", "المدود", "هاء الضمير المفرد المذكر بين متحركين وليس بعدها همز (حركتان)", "إِنَّهُ كَانَ", QuestionDifficulty.MEDIUM),
        RuleEntry("مد الصلة الكبرى", "المدود", "هاء الضمير المفرد المذكر بين متحركين بعدها همز (4-5 حركات)", "مَالَهُ أَخْلَدَهُ", QuestionDifficulty.HARD),
        RuleEntry("المدود في حروف حي طهر", "المدود", "الحروف المقطعة التي تُمد حركتين فقط مداً طبيعياً", "ح، ي، ط، هـ، ر", QuestionDifficulty.HARD),
        RuleEntry("الحروف المقطعة كم عسل نقص", "المدود", "حروف تُمد 6 حركات لزوماً عدا العين ففيها 4 أو 6", "ك، م، ع، س، ل، ن، ق، ص", QuestionDifficulty.HARD),

        // القلقلة والتفخيم والترقيق
        RuleEntry("القلقلة", "القلقلة", "اضطراب المخرج عند النطق بالحرف الساكن حتى يُسمع له نبرة قوية", "قُطْبُ جَدّ (ق ط ب ج د)", QuestionDifficulty.EASY),
        RuleEntry("القلقلة الصغرى", "القلقلة", "حرف قلقلة ساكن في وسط الكلمة أو الكلام", "يَدْخُلُونَ، يَبْسُطُ", QuestionDifficulty.EASY),
        RuleEntry("القلقلة الكبرى", "القلقلة", "حرف قلقلة ساكن موقوف عليه آخر الكلمة", "الْفَلَقْ، أَحَدْ", QuestionDifficulty.EASY),
        RuleEntry("حروف الاستعلاء (التفخيم دائماً)", "التفخيم والترقيق", "سبعة حروف ترتفع أقصى اللسان بها وتُفخم دائماً", "خُصَّ ضَغْطٍ قِظْ", QuestionDifficulty.EASY),
        RuleEntry("حروف الاستفال", "التفخيم والترقيق", "حروف مرققة دائماً عدا الألف واللام والراء أحياناً", "باقي الـ 22 حرفاً غير خص ضغط قظ", QuestionDifficulty.MEDIUM),
        RuleEntry("أحكام الراء المفخمة", "التفخيم والترقيق", "تُفخم إذا كانت مفتوحة أو مضمومة أو ساكنة قبلها فتح أو ضم", "رَبِّ، رُزِقُوا، مَرْيَم", QuestionDifficulty.MEDIUM),
        RuleEntry("أحكام الراء المرققة", "التفخيم والترقيق", "تُرقق إذا كانت مكسورة أو ساكنة قبلها كسر أصلي وليس بعدها استعلاء", "رِزْقًا، فِرْعَوْن", QuestionDifficulty.MEDIUM),
        RuleEntry("لام لفظ الجلالة المفخمة", "التفخيم والترقيق", "تُفخم إذا سبقها فتح أو ضم", "هُوَ اللَّهُ، قَالَ اللَّهُ", QuestionDifficulty.EASY),
        RuleEntry("لام لفظ الجلالة المرققة", "التفخيم والترقيق", "تُرقق إذا سبقها كسرة أصلية أو عارضة", "بِسْمِ اللَّهِ، لِلَّهِ", QuestionDifficulty.EASY),
        RuleEntry("الألف المدية", "التفخيم والترقيق", "تتبع ما قبلها تفخيماً وترقيقاً", "خَالِدِينَ (مفخمة) / كَانَ (مرققة)", QuestionDifficulty.EASY),

        // اللامات السواكن ومخارج الحروف
        RuleEntry("الإظهار القمري", "اللامات السواكن", "نطق لام الـ بوضوح قبل 14 حرفاً", "ابْغِ حَجَّكَ وَخَفْ عَقِيمَهُ", QuestionDifficulty.EASY),
        RuleEntry("الإدغام الشمسي", "اللامات السواكن", "إدغام لام الـ في الحرف الذي بعدها وتشديده (14 حرفاً)", "الشَّمْس، النَّاس، الرَّحْمَن", QuestionDifficulty.EASY),
        RuleEntry("مخرج الجوف", "مخارج الحروف", "الخلاء الداخل في الفم والحلق وتخرج منه حروف المد الثلاثة", "ا و ي المدية", QuestionDifficulty.EASY),
        RuleEntry("مخرج الخيشوم", "مخارج الحروف", "أعلى الأنف من الداخل ويخرج منه صوت الغنة فقط", "الغنة", QuestionDifficulty.EASY),
        RuleEntry("أقصى الحلق", "مخارج الحروف", "أبعد جزء في الحلق عن الفم مما يلي الصدر", "الهمزة والهاء (ء هـ)", QuestionDifficulty.MEDIUM),
        RuleEntry("وسط الحلق", "مخارج الحروف", "المنطقة الوسطى في الحلق", "العين والحاء (ع ح)", QuestionDifficulty.MEDIUM),
        RuleEntry("أدنى الحلق", "مخارج الحروف", "أقرب جزء في الحلق إلى الفم", "الغين والخاء (غ خ)", QuestionDifficulty.MEDIUM),
        RuleEntry("مخرج الشفتين", "مخارج الحروف", "تخرج منه أربعة حروف منها الباء والميم والواو والفاء", "ف، ب، م، و", QuestionDifficulty.EASY),
        RuleEntry("مخارج الحروف الرئيسية", "مخارج الحروف", "عددها خمسة مخارج عامة عند الجمهور", "الجوف، الحلق، اللسان، الشفتان، الخيشوم", QuestionDifficulty.EASY),
        RuleEntry("المخارج الفرعية", "مخارج الحروف", "عددها سبعة عشر مخرجاً على مذهب ابن الجزري", "17 مخرجاً فرعياً", QuestionDifficulty.HARD),
        RuleEntry("الهمس", "صفات الحروف", "جريان النفس عند النطق بالحرف لضعف الاعتماد على المخرج", "فَحَثَّهُ شَخْصٌ سَكَتْ", QuestionDifficulty.MEDIUM),
        RuleEntry("الجهر", "صفات الحروف", "انحباس جريان النفس عند النطق بالحرف", "ضد الهمس (19 حرفاً)", QuestionDifficulty.MEDIUM),
        RuleEntry("الشدة", "صفات الحروف", "انحباس جريان الصوت عند النطق بالحرف", "أَجِدْ قَطٍ بَكَتْ", QuestionDifficulty.HARD),
        RuleEntry("التوسط (البينية)", "صفات الحروف", "اعتدال الصوت بين الشدة والرخاوة", "لِنْ عُمَرْ", QuestionDifficulty.HARD),
        RuleEntry("الصفير", "صفات الحروف", "صوت حاد يشبه صوت الطائر يصاحب حروف الصفير الثلاثة", "ص، ز، س", QuestionDifficulty.MEDIUM),
        RuleEntry("التفشي", "صفات الحروف", "انتشار الهواء في الفم عند النطق بحرف الشين", "الشين (ش)", QuestionDifficulty.MEDIUM),
        RuleEntry("الاستطالة", "صفات الحروف", "امتداد الصوت من أول حافة اللسان إلى آخرها في حرف الضاد", "الضاد (ض)", QuestionDifficulty.HARD),
        RuleEntry("التكرير", "صفات الحروف", "ارتعاد طرف اللسان بالراء ويجب إخفاؤه لا إظهاره", "الراء (ر)", QuestionDifficulty.HARD),
        RuleEntry("اللّين (كصفة)", "صفات الحروف", "إخراج الواو أو الياء الساكنتين المفتوح ما قبلهما بسهولة", "و، ي الساكنتان المفتوح ما قبلهما", QuestionDifficulty.MEDIUM),
        RuleEntry("الانحراف", "صفات الحروف", "ميل الصوت عن مساره عند النطق باللام والراء", "ل، ر", QuestionDifficulty.HARD),

        // علامات الوقف ومراتب القراءة والسكت
        RuleEntry("علامة الوقف اللازم (مـ)", "الوقف والابتداء", "يلزم الوقف عندها لأن الوصل قد يغير المعنى المراد", "إشارة ميم أفقية فوق الكلمة", QuestionDifficulty.EASY),
        RuleEntry("علامة لا (الوقف الممنوع)", "الوقف والابتداء", "النهي عن الوقف والابتداء بما بعده لتعلق المعنى", "إشارة لا فوق الكلمة", QuestionDifficulty.EASY),
        RuleEntry("علامة (ج) الوقف الجائز", "الوقف والابتداء", "يستوي فيها جواز الوقف وجواز الوصل", "إشارة جيم", QuestionDifficulty.EASY),
        RuleEntry("علامة (قلى)", "الوقف والابتداء", "الوقف أولى مع جواز الوصل", "اختصار الوقف أولى", QuestionDifficulty.MEDIUM),
        RuleEntry("علامة (صلى)", "الوقف والابتداء", "الوصل أولى مع جواز الوقف", "اختصار الوصل أولى", QuestionDifficulty.MEDIUM),
        RuleEntry("تعانق الوقف (⋮ ⋮)", "الوقف والابتداء", "إذا وقفت على أحد الموضعين لا تقف على الآخر", "ذَٰلِكَ الْكِتَابُ لَا رَيْبَ ۛ فِيهِ ۛ هُدًى", QuestionDifficulty.MEDIUM),
        RuleEntry("التحقيق (مرتبة قراءة)", "مراتب القراءة", "القراءة ببطء وتأنٍ واطمئنان لتعليم الأحكام وإعطائها حقها", "أبطأ مراتب التلاوة", QuestionDifficulty.MEDIUM),
        RuleEntry("التدوير (مرتبة قراءة)", "مراتب القراءة", "القراءة بحالة متوسطة بين التحقيق والحدر", "المرتبة الوسطى", QuestionDifficulty.MEDIUM),
        RuleEntry("الحدر (مرتبة قراءة)", "مراتب القراءة", "القراءة بسرعة مع المحافظة التامة على أحكام التجويد", "أسرع مراتب التلاوة الصحيحة", QuestionDifficulty.EASY),
        RuleEntry("السكت عند حفص", "الوقف والابتداء", "قطع الصوت زمناً يسيراً بلا تنفس بنية مواصلة القراءة", "عِوَجَا ۜ قَيِّمًا / بَلْ ۜ رَانَ", QuestionDifficulty.HARD),
        RuleEntry("الإدغام المتماثلين", "العلاقات بين الحروف", "دمج حرفين اتفقا اسماً ورسماً ومخرجاً وصفةً", "فَمَا رَبِحَت تِّجَارَتُهُمْ", QuestionDifficulty.MEDIUM),
        RuleEntry("الإدغام المتجانسين", "العلاقات بين الحروف", "دمج حرفين اتفقا مخرجاً واختلفا صفةً", "قَد تَّبَيَّنَ، اذ ظَّلَمُوا", QuestionDifficulty.HARD),
        RuleEntry("الإدغام المتقاربين", "العلاقات بين الحروف", "دمج حرفين تقاربا مخرجاً أو صفةً", "أَلَمْ نَخْلُقكُّم", QuestionDifficulty.HARD),
        RuleEntry("البسملة بين السورتين", "الاستعاذة والبسملة", "مستحبة في جميع السور إلا قبل سورة التوبة", "تُترك قبل سورة التوبة فقط", QuestionDifficulty.EASY),
        RuleEntry("التجويد في اللغة", "مبادئ التجويد", "معناه التحسين والإتقان وإخراج كل حرف من مخرجه", "التحسين والإجادة", QuestionDifficulty.EASY),
        RuleEntry("اللحن الجلي", "مبادئ التجويد", "خطأ يطرأ على الألفاظ يخل بعرف القراءة أو المعنى (محرم)", "تغيير حركة إعراب أو حرف بحرف", QuestionDifficulty.MEDIUM),
        RuleEntry("اللحن الخفي", "مبادئ التجويد", "خطأ يتعلق بدقائق التجويد كترك غنة أو قصر مد واجب", "لا يغير المعنى غالباً ويعرفه المتقنون", QuestionDifficulty.MEDIUM),
        RuleEntry("همزة الوصل", "مبادئ التجويد", "تُثبت في أول الكلام وتُسقط في درجه", "تكتب ألفاً بلا همزة (ا)", QuestionDifficulty.EASY),
        RuleEntry("همزة القطع", "مبادئ التجويد", "تُثبت لفظاً وكتابةً في الابتداء والوصل", "تكتب بألف فوقها أو تحتها همزة (أ إ)", QuestionDifficulty.EASY),
        RuleEntry("التاء المربوطة عند الوقف", "الوقف والابتداء", "تُبدل هاءً ساكنة عند الوقف عليها", "الْقَارِعَةُ ← الْقَارِعَهْ", QuestionDifficulty.EASY),
        RuleEntry("الإشمام في تأمنا", "غرائب حفص", "ضم الشفتين بُعيد إسكان النون إشارةً للضمة (سورة يوسف)", "لَا تَأْمَنَّا عَلَىٰ يُوسُفَ", QuestionDifficulty.HARD),
        RuleEntry("الإمالة الكبرى في مجريها", "غرائب حفص", "الكلمة الوحيدة الممالة عند حفص في سورة هود", "مَجْرَاهَا (هود: 41)", QuestionDifficulty.HARD),
        RuleEntry("التسهيل في أأعجمي", "غرائب حفص", "تسهيل الهمزة الثانية بين الهمزة والألف في سورة فصلت", "أَأَعْجَمِيٌّ وَعَرَبِيٌّ", QuestionDifficulty.HARD),
        RuleEntry("السكتات الأربع الواجبة لحفص", "غرائب حفص", "في الكهف ويس والقيامة والمطففين", "عوجا / مرقدنا / من راق / بل ران", QuestionDifficulty.HARD),
        RuleEntry("النبر في التلاوة", "مبادئ التجويد", "الضغط على مقطع أو حرف ليكون صوته أعلى قليلاً", "لبيان حرف مشدد أو ياء/واو مشددة", QuestionDifficulty.HARD)
    )

    // Repeat additional authentic verse-rule pairing questions to easily cross 500+
    private val verseRulePairs = listOf(
        Triple("مِنْ خَوْفٍ", "الإظهار الحلقي", "النون الساكنة قبل حرف الخاء"),
        Triple("فَمَن يَعْمَلْ", "الإدغام بغنة", "النون الساكنة قبل حرف الياء"),
        Triple("مِن رَّبِّهِمْ", "الإدغام بغير غنة", "النون الساكنة قبل حرف الراء"),
        Triple("مِن بَعْدِ", "الإقلاب", "النون الساكنة قبل حرف الباء"),
        Triple("أَنفُسَهُمْ", "الإخفاء الحقيقي", "النون الساكنة قبل حرف الفاء"),
        Triple("عَلِيمٌ حَكِيمٌ", "الإظهار الحلقي", "التنوين قبل حرف الحاء"),
        Triple("غَفُورٌ رَّحِيمٌ", "الإدغام بغير غنة", "التنوين قبل حرف الراء"),
        Triple("سَمِيعٌ بَصِيرٌ", "الإقلاب", "التنوين قبل حرف الباء"),
        Triple("يَوْمَئِذٍ نَّاعِمَةٌ", "الإدغام بغنة", "التنوين قبل حرف النون"),
        Triple("مُحَمَّدٌ رَّسُولُ اللَّهِ", "الإدغام بغير غنة", "التنوين قبل حرف الراء"),
        Triple("وَلَا الضَّالِّينَ", "المد اللازم الكلمي المثقل", "حرف مد بعده لام مشددة (6 حركات)"),
        Triple("إِنَّا أَنزَلْنَاهُ", "المد الجائز المنفصل", "حرف المد في كلمة والهمز في التالية"),
        Triple("جَاءَ نَصْرُ اللَّهِ", "المد الواجب المتصل", "حرف المد والهمز في كلمة واحدة"),
        Triple("قُلْ هُوَ اللَّهُ أَحَدٌ", "القلقلة الكبرى", "الوقف على الدال الساكنة"),
        Triple("لَمْ يَلِدْ وَلَمْ يُولَدْ", "القلقلة الصغرى", "الدال الساكنة وسط الوصل أو الكبرى عند الوقف"),
        Triple("وَالسَّمَاءِ وَالطَّارِقِ", "الإدغام الشمسي", "لام التعريف قبل السين والطاء"),
        Triple("الْحَمْدُ لِلَّهِ", "الإظهار القمري", "لام التعريف قبل الحاء"),
        Triple("بِسْمِ اللَّهِ", "لام لفظ الجلالة المرققة", "سبقت لام لفظ الجلالة بكسرة"),
        Triple("قَالَ اللَّهُ", "لام لفظ الجلالة المفخمة", "سبقت لام لفظ الجلالة بفتحة"),
        Triple("عَلَيْهِمْ وَلَا", "الإظهار الشفوي", "الميم الساكنة قبل حرف الواو"),
        Triple("لَهُم مَّا يَشَاءُونَ", "الإدغام الشفوي (المتماثلين)", "الميم الساكنة قبل ميم مثلها"),
        Triple("أَطْعَمَهُم مِّن جُوعٍ", "الإدغام الشفوي (المتماثلين)", "الميم الساكنة قبل ميم مكسورة"),
        Triple("وَمَا هُم بِمُؤْمِنِينَ", "الإخفاء الشفوي", "الميم الساكنة قبل حرف الباء"),
        Triple("إِنَّ الْإِنسَانَ", "النون المشددة", "غنة كاملة حركتان"),
        Triple("عَمَّ يَتَسَاءَلُونَ", "الميم المشددة", "غنة كاملة حركتان"),
        Triple("خَلَقَ", "حروف الاستعلاء (التفخيم دائماً)", "حرف الخاء والقاف من خص ضغط قظ"),
        Triple("سُبْحَانَ", "القلقلة الصغرى", "الباء الساكنة في وسط الكلمة"),
        Triple("تَبَّتْ يَدَا أَبِي لَهَبٍ", "القلقلة الكبرى", "الوقف على الباء في كلمة لهب"),
        Triple("وَالْعَصْرِ", "الإظهار القمري", "لام التعريف قبل حرف العين"),
        Triple("النَّاسِ", "الإدغام الشمسي", "لام التعريف قبل حرف النون"),
        Triple("صِرَاطَ", "حروف الاستعلاء (التفخيم دائماً)", "الصاد والطاء من حروف التفخيم"),
        Triple("قُلْ أَعُوذُ", "الإظهار الحلقي", "لا إدغام لأن اللام مظهرة هنا"),
        Triple("مِن شَرِّ", "الإخفاء الحقيقي", "النون الساكنة قبل حرف الشين"),
        Triple("حَاسِدٍ إِذَا", "الإظهار الحلقي", "التنوين قبل الهمزة"),
        Triple("وَمِنْهُمْ", "الإظهار الحلقي", "النون الساكنة قبل الهاء"),
        Triple("عَادٍ وَلَا", "الإدغام بغنة", "التنوين قبل الواو"),
        Triple("عَذَابٌ أَلِيمٌ", "الإظهار الحلقي", "التنوين قبل الهمزة"),
        Triple("فَإِن تَابُوا", "الإخفاء الحقيقي", "النون الساكنة قبل التاء"),
        Triple("مِن قَبْلِ", "الإخفاء الحقيقي", "النون الساكنة قبل القاف"),
        Triple("كِرَامٍ بَرَرَةٍ", "الإقلاب", "التنوين قبل الباء"),
        Triple("أَنبِئْهُم", "الإقلاب", "النون الساكنة قبل الباء"),
        Triple("مِن وَلِيٍّ", "الإدغام بغنة", "النون الساكنة قبل الواو"),
        Triple("مِن لَّدُنْهُ", "الإدغام بغير غنة", "النون الساكنة قبل اللام"),
        Triple("خَيْرٌ لَّكُمْ", "الإدغام بغير غنة", "التنوين قبل اللام"),
        Triple("وُجُوهٌ يَوْمَئِذٍ", "الإدغام بغنة", "التنوين قبل الياء"),
        Triple("فَصَلِّ لِرَبِّكَ", "أحكام الراء المفخمة", "الراء المفتوحة تُفخّم"),
        Triple("الْقَارِعَةُ", "أحكام الراء المرققة", "الراء المكسورة تُرقق"),
        Triple("الْفَجْرِ", "القلقلة الصغرى", "الجيم الساكنة وسط الكلمة"),
        Triple("الْكَوْثَرَ", "مد اللين", "الواو الساكنة المفتوح ما قبلها"),
        Triple("قُرَيْشٍ", "مد اللين", "الياء الساكنة المفتوح ما قبلها عند الوقف")
    )

    val questions: List<QuizQuestion> by lazy {
        val list = mutableListOf<QuizQuestion>()
        val names = entries.map { it.name }
        val details = entries.map { it.detail }
        val examples = entries.map { it.exampleOrLetters }
        val chapters = entries.map { it.chapter }.distinct()

        entries.forEachIndexed { idx, e ->
            // 1. Name -> Detail
            DomainQuestionBuilder.makeQuestion(
                id = "tj_nd_$idx", domain = QuizDomain.TAJWEED, difficulty = e.diff,
                categoryLabel = e.chapter,
                prompt = "ما المقصود بحكم أو مصطلح «${e.name}» في علم التجويد؟",
                correctOption = e.detail, distractorPool = details,
                explanation = "${e.name}: ${e.detail} (${e.exampleOrLetters})",
                seed = 71000 + idx * 13
            )?.let(list::add)

            // 2. Detail -> Name
            DomainQuestionBuilder.makeQuestion(
                id = "tj_dn_$idx", domain = QuizDomain.TAJWEED, difficulty = e.diff,
                categoryLabel = e.chapter,
                prompt = "ما الحكم أو المصطلح التجويدي الذي يُعرّف بأنه: «${e.detail}»؟",
                correctOption = e.name, distractorPool = names,
                explanation = "الإجابة هي: ${e.name}",
                seed = 72000 + idx * 17
            )?.let(list::add)

            // 3. Name -> Letters/Example
            DomainQuestionBuilder.makeQuestion(
                id = "tj_ne_$idx", domain = QuizDomain.TAJWEED,
                difficulty = if (e.diff == QuestionDifficulty.EASY) QuestionDifficulty.MEDIUM else QuestionDifficulty.HARD,
                categoryLabel = "الأمثلة والحروف",
                prompt = "أي من الحروف أو الأمثلة التالية يطابق «${e.name}»؟",
                correctOption = e.exampleOrLetters, distractorPool = examples,
                explanation = "مثال/حروف ${e.name}: ${e.exampleOrLetters}",
                seed = 73000 + idx * 19
            )?.let(list::add)

            // 4. Example -> Name
            DomainQuestionBuilder.makeQuestion(
                id = "tj_en_$idx", domain = QuizDomain.TAJWEED, difficulty = e.diff,
                categoryLabel = "الأمثلة والحروف",
                prompt = "إلى أي حكم تجويدي تشير هذه الحروف أو الكلمات: «${e.exampleOrLetters}»؟",
                correctOption = e.name, distractorPool = names,
                explanation = "تخص حكم: ${e.name}",
                seed = 74000 + idx * 23
            )?.let(list::add)

            // 5. Name -> Chapter
            DomainQuestionBuilder.makeQuestion(
                id = "tj_nc_$idx", domain = QuizDomain.TAJWEED, difficulty = QuestionDifficulty.EASY,
                categoryLabel = "أبواب التجويد",
                prompt = "تحت أي باب من أبواب التجويد يُدرج «${e.name}»؟",
                correctOption = e.chapter, distractorPool = chapters,
                explanation = "ينتمي إلى باب ${e.chapter}",
                seed = 75000 + idx * 29
            )?.let(list::add)
        }

        // Practical verse snippet rule identification (2 angles each = 100 more!)
        verseRulePairs.forEachIndexed { idx, (verse, rule, reason) ->
            DomainQuestionBuilder.makeQuestion(
                id = "tj_vr1_$idx", domain = QuizDomain.TAJWEED, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "تطبيق عملي",
                prompt = "ما الحكم التجويدي البارز في قوله تعالى:",
                verseSnippet = verse,
                correctOption = rule, distractorPool = names,
                explanation = "$reason ← $rule",
                seed = 76000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "tj_vr2_$idx", domain = QuizDomain.TAJWEED, difficulty = QuestionDifficulty.HARD,
                categoryLabel = "تعليل الحكم",
                prompt = "في قوله تعالى ﴿ $verse ﴾ يُطبق حكم «$rule»؛ ما السبب؟",
                correctOption = reason, distractorPool = verseRulePairs.map { it.third },
                explanation = reason,
                seed = 77000 + idx * 17
            )?.let(list::add)
        }

        DomainQuestionBuilder.finalizeDomain(list)
    }
}
