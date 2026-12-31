package com.example.data.domains

import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.model.QuizQuestion

object MannersDomainBank {

    private data class DhikrEntry(
        val occasion: String,
        val dhikr: String,
        val benefit: String,
        val diff: QuestionDifficulty
    )

    private val adhkars = listOf(
        DhikrEntry("دعاء الاستيقاظ من النوم", "الحمد لله الذي أحيانا بعد ما أماتنا وإليه النشور", "شكر الله على رد الروح بداية اليوم", QuestionDifficulty.EASY),
        DhikrEntry("دعاء النوم", "باسمك اللهم أموت وأحيا", "تفويض النفس إلى الله عند النوم", QuestionDifficulty.EASY),
        DhikrEntry("دعاء دخول المسجد", "اللهم افتح لي أبواب رحمتك", "استحضار الرحمة عند دخول بيت الله", QuestionDifficulty.EASY),
        DhikrEntry("دعاء الخروج من المسجد", "اللهم إني أسألك من فضلك", "طلب الرزق الحلال والفضل بعد العبادة", QuestionDifficulty.EASY),
        DhikrEntry("دعاء دخول الخلاء", "اللهم إني أعوذ بك من الخبث والخبائث", "الحماية والاستعاذة قبل دخول الخلاء", QuestionDifficulty.EASY),
        DhikrEntry("دعاء الخروج من الخلاء", "غفرانك", "الاستغفار وشكر نعمة إخراج الأذى", QuestionDifficulty.EASY),
        DhikrEntry("دعاء الخروج من المنزل", "بسم الله توكلت على الله لا حول ولا قوة إلا بالله", "يُقال لك: هُديت وكُفيت ووُقيت", QuestionDifficulty.EASY),
        DhikrEntry("دعاء السفر والركوب", "سبحان الذي سخر لنا هذا وما كنا له مقرنين", "استحضار نعمة التيسير في التنقل", QuestionDifficulty.EASY),
        DhikrEntry("دعاء البدء بالطعام", "بسم الله", "جلب البركة ومنع مشاركة الشيطان", QuestionDifficulty.EASY),
        DhikrEntry("دعاء نسيان البسملة أول الطعام", "بسم الله أوله وآخره", "تدارك البركة عند تذكر البسملة أثناء الأكل", QuestionDifficulty.EASY),
        DhikrEntry("دعاء الفراغ من الطعام", "الحمد لله الذي أطعمني هذا ورزقنيه من غير حول مني ولا قوة", "غُفر له ما تقدم من ذنبه", QuestionDifficulty.EASY),
        DhikrEntry("ما يُقال عند العطاس", "الحمد لله", "يرد عليه السامع: يرحمك الله", QuestionDifficulty.EASY),
        DhikrEntry("ما يُرد على من قال يرحمك الله بعد العطاس", "يهديكم الله ويصلح بالكم", "دعاء متبادل بالهداية وصلاح الحال", QuestionDifficulty.EASY),
        DhikrEntry("دعاء نزول المطر", "اللهم صيباً نافعاً", "طلب المطر المبارك النافع للخلق", QuestionDifficulty.EASY),
        DhikrEntry("دعاء بعد نزول المطر", "مُطرنا بفضل الله ورحمته", "نسبة النعمة لله وحده لا للنجوم", QuestionDifficulty.EASY),
        DhikrEntry("دعاء رؤية الهلال", "اللهم أهله علينا باليمن والإيمان والسلامة والإسلام", "الاستهلال بالخير كل شهر هجري", QuestionDifficulty.MEDIUM),
        DhikrEntry("سيد الاستغفار", "اللهم أنت ربي لا إله إلا أنت خلقتني وأنا عبدك", "من قاله موقناً فمات من يومه دخل الجنة", QuestionDifficulty.EASY),
        DhikrEntry("دعاء الكرب الشديد", "لا إله إلا الله العظيم الحليم لا إله إلا الله رب العرش العظيم", "تفريج الكرب بذكر عظمة الله وحلمه", QuestionDifficulty.MEDIUM),
        DhikrEntry("دعاء المصيبة", "إنا لله وإنا إليه راجعون اللهم أجرني في مصيبتي واخلف لي خيراً منها", "يخلف الله للمصاب خيراً مما فقد", QuestionDifficulty.EASY),
        DhikrEntry("دعاء دخول السوق", "لا إله إلا الله وحده لا شريك له له الملك وله الحمد يحيي ويميت", "عظيم الأجر في موطن الغفلة", QuestionDifficulty.MEDIUM),
        DhikrEntry("دعاء كفارة المجلس", "سبحانك اللهم وبحمدك أشهد أن لا إله إلا أنت أستغفرك وأتوب إليك", "يكفر ما كان في المجلس من لغو", QuestionDifficulty.EASY),
        DhikrEntry("دعاء سماع الأذان", "يقول مثل ما يقول المؤذن إلا في الحيعلتين فيقول لا حول ولا قوة إلا بالله", "السنة في إجابة النداء للصلاة", QuestionDifficulty.EASY),
        DhikrEntry("الدعاء بعد الأذان", "اللهم رب هذه الدعوة التامة والصلاة القائمة آت محمداً الوسيلة", "تحل له شفاعة النبي ﷺ يوم القيامة", QuestionDifficulty.EASY),
        DhikrEntry("دعاء السجود الأساسي", "سبحان ربي الأعلى", "تعظيم الله في أقرب موضع للعبد منه", QuestionDifficulty.EASY),
        DhikrEntry("دعاء الركوع الأساسي", "سبحان ربي العظيم", "تنزيه الله وتعظيمه حال الانحناء", QuestionDifficulty.EASY),
        DhikrEntry("الذكر عند الرفع من الركوع", "سمع الله لمن حمده، ربنا ولك الحمد", "تأكيد استجابة الله لمن أثنى عليه", QuestionDifficulty.EASY),
        DhikrEntry("دعاء ليلة القدر", "اللهم إنك عفو تحب العفو فاعف عني", "أوصى به النبي ﷺ السيدة عائشة", QuestionDifficulty.EASY),
        DhikrEntry("دعاء طلب العلم النافع", "اللهم إني أسألك علماً نافعاً ورزقاً طيباً وعملاً متقبلاً", "يُقال بعد السلام من صلاة الفجر", QuestionDifficulty.EASY),
        DhikrEntry("دعاء الاستعاذة من الهم", "اللهم إني أعوذ بك من الهم والحزن والعجز والكسل", "طلب الانشراح والقوة الإيمانية والنفسية", QuestionDifficulty.EASY),
        DhikrEntry("دعاء زيارة المريض", "لا بأس طهور إن شاء الله", "تطمين المريض وتبشيره بالأجر والشفاء", QuestionDifficulty.EASY),
        DhikrEntry("دعاء لبس الثوب الجديد", "الحمد لله الذي كساني هذا ورزقنيه من غير حول مني ولا قوة", "شكر الله على نعمة الستر والكسوة", QuestionDifficulty.MEDIUM),
        DhikrEntry("دعاء النظر في المرآة", "اللهم كما حسّنت خَلقي فحسّن خُلقي", "ربط جمال الظاهر بجمال الأخلاق", QuestionDifficulty.EASY),
        DhikrEntry("دعاء الغضب", "أعوذ بالله من الشيطان الرجيم", "إطفاء جذوة الغضب والاستعاذة من وسوستة", QuestionDifficulty.EASY),
        DhikrEntry("دعاء الفطر عند الصوم", "ذهب الظمأ وابتلت العروق وثبت الأجر إن شاء الله", "تذكير بفضل الصبر عند غروب الشمس", QuestionDifficulty.EASY),
        DhikrEntry("دعاء من صنع إليك معروفاً", "جزاك الله خيراً", "أبلغ لفظ في الثناء ورد الجميل", QuestionDifficulty.EASY),
        DhikrEntry("دعاء التهليل بعد الفريضة", "أستغفر الله ثلاثاً ثم اللهم أنت السلام ومنك السلام", "السنة الراتبة فور السلام من الصلاة", QuestionDifficulty.EASY),
        DhikrEntry("الباقيات الصالحات", "سبحان الله والحمد لله ولا إله إلا الله والله أكبر", "أحب الكلام إلى الله وأثقله في الميزان", QuestionDifficulty.EASY),
        DhikrEntry("كلمتان خفيفتان على اللسان", "سبحان الله وبحمده سبحان الله العظيم", "ثقيلتان في الميزان حبيبتان إلى الرحمن", QuestionDifficulty.EASY),
        DhikrEntry("كنز من كنوز الجنة", "لا حول ولا قوة إلا بالله", "التبرؤ من الحول والقوة إلا بالله", QuestionDifficulty.EASY),
        DhikrEntry("ذكر مضاعف عند الصباح والمساء", "رضيت بالله رباً وبالإسلام ديناً وبمحمد ﷺ نبياً", "حق على الله أن يرضيه يوم القيامة", QuestionDifficulty.EASY),
        DhikrEntry("دعاء الخوف من الرياء أو الشرك", "اللهم إني أعوذ بك أن أشرك بك وأنا أعلم", "صيانة الإخلاص في القول والعمل", QuestionDifficulty.HARD),
        DhikrEntry("دعاء هبوب الريح", "اللهم إني أسألك خيرها وأعوذ بك من شرها", "عدم سب الريح لأنها مأمورة من الله", QuestionDifficulty.MEDIUM),
        DhikrEntry("دعاء سماع الرعد", "سبحان الذي يسبح الرعد بحمده والملائكة من خيفته", "استحضار عظمة الله في الظواهر الكونية", QuestionDifficulty.MEDIUM),
        DhikrEntry("دعاء القنوت في الوتر", "اللهم اهدني فيمن هديت وعافني فيمن عافيت", "طلب الهداية والعافية والبركة", QuestionDifficulty.EASY),
        DhikrEntry("دعاء الاستفتاح (سبحانك)", "سبحانك اللهم وبحمدك وتبارك اسمك وتعالى جدك ولا إله غيرك", "ثناء عظيم مفتتح به الصلاة", QuestionDifficulty.EASY),
        DhikrEntry("دعاء بين السجدتين", "رب اغفر لي وارحمني واهدني وارزقني وعافني", "دعاء جامع لخير الدنيا والآخرة", QuestionDifficulty.EASY),
        DhikrEntry("دعاء التعزية للميت", "إن لله ما أخذ وله ما أعطى وكل شيء عنده بأجل مسمى", "تصبير أهل الميت بالرضا بقضاء الله", QuestionDifficulty.MEDIUM),
        DhikrEntry("دعاء التهنئة بالزواج", "بارك الله لك وبارك عليك وجمع بينكما في خير", "دعاء البركة والمودة للزوجين", QuestionDifficulty.EASY),
        DhikrEntry("دعاء التوفيق والثبات", "يا مقلب القلوب ثبت قلبي على دينك", "أكثر دعاء كان يردده النبي ﷺ", QuestionDifficulty.EASY),
        DhikrEntry("دعاء السكينة من الهموم", "اللهم رحمتك أرجو فلا تكلني إلى نفسي طرفة عين", "إظهار الافتقار الكامل إلى الله", QuestionDifficulty.MEDIUM)
    )

