package com.example.data.domains

import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.model.QuizQuestion

object HadithDomainBank {

    private data class TermEntry(
        val term: String,
        val chapter: String,
        val definition: String,
        val diff: QuestionDifficulty
    )

    private val terms = listOf(
        TermEntry("الحديث الصحيح", "أقسام الخبر", "ما اتصل سنده بنقل العدل الضابط عن مثله بلا شذوذ ولا علة", QuestionDifficulty.EASY),
        TermEntry("الحديث الحسن", "أقسام الخبر", "ما اتصل سنده بنقل العدل خفيف الضبط بلا شذوذ ولا علة", QuestionDifficulty.EASY),
        TermEntry("الحديث الضعيف", "أقسام الخبر", "ما فقد شرطاً من شروط الصحيح أو الحسن", QuestionDifficulty.EASY),
        TermEntry("الحديث المتواتر", "طرق الوصول", "ما رواه جمع كثير يستحيل تواطؤهم على الكذب في كل طبقة", QuestionDifficulty.MEDIUM),
        TermEntry("حديث الآحاد", "طرق الوصول", "ما لم يجمع شروط التواتر ويشمل المشهور والعزيز والغريب", QuestionDifficulty.MEDIUM),
        TermEntry("الحديث المشهور", "طرق الوصول", "ما رواه ثلاثة فأكثر في كل طبقة ولم يبلغ حد التواتر", QuestionDifficulty.HARD),
        TermEntry("الحديث العزيز", "طرق الوصول", "ما لا يقل رواته عن اثنين في جميع طبقات السند", QuestionDifficulty.HARD),
        TermEntry("الحديث الغريب (الفرد)", "طرق الوصول", "ما تفرد بروايته راوٍ واحد في طبقة من طبقات السند", QuestionDifficulty.HARD),
        TermEntry("الحديث القدسي", "الانتساب", "ما رواه النبي ﷺ عن ربه تعالى بلفظه ومعناه ليس قرآناً", QuestionDifficulty.EASY),
        TermEntry("الحديث المرفوع", "الانتساب", "ما أُضيف إلى النبي ﷺ من قول أو فعل أو تقرير أو صفة", QuestionDifficulty.EASY),
        TermEntry("الحديث الموقوف", "الانتساب", "ما أُضيف إلى الصحابي من قول أو فعل أو تقرير", QuestionDifficulty.MEDIUM),
        TermEntry("الحديث المقطوع", "الانتساب", "ما أُضيف إلى التابعي أو من دونه من قول أو فعل", QuestionDifficulty.HARD),
        TermEntry("الحديث المتصل (الموصول)", "حالة السند", "ما اتصل إسناده مرفوعاً كان أو موقوفاً بلا سقط", QuestionDifficulty.MEDIUM),
        TermEntry("الحديث المرسل", "سقط الإسناد", "ما رفعه التابعي إلى النبي ﷺ مسقطاً الصحابي", QuestionDifficulty.MEDIUM),
        TermEntry("الحديث المنقطع", "سقط الإسناد", "ما سقط من إسناده راوٍ واحد أو أكثر لا على التوالي", QuestionDifficulty.HARD),
        TermEntry("الحديث المعضل", "سقط الإسناد", "ما سقط من إسناده راويان فأكثر على التوالي", QuestionDifficulty.HARD),
        TermEntry("الحديث المعلق", "سقط الإسناد", "ما حُذف من مبدأ إسناده راوٍ فأكثر على التوالي", QuestionDifficulty.HARD),
        TermEntry("الحديث المدلس", "العلل الخفية", "إخفاء عيب في الإسناد وتحسين لظاهره", QuestionDifficulty.HARD),
        TermEntry("الحديث الشاذ", "العلل الخفية", "ما رواه المقبول مخالفاً لمن هو أولى منه حفظاً أو عدداً", QuestionDifficulty.HARD),
        TermEntry("الحديث المنكر", "العلل الخفية", "ما رواه الضعيف مخالفاً للثقات", QuestionDifficulty.HARD),
        TermEntry("الحديث المعلل", "العلل الخفية", "ما اطلع فيه على علة خفية تقدح في صحته رغم سلامة ظاهره", QuestionDifficulty.HARD),
        TermEntry("الحديث المضطرب", "العلل الخفية", "ما رُوي على أوجه مختلفة متساوية لا يمكن الترجيح بينها", QuestionDifficulty.HARD),
        TermEntry("الحديث الموضوع", "أقسام الخبر", "الكذب المختلق المصنوع المنسوب إلى النبي ﷺ زوراً", QuestionDifficulty.EASY),
        TermEntry("السند (الإسناد)", "مكونات الحديث", "سلسلة الرجال الموصلة إلى متن الحديث", QuestionDifficulty.EASY),
        TermEntry("المتن", "مكونات الحديث", "ألفاظ الحديث التي ينتهي إليها السند", QuestionDifficulty.EASY),
        TermEntry("التخريج", "علوم الحديث", "الدلالة على موضع الحديث في مصادره الأصلية وبيان درجته", QuestionDifficulty.EASY),
        TermEntry("الجرح والتعديل", "علوم الحديث", "علم يبحث في أحوال الرواة من حيث قبول روايتهم أو ردها", QuestionDifficulty.MEDIUM),
        TermEntry("الصحابي", "مصطلحات الرواة", "من لقي النبي ﷺ مؤمناً به ومات على الإسلام", QuestionDifficulty.EASY),
        TermEntry("التابعي", "مصطلحات الرواة", "من لقي الصحابي مؤمناً ومات على الإسلام", QuestionDifficulty.EASY),
        TermEntry("العدالة", "شروط الراوي", "ملكة تحمل صاحبها على ملازمة التقوى والمروءة", QuestionDifficulty.MEDIUM),
        TermEntry("الضبط", "شروط الراوي", "إتقان الراوي لما سمعه بحيث يؤدي الحديث كما تلقاه", QuestionDifficulty.MEDIUM),
        TermEntry("الحديث المسلسل", "لطائف الإسناد", "حديث تتابع رواته على صفة أو حالة واحدة كالمسلسل بالمحبة", QuestionDifficulty.HARD),
        TermEntry("المتفق عليه", "مصادر السنة", "الحديث الذي رواه البخاري ومسلم كليهما في صحيحيهما", QuestionDifficulty.EASY),
        TermEntry("الرواية بالمعنى", "أداء الحديث", "نقل معنى الحديث بغير لفظه الحرفي عند ضابط اللغة بشروط", QuestionDifficulty.HARD),
        TermEntry("الأحاديث القولية", "أنواع السنة", "ما قاله النبي ﷺ من توجيهات وتشريعات", QuestionDifficulty.EASY),
        TermEntry("الأحاديث الفعلية", "أنواع السنة", "ما فعله النبي ﷺ من عبادات ومعاملات", QuestionDifficulty.EASY),
        TermEntry("الأحاديث التقريرية", "أنواع السنة", "ما فعله الصحابة أمامه ﷺ فأقره بسكوته أو مدحه", QuestionDifficulty.MEDIUM),
        TermEntry("الحديث الحسن لغيره", "أقسام الخبر", "ضعيف خفيف تقوى بمجيئه من طرق أخرى متعددة", QuestionDifficulty.HARD),
        TermEntry("الحديث الصحيح لغيره", "أقسام الخبر", "حديث حسن لذاته ارتقى للصحيح لتعدد طرقه", QuestionDifficulty.HARD),
        TermEntry("الناسخ والمنسوخ", "علوم الحديث", "علم معرفة الحديث المتأخر الذي رفع حكم الحديث المتقدم", QuestionDifficulty.HARD),
        TermEntry("أسباب ورود الحديث", "علوم الحديث", "معرفة الحادثة أو السؤال الذي قيل فيه الحديث", QuestionDifficulty.MEDIUM),
        TermEntry("غريب الحديث", "علوم الحديث", "شرح الألفاظ الغامضة أو النادرة الواقعة في متون السنة", QuestionDifficulty.MEDIUM),
        TermEntry("علم العلل", "علوم الحديث", "من أدق علوم الحديث لكشف الأوهام الخفية في الأسانيد", QuestionDifficulty.HARD),
        TermEntry("السنن الأربع", "مصادر السنة", "أبو داود والترمذي والنسائي وابن ماجه", QuestionDifficulty.EASY),
        TermEntry("الصحيحان", "مصادر السنة", "صحيح البخاري وصحيح مسلم وهما أصح الكتب بعد القرآن", QuestionDifficulty.EASY),
        TermEntry("الكتب الستة", "مصادر السنة", "الصحيحان والسنن الأربع المشهورة", QuestionDifficulty.EASY),
        TermEntry("الكتب التسعة", "مصادر السنة", "الكتب الستة مع موطأ مالك ومسند أحمد وسنن الدارمي", QuestionDifficulty.MEDIUM),
        TermEntry("المسانيد", "مصادر السنة", "كتب جُمعت فيها الأحاديث مرتبةً على أسماء الصحابة الرواة", QuestionDifficulty.MEDIUM),
        TermEntry("الجوامع", "مصادر السنة", "كتب شملت جميع أبواب الدين من العقيدة والأحكام والسير", QuestionDifficulty.MEDIUM),
        TermEntry("الأربعون النووية", "مصادر السنة", "مجموعة شهيرة من 42 حديثاً جامعاً للإمام النووي", QuestionDifficulty.EASY),
        TermEntry("رياض الصالحين", "مصادر السنة", "كتاب جامع في الأخلاق والآداب والترغيب للإمام النووي", QuestionDifficulty.EASY),
        TermEntry("بلوغ المرام", "مصادر السنة", "متن أحاديث الأحكام الشهير للحافظ ابن حجر العسقلاني", QuestionDifficulty.MEDIUM),
        TermEntry("المستدرك على الصحيحين", "مصادر السنة", "كتاب للإمام الحاكم النيسابوري", QuestionDifficulty.HARD),
        TermEntry("تحفة الأشراف", "مصادر السنة", "موسوعة في أطراف أحاديث الكتب الستة للمزي", QuestionDifficulty.HARD),
        TermEntry("الأدب المفرد", "مصادر السنة", "كتاب مستقل في الأخلاق والآداب للإمام البخاري", QuestionDifficulty.MEDIUM)
    )

