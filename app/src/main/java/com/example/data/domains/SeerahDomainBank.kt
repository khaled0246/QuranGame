package com.example.data.domains

import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.model.QuizQuestion

object SeerahDomainBank {

    private data class SeerahEvent(
        val title: String,
        val timeLabel: String,
        val place: String,
        val summary: String,
        val diff: QuestionDifficulty
    )

    private val events = listOf(
        SeerahEvent("عام الفيل ومولد النبي ﷺ", "571 م (ربيع الأول)", "مكة المكرمة", "وُلد النبي محمد ﷺ في عام الفيل يتيماً", QuestionDifficulty.EASY),
        SeerahEvent("الرضاعة في بادية بني سعد", "السنوات الأولى", "بادية بني سعد", "أرضعته حليمة السعدية وحصلت بركات كثيرة في بيتها", QuestionDifficulty.EASY),
        SeerahEvent("حادثة شق الصدر الأولى", "4 سنوات", "بادية بني سعد", "شق جبريل صدره ﷺ وغسل قلبه بماء زمزم", QuestionDifficulty.EASY),
        SeerahEvent("وفاة السيدة آمنة بنت وهب", "6 سنوات", "الأبواء", "توفيت أم النبي ﷺ في طريق العودة من المدينة إلى مكة", QuestionDifficulty.EASY),
        SeerahEvent("كفالة الجد عبد المطلب", "6 - 8 سنوات", "مكة المكرمة", "رعى عبد المطلب حفيده حتى توفي والنبي ابن 8 سنين", QuestionDifficulty.EASY),
        SeerahEvent("كفالة العم أبي طالب", "8 سنوات", "مكة المكرمة", "كفله عمه أبو طالب ونصره وحماه في حياته", QuestionDifficulty.EASY),
        SeerahEvent("رحلة الشام ولقاء بحيرا", "12 سنة", "بصرى الشام", "رأى الراهب بحيرا علامات النبوة في وجه النبي ﷺ", QuestionDifficulty.MEDIUM),
        SeerahEvent("حلف الفضول", "قبل البعثة", "دار عبد الله بن جدعان بمكة", "حلف لنصرة المظلوم شهد فيه النبي ﷺ وهو شاب", QuestionDifficulty.MEDIUM),
        SeerahEvent("زواج النبي ﷺ من خديجة", "25 سنة", "مكة المكرمة", "تزوج السيدة خديجة رضي الله عنها وأنجب منها أكثر أبنائه", QuestionDifficulty.EASY),
        SeerahEvent("تحكيم وضع الحجر الأسود", "35 سنة", "الكعبة المشرفة", "وضع الحجر على رداء حملته القبائل جميعاً حقناً للدماء", QuestionDifficulty.EASY),
        SeerahEvent("نزول الوحي أول مرة", "40 سنة (رمضان)", "غار حراء", "نزل جبريل بقوله تعالى: اقرأ باسم ربك الذي خلق", QuestionDifficulty.EASY),
        SeerahEvent("الدعوة السرية", "3 سنوات", "دار الأرقم بن أبي الأرقم", "بدأ الإسلام بأبي بكر وخديجة وعلي وزيد رضي الله عنهم", QuestionDifficulty.EASY),
        SeerahEvent("الجهر بالدعوة", "السنة 4 من البعثة", "جبل الصفا بمكة", "صعد النبي ﷺ الصفا ودعا عشيرته إلى التوحيد", QuestionDifficulty.EASY),
        SeerahEvent("الهجرة الأولى إلى الحبشة", "السنة 5 من البعثة", "الحبشة (النجاشي)", "فرار الصحابة بدينهم إلى ملك عادل لا يُظلم عنده أحد", QuestionDifficulty.EASY),
        SeerahEvent("إسلام حمزة وعمر رضي الله عنهما", "السنة 6 من البعثة", "مكة المكرمة", "أعز الله بهما الإسلام وقوي أمر المسلمين في مكة", QuestionDifficulty.EASY),
        SeerahEvent("الحصار في شعب أبي طالب", "السنة 7 - 10 من البعثة", "شعب أبي طالب", "مقاطعة ظالمة دامت ثلاث سنوات صبر فيها المسلمون", QuestionDifficulty.MEDIUM),
        SeerahEvent("عام الحزن", "السنة 10 من البعثة", "مكة المكرمة", "توفي فيه عمه أبو طالب وزوجته خديجة رضي الله عنها", QuestionDifficulty.EASY),
        SeerahEvent("الرحلة إلى الطائف", "السنة 10 من البعثة", "الطائف", "خرج ﷺ يدعو ثقيفاً فآذوه ودعا لهم بالهداية لا بالهلاك", QuestionDifficulty.EASY),
        SeerahEvent("الإسراء والمعراج", "قبل الهجرة", "المسجد الأقصى والسماوات العلى", "أُسري بالنبي ﷺ ليلاً وفُرضت الصلوات الخمس", QuestionDifficulty.EASY),
        SeerahEvent("بيعة العقبة الأولى", "السنة 12 من البعثة", "العقبة بمنى", "بايع فيها 12 رجلاً من الأنصار وأُرسل معهم مصعب بن عمير", QuestionDifficulty.MEDIUM),
        SeerahEvent("بيعة العقبة الثانية", "السنة 13 من البعثة", "العقبة بمنى", "بايع فيها 73 رجلاً وامرأتان على النصرة والحماية", QuestionDifficulty.MEDIUM),
        SeerahEvent("الهجرة النبوية واختباء الغار", "1 هـ (622 م)", "غار ثور", "مكث ﷺ مع أبي بكر ثلاث ليالٍ يتلو الله فيهما السكينة", QuestionDifficulty.EASY),
        SeerahEvent("بناء مسجد قباء", "1 هـ (ربيع الأول)", "قباء بالمدينة", "أول مسجد أُسس على التقوى في الإسلام", QuestionDifficulty.EASY),
        SeerahEvent("بناء المسجد النبوي", "1 هـ", "المدينة المنورة", "مركز العبادة والدعوة والتعليم وقيادة الدولة", QuestionDifficulty.EASY),
        SeerahEvent("المؤاخاة بين المهاجرين والأنصار", "1 هـ", "المدينة المنورة", "أخوة إيمانية فريدة جمعت أهل مكة والمدينة", QuestionDifficulty.EASY),
        SeerahEvent("وثيقة المدينة (الصحيفة)", "1 هـ", "المدينة المنورة", "أول دستور ينظم الحقوق والواجبات بين سكان المدينة", QuestionDifficulty.MEDIUM),
        SeerahEvent("تحويل القبلة إلى الكعبة", "2 هـ (شعبان)", "مسجد القبلتين بالمدينة", "تحول المسلمون في الصلاة من بيت المقدس إلى الكعبة", QuestionDifficulty.EASY),
        SeerahEvent("فرض صيام رمضان وزكاة الفطر", "2 هـ", "المدينة المنورة", "شُرع صوم شهر رمضان في السنة الثانية للهجرة", QuestionDifficulty.EASY),
        SeerahEvent("غزوة بدر الكبرى (يوم الفرقان)", "2 هـ (17 رمضان)", "بدر", "أول انتصار حاسم للمسلمين بـ 313 مقاتلاً على ألف من قريش", QuestionDifficulty.EASY),
        SeerahEvent("غزوة أحد", "3 هـ (شوال)", "جبل أحد بالمدينة", "استُشهد فيها حمزة بن عبد المطلب وتعلم المسلمون طاعة القائد", QuestionDifficulty.EASY),
        SeerahEvent("غزوة بني النضير", "4 هـ", "المدينة المنورة", "أُجلي فيها بنو النضير بعد محاولة غدرهم بالنبي ﷺ", QuestionDifficulty.HARD),
        SeerahEvent("غزوة الخندق (الأحزاب)", "5 هـ (شوال)", "أطراف المدينة", "أشار سلمان الفارسي بحفر الخندق فانهزمت الأحزاب", QuestionDifficulty.EASY),
        SeerahEvent("صلح الحديبية", "6 هـ (ذو القعدة)", "الحديبية قرب مكة", "هدنة عشر سنوات سماها القرآن فتحاً مبيناً", QuestionDifficulty.EASY),
        SeerahEvent("بيعة الرضوان", "6 هـ", "تحت الشجرة بالحديبية", "بايع الصحابة على الثبات عند إشاعة مقتل عثمان", QuestionDifficulty.MEDIUM),
        SeerahEvent("إرسال رسائل الدعوة للملوك", "6 - 7 هـ", "خارج الجزيرة العربية", "راسل ﷺ هرقل وكسرى والمقوقس والنجاشي يدعوهم للإسلام", QuestionDifficulty.MEDIUM),
        SeerahEvent("غزوة خيبر", "7 هـ (المحرم)", "خيبر شمال المدينة", "فتح الله حصون خيبر وعلى رأسها حصن القموص بيد علي", QuestionDifficulty.MEDIUM),
        SeerahEvent("عمرة القضاء", "7 هـ (ذو القعدة)", "مكة المكرمة", "اعتمر النبي ﷺ والصحابة ثلاثة أيام وفق شروط الحديبية", QuestionDifficulty.MEDIUM),
        SeerahEvent("غزوة مؤتة", "8 هـ (جمادى الأولى)", "مؤتة بالأردن", "قادها زيد ثم جعفر ثم ابن رواحة ثم خالد سيف الله", QuestionDifficulty.MEDIUM),
        SeerahEvent("فتح مكة الأعظم", "8 هـ (رمضان)", "مكة المكرمة", "دخلها ﷺ متواضعاً وعفا عن أهلها قائلاً اذهبوا فأنتم الطلقاء", QuestionDifficulty.EASY),
        SeerahEvent("غزوة حنين", "8 هـ (شوال)", "وادي حنين", "واجه المسلمون هوازن وثقيفاً ونزل النصر بعد ثبات القلة", QuestionDifficulty.MEDIUM),
        SeerahEvent("غزوة تبوك (جيش العسرة)", "9 هـ (رجب)", "تبوك شمال الجزيرة", "آخر غزوة قادها النبي ﷺ بنفسه في حر شديد", QuestionDifficulty.EASY),
        SeerahEvent("عام الوفود", "9 هـ", "المدينة المنورة", "توافدت قبائل العرب إلى المدينة تدخل في دين الله أفواجاً", QuestionDifficulty.MEDIUM),
        SeerahEvent("حجة الوداع", "10 هـ (ذو الحجة)", "عرفة ومكة", "خطب ﷺ خطبته الجامعة في حقوق الإنسان والمرأة والمال", QuestionDifficulty.EASY),
        SeerahEvent("وفاة النبي ﷺ", "11 هـ (12 ربيع الأول)", "حجرة عائشة بالمدينة", "توفي ﷺ وعمره 63 عاماً بعد أن أدى الأمانة وبلغ الرسالة", QuestionDifficulty.EASY)
    )