    private data class VirtueItem(
        val virtue: String,
        val opposite: String,
        val description: String,
        val etiquetteRule: String,
        val diff: QuestionDifficulty
    )

    private val virtues = listOf(
        VirtueItem("الصدق", "الكذب", "مطابقة القول للواقع والحق في السر والعلن", "يهدي إلى البر والبر يهدي إلى الجنة", QuestionDifficulty.EASY),
        VirtueItem("الأمانة", "الخيانة", "أداء الحقوق وحفظ الودائع والأسرار والمسؤوليات", "من صفات المؤمنين في سورة المؤمنون", QuestionDifficulty.EASY),
        VirtueItem("التواضع", "الكِبر", "خفض الجناح للخلق وقبول الحق من كل أحد", "ما تواضع أحد لله إلا رفعه", QuestionDifficulty.EASY),
        VirtueItem("الصبر", "الجزع", "حبس النفس عن التسخط عند البلاء والثبات على الطاعة", "إنما يوفى الصابرون أجرهم بغير حساب", QuestionDifficulty.EASY),
        VirtueItem("الرحمة", "القسوة", "رقة القلب والعطف على الصغير والكبير والضعيف", "ارحموا من في الأرض يرحمكم من في السماء", QuestionDifficulty.EASY),
        VirtueItem("الحلم", "الطيْش والغضب", "ضبط النفس عند الإثارة والعفو مع القدرة", "من أحب الصفات إلى الله مع الأناة", QuestionDifficulty.EASY),
        VirtueItem("الكرم والجود", "البخل والشح", "بذل الخير والمال بطيب نفس لمن يحتاج", "اليد العليا خير من اليد السفلى", QuestionDifficulty.EASY),
        VirtueItem("الحياء", "الوقاحة", "خلق يبعث على ترك القبيح واجتناب التقصير", "شعبة عظيمة من شعب الإيمان", QuestionDifficulty.EASY),
        VirtueItem("العفة", "الفجور", "صون النفس عن الحرام والسؤال المذل للناس", "ومن يستعفف يعفه الله", QuestionDifficulty.MEDIUM),
        VirtueItem("الشجاعة", "الجبن", "ثبات القلب عند الشدائد وقول الحق بحكمة", "ليست القوة بالصرعة بل بملك النفس", QuestionDifficulty.EASY),
        VirtueItem("الإيثار", "الأثرة والأنانية", "تقديم مصلحة الغير وحاجته مع الحاجة للنفس", "وصف الله به الأنصار في سورة الحشر", QuestionDifficulty.MEDIUM),
        VirtueItem("الوفاء بالعهد", "الغدر", "الالتزام بالوعود والعقود دون نقض أو خداع", "يا أيها الذين آمنوا أوفوا بالعقود", QuestionDifficulty.EASY),
        VirtueItem("العدل", "الظلم", "إعطاء كل ذي حق حقه بلا ميل ولا محاباة", "اعدلوا هو أقرب للتقوى", QuestionDifficulty.EASY),
        VirtueItem("الرفق", "العنف والفظاظة", "اللين في القول والتصرف والتعامل مع الناس", "ما كان الرفق في شيء إلا زانه", QuestionDifficulty.EASY),
        VirtueItem("حسن الظن", "سوء الظن", "حمل أقوال الناس وأفعالهم على أحسن المحامل", "إن بعض الظن إثم", QuestionDifficulty.EASY),
        VirtueItem("الستر", "الفضيحة", "إخفاء عيوب الناس غير المجاهرين بها ونصحهم سراً", "من ستر مسلماً ستره الله يوم القيامة", QuestionDifficulty.EASY),
        VirtueItem("التسامح والعفو", "الانتقام والحقد", "تجاوز الإساءة ومقابلتها بالإحسان ابتغاء الأجر", "والكاظمين الغيظ والعافين عن الناس", QuestionDifficulty.EASY),
        VirtueItem("بر الوالدين", "العقوق", "طاعة الوالدين والإحسان إليهما وخفض الجناح", "قرن الله برهما بتوحيده في القرآن", QuestionDifficulty.EASY),
        VirtueItem("صلة الرحم", "القطيعة", "الإحسان إلى الأقارب وزيارتهم وتفقد أحوالهم", "تبسط الرزق وتبارك في العمر", QuestionDifficulty.EASY),
        VirtueItem("إكرام الضيف", "الجفاء", "البشاشة وحسن الضيافة ثلاث ليالٍ للمضيف", "من علامات الإيمان بالله واليوم الآخر", QuestionDifficulty.EASY),
        VirtueItem("حفظ اللسان", "الغيبة والنميمة", "ترك الكلام المؤذي والباطل والتثبت قبل النقل", "وهل يكب الناس في النار إلا حصائد ألسنتهم", QuestionDifficulty.EASY),
        VirtueItem("النظافة والطهارة", "القذارة", "العناية بنظافة البدن والثوب والمكان والبيئة", "إن الله طيب يحب الطيب", QuestionDifficulty.EASY),
        VirtueItem("الشكر", "الجحود والكفران", "الاعتراف بالنعمة بالقلب واللسان وصرفها في الخير", "لئن شكرتم لأزيدنكم", QuestionDifficulty.EASY),
        VirtueItem("التثبت", "التسرع والإشاعة", "التأكد من صحة الخبر قبل تصديقه أو نشره", "إن جاءكم فاسق بنبإ فتبينوا", QuestionDifficulty.MEDIUM),
        VirtueItem("الإتقان", "الإهمال والغش", "أداء العمل بأعلى جودة ومسؤولية", "إن الله يحب إذا عمل أحدكم عملاً أن يتقنه", QuestionDifficulty.EASY),
        VirtueItem("الاعتدال", "الإسراف والتقتير", "التوسط في الإنفاق والأكل والشرب والحياة", "وكلوا واشربوا ولا تسرفوا", QuestionDifficulty.EASY),
        VirtueItem("المروءة", "الدناءة", "التحلي بآداب الكرام والبعد عما يشين الشخصية", "من كمال العدالة في ميزان الشريعة", QuestionDifficulty.HARD),
        VirtueItem("الأناة", "العجلة", "التمهل والتروي قبل الحكم أو اتخاذ القرار", "التأني من الله والعجلة من الشيطان في التسرع", QuestionDifficulty.MEDIUM),
        VirtueItem("الرضا", "السخط", "طمأنينة القلب بقسمة الله وقضائه مع العمل", "من رضي فله الرضا", QuestionDifficulty.MEDIUM),
        VirtueItem("التعاون على البر", "التخاذل والأذى", "المشاركة في كل عمل نافع وخيري للمجتمع", "وتعاونوا على البر والتقوى", QuestionDifficulty.EASY),
        VirtueItem("إفشاء السلام", "القطيعة والجفاء", "البدء بتحية الإسلام لنشر المحبة والأمان", "ألا أدلكم على شيء إذا فعلتموه تحاببتم", QuestionDifficulty.EASY),
        VirtueItem("الورع", "التساهل بالمحرمات", "ترك ما لا بأس به حذراً مما به بأس", "من الحلال والحرام ومراتب التقوى", QuestionDifficulty.HARD),
        VirtueItem("الغِبطة المحمودة", "الحسد المذموم", "تمني مثل نعمة الغير من غير تمني زوالها عنه", "مباحة في العلم النافع والإنفاق في الخير", QuestionDifficulty.MEDIUM),
        VirtueItem("إغاثة الملهوف", "اللامبالاة", "المبادرة لمساعدة المحتاج والمصاب في كربته", "والله في عون العبد ما كان العبد في عون أخيه", QuestionDifficulty.EASY),
        VirtueItem("الابتسامة والبشاشة", "العبوس", "مقابلة الناس بوجه طلق مريح", "لا تحقرن من المعروف شيئاً", QuestionDifficulty.EASY),
        VirtueItem("حماية البيئة والرفق بالحيوان", "الإيذاء والإفساد", "إماطة الأذى والرفق بالحيوان وغرس الأشجار", "دخلت امرأة الجنة في كلب سقته", QuestionDifficulty.EASY),
        VirtueItem("احترام الكبير", "التطاول", "إجلال كبار السن وتوقيرهم في المجالس", "ليس منا من لم يرحم صغيرنا ويوقر كبيرنا", QuestionDifficulty.EASY),
        VirtueItem("الاستئذان", "التطفل", "الاستئذان ثلاثاً قبل دخول بيوت الآخرين", "فإن أُذن لك وإلا فارجع", QuestionDifficulty.EASY),
        VirtueItem("النصح السري", "التعيير العلني", "توجيه الأخ بلطف بعيداً عن أعين الناس", "الدين النصيحة بصدق وحكمة", QuestionDifficulty.MEDIUM),
        VirtueItem("الصبر على الجار", "أذى الجار", "الاحتمال والإحسان إلى الجار القريب والبعيد", "ما زال جبريل يوصيني بالجار", QuestionDifficulty.EASY)
    )

