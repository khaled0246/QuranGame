package com.example.data.domains

import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.model.QuizQuestion

object FiqhDomainBank {

    private data class FiqhEntry(
        val term: String,
        val chapter: String,
        val ruling: String,
        val meaning: String,
        val diff: QuestionDifficulty
    )

    private val entries = listOf(
        // الطهارة
        FiqhEntry("النية في الوضوء", "الطهارة", "ركن / شرط صحة", "القصد القلبي لرفع الحدث أو استباحة الصلاة", QuestionDifficulty.EASY),
        FiqhEntry("غسل الوجه", "الطهارة", "ركن من فروض الوضوء", "من منبت شعر الرأس المعتاد إلى الذقن طولاً وما بين الأذنين عرضاً", QuestionDifficulty.EASY),
        FiqhEntry("غسل اليدين إلى المرفقين", "الطهارة", "ركن من فروض الوضوء", "إيصال الماء إلى اليدين مع إدخال المرفقين", QuestionDifficulty.EASY),
        FiqhEntry("مسح الرأس", "الطهارة", "ركن من فروض الوضوء", "إمرار اليد المبللة بالماء على الرأس في الوضوء", QuestionDifficulty.EASY),
        FiqhEntry("غسل الرجلين إلى الكعبين", "الطهارة", "ركن من فروض الوضوء", "غسل القدمين مع العظمين البارزين أسفل الساق", QuestionDifficulty.EASY),
        FiqhEntry("المضمضة والاستنشاق", "الطهارة", "سنة مؤكدة (واجب عند الحنابلة)", "إدخال الماء في الفم والأنف ثم إخراجه", QuestionDifficulty.EASY),
        FiqhEntry("التسمية قبل الوضوء", "الطهارة", "سنة مستحبة", "قول بسم الله عند الشروع في الوضوء", QuestionDifficulty.EASY),
        FiqhEntry("السواك عند الوضوء", "الطهارة", "سنة مؤكدة", "تنظيف الأسنان واللثة عند كل وضوء وصلاة", QuestionDifficulty.EASY),
        FiqhEntry("التيامن في الوضوء", "الطهارة", "سنة مستحبة", "البدء بغسل العضو الأيمن قبل الأيسر", QuestionDifficulty.EASY),
        FiqhEntry("تخليل أصابع اليدين والرجلين", "الطهارة", "سنة مستحبة", "إيصال الماء بين الأصابع أثناء الوضوء", QuestionDifficulty.MEDIUM),
        FiqhEntry("التيمم", "الطهارة", "رخصة عند فقد الماء أو الضرر", "ضرب التراب الطهور ومسح الوجه والكفين بدلاً من الماء", QuestionDifficulty.EASY),
        FiqhEntry("المسح على الخفين للمقيم", "الطهارة", "رخصة يوم وليلة", "جواز المسح فوق الخف الملبوس على طهارة 24 ساعة", QuestionDifficulty.EASY),
        FiqhEntry("المسح على الخفين للمسافر", "الطهارة", "رخصة ثلاثة أيام بلياليها", "جواز المسح فوق الخف للمسافر 72 ساعة", QuestionDifficulty.MEDIUM),
        FiqhEntry("الماء الطهور", "الطهارة", "يرفع الحدث ويزيل الخبث", "الماء الباقي على أصل خلقته كمطر وبحر ونهر", QuestionDifficulty.EASY),
        FiqhEntry("خروج الريح", "الطهارة", "ناقض للوضوء", "أحد نواقض الوضوء المجمع عليها عند الفقهاء", QuestionDifficulty.EASY),
        FiqhEntry("النوم المستغرق", "الطهارة", "ناقض للوضوء", "النوم الثقيل الذي يزول معه الإدراك", QuestionDifficulty.EASY),
        FiqhEntry("الاستجمار", "الطهارة", "طهارة مبيحة عند خلو الموضع", "إزالة النجاسة بثلاث مسحات طاهرات منقية كالحجر", QuestionDifficulty.MEDIUM),
        FiqhEntry("غسل الجنابة", "الطهارة", "فرض واجب للصلاة", "تعميم البدن بالماء الطهور مع النية والمضمضة والاستنشاق", QuestionDifficulty.EASY),
        FiqhEntry("غسل يوم الجمعة", "الطهارة", "سنة مؤكدة", "الاغتسال والتطيب والتهيؤ قبل صلاة الجمعة", QuestionDifficulty.EASY),
        FiqhEntry("إزالة النجاسة عن البدن والثوب", "الطهارة", "شرط لصحة الصلاة", "تطهير موضع الصلاة والملابس والبدن من النجاسات", QuestionDifficulty.EASY),
        FiqhEntry("السؤر الطاهر", "الطهارة", "طاهر مطهر على الأصح", "بقية الماء في الإناء بعد شرب الإنسان أو الهرة", QuestionDifficulty.HARD),
        FiqhEntry("الحدث الأصغر", "الطهارة", "يُرفع بالوضوء", "وصف حكمي يمنع الصلاة ومس المصحف", QuestionDifficulty.EASY),
        FiqhEntry("الحدث الأكبر", "الطهارة", "يُرفع بالغسل", "ما يوجب الغسل الكامل كالجنابة والحيض", QuestionDifficulty.EASY),
        FiqhEntry("الموالاة في الوضوء", "الطهارة", "ركن عند المالكية والحنابلة", "غسل العضو التالي قبل أن يجف الذي قبله", QuestionDifficulty.HARD),
        FiqhEntry("الترتيب في الوضوء", "الطهارة", "ركن عند الشافعية والحنابلة", "الالتزام بترتيب الأعضاء كما وردت في آية المائدة", QuestionDifficulty.MEDIUM),
        FiqhEntry("غسل الميت وتكفينه", "الطهارة", "فرض كفاية", "تجهيز المتوفى المسلم قبل الصلاة عليه ودفنه", QuestionDifficulty.MEDIUM),
        FiqhEntry("النضح في بول الرضيع الذكر", "الطهارة", "رخصة تطهير خفيفة", "رش الماء عليه ما دام لم يأكل الطعام بشهوة", QuestionDifficulty.HARD),

        // الصلاة
        FiqhEntry("تكبيرة الإحرام", "الصلاة", "ركن في الصلاة", "قول الله أكبر للدخول في الصلاة ولا تنعقد بدونها", QuestionDifficulty.EASY),
        FiqhEntry("قراءة الفاتحة", "الصلاة", "ركن في كل ركعة", "أوجب سورة لا تصح الصلاة بدونها على الراجح", QuestionDifficulty.EASY),
        FiqhEntry("الركوع", "الصلاة", "ركن في الصلاة", "الانحناء حتى تصل اليدان إلى الركبتين مع الطمأنينة", QuestionDifficulty.EASY),
        FiqhEntry("الاعتدال بعد الركوع", "الصلاة", "ركن في الصلاة", "القيام منتصباً مطمئناً بعد الرفع من الركوع", QuestionDifficulty.EASY),
        FiqhEntry("السجود على الأعضاء السبعة", "الصلاة", "ركن في الصلاة", "الجبهة والأنف والكفان والركبتان وأطراف القدمين", QuestionDifficulty.EASY),
        FiqhEntry("الطمأنينة", "الصلاة", "ركن في الصلاة", "السكون في كل حركة بمقدار ما تستقر الأعضاء", QuestionDifficulty.EASY),
        FiqhEntry("التشهد الأخير", "الصلاة", "ركن في الصلاة", "الجلوس الأخير وقراءة التحيات والصلاة الإبراهيمية", QuestionDifficulty.EASY),
        FiqhEntry("التسليم للخروج من الصلاة", "الصلاة", "ركن في الصلاة", "قول السلام عليكم ورحمة الله لإنهاء الصلاة", QuestionDifficulty.EASY),
        FiqhEntry("دخول الوقت", "الصلاة", "شرط لصحة الصلاة", "لا تُجزئ الفريضة قبل دخول وقتها المحدد شرعاً", QuestionDifficulty.EASY),
        FiqhEntry("استقبال القبلة", "الصلاة", "شرط لصحة الصلاة", "التوجه إلى الكعبة المشرفة عند القدرة", QuestionDifficulty.EASY),
        FiqhEntry("ستر العورة", "الصلاة", "شرط لصحة الصلاة", "تغطية ما يجب ستره شرعاً من البدن في الصلاة", QuestionDifficulty.EASY),
        FiqhEntry("دعاء الاستفتاح", "الصلاة", "سنة مستحبة", "ذكر يُقال بعد تكبيرة الإحرام وقبل الفاتحة", QuestionDifficulty.EASY),
        FiqhEntry("رفع اليدين عند التكبير", "الصلاة", "سنة مستحبة", "عند الإحرام والركوع والرفع منه والقيام للثالثة", QuestionDifficulty.MEDIUM),
        FiqhEntry("قراءة سورة بعد الفاتحة", "الصلاة", "سنة مستحبة", "في الركعتين الأوليين من الفرائض وفي النوافل", QuestionDifficulty.EASY),
        FiqhEntry("سجود السهو", "الصلاة", "واجب لجبر الخلل", "سجدتان في آخر الصلاة عند زيادة أو نقص أو شك", QuestionDifficulty.EASY),
        FiqhEntry("الضحك بالقهقهة", "الصلاة", "مبطل للصلاة", "يقطع الصلاة ويجب إعادة أدائها عند جمهور العلماء", QuestionDifficulty.EASY),
        FiqhEntry("الأكل والشرب عمداً", "الصلاة", "مبطل للصلاة", "ينافي هيئة الصلاة ويبطلها بإجماع الفقهاء", QuestionDifficulty.EASY),
        FiqhEntry("الكلام العمد بغير مصلحة", "الصلاة", "مبطل للصلاة", "التحدث بكلام الناس عمداً يبطل الصلاة", QuestionDifficulty.EASY),
        FiqhEntry("صلاة الجمعة", "الصلاة", "فرض عين على المقيمين", "ركعتان جهريتان بعد خطبتين بدلاً عن الظهر", QuestionDifficulty.EASY),
        FiqhEntry("صلاة الجنازة", "الصلاة", "فرض كفاية", "أربع تكبيرات بلا ركوع ولا سجود للدعاء للميت", QuestionDifficulty.EASY),
        FiqhEntry("صلاة الكسوف والخسوف", "الصلاة", "سنة مؤكدة", "ركعتان في كل ركعة قيامان وركوعان وسجودان", QuestionDifficulty.MEDIUM),
        FiqhEntry("صلاة الاستسقاء", "الصلاة", "سنة عند الجدب", "صلاة ودعاء لطلب نزول الغيث والرحمة", QuestionDifficulty.EASY),
        FiqhEntry("صلاة الاستخارة", "الصلاة", "سنة عند الحيرة", "ركعتان من غير الفريضة يعقبهما دعاء طلب الخيرة", QuestionDifficulty.EASY),
        FiqhEntry("صلاة الوتر", "الصلاة", "سنة مؤكدة", "تُختم بها صلاة الليل وأقلها ركعة واحدة", QuestionDifficulty.EASY),
        FiqhEntry("السنن الرواتب", "الصلاة", "ثنتا عشرة ركعة يومياً", "نوافل ثابتة قبل أو بعد الصلوات المفروضة", QuestionDifficulty.EASY),
        FiqhEntry("قصر الصلاة للمسافر", "الصلاة", "رخصة مشروعة", "أداء الرباعية ركعتين عند السفر المعتبر شرعاً", QuestionDifficulty.EASY),
        FiqhEntry("الجمع بين الصلاتين", "الصلاة", "رخصة عند الحاجة", "الجمع بين الظهر والعصر أو المغرب والعشاء في السفر والمطر", QuestionDifficulty.EASY),
        FiqhEntry("صلاة الضحى", "الصلاة", "سنة مستحبة", "من ارتفاع الشمس قدر رمح حتى قبيل الزوال", QuestionDifficulty.EASY),
        FiqhEntry("تحية المسجد", "الصلاة", "سنة مؤكدة", "ركعتان تُصليان عند دخول المسجد قبل الجلوس", QuestionDifficulty.EASY),
        FiqhEntry("الأذان والإقامة", "الصلاة", "فرض كفاية للرجال", "الإعلام بدخول وقت الصلاة والشروع فيها", QuestionDifficulty.EASY),
        FiqhEntry("سترة المصلي", "الصلاة", "سنة مؤكدة", "ما يضعه المصلي أمامه ليمنع المرور بين يديه", QuestionDifficulty.MEDIUM),
        FiqhEntry("سجود التلاوة", "الصلاة", "سنة عند قراءة آية سجدة", "سجدة واحدة عند المرور بمواضع السجود في القرآن", QuestionDifficulty.MEDIUM),
        FiqhEntry("الجلوس بين السجدتين", "الصلاة", "ركن في الصلاة", "الفصل المطمئن بين السجدة الأولى والثانية", QuestionDifficulty.EASY),
        FiqhEntry("تشهد أول", "الصلاة", "واجب (سنة عند الشافعية)", "الجلوس بعد الركعة الثانية في الثلاثية والرباعية", QuestionDifficulty.MEDIUM),
        FiqhEntry("عدد ركعات الفرائض اليومية", "الصلاة", "سبع عشرة ركعة", "الفجر 2 والظهر 4 والعصر 4 والمغرب 3 والعشاء 4", QuestionDifficulty.EASY),
        FiqhEntry("صلاة التراويح", "الصلاة", "سنة مؤكدة في رمضان", "قيام ليالي شهر رمضان جماعةً أو فرادى", QuestionDifficulty.EASY),

        // الزكاة
        FiqhEntry("نصاب الذهب", "الزكاة", "85 جراماً تقريباً", "الحد الأدنى من الذهب الخالص لوجوب الزكاة", QuestionDifficulty.EASY),
        FiqhEntry("نصاب الفضة", "الزكاة", "595 جراماً تقريباً", "الحد الأدنى من الفضة الخالصة لوجوب الزكاة", QuestionDifficulty.MEDIUM),
        FiqhEntry("نسبة زكاة المال", "الزكاة", "ربع العشر (2.5%)", "المقدار الواجب إخراجه عند بلوغ النصاب وحولان الحول", QuestionDifficulty.EASY),
        FiqhEntry("حولان الحول", "الزكاة", "شرط وجوب في المال", "مرور عام هجري كامل على ملك النصاب", QuestionDifficulty.EASY),
        FiqhEntry("زكاة الفطر", "الزكاة", "واجبة على كل مسلم", "صاع من غالب قوت البلد تُخرج قبل صلاة العيد", QuestionDifficulty.EASY),
        FiqhEntry("مصارف الزكاة الثمانية", "الزكاة", "محددة في سورة التوبة", "الفقراء والمساكين والعاملون والمؤلفة والرقاب والغارمون وسبيل الله وابن السبيل", QuestionDifficulty.EASY),
        FiqhEntry("زكاة الزروع المسقية بالمطر", "الزكاة", "العُشر (10%)", "ما سُقي بغير كلفة ومؤونة كالأمطار والأنهار", QuestionDifficulty.MEDIUM),
        FiqhEntry("زكاة الزروع المسقية بالآلة", "الزكاة", "نصف العشر (5%)", "ما سُقي بكلفة ومؤونة كالمضخات والآبار", QuestionDifficulty.MEDIUM),
        FiqhEntry("نصاب الزروع والثمار", "الزكاة", "خمسة أوسق", "نحو 653 كجم تقريباً من الحبوب والثمار المدخرة", QuestionDifficulty.HARD),
        FiqhEntry("الركاز", "الزكاة", "الدفين الجاهلي وفيه الخمس (20%)", "ما وُجد مدفوناً في الأرض من كنوز قبل الإسلام", QuestionDifficulty.HARD),
        FiqhEntry("عروض التجارة", "الزكاة", "تُزكى بقيمتها ربع العشر", "كل ما أُعدّ للبيع والشراء بقصد الربح", QuestionDifficulty.MEDIUM),
        FiqhEntry("زكاة الإبل الأدنى", "الزكاة", "خمس من الإبل (وفيها شاة)", "أول نصاب تجب فيه الزكاة من بهيمة الإبل", QuestionDifficulty.HARD),
        FiqhEntry("زكاة الغنم الأدنى", "الزكاة", "أربعون شاة (وفيها شاة)", "أول نصاب تجب فيه الزكاة في الضأن والمعز", QuestionDifficulty.MEDIUM),
        FiqhEntry("زكاة البقر الأدنى", "الزكاة", "ثلاثون بقرة (وفيها تبيع)", "أول نصاب تجب فيه الزكاة في البقر", QuestionDifficulty.HARD),
        FiqhEntry("الغارمون", "الزكاة", "أحد مصارف الزكاة الثمانية", "المدينون العاجزون عن سداد ديونهم المباحة", QuestionDifficulty.EASY),
        FiqhEntry("ابن السبيل", "الزكاة", "أحد مصارف الزكاة الثمانية", "المسافر المنقطع الذي نفدت نفقته في الطريق", QuestionDifficulty.EASY),

        // الصوم
        FiqhEntry("النية في صيام الفرض", "الصوم", "ركن واجب تبييته ليلاً", "العزم على الصوم قبل طلوع الفجر في رمضان", QuestionDifficulty.EASY),
        FiqhEntry("الإمساك عن المفطرات", "الصوم", "ركن الصوم", "الامتناع عن الطعام والشراب والجماع من الفجر للمغرب", QuestionDifficulty.EASY),
        FiqhEntry("الأكل والشرب ناسياً", "الصوم", "لا يفسد الصوم", "يُتم صومه ولا قضاء عليه لأن الله أطعمه وسقاه", QuestionDifficulty.EASY),
        FiqhEntry("تعجيل الفطر", "الصوم", "سنة مستحبة", "الإسراع بالإفطار فور تحقق غروب الشمس", QuestionDifficulty.EASY),
        FiqhEntry("تأخير السحور", "الصوم", "سنة مستحبة", "تناول طعام السحور قبيل أذان الفجر لوجود البركة", QuestionDifficulty.EASY),
        FiqhEntry("القيء عمداً", "الصوم", "يفطر الصائم ويوجب القضاء", "إخراج ما في المعدة باختيار وعمد في نهار رمضان", QuestionDifficulty.MEDIUM),
        FiqhEntry("صيام ستة أيام من شوال", "الصوم", "سنة مستحبة", "تعديل صيام الدهر مع رمضان لمن صامها", QuestionDifficulty.EASY),
        FiqhEntry("صيام يوم عرفة", "الصوم", "سنة مؤكدة لغير الحاج", "يكفر السنة الماضية والسنة القابلة", QuestionDifficulty.EASY),
        FiqhEntry("صيام يوم عاشوراء", "الصوم", "سنة مؤكدة", "العاشر من المحرم ويكفر السنة الماضية", QuestionDifficulty.EASY),
        FiqhEntry("صيام أيام البيض", "الصوم", "سنة مستحبة", "الثالث عشر والرابع عشر والخامس عشر من كل شهر هجري", QuestionDifficulty.EASY),
        FiqhEntry("صيام يومي العيدين", "الصوم", "محرم باتفاق العلماء", "الفطر والأضحى لا يجوز صيامهما", QuestionDifficulty.EASY),
        FiqhEntry("الاعتكاف", "الصوم", "سنة مؤكدة في العشر الأواخر", "لزوم المسجد لطاعة الله بنية مخصوصة", QuestionDifficulty.EASY),
        FiqhEntry("الفدية للعاجز عن الصوم", "الصوم", "إطعام مسكين عن كل يوم", "تُخرج لمن لا يرجى برؤه لكبر سن أو مرض مزمن", QuestionDifficulty.EASY),
        FiqhEntry("أيام التشريق", "الصوم", "يحرم صومها إلا للمتمتع بلا هدي", "الحادي عشر والثاني عشر والثالث عشر من ذي الحجة", QuestionDifficulty.HARD),
        FiqhEntry("صيام الاثنين والخميس", "الصوم", "سنة نبوية مستحبة", "يومان تُعرض فيهما الأعمال على الله", QuestionDifficulty.EASY),
        FiqhEntry("القضاء قبل رمضان التالي", "الصوم", "واجب على من أفطر بعذر", "إعادة الأيام التي أُفطرت بسبب مرض أو سفر", QuestionDifficulty.EASY),

        // الحج والعمرة
        FiqhEntry("الإحرام", "الحج والعمرة", "ركن في الحج والعمرة", "نية الدخول في النسك من الميقات المكاني", QuestionDifficulty.EASY),
        FiqhEntry("الوقوف بعرفة", "الحج والعمرة", "أعظم أركان الحج", "الوجود بأرض عرفة يوم التاسع من ذي الحجة", QuestionDifficulty.EASY),
        FiqhEntry("طواف الإفاضة", "الحج والعمرة", "ركن في الحج", "سبعة أشواط حول الكعبة بعد النحر يوم العيد", QuestionDifficulty.EASY),
        FiqhEntry("السعي بين الصفا والمروة", "الحج والعمرة", "ركن في الحج والعمرة", "سبعة أشواط تبدأ بالصفا وتنتهي بالمروة", QuestionDifficulty.EASY),
        FiqhEntry("الحلق أو التقصير", "الحج والعمرة", "واجب أو ركن للتحلل", "إزالة شعر الرأس أو تقصيره بعد إتمام المناسك", QuestionDifficulty.EASY),
        FiqhEntry("المبيت بمزدلفة", "الحج والعمرة", "واجب من واجبات الحج", "المكث بمزدلفة ليلة العاشر من ذي الحجة بعد الإفاضة من عرفة", QuestionDifficulty.MEDIUM),
        FiqhEntry("رمي الجمرات", "الحج والعمرة", "واجب من واجبات الحج", "رمي جمرة العقبة يوم العيد والجمرات الثلاث أيام التشريق", QuestionDifficulty.EASY),
        FiqhEntry("المبيت بمنى ليالي التشريق", "الحج والعمرة", "واجب من واجبات الحج", "المكث بمنى أكثر الليل في أيام التشريق", QuestionDifficulty.MEDIUM),
        FiqhEntry("طواف الوداع", "الحج والعمرة", "واجب عند المغادرة", "آخر عهد الحاج بالبيت الحرام قبل السفر", QuestionDifficulty.MEDIUM),
        FiqhEntry("ميقات أهل المدينة", "الحج والعمرة", "ذو الحليفة (أبيار علي)", "المكان المخصص لإحرام القادمين من جهة المدينة", QuestionDifficulty.MEDIUM),
        FiqhEntry("ميقات أهل الشام ومصر", "الحج والعمرة", "الجحفة (رابغ)", "المكان المخصص لإحرام القادمين من الشام ومصر والمغرب", QuestionDifficulty.HARD),
        FiqhEntry("ميقات أهل اليمن", "الحج والعمرة", "يلملم", "المكان المخصص لإحرام القادمين من جهة اليمن", QuestionDifficulty.HARD),
        FiqhEntry("ميقات أهل نجد", "الحج والعمرة", "قرن المنازل (السيل الكبير)", "المكان المخصص لإحرام القادمين من نجد والطائف", QuestionDifficulty.HARD),
        FiqhEntry("ميقات أهل العراق", "الحج والعمرة", "ذات عرق", "المكان المخصص لإحرام القادمين من جهة العراق", QuestionDifficulty.HARD),
        FiqhEntry("التمتع في الحج", "الحج والعمرة", "أفضل أنساك الحج", "أداء العمرة في أشهر الحج ثم التحلل ثم الإحرام بالحج", QuestionDifficulty.MEDIUM),
        FiqhEntry("القِران في الحج", "الحج والعمرة", "أحد أنساك الحج الثلاثة", "الإحرام بالحج والعمرة معاً بنية واحدة", QuestionDifficulty.MEDIUM),
        FiqhEntry("الإفراد في الحج", "الحج والعمرة", "أحد أنساك الحج الثلاثة", "الإحرام بالحج وحده بلا عمرة قبله ولا هدي واجب", QuestionDifficulty.MEDIUM),
        FiqhEntry("الأضحية", "الحج والعمرة", "سنة مؤكدة", "ما يُذبح من بهيمة الأنعام أيام النحر تقرباً لله", QuestionDifficulty.EASY),
        FiqhEntry("العقيقة", "الحج والعمرة", "سنة مؤكدة عند المولود", "تُذبح شاتان عن الغلام وشاة عن الجارية في اليوم السابع", QuestionDifficulty.EASY),

        // المعاملات والأحكام العامة
        FiqhEntry("الربا", "المعاملات", "محرم من الكبائر", "الزيادة المشروطة في القرض أو التفاضل في الأصناف الربوية", QuestionDifficulty.EASY),
        FiqhEntry("بيع الغرر", "المعاملات", "منهي عنه شرعاً", "البيع الذي فيه جهالة فاحشة أو مخاطرة غير معلومة العاقبة", QuestionDifficulty.MEDIUM),
        FiqhEntry("الاحتكار", "المعاملات", "محرم للضرر بالناس", "حبس السلع الضرورية وقت الحاجة لإغلاء ثمنها", QuestionDifficulty.EASY),
        FiqhEntry("القرض الحسن", "المعاملات", "مستحب لما فيه من تفريج كربة", "إعطاء مال لمن ينتفع به ويرد مثله دون زيادة", QuestionDifficulty.EASY),
        FiqhEntry("الوقف الخيري", "المعاملات", "صدقة جارية مستحبة", "حبس الأصل وتسبيل المنفعة في وجوه الخير", QuestionDifficulty.EASY),
        FiqhEntry("الشفعة", "المعاملات", "حق ثابت للشريك", "حق تملك حصة الشريك المبيعة بثمنها دفعاً للضرر", QuestionDifficulty.HARD),
        FiqhEntry("المضاربة", "المعاملات", "شراكة مشروعة", "مال من طرف وعمل من طرف والربح بينهما بالاتفاق", QuestionDifficulty.MEDIUM),
        FiqhEntry("السَّلَم", "المعاملات", "بيع جائز بشروطه", "دفع الثمن حالاً في سلعة موصوفة تُسلّم في أجل معلوم", QuestionDifficulty.HARD),
        FiqhEntry("الإجارة", "المعاملات", "عقد مشروع", "تمليك منفعة معلومة بعوض معلوم لمدة معلومة", QuestionDifficulty.EASY),
        FiqhEntry("الكفالة", "المعاملات", "عقد توثيق وتبرع", "ضم ذمة الكفيل إلى ذمة المضمون في المطالبة بالحق", QuestionDifficulty.MEDIUM),
        FiqhEntry("الرهن", "المعاملات", "توثيق للدين", "جعل عين مالية وثيقة بدين يُستوفى منها عند التعذر", QuestionDifficulty.EASY),
        FiqhEntry("الوصية الشرعية", "المعاملات", "تُنفّذ في الثلث فأقل", "التبرع المضاف إلى ما بعد الموت ولا تكون لوارث", QuestionDifficulty.MEDIUM),
        FiqhEntry("الفرض الكفائي", "أصول الفقه", "إذا قام به البعض سقط عن الباقين", "كصلاة الجنازة وتعلم الصناعات الضرورية للأمة", QuestionDifficulty.EASY),
        FiqhEntry("الفرض العيني", "أصول الفقه", "واجب على كل مكلف بعينه", "كالصلوات الخمس وصيام رمضان والزكاة", QuestionDifficulty.EASY),
        FiqhEntry("الشرط الشرعي", "أصول الفقه", "يلزم من عدمه العدم", "خارج عن ماهية العبادة ويتقدم عليها كالوضوء للصلاة", QuestionDifficulty.HARD),
        FiqhEntry("الركن الشرعي", "أصول الفقه", "جزء داخل في ماهية العبادة", "لا تصح العبادة إذا سقط عمداً كالركوع في الصلاة", QuestionDifficulty.MEDIUM),
        FiqhEntry("الواجب / المستحب", "أصول الفقه", "يثاب فاعله ولا يعاقب تاركه", "حكم المندوب والسنة في أصول الفقه", QuestionDifficulty.EASY),
        FiqhEntry("المكروه", "أصول الفقه", "يثاب تاركه امتثالاً ولا يعاقب فاعله", "ما طلب الشارع تركه طلباً غير جازم", QuestionDifficulty.MEDIUM),
        FiqhEntry("المباح", "أصول الفقه", "لا إثم ولا ثواب في ذاته", "ما خيّر الشارع المكلف بين فعله وتركه", QuestionDifficulty.EASY),
        FiqhEntry("المحرم", "أصول الفقه", "يثاب تاركه ويعاقب فاعله", "ما نهى عنه الشارع نهياً جازماً", QuestionDifficulty.EASY)
    ).filter { !it.term.contains("/") }.distinctBy { it.term }