    private data class SeerahPerson(val name: String, val role: String, val diff: QuestionDifficulty)

    private val people = listOf(
        SeerahPerson("آمنة بنت وهب", "أم النبي محمد ﷺ", QuestionDifficulty.EASY),
        SeerahPerson("عبد الله بن عبد المطلب", "والد النبي ﷺ توفي قبل مولده", QuestionDifficulty.EASY),
        SeerahPerson("حليمة السعدية", "مرضعة النبي ﷺ في بادية بني سعد", QuestionDifficulty.EASY),
        SeerahPerson("أم أيمن (بركة)", "حاضنة النبي ﷺ وورثها من أبيه", QuestionDifficulty.MEDIUM),
        SeerahPerson("عبد المطلب", "جد النبي ﷺ وكفيله بعد أمه", QuestionDifficulty.EASY),
        SeerahPerson("أبو طالب", "عم النبي ﷺ الذي حماه ونصره بمكة", QuestionDifficulty.EASY),
        SeerahPerson("خديجة بنت خويلد", "أول زوجات النبي ﷺ وأول من آمن به", QuestionDifficulty.EASY),
        SeerahPerson("أبو بكر الصديق", "أول من آمن من الرجال وصاحب الغار", QuestionDifficulty.EASY),
        SeerahPerson("علي بن أبي طالب", "أول من آمن من الصبيان وفدى النبي ليلة الهجرة", QuestionDifficulty.EASY),
        SeerahPerson("زيد بن حارثة", "أول من آمن من الموالي والوحيد المذكور اسمه بالقرآن من الصحابة", QuestionDifficulty.EASY),
        SeerahPerson("ورقة بن نوفل", "ابن عم خديجة الذي بشر النبي ﷺ بأنه الناموس الأكبر", QuestionDifficulty.EASY),
        SeerahPerson("سلمان الفارسي", "أشار بحفر الخندق في غزوة الأحزاب", QuestionDifficulty.EASY),
        SeerahPerson("مصعب بن عمير", "أول سفير في الإسلام أُرسل للمدينة", QuestionDifficulty.EASY),
        SeerahPerson("بلال بن رباح", "أول مؤذن في الإسلام ومؤذن الرسول ﷺ", QuestionDifficulty.EASY),
        SeerahPerson("حسان بن ثابت", "شاعر الرسول ﷺ الذي دافع عن الإسلام بشعره", QuestionDifficulty.EASY),
        SeerahPerson("خالد بن الوليد", "سيف الله المسلول الذي أنقذ الجيش في مؤتة", QuestionDifficulty.EASY),
        SeerahPerson("عبد الله بن أريقط", "دليل النبي ﷺ وأبي بكر في طريق الهجرة", QuestionDifficulty.HARD),
        SeerahPerson("أسماء بنت أبي بكر", "ذات النطاقين التي حملت الطعام لغار ثور", QuestionDifficulty.EASY),
        SeerahPerson("سراقة بن مالك", "تتبع النبي ﷺ في الهجرة فوعده بسواري كسرى", QuestionDifficulty.MEDIUM),
        SeerahPerson("النجاشي (أصحمة)", "ملك الحبشة العادل الذي آوى المهاجرين وأسلم", QuestionDifficulty.EASY),
        SeerahPerson("المطعم بن عدي", "أجار النبي ﷺ عند دخوله مكة عائداً من الطائف", QuestionDifficulty.HARD),
        SeerahPerson("سمية بنت خياط", "أول شهيدة في الإسلام", QuestionDifficulty.EASY),
        SeerahPerson("جعفر بن أبي طالب", "ذو الجناحين ومتحدث المسلمين أمام النجاشي", QuestionDifficulty.EASY),
        SeerahPerson("فاطمة الزهراء", "أصغر بنات النبي ﷺ وسيدة نساء أهل الجنة", QuestionDifficulty.EASY),
        SeerahPerson("إبراهيم ابن النبي ﷺ", "أنجبته مارية القبطية وتوفي طفلاً يوم كسوف الشمس", QuestionDifficulty.MEDIUM),
        SeerahPerson("العباس بن عبد المطلب", "عم النبي ﷺ وصاحب الصوت الجهوري في حنين", QuestionDifficulty.MEDIUM),
        SeerahPerson("حمزة بن عبد المطلب", "سيد الشهداء وأسد الله ورسوله", QuestionDifficulty.EASY),
        SeerahPerson("سعد بن معاذ", "سيد الأوس الذي اهتز لموته عرش الرحمن", QuestionDifficulty.MEDIUM),
        SeerahPerson("حذيفة بن اليمان", "أمين سر رسول الله ﷺ وصاحب خبر الأحزاب ليلاً", QuestionDifficulty.MEDIUM),
        SeerahPerson("زيد بن ثابت", "كاتب الوحي الجامع للمصحف بأمر أبي بكر وعثمان", QuestionDifficulty.EASY),
        SeerahPerson("أنس بن مالك", "خادم النبي ﷺ عشر سنين وأكثر الرواة عمراً", QuestionDifficulty.EASY),
        SeerahPerson("عبد الله بن مسعود", "أول من جهر بالقرآن في مكة من الصحابة", QuestionDifficulty.MEDIUM),
        SeerahPerson("أبو عبيدة بن الجراح", "أمين هذه الأمة", QuestionDifficulty.EASY),
        SeerahPerson("طلحة بن عبيد الله", "الشهيد الحي وفدى النبي ﷺ بيده يوم أحد", QuestionDifficulty.MEDIUM),
        SeerahPerson("الزبير بن العوام", "حواري رسول الله ﷺ", QuestionDifficulty.EASY),
        SeerahPerson("نسيبة بنت كعب (أم عمارة)", "دافعت عن النبي ﷺ ببسالة يوم أحد", QuestionDifficulty.MEDIUM),
        SeerahPerson("صفية بنت عبد المطلب", "عمة النبي ﷺ وأول من قتل مشركاً يوم الخندق", QuestionDifficulty.HARD),
        SeerahPerson("أبو أيوب الأنصاري", "نزل النبي ﷺ في بيته عند وصوله المدينة", QuestionDifficulty.EASY),
        SeerahPerson("البراء بن مالك", "اقتحم حديقة الموت باليمامة بشجاعة فائقة", QuestionDifficulty.HARD),
        SeerahPerson("عكاشة بن محصن", "بشره النبي ﷺ بأنه من السبعين ألفاً بلا حساب", QuestionDifficulty.HARD),
        SeerahPerson("عثمان بن طلحة", "سادن الكعبة الذي رد إليه النبي ﷺ مفتاحها يوم الفتح", QuestionDifficulty.HARD),
        SeerahPerson("عبد الله بن سلام", "عالم يهودي أسلم عند قدوم النبي ﷺ المدينة", QuestionDifficulty.MEDIUM),
        SeerahPerson("سهيل بن عمرو", "فاوض عن قريش في صلح الحديبية ثم أسلم وحسن إسلامه", QuestionDifficulty.HARD),
        SeerahPerson("أسامة بن زيد", "أصغر قائد جيش أمّره النبي ﷺ للغزو قبل وفاته", QuestionDifficulty.MEDIUM),
        SeerahPerson("سعد بن أبي وقاص", "أول من رمى بسهم في سبيل الله ودعا له النبي", QuestionDifficulty.EASY),
        SeerahPerson("الأرقم بن أبي الأرقم", "صاحب الدار التي اتخذها المسلمون مقراً سرياً بمكة", QuestionDifficulty.EASY),
        SeerahPerson("عامر بن فهيرة", "راعٍ يمحو آثار أقدام النبي ﷺ وأبي بكر نحو غار ثور", QuestionDifficulty.HARD),
        SeerahPerson("عداس", "غلام نينوى النصراني الذي قبل قدمي النبي ﷺ بالطائف", QuestionDifficulty.HARD)
    )