    private data class NarratorOrBook(
        val name: String,
        val info: String,
        val typeLabel: String,
        val diff: QuestionDifficulty
    )

    private val narratorsAndBooks = listOf(
        NarratorOrBook("أبو هريرة رضي الله عنه", "أكثر الصحابة روايةً للحديث (نحو 5374 حديثاً)", "المكثرون من الرواية", QuestionDifficulty.EASY),
        NarratorOrBook("عبد الله بن عمر رضي الله عنهما", "ثاني أكثر الصحابة روايةً (2630 حديثاً)", "المكثرون من الرواية", QuestionDifficulty.EASY),
        NarratorOrBook("أنس بن مالك رضي الله عنه", "ثالث المكثرين وخادم النبي ﷺ عشر سنين", "المكثرون من الرواية", QuestionDifficulty.EASY),
        NarratorOrBook("عائشة بنت أبي بكر رضي الله عنهما", "أكثر النساء روايةً للحديث (2210 أحاديث)", "المكثرون من الرواية", QuestionDifficulty.EASY),
        NarratorOrBook("عبد الله بن عباس رضي الله عنهما", "ترجمان القرآن وحبر الأمة (1660 حديثاً)", "المكثرون من الرواية", QuestionDifficulty.EASY),
        NarratorOrBook("جابر بن عبد الله رضي الله عنهما", "أحد السبعة المكثرين (1540 حديثاً)", "المكثرون من الرواية", QuestionDifficulty.MEDIUM),
        NarratorOrBook("أبو سعيد الخدري رضي الله عنه", "أحد السبعة المكثرين (1170 حديثاً)", "المكثرون من الرواية", QuestionDifficulty.MEDIUM),
        NarratorOrBook("الإمام محمد بن إسماعيل البخاري", "صاحب الجامع الصحيح أصح كتاب بعد القرآن (ت 256 هـ)", "أئمة الحديث", QuestionDifficulty.EASY),
        NarratorOrBook("الإمام مسلم بن الحجاج", "صاحب صحيح مسلم وتلميذ البخاري (ت 261 هـ)", "أئمة الحديث", QuestionDifficulty.EASY),
        NarratorOrBook("الإمام أبو داود السجستاني", "صاحب السنن المشهورة المرتبة على الفقه (ت 275 هـ)", "أئمة الحديث", QuestionDifficulty.EASY),
        NarratorOrBook("الإمام الترمذي", "صاحب الجامع الشهير بالاهتمام ببيان درجة الحديث (ت 279 هـ)", "أئمة الحديث", QuestionDifficulty.EASY),
        NarratorOrBook("الإمام النسائي", "صاحب السنن الصغرى المعروفة بالمجتبى (ت 303 هـ)", "أئمة الحديث", QuestionDifficulty.MEDIUM),
        NarratorOrBook("الإمام ابن ماجه", "صاحب آخر السنن الأربع في الكتب الستة (ت 273 هـ)", "أئمة الحديث", QuestionDifficulty.MEDIUM),
        NarratorOrBook("الإمام مالك بن أنس", "صاحب كتاب الموطأ وإمام دار الهجرة (ت 179 هـ)", "أئمة الحديث", QuestionDifficulty.EASY),
        NarratorOrBook("الإمام أحمد بن حنبل", "صاحب المسند الكبير الذي يضم عشرات الآلاف من الأحاديث", "أئمة الحديث", QuestionDifficulty.EASY),
        NarratorOrBook("الإمام الدارمي", "صاحب سنن الدارمي وأحد شيوخ مسلم وأبي داود", "أئمة الحديث", QuestionDifficulty.HARD),
        NarratorOrBook("الإمام النووي", "مؤلف رياض الصالحين والأربعين النووية وشرح مسلم", "شراح الحديث", QuestionDifficulty.EASY),
        NarratorOrBook("الحافظ ابن حجر العسقلاني", "مؤلف فتح الباري في شرح صحيح البخاري", "شراح الحديث", QuestionDifficulty.EASY),
        NarratorOrBook("الإمام ابن شهاب الزهري", "من أوائل من دوّن الحديث رسمياً بأمر عمر بن عبد العزيز", "تدوين السنة", QuestionDifficulty.MEDIUM),
        NarratorOrBook("الإمام يحيى بن معين", "من كبار أئمة الجرح والتعديل في القرن الثالث", "علماء الجرح والتعديل", QuestionDifficulty.HARD),
        NarratorOrBook("الإمام الدارقطني", "أحد أبرز أئمة علم العلل في تاريخ الحديث", "علماء الجرح والتعديل", QuestionDifficulty.HARD),
        NarratorOrBook("الإمام الشافعي", "دافع عن حجية السنة في كتابه الأصولي «الرسالة»", "فقه السنة", QuestionDifficulty.MEDIUM),
        NarratorOrBook("أم الدرداء", "من فقيهات التابعيات ومحدثات الشام", "راويات الحديث", QuestionDifficulty.HARD),
        NarratorOrBook("عمرة بنت عبد الرحمن", "من أوثق التابعيات في رواية حديث عائشة", "راويات الحديث", QuestionDifficulty.HARD),
        NarratorOrBook("عمر بن عبد العزيز", "الخليفة الذي أمر بالتدوين الرسمي للحديث النبوي", "تدوين السنة", QuestionDifficulty.EASY),
        NarratorOrBook("همام بن منبه", "صاحب الصحيفة الصادقة المبكرة في رواية أبي هريرة", "تدوين السنة", QuestionDifficulty.HARD),
        NarratorOrBook("عبد الله بن عمرو بن العاص", "كاتب «الصحيفة الصادقة» في عهد النبي ﷺ", "تدوين السنة", QuestionDifficulty.MEDIUM),
        NarratorOrBook("الخطيب البغدادي", "صاحب الكفاية في علم الرواية ومؤرخ بغداد", "مصنفو المصطلح", QuestionDifficulty.HARD),
        NarratorOrBook("ابن الصلاح", "صاحب المقدمة الشهيرة في علوم الحديث", "مصنفو المصطلح", QuestionDifficulty.HARD),
        NarratorOrBook("السيوطي", "صاحب تدريب الراوي في شرح تقريب النواوي", "مصنفو المصطلح", QuestionDifficulty.HARD),
        NarratorOrBook("الإمام البيهقي", "صاحب السنن الكبرى وشعب الإيمان", "أئمة الحديث", QuestionDifficulty.HARD),
        NarratorOrBook("الإمام الطبراني", "صاحب المعاجم الثلاثة الكبير والأوسط والصغير", "أئمة الحديث", QuestionDifficulty.HARD),
        NarratorOrBook("الإمام ابن خزيمة", "صاحب صحيح ابن خزيمة وإمام الأئمة", "أئمة الحديث", QuestionDifficulty.HARD),
        NarratorOrBook("الإمام ابن حبان", "صاحب صحيح ابن حبان والتقاسيم والأنواع", "أئمة الحديث", QuestionDifficulty.HARD),
        NarratorOrBook("عمدة الأحكام", "متن مشهور في أحاديث الأحكام المتفق عليها للمقدسي", "كتب الحديث", QuestionDifficulty.MEDIUM),
        NarratorOrBook("فتح الباري", "أشهر شرح لصحيح البخاري للحافظ ابن حجر", "كتب الحديث", QuestionDifficulty.EASY),
        NarratorOrBook("المنهاج في شرح صحيح مسلم", "الشرح الأشهر لصحيح مسلم للإمام النووي", "كتب الحديث", QuestionDifficulty.MEDIUM),
        NarratorOrBook("جامع العلوم والحكم", "شرح موسع للأربعين النووية لابن رجب الحنبلي", "كتب الحديث", QuestionDifficulty.HARD),
        NarratorOrBook("الشمائل المحمدية", "كتاب شهير للإمام الترمذي في صفات النبي ﷺ", "كتب الحديث", QuestionDifficulty.MEDIUM),
        NarratorOrBook("التاريخ الكبير", "كتاب في تراجم الرواة للإمام البخاري", "كتب الحديث", QuestionDifficulty.HARD)
    )

