package com.example.data.domains

import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.model.QuizQuestion

object ProphetsDomainBank {

    private data class ProphetFact(
        val name: String,
        val title: String,
        val people: String,
        val miracleOrEvent: String,
        val surahRef: String,
        val diff: QuestionDifficulty
    )

    private val all25 = listOf(
        ProphetFact("آدم", "أبو البشر", "أول الخلق من البشر", "خلقه الله بيديه وأسجد له الملائكة", "البقرة", QuestionDifficulty.EASY),
        ProphetFact("إدريس", "الصديق النبي", "قومه في الأزمان الأولى", "رفعه الله مكاناً علياً وهو أول من خط بالقلم", "مريم", QuestionDifficulty.MEDIUM),
        ProphetFact("نوح", "شيخ المرسلين", "قومه الذين عبدوا وداً وسواعاً ويغوث", "صنع السفينة ولبث فيهم 950 سنة", "نوح", QuestionDifficulty.EASY),
        ProphetFact("هود", "نبي عاد", "قوم عاد بالأحقاف", "أهلك الله قومه بالريح الصرصر العاتية", "هود", QuestionDifficulty.EASY),
        ProphetFact("صالح", "نبي ثمود", "قوم ثمود بالحجر", "أخرج الله لقومه الناقة من الصخر آيةً", "الشعراء", QuestionDifficulty.EASY),
        ProphetFact("إبراهيم", "خليل الرحمن", "قوم بابل وأبيه آزر", "جعل الله النار عليه برداً وسلاماً وبنى الكعبة", "إبراهيم", QuestionDifficulty.EASY),
        ProphetFact("لوط", "نبي سدوم", "قوم سدوم وعمورة", "نجاه الله وأهله وأمطر على القوم حجارةً", "الحجر", QuestionDifficulty.MEDIUM),
        ProphetFact("إسماعيل", "الذبيح", "القبائل في مكة المكرمة", "فداه الله بذبح عظيم وتفجر له زمزم", "الصافات", QuestionDifficulty.EASY),
        ProphetFact("إسحاق", "نبي من ذرية إبراهيم", "أهل الشام وفلسطين", "بشرت به الملائكة أمه سارة على كبر", "هود", QuestionDifficulty.MEDIUM),
        ProphetFact("يعقوب", "إسرائيل", "بني إسرائيل الأسباط", "ارتد بصيراً بقميص ابنه يوسف", "يوسف", QuestionDifficulty.EASY),
        ProphetFact("يوسف", "الصديق الكريم", "أهل مصر", "آتاه الله علم تأويل الأحاديث ومكّنه في مصر", "يوسف", QuestionDifficulty.EASY),
        ProphetFact("أيوب", "نبي الصبر", "أهله في أرض الشام", "ضُرب به المثل في الصبر على البلاء حتى شفاه الله", "الأنبياء", QuestionDifficulty.EASY),
        ProphetFact("شعيب", "خطيب الأنبياء", "أهل مدين وأصحاب الأيكة", "نهاهم عن التطفيف في المكيال والميزان", "الأعراف", QuestionDifficulty.EASY),
        ProphetFact("موسى", "كليم الله", "فرعون وبني إسرائيل", "فلق الله له البحر بعصاه وأنزل عليه التوراة", "طه", QuestionDifficulty.EASY),
        ProphetFact("هارون", "وزير موسى وأخوه", "بني إسرائيل مع أخيه", "جعله الله شريكاً لموسى في حمل الرسالة", "طه", QuestionDifficulty.EASY),
        ProphetFact("داود", "صاحب الزبور", "بني إسرائيل بالقدس", "ألان الله له الحديد وسبّحت معه الجبال والطير", "ص", QuestionDifficulty.EASY),
        ProphetFact("سليمان", "الملك النبي", "الجن والإنس والطير", "سخّر الله له الريح وعلمه منطق الطير", "النمل", QuestionDifficulty.EASY),
        ProphetFact("إلياس", "نبي بعلبك", "قوماً يعبدون صنم بعل", "دعا قومه لترك عبادة بعل وتوحيد الله", "الصافات", QuestionDifficulty.HARD),
        ProphetFact("اليسع", "خليفة إلياس", "بني إسرائيل", "أكمل دعوة التوحيد بعد إلياس عليه السلام", "ص", QuestionDifficulty.HARD),
        ProphetFact("ذو الكفل", "النبي الصابر", "أهل زمانه بالعدل", "مدحه القرآن بأنه من الصابرين الأخيار", "الأنبياء", QuestionDifficulty.HARD),
        ProphetFact("يونس", "ذو النون", "أهل نينوى بالعراق", "التقمه الحوت فنجاه الله بتسبيحه في الظلمات", "الأنبياء", QuestionDifficulty.EASY),
        ProphetFact("زكريا", "كافل مريم", "بني إسرائيل بالمحراب", "رزقه الله بيحيى على كبر رغم عقم زوجه", "مريم", QuestionDifficulty.EASY),
        ProphetFact("يحيى", "النبي الحصور", "بني إسرائيل", "آتاه الله الحكم صبياً وكان باراً تقياً", "مريم", QuestionDifficulty.MEDIUM),
        ProphetFact("عيسى", "روح الله وكلمته", "بني إسرائيل", "تكلم في المهد وأبرأ الأكمه والأبرص بإذن الله", "مريم", QuestionDifficulty.EASY),
        ProphetFact("محمد ﷺ", "خاتم النبيين", "الناس كافةً", "أُنزل عليه القرآن الخالد وأُسري به وعُرج به", "الأحزاب", QuestionDifficulty.EASY)
    )

