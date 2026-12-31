package com.example.data.domains

import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.model.QuizQuestion

object HistoryDomainBank {

    private data class Figure(
        val name: String,
        val title: String,
        val achievement: String,
        val era: String,
        val diff: QuestionDifficulty
    )

    private val figures = listOf(
        Figure("أبو بكر الصديق", "الصديق وأول الخلفاء الراشدين", "جمع القرآن أول مرة ومحاربة المرتدين", "الخلافة الراشدة", QuestionDifficulty.EASY),
        Figure("عمر بن الخطاب", "الفاروق وثاني الخلفاء الراشدين", "التأريخ الهجري وتدوين الدواوين وفتح القدس", "الخلافة الراشدة", QuestionDifficulty.EASY),
        Figure("عثمان بن عفان", "ذو النورين وثالث الخلفاء", "توحيد المصحف ونسخه وتوزيعه على الأمصار", "الخلافة الراشدة", QuestionDifficulty.EASY),
        Figure("علي بن أبي طالب", "أبو الحسن ورابع الخلفاء", "بطل خيبر وباب الحكمة والقضاء بين الصحابة", "الخلافة الراشدة", QuestionDifficulty.EASY),
        Figure("الحسن بن علي", "سبط النبي وسيد شباب أهل الجنة", "تنازل عن الخلافة حقناً لدماء المسلمين (عام الجماعة)", "الخلافة الراشدة", QuestionDifficulty.EASY),
        Figure("خالد بن الوليد", "سيف الله المسلول", "قاد معركة اليرموك والفتوحات بلا هزيمة", "عصر الفتوحات", QuestionDifficulty.EASY),
        Figure("سعد بن أبي وقاص", "فارس الإسلام وقائد القادسية", "فتح المدائن وانتصر على الفرس في القادسية", "عصر الفتوحات", QuestionDifficulty.EASY),
        Figure("عمرو بن العاص", "فاتح مصر وداهية العرب", "فتح مصر وبنى مدينة الفسطاط ومسجدها العريق", "عصر الفتوحات", QuestionDifficulty.EASY),
        Figure("أبو عبيدة بن الجراح", "أمين هذه الأمة", "القائد العام لجيوش فتح الشام ودمشق", "عصر الفتوحات", QuestionDifficulty.EASY),
        Figure("معاذ بن جبل", "أعلم الأمة بالحلال والحرام", "بعثه النبي ﷺ قاضياً وداعياً إلى اليمن", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("أُبي بن كعب", "سيد القراء", "من أشهر كتّاب الوحي وقراء القرآن في المدينة", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("عبد الله بن مسعود", "صاحب السوادين ومقرئ الكوفة", "أول من جهر بالقرآن عند الكعبة", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("عبد الرحمن بن عوف", "أحد العشرة المبشرين والتاجر الصدوق", "آخاه النبي مع سعد بن الربيع وأكثر من الصدقات", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("سعيد بن زيد", "أحد العشرة المبشرين بالجنة", "كان أبوه من الحنفاء وشهد فتح دمشق واليرموك", "الصحابة الكرام", QuestionDifficulty.MEDIUM),
        Figure("طلحة بن عبيد الله", "طلحة الخير والشهيد الحي", "وقى النبي ﷺ بنفسه في غزوة أحد", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("الزبير بن العوام", "حواري رسول الله ﷺ", "أول من سلّ سيفاً في سبيل الله", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("طارق بن زياد", "فاتح الأندلس", "عبر المضيق المعروف باسمه سنة 92 هـ", "العصر الأموي", QuestionDifficulty.EASY),
        Figure("موسى بن نصير", "والي المغرب وقائد فتح الأندلس", "نظم حملات فتح شمال أفريقيا والأندلس", "العصر الأموي", QuestionDifficulty.MEDIUM),
        Figure("عقبة بن نافع", "فاتح إفريقية", "أسس مدينة القيروان في تونس سنة 50 هـ", "العصر الأموي", QuestionDifficulty.EASY),
        Figure("عمر بن عبد العزيز", "خامس الخلفاء الراشدين", "نشر العدل وأمر بالتدوين الرسمي للحديث", "العصر الأموي", QuestionDifficulty.EASY),
        Figure("محمد بن القاسم الثقفي", "فاتح بلاد السند", "فتح السند شاباً وهو في السابعة عشرة من عمره", "العصر الأموي", QuestionDifficulty.MEDIUM),
        Figure("قتيبة بن مسلم", "فاتح بلاد ما وراء النهر", "نشر الإسلام في بخارى وسمرقند وفرغانة", "العصر الأموي", QuestionDifficulty.HARD),
        Figure("هارون الرشيد", "أشهر خلفاء الدولة العباسية", "ازدهرت في عهده بغداد وبدايات بيت الحكمة", "العصر العباسي", QuestionDifficulty.EASY),
        Figure("المأمون العباسي", "راعي حركة الترجمة والعلوم", "وسّع بيت الحكمة في بغداد وجمع المخطوطات", "العصر العباسي", QuestionDifficulty.MEDIUM),
        Figure("صلاح الدين الأيوبي", "بطل حطين ومحرر القدس", "وحّد مصر والشام وحرر بيت المقدس سنة 583 هـ", "الدولة الأيوبية", QuestionDifficulty.EASY),
        Figure("نور الدين زنكي", "الملك العادل والممهّد لتحرير القدس", "وحد بلاد الشام وأقام المنبر لصلاح الدين", "الدولة الزنكية", QuestionDifficulty.MEDIUM),
        Figure("سيف الدين قطز", "قائد معركة عين جالوت", "أوقف زحف المغول وحمى العالم الإسلامي سنة 658 هـ", "الدولة المملوكية", QuestionDifficulty.EASY),
        Figure("الظاهر بيبرس", "أحد أبرز قادة عين جالوت", "أسهم ببسالة في هزيمة المغول وحماية الشام", "الدولة المملوكية", QuestionDifficulty.MEDIUM),
        Figure("ألب أرسلان", "قائد معركة ملاذكرد", "انتصر على البيزنطيين سنة 463 هـ وفتح الأناضول", "السلاجقة", QuestionDifficulty.HARD),
        Figure("يوسف بن تاشفين", "قائد معركة الزلاقة", "نصر المسلمين في الأندلس سنة 479 هـ", "المرابطون", QuestionDifficulty.HARD),
        Figure("أبو حنيفة النعمان", "الإمام الأعظم ومؤسس المذهب الحنفي", "رائد مدرسة الرأي في الكوفة (ت 150 هـ)", "الأئمة الأربعة", QuestionDifficulty.EASY),
        Figure("مالك بن أنس", "إمام دار الهجرة ومؤسس المذهب المالكي", "صاحب كتاب الموطأ وعالم المدينة (ت 179 هـ)", "الأئمة الأربعة", QuestionDifficulty.EASY),
        Figure("محمد بن إدريس الشافعي", "ناصر السنة ومؤسس المذهب الشافعي", "واضع علم أصول الفقه في كتاب الرسالة (ت 204 هـ)", "الأئمة الأربعة", QuestionDifficulty.EASY),
        Figure("أحمد بن حنبل", "إمام أهل السنة ومؤسس المذهب الحنبلي", "ثبت في المحنة وألف المسند الكبير (ت 241 هـ)", "الأئمة الأربعة", QuestionDifficulty.EASY),
        Figure("سعيد بن المسيب", "سيد التابعين وأحد فقهاء المدينة السبعة", "حفظ علم الصحابة وكان أفقه أهل المدينة", "التابعون", QuestionDifficulty.HARD),
        Figure("الحسن البصري", "إمام الوعاظ وزاهد البصرة", "اشتهر بالحكمة والزهد والوعظ الصادق", "التابعون", QuestionDifficulty.MEDIUM),
        Figure("الخوارزمي", "مؤسس علم الجبر والخوارزميات", "ألف كتاب الجبر والمقابلة في بيت الحكمة", "علماء الحضارة", QuestionDifficulty.EASY),
        Figure("ابن الهيثم", "رائد علم البصريات والمنهج التجريبي", "مؤلف كتاب المناظر وتفسير آلية الإبصار", "علماء الحضارة", QuestionDifficulty.EASY),
        Figure("ابن سينا", "الشيخ الرئيس في الطب والفلسفة", "ألف موسوعة القانون في الطب الشهيرة", "علماء الحضارة", QuestionDifficulty.EASY),
        Figure("الإدريسي", "أشهر جغرافيي الحضارة الإسلامية", "رسم خريطة العالم وألف نزهة المشتاق", "علماء الحضارة", QuestionDifficulty.MEDIUM),
        Figure("ابن بطوطة", "أمير الرحالة المسلمين", "جاب العالم الإسلامي في رحلة قاربت 30 عاماً", "علماء الحضارة", QuestionDifficulty.EASY),
        Figure("ابن خلدون", "مؤسس علم الاجتماع وفلسفة التاريخ", "صاحب المقدمة الشهيرة (ت 808 هـ)", "علماء الحضارة", QuestionDifficulty.EASY),
        Figure("الجزري", "رائد الهندسة الميكانيكية والآلات الذاتية", "ابتكر ساعات مائية ومضخات وكتاب الحيل الهندسية", "علماء الحضارة", QuestionDifficulty.HARD),
        Figure("الزهراوي", "أبو الجراحة الحديثة", "اخترع مئات الأدوات الجراحية في الأندلس", "علماء الحضارة", QuestionDifficulty.MEDIUM),
        Figure("فاطمة الفهرية", "مؤسسة جامع القرويين بفاس", "أسست أقدم جامعة مستمرة في العالم سنة 245 هـ", "رائدات الإسلام", QuestionDifficulty.EASY),
        Figure("الشفا بنت عبد الله", "أول معلمة وكاتبة في الإسلام", "عهد إليها عمر بن الخطاب برقابة السوق في المدينة", "رائدات الإسلام", QuestionDifficulty.MEDIUM),
        Figure("رفيدة الأسلمية", "أول ممرضة في الإسلام", "أقامت خيمة طبية لجرحى المسلمين في المسجد النبوي", "رائدات الإسلام", QuestionDifficulty.EASY),
        Figure("الطبري", "إمام المفسرين والمؤرخين", "صاحب تفسير جامع البيان وتاريخ الأمم والملوك", "علماء الحضارة", QuestionDifficulty.MEDIUM),
        Figure("ابن كثير", "المفسر والمؤرخ الدمشقي", "صاحب تفسير القرآن العظيم والبداية والنهاية", "علماء الحضارة", QuestionDifficulty.EASY),
        Figure("ابن تيمية", "شيخ الإسلام والمصلح الدمشقي", "صنف مئات المؤلفات في العقيدة والفقه والتزكية", "علماء الحضارة", QuestionDifficulty.MEDIUM),
        Figure("البيروني", "موسوعي الفلك والجغرافيا", "أول من قاس محيط الأرض بدقة مذهلة في القرن الخامس", "علماء الحضارة", QuestionDifficulty.HARD),
        Figure("القرطبي", "المفسر المالكي الأندلسي", "صاحب تفسير الجامع لأحكام القرآن", "علماء الحضارة", QuestionDifficulty.MEDIUM),
        Figure("بلال بن رباح", "مؤذن الرسول ﷺ", "أول من رفع الأذان وصبر على التعذيب في مكة", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("مصعب بن عمير", "أول سفير في الإسلام", "بعثه النبي ﷺ لدعوة أهل يثرب قبل الهجرة", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("سلمان الفارسي", "صاحب فكرة حفر الخندق", "أشار بحفر الخندق لحماية المدينة في غزوة الأحزاب", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("زيد بن ثابت", "كاتب الوحي ورئيس لجنة جمع القرآن", "كلفه أبو بكر وعثمان بجمع القرآن ونسخه في مصاحف", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("أسامة بن زيد", "حِبّ رسول الله وابن حِبّه", "أمّره النبي ﷺ على جيش الروم وهو ابن ثمانية عشر عاماً", "الصحابة الكرام", QuestionDifficulty.MEDIUM),
        Figure("عبد الله بن عباس", "حبر الأمة وترجمان القرآن", "دعا له النبي ﷺ بالفقه في الدين وتعليم التأويل", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("عبد الله بن عمر", "الفقيه الورع شديد الاتباع للسنة", "من المكثرين في رواية الحديث والفتوى بالمدينة", "الصحابة الكرام", QuestionDifficulty.MEDIUM),
        Figure("أبو هريرة", "أكثر الصحابة رواية للحديث", "حفظ أحاديث النبي ﷺ وروى أكثر من خمسة آلاف حديث", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("أنس بن مالك", "خادم رسول الله ﷺ عشر سنين", "عاصر النبي بالمدينة وروى الكثير من شمائله وآدابه", "الصحابة الكرام", QuestionDifficulty.EASY),
        Figure("أسماء بنت أبي بكر", "ذات النطاقين", "جهزت الزاد للنبي ﷺ وأبيها في طريق الهجرة إلى المدينة", "رائدات الإسلام", QuestionDifficulty.EASY),
        Figure("نسيبة بنت كعب (أم عمارة)", "الصحابية الفدائية في غزوة أحد", "دافعت عن النبي ﷺ ببسالة حتى أُصيبت بعدة جراح", "رائدات الإسلام", QuestionDifficulty.MEDIUM),
        Figure("محمد الفاتح", "فاتح القسطنطينية", "أدخل الجيش والسفن إلى القرن الذهبي وفتح المدينة سنة 857 هـ", "العصر العثماني", QuestionDifficulty.EASY)
    )

    private data class HistoricEvent(
        val name: String,
        val yearHijri: String,
        val location: String,
        val result: String,
        val diff: QuestionDifficulty
    )

    private val battlesAndEras = listOf(
        HistoricEvent("معركة اليمامة", "11 هـ", "نجد", "انتصار المسلمين في حروب الردة واستشهاد كثير من الحفاظ", QuestionDifficulty.MEDIUM),
        HistoricEvent("معركة أجنادين", "13 هـ", "فلسطين", "أول معركة كبيرة فاصلة ضد البيزنطيين في الشام", QuestionDifficulty.HARD),
        HistoricEvent("معركة القادسية", "15 هـ", "العراق", "انتصار سعد بن أبي وقاص وسقوط قوة الفرس الساسانيين", QuestionDifficulty.EASY),
        HistoricEvent("معركة اليرموك", "15 هـ", "بلاد الشام", "نصر خالد بن الوليد وأبي عبيدة الحاسم على الروم", QuestionDifficulty.EASY),
        HistoricEvent("فتح بيت المقدس", "15 أو 16 هـ", "القدس", "تسلم عمر بن الخطاب مفاتيح القدس وكتب العهدة العمرية", QuestionDifficulty.EASY),
        HistoricEvent("معركة نهاوند (فتح الفتوح)", "21 هـ", "بلاد فارس", "الانتصار النهائي على الدولة الساسانية", QuestionDifficulty.MEDIUM),
        HistoricEvent("فتح مصر وبناء الفسطاط", "20 - 21 هـ", "مصر", "دخول عمرو بن العاص مصر صلحاً بعد فتح حصن بابليون", QuestionDifficulty.EASY),
        HistoricEvent("معركة ذات الصواري", "34 هـ", "البحر المتوسط", "أول معركة بحرية كبرى ينتصر فيها المسلمون", QuestionDifficulty.MEDIUM),
        HistoricEvent("تأسيس مدينة القيروان", "50 هـ", "تونس", "بناها عقبة بن نافع كقاعدة لنشر الإسلام في المغرب", QuestionDifficulty.MEDIUM),
        HistoricEvent("فتح الأندلس (وادي لكة)", "92 هـ", "إسبانيا", "انتصار طارق بن زياد ودخول الإسلام أوروبا الغربية", QuestionDifficulty.EASY),
        HistoricEvent("بناء مدينة بغداد (مدينة السلام)", "145 هـ", "العراق", "أسسها الخليفة أبو جعفر المنصور عاصمةً للعباسيين", QuestionDifficulty.EASY),
        HistoricEvent("تأسيس جامع القرويين", "245 هـ", "فاس بالمغرب", "بنته فاطمة الفهرية ليكون منارة علمية عالمية", QuestionDifficulty.EASY),
        HistoricEvent("بناء الجامع الأزهر", "359 هـ", "القاهرة", "من أعرق المساجد والجامعات الإسلامية عبر التاريخ", QuestionDifficulty.EASY),
        HistoricEvent("معركة ملاذكرد", "463 هـ", "الأناضول", "نصر السلاجقة بقيادة ألب أرسلان على البيزنطيين", QuestionDifficulty.HARD),
        HistoricEvent("معركة الزلاقة", "479 هـ", "الأندلس", "نصر المرابطين بقيادة يوسف بن تاشفين", QuestionDifficulty.HARD),
        HistoricEvent("معركة حطين", "583 هـ", "طبريا بفلسطين", "نصر صلاح الدين الحاسم وتحرير بيت المقدس", QuestionDifficulty.EASY),
        HistoricEvent("سقوط بغداد بيد المغول", "656 هـ", "بغداد", "نهاية الخلافة العباسية في بغداد وتدمير المكتبات", QuestionDifficulty.MEDIUM),
        HistoricEvent("معركة عين جالوت", "658 هـ", "فلسطين", "أول هزيمة كبرى للمغول بقيادة قطز وبيبرس", QuestionDifficulty.EASY),
        HistoricEvent("فتح القسطنطينية", "857 هـ (1453 م)", "إسطنبول", "فتحها السلطان محمد الفاتح وهو في عمر 21 عاماً", QuestionDifficulty.EASY),
        HistoricEvent("بداية التقويم الهجري", "17 هـ (عملياً)", "المدينة المنورة", "اعتمده عمر بن الخطاب بدءاً من هجرة النبي ﷺ", QuestionDifficulty.EASY)
    )

    val questions: List<QuizQuestion> by lazy {
        val list = mutableListOf<QuizQuestion>()
        val fNames = figures.map { it.name }
        val fTitles = figures.map { it.title }
        val fAchievements = figures.map { it.achievement }
        val fEras = figures.map { it.era }.distinct()

        // 52 figures × 6 angles = ~312 questions
        figures.forEachIndexed { idx, f ->
            DomainQuestionBuilder.makeQuestion(
                id = "hs_tn_$idx", domain = QuizDomain.HISTORY, difficulty = f.diff,
                categoryLabel = f.era,
                prompt = "من هي الشخصية الإسلامية التي لُقبت بـ «${f.title}»؟",
                correctOption = f.name, distractorPool = fNames,
                explanation = "${f.name}: ${f.title}",
                seed = 121000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hs_nt_$idx", domain = QuizDomain.HISTORY, difficulty = f.diff,
                categoryLabel = f.era,
                prompt = "ما اللقب أو الوصف الذي اشتهر به «${f.name}»؟",
                correctOption = f.title, distractorPool = fTitles,
                explanation = "${f.name}: ${f.title}",
                seed = 122000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hs_an_$idx", domain = QuizDomain.HISTORY, difficulty = f.diff,
                categoryLabel = "الإنجازات والمواقف",
                prompt = "من صاحب هذا الإنجاز في التاريخ الإسلامي: «${f.achievement}»؟",
                correctOption = f.name, distractorPool = fNames,
                explanation = "${f.name} — ${f.achievement}",
                seed = 123000 + idx * 19
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hs_na_$idx", domain = QuizDomain.HISTORY, difficulty = f.diff,
                categoryLabel = "الإنجازات والمواقف",
                prompt = "ما أبرز إنجاز أو أثر لـ «${f.name}»؟",
                correctOption = f.achievement, distractorPool = fAchievements,
                explanation = "${f.name}: ${f.achievement}",
                seed = 124000 + idx * 23
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hs_ne_$idx", domain = QuizDomain.HISTORY, difficulty = QuestionDifficulty.EASY,
                categoryLabel = "العصور والطبقات",
                prompt = "إلى أي عصر أو طبقة ينتمي «${f.name}»؟",
                correctOption = f.era, distractorPool = fEras,
                explanation = "ينتمي ${f.name} إلى ${f.era}",
                seed = 125000 + idx * 29
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hs_mix_$idx", domain = QuizDomain.HISTORY, difficulty = QuestionDifficulty.HARD,
                categoryLabel = "اختبار الدقة",
                prompt = "في فئة «${f.era}»، من يجمع بين لقب (${f.title}) وإنجاز (${f.achievement})؟",
                correctOption = f.name, distractorPool = fNames,
                explanation = "هو ${f.name}",
                seed = 126000 + idx * 31
            )?.let(list::add)
        }

        // 20 battles & eras × 5 angles = 100 questions
        val eNames = battlesAndEras.map { it.name }
        val eYears = battlesAndEras.map { it.yearHijri }.distinct()
        val eLocs = battlesAndEras.map { it.location }.distinct()
        val eRes = battlesAndEras.map { it.result }

        battlesAndEras.forEachIndexed { idx, e ->
            DomainQuestionBuilder.makeQuestion(
                id = "hs_by_$idx", domain = QuizDomain.HISTORY, difficulty = e.diff,
                categoryLabel = "التواريخ الفاصلة",
                prompt = "في أي سنة هجرية وقع حدث «${e.name}»؟",
                correctOption = e.yearHijri, distractorPool = eYears,
                explanation = "${e.name}: ${e.yearHijri} (${e.location})",
                seed = 127000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hs_bl_$idx", domain = QuizDomain.HISTORY, difficulty = e.diff,
                categoryLabel = "المواقع التاريخية",
                prompt = "أين وقع «${e.name}»؟",
                correctOption = e.location, distractorPool = eLocs,
                explanation = "${e.name} في ${e.location}",
                seed = 128000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hs_br_$idx", domain = QuizDomain.HISTORY, difficulty = e.diff,
                categoryLabel = "النتائج والآثار",
                prompt = "ما النتيجة الأبرز لحدث «${e.name}»؟",
                correctOption = e.result, distractorPool = eRes,
                explanation = "${e.name}: ${e.result}",
                seed = 129000 + idx * 19
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hs_rb_$idx", domain = QuizDomain.HISTORY, difficulty = e.diff,
                categoryLabel = "معارك وفتوحات",
                prompt = "أي حدث تاريخي إسلامي نتج عنه: «${e.result}»؟",
                correctOption = e.name, distractorPool = eNames,
                explanation = "الحدث هو: ${e.name} (${e.yearHijri})",
                seed = 130000 + idx * 23
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hs_lb_$idx", domain = QuizDomain.HISTORY, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "جغرافيا التاريخ",
                prompt = "أي من هذه الأحداث وقع في «${e.location}» سنة ${e.yearHijri}؟",
                correctOption = e.name, distractorPool = eNames,
                explanation = "${e.name} في ${e.location}",
                seed = 131000 + idx * 29
            )?.let(list::add)
        }

        // Cross-check era comparisons for figures (gives 100+ more distinct authentic questions!)
        val tenPromised = setOf(
            "أبو بكر الصديق", "عمر بن الخطاب", "عثمان بن عفان", "علي بن أبي طالب",
            "طلحة بن عبيد الله", "الزبير بن العوام", "عبد الرحمن بن عوف", "سعد بن أبي وقاص",
            "سعيد بن زيد", "أبو عبيدة بن الجراح"
        )
        figures.forEachIndexed { idx, f ->
            val inTen = f.name in tenPromised
            val oppTen = figures.filter { (it.name in tenPromised) != inTen }.map { it.name }
            DomainQuestionBuilder.makeQuestion(
                id = "hs_ten_$idx", domain = QuizDomain.HISTORY, difficulty = QuestionDifficulty.EASY,
                categoryLabel = "العشرة المبشرون",
                prompt = if (inTen) "أي من الشخصيات التالية من العشرة المبشرين بالجنة؟"
                else "أي من الشخصيات التالية ليس من العشرة المبشرين بالجنة (مع جلالته وفضله)؟",
                correctOption = f.name, distractorPool = oppTen,
                explanation = "العشرة المبشرون: الخلفاء الأربعة وطلحة والزبير وعبد الرحمن وسعد وسعيد وأبو عبيدة",
                seed = 132000 + idx * 13
            )?.let(list::add)

            val otherEra = figures.filter { it.era != f.era }.map { it.name }
            DomainQuestionBuilder.makeQuestion(
                id = "hs_eraq_$idx", domain = QuizDomain.HISTORY, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "تمييز العصور",
                prompt = "اختر الشخصية التي تنتمي تحديداً إلى «${f.era}» وتشتهر بـ (${f.title}):",
                correctOption = f.name, distractorPool = otherEra,
                explanation = "${f.name} من أعلام ${f.era}",
                seed = 133000 + idx * 17
            )?.let(list::add)
        }

        DomainQuestionBuilder.finalizeDomain(list)
    }
}