    val questions: List<QuizQuestion> by lazy {
        val list = mutableListOf<QuizQuestion>()
        val terms = entries.map { it.term }
        val meanings = entries.map { it.meaning }
        val rulings = entries.map { it.ruling }.distinct()
        val chapters = entries.map { it.chapter }.distinct()

        entries.forEachIndexed { idx, e ->
            // Angle 1: Term -> Meaning
            DomainQuestionBuilder.makeQuestion(
                id = "fq_tm_$idx", domain = QuizDomain.FIQH, difficulty = e.diff,
                categoryLabel = e.chapter,
                prompt = "ما تعريف أو شرح «${e.term}» في الفقه الإسلامي؟",
                correctOption = e.meaning, distractorPool = meanings,
                explanation = "${e.term} (${e.ruling}): ${e.meaning}",
                seed = 61000 + idx * 13
            )?.let(list::add)

            // Angle 2: Meaning -> Term
            DomainQuestionBuilder.makeQuestion(
                id = "fq_mt_$idx", domain = QuizDomain.FIQH, difficulty = e.diff,
                categoryLabel = e.chapter,
                prompt = "ما المصطلح الفقهي الذي ينطبق عليه: «${e.meaning}»؟",
                correctOption = e.term, distractorPool = terms,
                explanation = "المقصود هو: ${e.term}",
                seed = 62000 + idx * 17
            )?.let(list::add)

            // Angle 3: Term -> Ruling
            DomainQuestionBuilder.makeQuestion(
                id = "fq_tr_$idx", domain = QuizDomain.FIQH,
                difficulty = if (e.diff == QuestionDifficulty.EASY) QuestionDifficulty.MEDIUM else QuestionDifficulty.HARD,
                categoryLabel = "الأحكام الفقهية",
                prompt = "ما الحكم الفقهي أو المقدار المقرر لـ «${e.term}»؟",
                correctOption = e.ruling, distractorPool = rulings,
                explanation = "حكم «${e.term}»: ${e.ruling}",
                seed = 63000 + idx * 19
            )?.let(list::add)

            // Angle 4: Term -> Chapter
            DomainQuestionBuilder.makeQuestion(
                id = "fq_tc_$idx", domain = QuizDomain.FIQH, difficulty = QuestionDifficulty.EASY,
                categoryLabel = "أبواب الفقه",
                prompt = "تحت أي باب من أبواب الفقه يُدرس موضوع «${e.term}»؟",
                correctOption = e.chapter, distractorPool = chapters,
                explanation = "يندرج «${e.term}» في باب ${e.chapter}",
                seed = 64000 + idx * 23
            )?.let(list::add)
        }

        DomainQuestionBuilder.finalizeDomain(list)
    }
}