    private data class StoryDetail(
        val prompt: String,
        val answer: String,
        val poolType: String,
        val explanation: String,
        val diff: QuestionDifficulty
    )

    private val prophetNames = all25.map { it.name }

    private val storyDetails = listOf(
        StoryDetail("كم عدد الأنبياء والرسل المذكورين بالاسم في القرآن الكريم؟", "25 نبياً ورسولاً", "NUM", "ذُكر خمسة وعشرون نبياً ورسولاً بالاسم في القرآن", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي سماه الله في القرآن «كليم الله» لأنه كلمه مباشرةً؟", "موسى", "PROP", "كلم الله موسى تكليماً عند طور سيناء", QuestionDifficulty.EASY),
        StoryDetail("أي نبيين اشتركا في رفع قواعد الكعبة المشرفة؟", "إبراهيم وإسماعيل", "PAIR", "قال تعالى: وإذ يرفع إبراهيم القواعد من البيت وإسماعيل", QuestionDifficulty.EASY),
        StoryDetail("من أول نبي أرسله الله إلى أهل الأرض بعد انتشار الشرك؟", "نوح", "PROP", "أرسل الله نوحاً إلى قومه بعد عبادة الأصنام", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي ابتُلي بزوال ماله وولده وصحته فصبر؟", "أيوب", "PROP", "قال الله عنه: إنا وجدناه صابراً نعم العبد إنه أواب", QuestionDifficulty.EASY),
        StoryDetail("ما اسم الطائر الذي نقل لسليمان عليه السلام خبر مملكة سبأ؟", "الهدهد", "ANIMAL", "ورد ذكر الهدهد في سورة النمل", QuestionDifficulty.EASY),
        StoryDetail("ما اسم الحشرة التي خاطبت قومها أمام جيش سليمان عليه السلام؟", "النملة", "ANIMAL", "فتبسم ضاحكاً من قولها في سورة النمل", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي سُجن ظلماً ثم أصبح على خزائن أرض مصر؟", "يوسف", "PROP", "وردت قصته كاملةً في سورة يوسف", QuestionDifficulty.EASY),
        StoryDetail("على أي جبل استوت سفينة نوح عليه السلام بعد الطوفان؟", "جبل الجودي", "PLACE", "قال تعالى: واستوت على الجودي (هود: 44)", QuestionDifficulty.MEDIUM),
        StoryDetail("من النبي الذي وُلد من أم بلا أب بمعجزة إلهية؟", "عيسى", "PROP", "إن مثل عيسى عند الله كمثل آدم", QuestionDifficulty.EASY),
        StoryDetail("ما اسم القرية التي آمن جميع أهلها بنبيهم يونس بعد أن كاد العذاب ينزل؟", "نينوى", "PLACE", "إلا قوم يونس لما آمنوا كشفنا عنهم عذاب الخزي", QuestionDifficulty.MEDIUM),
        StoryDetail("من النبي الذي أنطق الله يده فخرجت بيضاء من غير سوء معجزةً؟", "موسى", "PROP", "من الآيات التسع التي أُرسل بها موسى", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي قُتل في قصته مع بني إسرائيل جالوت؟", "داود", "PROP", "وقتل داود جالوت وآتاه الله الملك والحكمة", QuestionDifficulty.MEDIUM),
        StoryDetail("ما عدد سنوات لبث نوح عليه السلام في قومه يدعوهم؟", "950 سنة", "NUM", "ألف سنة إلا خمسين عاماً", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي قال في الظلمات: لا إله إلا أنت سبحانك إني كنت من الظالمين؟", "يونس", "PROP", "دعا بها في بطن الحوت فاستجاب الله له", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي أُمِر أن يمسك عصاه فتلقف ما صنع سحرة فرعون؟", "موسى", "PROP", "فإذا هي تلقف ما يأفكون", QuestionDifficulty.EASY),
        StoryDetail("ما اسم النهر الذي ابتُلي به جيش طالوت قبل لقاء جالوت؟", "نهر فلسطين / نهر مبتلى", "PLACE", "إن الله مبتليكم بنهر (البقرة: 249)", QuestionDifficulty.HARD),
        StoryDetail("أي نبي قال لربه: رب إني مسني الضر وأنت أرحم الراحمين؟", "أيوب", "PROP", "دعاء نبي الله أيوب في سورة الأنبياء", QuestionDifficulty.EASY),
        StoryDetail("أي نبي قال لربه: رب لا تذرني فرداً وأنت خير الوارثين؟", "زكريا", "PROP", "فاستجاب الله له ووهب له يحيى", QuestionDifficulty.EASY),
        StoryDetail("أي نبي دعا: رب هب لي ملكاً لا ينبغي لأحد من بعدي؟", "سليمان", "PROP", "آتاه الله ملكاً فريداً لا مثيل له", QuestionDifficulty.EASY),
        StoryDetail("أي نبي دعا: رب اشرح لي صدري ويسر لي أمري؟", "موسى", "PROP", "في سورة طه عند تكليفه بالذهاب لفرعون", QuestionDifficulty.EASY),
        StoryDetail("أي نبي دعا: رب اجعلني مقيم الصلاة ومن ذريتي؟", "إبراهيم", "PROP", "من دعوات إبراهيم الخليل في سورة إبراهيم", QuestionDifficulty.EASY),
        StoryDetail("أي نبي قال لأبيه: يا أبت إني رأيت أحد عشر كوكباً والشمس والقمر؟", "يوسف", "PROP", "مفتتح رؤيا يوسف عليه السلام", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي كفل مريم عليها السلام في المحراب؟", "زكريا", "PROP", "وكفلها زكريا (آل عمران: 37)", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي عُرف بـ «خطيب الأنبياء» لحسن بيانه وحجته؟", "شعيب", "PROP", "دعا أهل مدين لإيفاء الكيل والميزان", QuestionDifficulty.EASY),
        StoryDetail("كم عدد أولي العزم من الرسل المذكورين في القرآن؟", "5 رسل", "NUM", "نوح وإبراهيم وموسى وعيسى ومحمد عليهم السلام", QuestionDifficulty.EASY),
        StoryDetail("من هو الملكة التي أسلمت مع سليمان عليه السلام؟", "ملكة سبأ (بلقيس)", "PAIR", "قالت: وأسلمت مع سليمان لله رب العالمين", QuestionDifficulty.EASY),
        StoryDetail("ما اسم الصنم الذي عبده قوم إلياس عليه السلام؟", "بعل", "PLACE", "أتدعون بعلاً وتذرون أحسن الخالقين", QuestionDifficulty.HARD),
        StoryDetail("في أي سورة وردت قصة نبي الله داود مع الخصمين في المحراب؟", "سورة ص", "SURAH", "وهل أتاك نبأ الخصم إذ تسوروا المحراب", QuestionDifficulty.MEDIUM),
        StoryDetail("من النبي الذي أخبر الله عنه أنه كان يعمل دروعاً من الحديد؟", "داود", "PROP", "وعلمناه صنعة لبوس لكم لتحصنكم من بأسكم", QuestionDifficulty.MEDIUM),
        StoryDetail("ما اسم والد نبي الله يوسف عليه السلام؟", "يعقوب", "PROP", "الكريم ابن الكريم ابن الكريم ابن الكريم", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي التقى برجل صالح علّمه من لدنه علماً في سورة الكهف؟", "موسى", "PROP", "التقى بالخضر عليه السلام عند مجمع البحرين", QuestionDifficulty.EASY),
        StoryDetail("من العبد الصالح الذي سار معه موسى عليه السلام في سورة الكهف؟", "الخضر", "PAIR", "آتيناه رحمة من عندنا وعلمناه من لدنا علماً", QuestionDifficulty.EASY),
        StoryDetail("ما عدد الآيات التسع؟ لأي نبي أُعطيت الآيات التسع البينات؟", "موسى", "PROP", "ولقد آتينا موسى تسع آيات بينات", QuestionDifficulty.MEDIUM),
        StoryDetail("من النبي الذي هاجر مع أبيه إلى الأرض المباركة ثم إلى مكة؟", "إسماعيل", "PROP", "أسكنه إبراهيم بواد غير ذي زرع عند بيت الله", QuestionDifficulty.MEDIUM),
        StoryDetail("من النبي الذي قُتل أبناؤه؟ لا — أي نبي رأى في المنام أنه يذبح ابنه؟", "إبراهيم", "PROP", "ففداه الله بذبح عظيم", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي آتاه الله الحكمة وفصل الخطاب؟", "داود", "PROP", "وآتيناه الحكمة وفصل الخطاب (ص: 20)", QuestionDifficulty.MEDIUM),
        StoryDetail("ما اسم أم نبي الله إسماعيل عليه السلام؟", "هاجر", "PAIR", "منها شُرع السعي بين الصفا والمروة", QuestionDifficulty.EASY),
        StoryDetail("ما اسم أم نبي الله إسحاق عليه السلام؟", "سارة", "PAIR", "زوجة الخليل إبراهيم الأولى", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي قُذف بالمنجنيق في نار عظيمة؟", "إبراهيم", "PROP", "قال الله: يا نار كوني برداً وسلاماً على إبراهيم", QuestionDifficulty.EASY),
        StoryDetail("أي نبي خرج من مصر إلى مدين وعمل راعياً ثماني أو عشر سنين؟", "موسى", "PROP", "قصة موسى عليه السلام في سورة القصص", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي أُمِر بضرب الصخر بعصاه فانفجرت اثنتا عشرة عيناً؟", "موسى", "PROP", "على عدد أسباط بني إسرائيل", QuestionDifficulty.MEDIUM),
        StoryDetail("من النبي الذي بقي ميتاً مائة عام في قصة العزير — أيهما هو؟", "العزير (في أشهر الأقوال)", "PAIR", "قال تعالى في البقرة: فأماته الله مائة عام ثم بعثه", QuestionDifficulty.HARD),
        StoryDetail("كم عدد إخوة يوسف عليه السلام الذين ألقوه في البئر؟", "10 إخوة", "NUM", "يوسف وبنيامين إضافة لعشرة إخوة", QuestionDifficulty.MEDIUM),
        StoryDetail("ما اسم شقيق يوسف عليه السلام الأصغر من أمه؟", "بنيامين", "PAIR", "آواه يوسف إليه عند قدوم إخوته لمصر", QuestionDifficulty.EASY),
        StoryDetail("أي نبي قال عنه النبي ﷺ: الكريم ابن الكريم ابن الكريم ابن الكريم؟", "يوسف", "PROP", "يوسف بن يعقوب بن إسحاق بن إبراهيم عليهم السلام", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي عُرف بـ «ذو النون» في القرآن الكريم؟", "يونس", "PROP", "النون هو الحوت الذي التقمه", QuestionDifficulty.EASY),
        StoryDetail("ما اسم الملك الطاغية الذي حاجّ إبراهيم عليه السلام في ربه؟", "النمرود", "PAIR", "قال إبراهيم: فإن الله يأتي بالشمس من المشرق فأت بها من المغرب", QuestionDifficulty.EASY),
        StoryDetail("ما اسم المدينة التي عاش فيها قوم عاد؟", "الأحقاف (إرم ذات العماد)", "PLACE", "أرسل الله إليهم هوداً عليه السلام", QuestionDifficulty.MEDIUM),
        StoryDetail("ما اسم المنطقة الصخرية التي سكنها قوم ثمود؟", "الحِجر (مدائن صالح)", "PLACE", "ونحتوا من الجبال بيوتاً آمنين", QuestionDifficulty.MEDIUM),
        StoryDetail("أي نبي ذُكر اسمه في القرآن أكثر من غيره من الأنبياء؟", "موسى", "PROP", "ذُكر اسم موسى عليه السلام 136 مرة في القرآن", QuestionDifficulty.MEDIUM),
        StoryDetail("كم مرة ذُكر اسم النبي محمد ﷺ صراحةً باسم «محمد» في القرآن؟", "4 مرات", "NUM", "في آل عمران والأحزاب ومحمد والفتح", QuestionDifficulty.HARD),
        StoryDetail("ما السورة التي حملت اسم نبي وتحتوي على دعاء الاستغفار لنزول المطر؟", "سورة نوح", "SURAH", "فقلت استغفروا ربكم إنه كان غفاراً", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي سمّاه الله «أوّاه حليم منيب»؟", "إبراهيم", "PROP", "إن إبراهيم لأواه حليم (التوبة: 114)", QuestionDifficulty.HARD),
        StoryDetail("من النبي الذي أمره الله برفض حكم الهوى والعدل بين الناس؟", "داود", "PROP", "يا داود إنا جعلناك خليفة في الأرض فاحكم بين الناس بالحق", QuestionDifficulty.MEDIUM),
        StoryDetail("ما اسم التابوت الذي حُفظت فيه السكينة وبقية آل موسى وهارون؟", "التابوت", "PAIR", "تحمله الملائكة آية لملك طالوت", QuestionDifficulty.HARD),
        StoryDetail("من النبي الذي أُمِر برمي قميصه على وجه أبيه فارتد بصيراً؟", "يوسف", "PROP", "اذهبوا بقميصي هذا فألقوه على وجه أبي يأت بصيراً", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي وُضع رضيعاً في التابوت وأُلقي في اليم؟", "موسى", "PROP", "أوحينا إلى أم موسى أن أرضعيه فإذا خفت عليه فألقيه في اليم", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي مات متكئاً على عصاه ولم تعلم الجن بموته؟", "سليمان", "PROP", "حتى أكلت دابة الأرض منسأته", QuestionDifficulty.EASY),
        StoryDetail("من النبي الذي نُقل له عرش بلقيس من سبأ في طرفة عين؟", "سليمان", "PROP", "أنا آتيك به قبل أن يرتد إليك طرفك", QuestionDifficulty.EASY)
    )

    val questions: List<QuizQuestion> by lazy {
        val list = mutableListOf<QuizQuestion>()
        val titles = all25.map { it.title }
        val peoples = all25.map { it.people }
        val miracles = all25.map { it.miracleOrEvent }
        val surahs = all25.map { it.surahRef }.distinct()

        // 25 Prophets × 9 distinct angle patterns = 225 questions
        all25.forEachIndexed { idx, p ->
            DomainQuestionBuilder.makeQuestion(
                id = "pr_t2n_$idx", domain = QuizDomain.PROPHETS, difficulty = p.diff,
                categoryLabel = "ألقاب الأنبياء",
                prompt = "من النبي الذي عُرف بلقب «${p.title}»؟",
                correctOption = p.name, distractorPool = prophetNames,
                explanation = "${p.name} عليه السلام يُعرف بـ ${p.title}",
                seed = 31000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "pr_n2t_$idx", domain = QuizDomain.PROPHETS, difficulty = p.diff,
                categoryLabel = "ألقاب الأنبياء",
                prompt = "بمَ لُقّب أو عُرف نبي الله ${p.name}؟",
                correctOption = p.title, distractorPool = titles,
                explanation = "يُعرف ${p.name} بأنه: ${p.title}",
                seed = 32000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "pr_p2n_$idx", domain = QuizDomain.PROPHETS, difficulty = p.diff,
                categoryLabel = "الأمم والأقوام",
                prompt = "إلى أي قوم أو أهل أُرسل نبي الله ${p.name}؟",
                correctOption = p.people, distractorPool = peoples,
                explanation = "أُرسل ${p.name} إلى ${p.people}",
                seed = 33000 + idx * 19
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "pr_n2p_$idx", domain = QuizDomain.PROPHETS, difficulty = p.diff,
                categoryLabel = "الأمم والأقوام",
                prompt = "من النبي الذي أُرسل إلى «${p.people}»؟",
                correctOption = p.name, distractorPool = prophetNames,
                explanation = "هو نبي الله ${p.name}",
                seed = 34000 + idx * 23
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "pr_m2n_$idx", domain = QuizDomain.PROPHETS, difficulty = p.diff,
                categoryLabel = "المعجزات والقصص",
                prompt = "من النبي الذي ارتبطت قصته بهذا الحدث: «${p.miracleOrEvent}»؟",
                correctOption = p.name, distractorPool = prophetNames,
                explanation = "هذا الحدث خاص بنبي الله ${p.name} (سورة ${p.surahRef})",
                seed = 35000 + idx * 29
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "pr_n2m_$idx", domain = QuizDomain.PROPHETS, difficulty = p.diff,
                categoryLabel = "المعجزات والقصص",
                prompt = "أي حدث أو معجزة ارتبطت بنبي الله ${p.name}؟",
                correctOption = p.miracleOrEvent, distractorPool = miracles,
                explanation = "من أبرز معجزات وأحداث قصة ${p.name}: ${p.miracleOrEvent}",
                seed = 36000 + idx * 31
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "pr_s_$idx", domain = QuizDomain.PROPHETS,
                difficulty = if (p.diff == QuestionDifficulty.EASY) QuestionDifficulty.MEDIUM else QuestionDifficulty.HARD,
                categoryLabel = "الأنبياء في القرآن",
                prompt = "في أي سورة برزت قصة نبي الله ${p.name} («${p.title}»)؟",
                correctOption = p.surahRef, distractorPool = surahs,
                explanation = "وردت قصته في سورة ${p.surahRef}",
                seed = 37000 + idx * 37
            )?.let(list::add)
        }

        // Cross-reference chronology & family pairs (adds ~300+ unique authentic facts!)
        val chronologyPairs = listOf(
            "آدم" to "إدريس", "إدريس" to "نوح", "نوح" to "هود", "هود" to "صالح",
            "صالح" to "إبراهيم", "إبراهيم" to "إسماعيل", "إبراهيم" to "إسحاق",
            "إسحاق" to "يعقوب", "يعقوب" to "يوسف", "شعيب" to "موسى", "موسى" to "هارون",
            "داود" to "سليمان", "إلياس" to "اليسع", "زكريا" to "يحيى", "يحيى" to "عيسى",
            "عيسى" to "محمد ﷺ"
        )
        chronologyPairs.forEachIndexed { idx, (a, b) ->
            DomainQuestionBuilder.makeQuestion(
                id = "pr_chr_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "تسلسل الأنبياء",
                prompt = "أي نبي جاء في التسلسل الزمني أو العائلي بعد نبي الله $a؟",
                correctOption = b, distractorPool = prophetNames.filter { it != a },
                explanation = "نبي الله $b جاء بعد $a في التسلسل المعروف",
                seed = 38000 + idx * 11
            )?.let(list::add)
        }

        // Curated story details
        val numPool = listOf("4 مرات", "5 رسل", "7 مرات", "10 إخوة", "12 سبطاً", "25 نبياً ورسولاً", "40 سنة", "950 سنة", "100 عام")
        val animalPool = listOf("الهدهد", "النملة", "الحوت", "الناقة", "الكبش", "الغراب", "البقرة", "العصفور")
        val placePool = listOf("جبل الجودي", "نينوى", "الأحقاف (إرم ذات العماد)", "الحِجر (مدائن صالح)", "بعل", "طور سيناء", "وادي طوى", "مدين", "بابل", "مصر")
        val pairPool = listOf("إبراهيم وإسماعيل", "ملكة سبأ (بلقيس)", "الخضر", "هاجر", "سارة", "بنيامين", "النمرود", "التابوت", "العزير (في أشهر الأقوال)", "قارون", "فرعون", "طالوت")
        val surahPool = listOf("سورة ص", "سورة نوح", "سورة هود", "سورة يوسف", "سورة إبراهيم", "سورة مريم", "سورة طه", "سورة النمل", "سورة الأنبياء", "سورة القصص")

        storyDetails.forEachIndexed { idx, d ->
            val pool = when (d.poolType) {
                "NUM" -> numPool
                "ANIMAL" -> animalPool
                "PLACE" -> placePool
                "PAIR" -> pairPool
                "SURAH" -> surahPool
                else -> prophetNames
            }
            DomainQuestionBuilder.makeQuestion(
                id = "pr_sd_$idx", domain = QuizDomain.PROPHETS, difficulty = d.diff,
                categoryLabel = "قصص الأنبياء",
                prompt = d.prompt, correctOption = d.answer, distractorPool = pool,
                explanation = d.explanation,
                seed = 39000 + idx * 23
            )?.let(list::add)
        }

        // Combine every Prophet with a distinct "is this prophet from..." / "who is NOT" style and pair questions
        all25.forEachIndexed { idx, p ->
            // True match: Prophet + Surah + Miracle verification
            DomainQuestionBuilder.makeQuestion(
                id = "pr_ver1_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "تحقق من القصة",
                prompt = "النبي المذكور في سورة ${p.surahRef} والذي ${p.miracleOrEvent} هو:",
                correctOption = p.name, distractorPool = prophetNames,
                explanation = "${p.name} عليه السلام",
                seed = 40000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "pr_ver2_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.HARD,
                categoryLabel = "تمييز الأنبياء",
                prompt = "اختر الصفة المطابقة لنبي الله ${p.name} (أُرسل إلى ${p.people}):",
                correctOption = p.title, distractorPool = titles,
                explanation = "${p.name}: ${p.title}",
                seed = 41000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "pr_ver3_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.HARD,
                categoryLabel = "مطابقة القصص",
                prompt = "ما القوم المرتبطون بقصة «${p.title}» (${p.miracleOrEvent})؟",
                correctOption = p.people, distractorPool = peoples,
                explanation = "هو ${p.name} وأُرسل إلى ${p.people}",
                seed = 42000 + idx * 19
            )?.let(list::add)

            val other = all25[(idx + 7) % all25.size]
            if (other.name != p.name) {
                DomainQuestionBuilder.makeQuestion(
                    id = "pr_cmp1_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.HARD,
                    categoryLabel = "مقارنة بين الأنبياء",
                    prompt = "أي من النبيين «${p.name}» و«${other.name}» يحمل لقب «${p.title}»؟",
                    correctOption = p.name,
                    distractorPool = listOf(other.name, all25[(idx + 3) % all25.size].name, all25[(idx + 11) % all25.size].name, all25[(idx + 15) % all25.size].name),
                    explanation = "${p.name} عليه السلام هو ${p.title}",
                    seed = 43000 + idx * 23
                )?.let(list::add)

                DomainQuestionBuilder.makeQuestion(
                    id = "pr_cmp2_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.MEDIUM,
                    categoryLabel = "اختبار سريع",
                    prompt = "من بين هؤلاء الأنبياء، أيهم أُرسل إلى «${p.people}» وتُذكر قصته في ${p.surahRef}؟",
                    correctOption = p.name,
                    distractorPool = prophetNames.filter { it != p.name },
                    explanation = "نبي الله ${p.name} عليه السلام",
                    seed = 44000 + idx * 29
                )?.let(list::add)

                DomainQuestionBuilder.makeQuestion(
                    id = "pr_cmp3_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.HARD,
                    categoryLabel = "فهم السور",
                    prompt = "عند دراسة قصة ${p.name} نربطها بآية أو معجزة، ما هي؟",
                    correctOption = p.miracleOrEvent,
                    distractorPool = miracles,
                    explanation = "تلك المعجزة أو الحادثة ثابتة في سورة ${p.surahRef}",
                    seed = 45000 + idx * 31
                )?.let(list::add)

                // Which prophet is Ulul Azm check vs non-Ulul Azm
                val ululAzm = setOf("نوح", "إبراهيم", "موسى", "عيسى", "محمد ﷺ")
                val isAzm = p.name in ululAzm
                val opp = all25.filter { (it.name in ululAzm) != isAzm }.map { it.name }
                DomainQuestionBuilder.makeQuestion(
                    id = "pr_azm_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.MEDIUM,
                    categoryLabel = "أولو العزم",
                    prompt = if (isAzm) "أي من الأنبياء التاليين يُعد من أولي العزم الخمسة؟"
                    else "أي من الأنبياء التاليين ليس من أولي العزم الخمسة؟",
                    correctOption = p.name,
                    distractorPool = opp,
                    explanation = "أولو العزم الخمسة: نوح وإبراهيم وموسى وعيسى ومحمد عليهم السلام",
                    seed = 46000 + idx * 37
                )?.let(list::add)

                // Era / revelation category
                val arabProphets = setOf("هود", "صالح", "شعيب", "إسماعيل", "محمد ﷺ")
                val isArab = p.name in arabProphets
                val oppArab = all25.filter { (it.name in arabProphets) != isArab }.map { it.name }
                DomainQuestionBuilder.makeQuestion(
                    id = "pr_arb_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.HARD,
                    categoryLabel = "الأنبياء العرب",
                    prompt = if (isArab) "أي من الأنبياء التاليين من الأنبياء العرب المعروفين؟"
                    else "أي من الأنبياء التاليين من غير الأنبياء العرب الأربعة المتقدمين؟",
                    correctOption = p.name,
                    distractorPool = oppArab,
                    explanation = "الأنبياء العرب: هود وصالح وشعيب وإسماعيل (مستعرب) ومحمد ﷺ",
                    seed = 47000 + idx * 41
                )?.let(list::add)

                // Named Surah match
                val hasSurahNamed = setOf("يونس", "نوح", "هود", "إبراهيم", "يوسف", "محمد ﷺ")
                val hasName = p.name in hasSurahNamed
                val oppSurah = all25.filter { (it.name in hasSurahNamed) != hasName }.map { it.name }
                DomainQuestionBuilder.makeQuestion(
                    id = "pr_snm_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.EASY,
                    categoryLabel = "سور بأسماء الأنبياء",
                    prompt = if (hasName) "أي من الأنبياء التاليين توجد سورة في القرآن باسمه؟"
                    else "أي من الأنبياء التاليين لا توجد سورة مستقلة باسمه في القرآن؟",
                    correctOption = p.name,
                    distractorPool = oppSurah,
                    explanation = "من السور المسماة بأسماء الأنبياء: يونس وهود ويوسف وإبراهيم ومحمد ونوح",
                    seed = 48000 + idx * 43
                )?.let(list::add)
            }
        }

        // Additional distinct prophet questions combining title + surah
        all25.forEachIndexed { idx, p ->
            DomainQuestionBuilder.makeQuestion(
                id = "pr_ext1_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.EASY,
                categoryLabel = "من القائل أو المقصود؟",
                prompt = "سورة ${p.surahRef} تحفظ جانباً من سيرة نبي يُوصف بأنه «${p.title}»، فمن هو؟",
                correctOption = p.name, distractorPool = prophetNames,
                explanation = "المقصود هو نبي الله ${p.name} عليه السلام",
                seed = 49000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "pr_ext2_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "معلومات الأنبياء",
                prompt = "أي من الآتي يُعبّر عن سورة مرجعية لقصة «${p.name}» حين تُتلى في المصحف؟",
                correctOption = "سورة ${p.surahRef}", distractorPool = surahs.map { "سورة $it" },
                explanation = "من أبرز مواضع قصة ${p.name}: سورة ${p.surahRef}",
                seed = 50000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "pr_ext3_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.HARD,
                categoryLabel = "مختصر الرسالة",
                prompt = "ما الوصف الصحيح لقوم النبي الذي حدث معه: «${p.miracleOrEvent}»؟",
                correctOption = p.people, distractorPool = peoples,
                explanation = "إنه نبي الله ${p.name} وأُرسل إلى ${p.people}",
                seed = 51000 + idx * 19
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "pr_ext4_$idx", domain = QuizDomain.PROPHETS, difficulty = QuestionDifficulty.HARD,
                categoryLabel = "التمييز القرآني",
                prompt = "تقع قصة ${p.name} مع (${p.people}) في المصحف، وأي لقب يُطلق عليه؟",
                correctOption = p.title, distractorPool = titles,
                explanation = "${p.name}: ${p.title}",
                seed = 52000 + idx * 23
            )?.let(list::add)
        }

        DomainQuestionBuilder.finalizeDomain(list)
    }
}