    private data class FamousHadith(val start: String, val end: String, val lesson: String, val diff: QuestionDifficulty)

    private val famousHadiths = listOf(
        FamousHadith("إنما الأعمال بالنيات وإنما لكل امرئ ...", "ما نوى", "أساس قبول الأعمال بالإخلاص", QuestionDifficulty.EASY),
        FamousHadith("الدين ...", "النصيحة", "صدق التوجيه والخير للناس", QuestionDifficulty.EASY),
        FamousHadith("لا يؤمن أحدكم حتى يحب لأخيه ...", "ما يحب لنفسه", "كمال الأخوة والمحبة", QuestionDifficulty.EASY),
        FamousHadith("من كان يؤمن بالله واليوم الآخر فليقل خيراً ...", "أو ليصمت", "حفظ اللسان وآداب الكلام", QuestionDifficulty.EASY),
        FamousHadith("من حسن إسلام المرء تركه ...", "ما لا يعنيه", "الابتعاد عن الفضول", QuestionDifficulty.EASY),
        FamousHadith("الكلمة الطيبة ...", "صدقة", "أثر القول الحسن في القلوب", QuestionDifficulty.EASY),
        FamousHadith("تبسمك في وجه أخيك ...", "لك صدقة", "الرفق والبشاشة مع الناس", QuestionDifficulty.EASY),
        FamousHadith("المسلم من سلم المسلمون من لسانه ...", "ويده", "حماية المجتمع من الأذى", QuestionDifficulty.EASY),
        FamousHadith("لا ضرر ...", "ولا ضرار", "قاعدة فقهية عظيمة في منع الأذى", QuestionDifficulty.EASY),
        FamousHadith("خيركم من تعلم القرآن ...", "وعلّمه", "فضل تعليم كتاب الله", QuestionDifficulty.EASY),
        FamousHadith("الطهور ...", "شطر الإيمان", "مكانة الطهارة في الإسلام", QuestionDifficulty.EASY),
        FamousHadith("اتق الله حيثما كنت وأتبع السيئة الحسنة ...", "تمحها", "التدارك والمبادرة للخير", QuestionDifficulty.EASY),
        FamousHadith("يسّروا ولا تعسّروا وبشّروا ...", "ولا تنفّروا", "الرفق والتيسير في الدعوة", QuestionDifficulty.EASY),
        FamousHadith("البر ...", "حسن الخلق", "أسمى صفات الصلاح", QuestionDifficulty.EASY),
        FamousHadith("دع ما يريبك إلى ...", "ما لا يريبك", "الورع والابتعاد عن الشبهات", QuestionDifficulty.MEDIUM),
        FamousHadith("من سلك طريقاً يلتمس فيه علماً سهّل الله له به طريقاً ...", "إلى الجنة", "فضل طلب العلم الشرعي والنافع", QuestionDifficulty.EASY),
        FamousHadith("ما نقصت صدقة ...", "من مال", "البركة الحقيقية في الإنفاق", QuestionDifficulty.EASY),
        FamousHadith("لا تغضب، فردد مراراً: ...", "لا تغضب", "أهمية ضبط النفس والحلم", QuestionDifficulty.EASY),
        FamousHadith("أقرب ما يكون العبد من ربه وهو ...", "ساجد", "فضل الدعاء في السجود", QuestionDifficulty.EASY),
        FamousHadith("المؤمن القوي خير وأحب إلى الله من ...", "المؤمن الضعيف", "السعي للقوة الإيمانية والعملية", QuestionDifficulty.EASY),
        FamousHadith("احفظ الله ...", "يحفظك", "مراقبة الله في السر والعلن", QuestionDifficulty.EASY),
        FamousHadith("يد الله مع ...", "الجماعة", "فضل الوحدة والائتلاف", QuestionDifficulty.EASY),
        FamousHadith("الراحمون يرحمهم ...", "الرحمن", "فضل الرحمة بالخلق أجمعين", QuestionDifficulty.EASY),
        FamousHadith("تهادوا ...", "تحابوا", "أثر الهدية في توطيد المحبة", QuestionDifficulty.EASY),
        FamousHadith("من لا يرحم ...", "لا يُرحم", "الرحمة شرط لنيل رحمة الله", QuestionDifficulty.EASY),
        FamousHadith("الساعي على الأرملة والمسكين كالمجاهد ...", "في سبيل الله", "فضل التكافل الاجتماعي", QuestionDifficulty.MEDIUM),
        FamousHadith("إن الله جميل يحب ...", "الجمال", "جمال المظهر والأخلاق", QuestionDifficulty.EASY),
        FamousHadith("من غشنا ...", "فليس منا", "الأمانة والصدق في المعاملات", QuestionDifficulty.EASY),
        FamousHadith("أحب الأعمال إلى الله أدومها ...", "وإن قل", "المداومة على العمل الصالح", QuestionDifficulty.EASY),
        FamousHadith("المؤمن مرآة ...", "المؤمن", "النصح الصادق برفق وستر", QuestionDifficulty.EASY),
        FamousHadith("إن الله كتب الإحسان على ...", "كل شيء", "إتقان العمل والرحمة حتى بالحيوان", QuestionDifficulty.MEDIUM),
        FamousHadith("استعن بالله ...", "ولا تعجز", "المبادرة والهمة العالية", QuestionDifficulty.EASY),
        FamousHadith("الظلم ظلمات ...", "يوم القيامة", "التحذير الشديد من الظلم", QuestionDifficulty.EASY),
        FamousHadith("الدنيا سجن المؤمن ...", "وجنة الكافر", "قيمة نعيم الآخرة أمام الدنيا", QuestionDifficulty.MEDIUM),
        FamousHadith("من صام رمضان إيماناً واحتساباً غفر له ما تقدم من ...", "ذنبه", "فضل صيام رمضان بإخلاص", QuestionDifficulty.EASY),
        FamousHadith("أفضل الصدقة سقي ...", "الماء", "عظيم أجر توفير الماء للناس", QuestionDifficulty.EASY),
        FamousHadith("خير الناس ...", "أنفعهم للناس", "ميزان الخيرية في خدمة الخلق", QuestionDifficulty.EASY),
        FamousHadith("الحياء لا يأتي إلا ...", "بخير", "فضل خلق الحياء الرفيع", QuestionDifficulty.EASY),
        FamousHadith("ما من مسلم يغرس غرساً أو يزرع زرعاً إلا كان له ...", "صدقة", "فضل الزراعة والإعمار والرفق", QuestionDifficulty.MEDIUM),
        FamousHadith("كلكم راعٍ وكلكم مسؤول عن ...", "رعيته", "المسؤولية الفردية والأسرية", QuestionDifficulty.EASY)
    )