    val questions: List<QuizQuestion> by lazy {
        val list = mutableListOf<QuizQuestion>()
        val eTitles = events.map { it.title }
        val eTimes = events.map { it.timeLabel }.distinct()
        val ePlaces = events.map { it.place }.distinct()
        val eSummaries = events.map { it.summary }

        // Events × 6 distinct angles = 264 questions
        events.forEachIndexed { idx, e ->
            DomainQuestionBuilder.makeQuestion(
                id = "sr_et_$idx", domain = QuizDomain.SEERAH, difficulty = e.diff,
                categoryLabel = "التاريخ النبوي",
                prompt = "متى وقع حدث «${e.title}» في السيرة النبوية؟",
                correctOption = e.timeLabel, distractorPool = eTimes,
                explanation = "${e.title}: ${e.timeLabel} — ${e.place}",
                seed = 81000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "sr_ep_$idx", domain = QuizDomain.SEERAH, difficulty = e.diff,
                categoryLabel = "الأماكن والمعالم",
                prompt = "أين وقع حدث «${e.title}»؟",
                correctOption = e.place, distractorPool = ePlaces,
                explanation = "مكان ${e.title}: ${e.place}",
                seed = 82000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "sr_es_$idx", domain = QuizDomain.SEERAH, difficulty = e.diff,
                categoryLabel = "أحداث السيرة",
                prompt = "ما أبرز ما ميز «${e.title}»؟",
                correctOption = e.summary, distractorPool = eSummaries,
                explanation = "${e.title}: ${e.summary}",
                seed = 83000 + idx * 19
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "sr_se_$idx", domain = QuizDomain.SEERAH, difficulty = e.diff,
                categoryLabel = "أحداث السيرة",
                prompt = "أي حدث في السيرة النبوية يوافق هذا الوصف: «${e.summary}»؟",
                correctOption = e.title, distractorPool = eTitles,
                explanation = "الحدث هو: ${e.title} (${e.timeLabel})",
                seed = 84000 + idx * 23
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "sr_pe_$idx", domain = QuizDomain.SEERAH, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "جغرافيا السيرة",
                prompt = "أي من أحداث السيرة النبوية ارتبط بمكان «${e.place}» وكان (${e.timeLabel})؟",
                correctOption = e.title, distractorPool = eTitles,
                explanation = "${e.title} في ${e.place}",
                seed = 85000 + idx * 29
            )?.let(list::add)

            if (idx < events.lastIndex) {
                val next = events[idx + 1]
                DomainQuestionBuilder.makeQuestion(
                    id = "sr_ord_$idx", domain = QuizDomain.SEERAH, difficulty = QuestionDifficulty.HARD,
                    categoryLabel = "تسلسل السيرة",
                    prompt = "أي حدث تلا «${e.title}» مباشرةً في تسلسل أبرز أحداث السيرة؟",
                    correctOption = next.title, distractorPool = eTitles.filter { it != e.title },
                    explanation = "${next.title} (${next.timeLabel}) جاء بعد ${e.title}",
                    seed = 86000 + idx * 31
                )?.let(list::add)
            }
        }

        // People × 3 distinct angles = 144 questions
        val pNames = people.map { it.name }
        val pRoles = people.map { it.role }

        people.forEachIndexed { idx, p ->
            DomainQuestionBuilder.makeQuestion(
                id = "sr_pr_$idx", domain = QuizDomain.SEERAH, difficulty = p.diff,
                categoryLabel = "شخصيات السيرة",
                prompt = "من هي الشخصية النبوية أو الصحابية صاحبة هذا الدور: «${p.role}»؟",
                correctOption = p.name, distractorPool = pNames,
                explanation = "${p.name}: ${p.role}",
                seed = 87000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "sr_nr_$idx", domain = QuizDomain.SEERAH, difficulty = p.diff,
                categoryLabel = "شخصيات السيرة",
                prompt = "ما دور أو مكانة «${p.name}» في السيرة النبوية؟",
                correctOption = p.role, distractorPool = pRoles,
                explanation = "${p.name}: ${p.role}",
                seed = 88000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "sr_vp_$idx", domain = QuizDomain.SEERAH, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "تمييز الشخصيات",
                prompt = "اختر الاسم الصحيح المرتبط بعبارة السيرة التالية: (${p.role})",
                correctOption = p.name, distractorPool = pNames,
                explanation = "الشخصية المقصودة هي ${p.name}",
                seed = 89000 + idx * 19
            )?.let(list::add)
        }

        // Extra Makkah vs Madinah stage classification for all events (44) + Battle / Non-battle + Person era = ~120+ more!
        events.forEachIndexed { idx, e ->
            val isHijri = e.timeLabel.contains("هـ")
            val oppositeTitles = events.filter { it.timeLabel.contains("هـ") != isHijri }.map { it.title }
            DomainQuestionBuilder.makeQuestion(
                id = "sr_stg_$idx", domain = QuizDomain.SEERAH, difficulty = QuestionDifficulty.EASY,
                categoryLabel = "العهد المكي والمدني",
                prompt = if (isHijri) "أي من الأحداث التالية وقع في العهد المدني (بعد الهجرة)؟"
                else "أي من الأحداث التالية وقع في العهد المكي (قبل الهجرة)؟",
                correctOption = e.title, distractorPool = oppositeTitles,
                explanation = "وقع «${e.title}» في ${e.timeLabel}",
                seed = 90000 + idx * 23
            )?.let(list::add)

            val isGhazwa = e.title.startsWith("غزوة")
            val oppGhazwa = events.filter { it.title.startsWith("غزوة") != isGhazwa }.map { it.title }
            if (isGhazwa || idx % 2 == 0) {
                DomainQuestionBuilder.makeQuestion(
                    id = "sr_gz_$idx", domain = QuizDomain.SEERAH, difficulty = QuestionDifficulty.MEDIUM,
                    categoryLabel = "الغزوات والسرايا",
                    prompt = "ما الحدث الذي ينطبق عليه هذا المعيار: وقع في «${e.timeLabel}» بمكان «${e.place}»؟",
                    correctOption = e.title, distractorPool = eTitles,
                    explanation = "${e.title} — ${e.summary}",
                    seed = 91000 + idx * 29
                )?.let(list::add)
            }
            if (oppGhazwa.size >= 3 && idx % 2 == 1) {
                DomainQuestionBuilder.makeQuestion(
                    id = "sr_tim_$idx", domain = QuizDomain.SEERAH, difficulty = QuestionDifficulty.HARD,
                    categoryLabel = "تحديد الزمن",
                    prompt = "إذا ذُكر حدث وقع في «${e.place}» وكان ملخصه (${e.summary}) فمتى كان؟",
                    correctOption = e.timeLabel, distractorPool = eTimes,
                    explanation = "تاريخ ${e.title}: ${e.timeLabel}",
                    seed = 92000 + idx * 31
                )?.let(list::add)
            }
        }

        // Additional Seerah facts (Mothers of believers, children, names)
        val extraSeerah = listOf(
            Triple("ما كنية النبي محمد ﷺ التي نُودي بها؟", "أبو القاسم", "نسبة لابنه الأكبر القاسم"),
            Triple("كم عدد غزوات النبي ﷺ التي خرج فيها بنفسه في أشهر الروايات؟", "27 غزوة", "قاتل في تسع غزوات منها"),
            Triple("ما اسم ناقة النبي ﷺ التي بركت في موضع المسجد النبوي؟", "القصواء", "كانت له ﷺ أيضاً في حجة الوداع"),
            Triple("ما اسم سيف النبي ﷺ الأشهر في المعارك؟", "ذو الفقار", "أُعطي لعلي بن أبي طالب رضي الله عنه"),
            Triple("ما اسم فرس النبي ﷺ التي سُميت بـ؟", "السكب", "أول فرس ملكها النبي ﷺ"),
            Triple("ما اسم عم النبي ﷺ الذي استشهد في غزوة أحد؟", "حمزة بن عبد المطلب", "لُقّب بسيد الشهداء"),
            Triple("كم عدد أبناء النبي ﷺ من الذكور؟", "3 أبناء", "القاسم وعبد الله وإبراهيم"),
            Triple("كم عدد بنات النبي ﷺ؟", "4 بنات", "زينب ورقية وأم كلثوم وفاطمة"),
            Triple("من أم المؤمنين التي كانت تُعرف بـ «الصدّيقة بنت الصدّيق»؟", "عائشة بنت أبي بكر", "روَت أكثر من ألفين ومائتي حديث"),
            Triple("من أم المؤمنين التي كان عندها مصحف أبي بكر الأول؟", "حفصة بنت عمر", "ابنة الفاروق عمر بن الخطاب"),
            Triple("من الصحابي الذي أُمِر أن يتزوج ابنتي النبي ﷺ (ذي النورين)؟", "عثمان بن عفان", "تزوج رقية ثم أم كلثوم رضي الله عنهما"),
            Triple("كم عاماً استمرت الدعوة النبوية في مكة قبل الهجرة؟", "13 عاماً", "من سن 40 إلى سن 53 من عمره ﷺ"),
            Triple("كم عاماً استمرت الدعوة النبوية في المدينة بعد الهجرة؟", "10 أعوام", "من سن 53 إلى سن 63 من عمره ﷺ"),
            Triple("في أي يوم من أيام الأسبوع وُلد النبي ﷺ وبُعث وهاجر وتوفي؟", "يوم الاثنين", "كان يصومه شكراً لله على نعمة ميلاده ونزول الوحي"),
            Triple("ما أول هدية أُرسلت من المقوقس ملك مصر إلى النبي ﷺ؟", "مارية القبطية وسيرين", "وأنجبت مارية ابن النبي إبراهيم"),
            Triple("أي غزوة سُميت بـ «غزوة العسرة» لشدة الحر والفقر؟", "غزوة تبوك", "في شهر رجب من السنة التاسعة للهجرة"),
            Triple("كم عدد المسلمين الذين شاركوا في غزوة بدر الكبرى؟", "313 رجلاً تقريباً", "على عدد أصحاب طالوت"),
            Triple("كم عدد المسلمين الذين خرجوا لفتح مكة في السنة الثامنة للهجرة؟", "10 آلاف صحابي", "فُتحت مكة سلماً بلا قتال كبير"),
            Triple("من الرجل الذي بنى له النبي ﷺ بيتاً آمناً يوم فتح مكة فقال: من دخل داره فهو آمن؟", "أبو سفيان بن حرب", "ثم أسلم وحسن إسلامه"),
            Triple("ما اسم الدابة التي ركبها النبي ﷺ ليلة الإسراء والمعراج؟", "البراق", "دابة بيضاء تضع حافرها عند منتهى طرفها"),
            Triple("من القائد الذي قال عنه النبي ﷺ يوم أحد: ارم سعد فداك أبي وأمي؟", "سعد بن أبي وقاص", "كان أمهر الرماة يوم أحد"),
            Triple("أين دُفن النبي محمد ﷺ بعد وفاته؟", "في حجرة عائشة بالمدينة", "في المكان الذي توفي فيه ﷺ"),
            Triple("ما اسم الجبل الذي يقع فيه غار حراء؟", "جبل النور", "شرق مكة المكرمة"),
            Triple("ما اسم الجبل الذي يقع فيه غار ثور؟", "جبل ثور", "جنوب مكة المكرمة على طريق الهجرة"),
            Triple("ما اسم الموضع الذي توفي فيه النجاشي فصلى عليه النبي ﷺ صلاة الغائب؟", "الحبشة", "أول صلاة غائب في الإسلام"),
            Triple("كم عدد الرماة الذين وضعهم النبي ﷺ على جبل عينين يوم أحد؟", "50 رامياً", "بقيادة عبد الله بن جبير"),
            Triple("من آخر زوجة توفيت من أمهات المؤمنين رضي الله عنهن؟", "أم سلمة رضي الله عنها", "توفيت سنة 61 هـ في أشهر الروايات"),
            Triple("ما اسم خطبة النبي ﷺ التي ألقاها على جبل عرفة في السنة العاشرة؟", "خطبة حجة الوداع", "رسخت حرمة الدماء والأموال والأعراض"),
            Triple("كم عدد الأشهر الحرم في الإسلام التي تُعظّم فيها الحرمات؟", "4 أشهر", "ذو القعدة وذو الحجة والمحرم ورجب"),
            Triple("من الصحابي الذي اقترح أن يُؤذّن للصلاة بعد أن رأى الرؤيا في المنام؟", "عبد الله بن زيد", "وأقرّها النبي ﷺ وأمر بلالاً بالأذان")
        )
        val extraAnswers = extraSeerah.map { it.second }
        extraSeerah.forEachIndexed { idx, (q, a, exp) ->
            DomainQuestionBuilder.makeQuestion(
                id = "sr_ex_$idx", domain = QuizDomain.SEERAH, difficulty = QuestionDifficulty.EASY,
                categoryLabel = "لطائف السيرة",
                prompt = q, correctOption = a, distractorPool = extraAnswers,
                explanation = exp,
                seed = 93000 + idx * 13
            )?.let(list::add)
        }

        // Pair-cross questions on people for remaining variety (ensuring > 500 unique)
        people.take(30).forEachIndexed { idx, p ->
            val other = people[(idx + 12) % people.size]
            DomainQuestionBuilder.makeQuestion(
                id = "sr_pm_$idx", domain = QuizDomain.SEERAH, difficulty = QuestionDifficulty.HARD,
                categoryLabel = "مقارنة السيرة",
                prompt = "بين «${p.name}» و«${other.name}»، من الذي عُرف بـ «${p.role}»؟",
                correctOption = p.name,
                distractorPool = listOf(other.name, people[(idx + 5) % people.size].name, people[(idx + 19) % people.size].name, people[(idx + 27) % people.size].name),
                explanation = "${p.name}: ${p.role}",
                seed = 94000 + idx * 17
            )?.let(list::add)
        }

        DomainQuestionBuilder.finalizeDomain(list)
    }
}