    val questions: List<QuizQuestion> by lazy {
        val list = mutableListOf<QuizQuestion>()
        val occasions = adhkars.map { it.occasion }
        val dhikrTexts = adhkars.map { it.dhikr }
        val benefits = adhkars.map { it.benefit }

        // 50 adhkars × 5 distinct angles = 250 questions
        adhkars.forEachIndexed { idx, d ->
            DomainQuestionBuilder.makeQuestion(
                id = "mn_od_$idx", domain = QuizDomain.MANNERS_ADHKAR, difficulty = d.diff,
                categoryLabel = "الأذكار اليومية",
                prompt = "ما هو الذكر أو الدعاء المأثور في «${d.occasion}»؟",
                correctOption = d.dhikr, distractorPool = dhikrTexts,
                explanation = "${d.occasion}: ${d.benefit}",
                seed = 141000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "mn_do_$idx", domain = QuizDomain.MANNERS_ADHKAR, difficulty = d.diff,
                categoryLabel = "مناسبات الأذكار",
                prompt = "متى يُقال هذا الذكر المأثور: «${d.dhikr}»؟",
                correctOption = d.occasion, distractorPool = occasions,
                explanation = "يُقال عند: ${d.occasion}",
                seed = 142000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "mn_ob_$idx", domain = QuizDomain.MANNERS_ADHKAR, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "فضائل الأذكار",
                prompt = "ما الفائدة أو الثمرة المرتبطة بـ «${d.occasion}»؟",
                correctOption = d.benefit, distractorPool = benefits,
                explanation = "${d.occasion}: ${d.benefit}",
                seed = 143000 + idx * 19
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "mn_bo_$idx", domain = QuizDomain.MANNERS_ADHKAR, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "ثمرات الذكر",
                prompt = "أي ذكر أو دعاء مأثور يُرجى منه: «${d.benefit}»؟",
                correctOption = d.occasion, distractorPool = occasions,
                explanation = "النص: ${d.dhikr}",
                seed = 144000 + idx * 23
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "mn_bd_$idx", domain = QuizDomain.MANNERS_ADHKAR, difficulty = QuestionDifficulty.HARD,
                categoryLabel = "حفظ الدعاء",
                prompt = "اختر نص الدعاء الصحيح الذي من ثمرته (${d.benefit}):",
                correctOption = d.dhikr, distractorPool = dhikrTexts,
                explanation = "المناسبة: ${d.occasion}",
                seed = 145000 + idx * 29
            )?.let(list::add)
        }

        // 40 virtues × 7 distinct angles = 280 questions!
        val vNames = virtues.map { it.virtue }
        val vOpps = virtues.map { it.opposite }
        val vDescs = virtues.map { it.description }
        val vRules = virtues.map { it.etiquetteRule }

        virtues.forEachIndexed { idx, v ->
            DomainQuestionBuilder.makeQuestion(
                id = "mn_vd_$idx", domain = QuizDomain.MANNERS_ADHKAR, difficulty = v.diff,
                categoryLabel = "الأخلاق والآداب",
                prompt = "ما تعريف خلق «${v.virtue}» في الإسلام؟",
                correctOption = v.description, distractorPool = vDescs,
                explanation = "${v.virtue}: ${v.etiquetteRule}",
                seed = 146000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "mn_dv_$idx", domain = QuizDomain.MANNERS_ADHKAR, difficulty = v.diff,
                categoryLabel = "الأخلاق والآداب",
                prompt = "أي خلق إسلامي يُعبَّر عنه بأنه: «${v.description}»؟",
                correctOption = v.virtue, distractorPool = vNames,
                explanation = "هو خلق: ${v.virtue}",
                seed = 147000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "mn_vo_$idx", domain = QuizDomain.MANNERS_ADHKAR, difficulty = QuestionDifficulty.EASY,
                categoryLabel = "أضداد الأخلاق",
                prompt = "ما الصفة المذمومة التي تُضاد خلق «${v.virtue}»؟",
                correctOption = v.opposite, distractorPool = vOpps,
                explanation = "${v.virtue} ضد ${v.opposite}",
                seed = 148000 + idx * 19
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "mn_ov_$idx", domain = QuizDomain.MANNERS_ADHKAR, difficulty = QuestionDifficulty.EASY,
                categoryLabel = "علاج الآفات",
                prompt = "أي خلق فاضل يعالج آفة «${v.opposite}»؟",
                correctOption = v.virtue, distractorPool = vNames,
                explanation = "يُعالج ${v.opposite} بالتحلي بخلق ${v.virtue}",
                seed = 149000 + idx * 23
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "mn_vr_$idx", domain = QuizDomain.MANNERS_ADHKAR, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "دليل وأثر",
                prompt = "ما الدليل أو القاعدة التربوية الموافقة لخلق «${v.virtue}»؟",
                correctOption = v.etiquetteRule, distractorPool = vRules,
                explanation = "${v.virtue}: ${v.etiquetteRule}",
                seed = 150000 + idx * 29
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "mn_rv_$idx", domain = QuizDomain.MANNERS_ADHKAR, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "فهم الآداب",
                prompt = "إلى أي خلق يدعونا هذا التوجيه النبوي أو القرآني: «${v.etiquetteRule}»؟",
                correctOption = v.virtue, distractorPool = vNames,
                explanation = "يرسخ هذا التوجيه خلق: ${v.virtue}",
                seed = 151000 + idx * 31
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "mn_ro_$idx", domain = QuizDomain.MANNERS_ADHKAR, difficulty = QuestionDifficulty.HARD,
                categoryLabel = "المقارنة الخُلقية",
                prompt = "الالتزام بتوجيه «${v.etiquetteRule}» يحمي المسلم تحديداً من آفة:",
                correctOption = v.opposite, distractorPool = vOpps,
                explanation = "يحمي من ${v.opposite} ويعزز ${v.virtue}",
                seed = 152000 + idx * 37
            )?.let(list::add)
        }

        DomainQuestionBuilder.finalizeDomain(list)
    }
}