    val questions: List<QuizQuestion> by lazy {
        val list = mutableListOf<QuizQuestion>()
        val tNames = terms.map { it.term }
        val tDefs = terms.map { it.definition }
        val tChapters = terms.map { it.chapter }.distinct()

        // 55 terms × 4 angles = 220 questions
        terms.forEachIndexed { idx, t ->
            DomainQuestionBuilder.makeQuestion(
                id = "hd_td_$idx", domain = QuizDomain.HADITH, difficulty = t.diff,
                categoryLabel = t.chapter,
                prompt = "ما المقصود بمصطلح «${t.term}» في علوم الحديث؟",
                correctOption = t.definition, distractorPool = tDefs,
                explanation = "${t.term}: ${t.definition}",
                seed = 101000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hd_dt_$idx", domain = QuizDomain.HADITH, difficulty = t.diff,
                categoryLabel = t.chapter,
                prompt = "ما المصطلح الحديثي الذي يُعرَّف بأنه: «${t.definition}»؟",
                correctOption = t.term, distractorPool = tNames,
                explanation = "المصطلح هو: ${t.term}",
                seed = 102000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hd_tc_$idx", domain = QuizDomain.HADITH, difficulty = QuestionDifficulty.EASY,
                categoryLabel = "فروع علوم الحديث",
                prompt = "إلى أي مبحث من مباحث علوم الحديث ينتمي «${t.term}»؟",
                correctOption = t.chapter, distractorPool = tChapters,
                explanation = "يندرج ضمن: ${t.chapter}",
                seed = 103000 + idx * 19
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hd_tv_$idx", domain = QuizDomain.HADITH, difficulty = QuestionDifficulty.HARD,
                categoryLabel = "مراجعة المصطلح",
                prompt = "ضمن مبحث «${t.chapter}»، ما التسمية الدقيقة لوصف (${t.definition})؟",
                correctOption = t.term, distractorPool = tNames,
                explanation = "الإجابة الصحيحة: ${t.term}",
                seed = 104000 + idx * 23
            )?.let(list::add)
        }

        // 40 narrators & books × 4 angles = 160 questions
        val nbNames = narratorsAndBooks.map { it.name }
        val nbInfos = narratorsAndBooks.map { it.info }
        val nbTypes = narratorsAndBooks.map { it.typeLabel }.distinct()

        narratorsAndBooks.forEachIndexed { idx, nb ->
            DomainQuestionBuilder.makeQuestion(
                id = "hd_ni_$idx", domain = QuizDomain.HADITH, difficulty = nb.diff,
                categoryLabel = nb.typeLabel,
                prompt = "من هو صاحب هذا الوصف أو المكانة في علوم السنة: «${nb.info}»؟",
                correctOption = nb.name, distractorPool = nbNames,
                explanation = "${nb.name}: ${nb.info}",
                seed = 105000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hd_in_$idx", domain = QuizDomain.HADITH, difficulty = nb.diff,
                categoryLabel = nb.typeLabel,
                prompt = "بمَ اشتهر «${nb.name}» في تاريخ الحديث النبوي؟",
                correctOption = nb.info, distractorPool = nbInfos,
                explanation = "${nb.name}: ${nb.info}",
                seed = 106000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hd_nt_$idx", domain = QuizDomain.HADITH, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "تصنيف الرواة والكتب",
                prompt = "ضمن أي فئة يُصنّف «${nb.name}»؟",
                correctOption = nb.typeLabel, distractorPool = nbTypes,
                explanation = "يُصنّف ضمن: ${nb.typeLabel}",
                seed = 107000 + idx * 19
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hd_nx_$idx", domain = QuizDomain.HADITH, difficulty = QuestionDifficulty.HARD,
                categoryLabel = "تحديد الاسم",
                prompt = "في فئة «${nb.typeLabel}»، من الذي يوافق وصف: «${nb.info}»؟",
                correctOption = nb.name, distractorPool = nbNames,
                explanation = "هو: ${nb.name}",
                seed = 108000 + idx * 23
            )?.let(list::add)
        }

        // 40 famous short authentic hadiths × 4 angles = 160 questions!
        val hEnds = famousHadiths.map { it.end }
        val hStarts = famousHadiths.map { it.start }
        val hLessons = famousHadiths.map { it.lesson }

        famousHadiths.forEachIndexed { idx, h ->
            DomainQuestionBuilder.makeQuestion(
                id = "hd_fe_$idx", domain = QuizDomain.HADITH, difficulty = h.diff,
                categoryLabel = "إتمام الحديث",
                prompt = "أكمل الحديث النبوي الشريف:",
                verseSnippet = h.start,
                correctOption = h.end, distractorPool = hEnds,
                explanation = "المعنى والدرس: ${h.lesson}",
                seed = 109000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hd_fl_$idx", domain = QuizDomain.HADITH, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "فقه الحديث",
                prompt = "ما أبرز قيمة أو درس مستفاد من حديث: «${h.start} ${h.end}»؟",
                correctOption = h.lesson, distractorPool = hLessons,
                explanation = "يدل الحديث على: ${h.lesson}",
                seed = 110000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hd_fs_$idx", domain = QuizDomain.HADITH, difficulty = QuestionDifficulty.MEDIUM,
                categoryLabel = "مقاصد السنة",
                prompt = "أي حديث نبوي شريف يرسخ مبدأ: «${h.lesson}»؟",
                correctOption = h.start, distractorPool = hStarts,
                explanation = "تمام الحديث: ${h.start} ${h.end}",
                seed = 111000 + idx * 19
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "hd_fh_$idx", domain = QuizDomain.HADITH, difficulty = QuestionDifficulty.HARD,
                categoryLabel = "تثبيت الحفظ",
                prompt = "ما الكلمة أو الجملة التي تختم الحديث الذي يُستفاد منه (${h.lesson})؟",
                correctOption = h.end, distractorPool = hEnds,
                explanation = "${h.start} ${h.end}",
                seed = 112000 + idx * 23
            )?.let(list::add)
        }

        DomainQuestionBuilder.finalizeDomain(list)
    }
}
