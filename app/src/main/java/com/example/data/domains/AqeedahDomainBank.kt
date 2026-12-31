package com.example.data.domains

import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.model.QuizQuestion

object AqeedahDomainBank {

    private data class NameOfAllah(val name: String, val meaning: String, val diff: QuestionDifficulty)
    private data class ConceptItem(val term: String, val def: String, val group: String, val diff: QuestionDifficulty)

    private val namesOfAllah = listOf(
        NameOfAllah("الرَّحْمَن", "ذو الرحمة الواسعة الشاملة لجميع الخلائق", QuestionDifficulty.EASY),
        NameOfAllah("الرَّحِيم", "المنعم بالرحمة الخاصة على المؤمنين", QuestionDifficulty.EASY),
        NameOfAllah("الْمَلِك", "المتصرف في ملكه بالسلطان التام", QuestionDifficulty.EASY),
        NameOfAllah("الْقُدُّوس", "المنزَّه عن كل نقص وعيب", QuestionDifficulty.EASY),
        NameOfAllah("السَّلَام", "السالم من كل عيب ومصدر الأمن والطمأنينة", QuestionDifficulty.EASY),
        NameOfAllah("الْمُؤْمِن", "المصدِّق لأنبيائه وواهب الأمان لعباده", QuestionDifficulty.EASY),
        NameOfAllah("الْمُهَيْمِن", "الرقيب الحافظ المطلع على كل شيء", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْعَزِيز", "القوي الغالب الذي لا يُقهر", QuestionDifficulty.EASY),
        NameOfAllah("الْجَبَّار", "جابر الكسير والقاهر الذي لا يُنازع", QuestionDifficulty.EASY),
        NameOfAllah("الْمُتَكَبِّر", "المتعالي عن صفات الخلق والنقائص", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْخَالِق", "الموجد للأشياء من العدم بتقدير", QuestionDifficulty.EASY),
        NameOfAllah("الْبَارِئ", "المبدع للخلائق دون مثال سابق", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْمُصَوِّر", "الذي أعطى كل مخلوق صورته وشكله الخاص", QuestionDifficulty.EASY),
        NameOfAllah("الْغَفَّار", "كثير المغفرة والستر لذنوب التائبين", QuestionDifficulty.EASY),
        NameOfAllah("الْقَهَّار", "الغالب الذي خضع له جميع الخلق", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْوَهَّاب", "كثير العطاء والمنن بغير عوض", QuestionDifficulty.EASY),
        NameOfAllah("الرَّزَّاق", "المتكفل بأرزاق جميع المخلوقات", QuestionDifficulty.EASY),
        NameOfAllah("الْفَتَّاح", "الذي يفتح أبواب الرحمة والرزق والحق", QuestionDifficulty.EASY),
        NameOfAllah("الْعَلِيم", "الذي أحاط علمه بالظاهر والباطن", QuestionDifficulty.EASY),
        NameOfAllah("الْقَابِض", "الذي يمسك الرزق أو الأرواح بحكمته", QuestionDifficulty.HARD),
        NameOfAllah("الْبَاسِط", "الذي يوسّع الرزق والرحمة لمن يشاء", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْخَافِض", "الذي يضع من يستحق الذل بعدله", QuestionDifficulty.HARD),
        NameOfAllah("الرَّافِع", "الذي يعلي قدر المؤمنين وأوليائه", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْمُعِزّ", "الواهب للعزة والكرامة لمن يشاء", QuestionDifficulty.EASY),
        NameOfAllah("الْمُذِلّ", "الذي يذل أهل الكبر والطغيان بعدله", QuestionDifficulty.MEDIUM),
        NameOfAllah("السَّمِيع", "الذي يسمع جميع الأصوات على اختلافها", QuestionDifficulty.EASY),
        NameOfAllah("الْبَصِير", "الذي يرى كل شيء ولا يخفى عليه خافية", QuestionDifficulty.EASY),
        NameOfAllah("الْحَكَم", "الحاكم العادل الذي لا يُرد قضاؤه", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْعَدْل", "التام في عدالته الذي لا يظلم مثقال ذرة", QuestionDifficulty.EASY),
        NameOfAllah("اللَّطِيف", "العالم بدقائق الأمور والرفيق بعباده", QuestionDifficulty.EASY),
        NameOfAllah("الْخَبِير", "العالم ببواطن الأمور وخفايا القلوب", QuestionDifficulty.EASY),
        NameOfAllah("الْحَلِيم", "الذي لا يعاجل العصاة بالعقوبة", QuestionDifficulty.EASY),
        NameOfAllah("الْعَظِيم", "الذي بلغت عظمته الكمال المطلق", QuestionDifficulty.EASY),
        NameOfAllah("الْغَفُور", "الذي يمحو الذنوب ويسترها برحمته", QuestionDifficulty.EASY),
        NameOfAllah("الشَّكُور", "الذي يجازي على العمل القليل بالثواب العظيم", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْعَلِيّ", "المرتفع بذاته وقدره وقهره فوق خلقه", QuestionDifficulty.EASY),
        NameOfAllah("الْكَبِير", "العظيم الأجل الذي يصغر أمامه كل شيء", QuestionDifficulty.EASY),
        NameOfAllah("الْحَفِيظ", "الذي يحفظ الكون وأعمال العباد", QuestionDifficulty.EASY),
        NameOfAllah("الْمُقِيت", "الذي يقدّر الأقوات ويحفظ الأشياء", QuestionDifficulty.HARD),
        NameOfAllah("الْحَسِيب", "الكافي لعباده والمحاسب على الأعمال", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْجَلِيل", "صاحب الجلال والكمال والهيبة", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْكَرِيم", "الجواد الكثير الخير المعطي بلا سؤال", QuestionDifficulty.EASY),
        NameOfAllah("الرَّقِيب", "المشاهد لكل حركة وسكون لا يغفل", QuestionDifficulty.EASY),
        NameOfAllah("الْمُجِيب", "الذي يستجيب دعاء من دعاه بإخلاص", QuestionDifficulty.EASY),
        NameOfAllah("الْوَاسِع", "ذو الفضل والغنى والعلم الذي لا حد له", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْحَكِيم", "المتقن في فعله الواضع للأمور في مواضعها", QuestionDifficulty.EASY),
        NameOfAllah("الْوَدُود", "المحب لعباده الصالحين والمحبوب في قلوبهم", QuestionDifficulty.EASY),
        NameOfAllah("الْمَجِيد", "المتصف بكمال الشرف والعظمة والكرم", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْبَاعِث", "الذي يبعث الموتى من القبور للحساب", QuestionDifficulty.MEDIUM),
        NameOfAllah("الشَّهِيد", "الحاضر المطلع على كل شيء لا يغيب عنه", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْحَقّ", "الموجود ثبوتاً الذي قوله ووعده صدق", QuestionDifficulty.EASY),
        NameOfAllah("الْوَكِيل", "الكفيل بأمور المتوكلين عليه", QuestionDifficulty.EASY),
        NameOfAllah("الْقَوِيّ", "تام القوة والقدرة لا يعتريه ضعف", QuestionDifficulty.EASY),
        NameOfAllah("الْمَتِين", "شديد القوة الثابت في قدرته", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْوَلِيّ", "الناصر والمحب والمتولي لأمر المؤمنين", QuestionDifficulty.EASY),
        NameOfAllah("الْحَمِيد", "المستحق للحمد والثناء في كل حال", QuestionDifficulty.EASY),
        NameOfAllah("الْمُحْصِي", "الذي عدّ كل شيء وأحاط بمقداره", QuestionDifficulty.HARD),
        NameOfAllah("الْمُبْدِئ", "الذي أنشأ الخلق أول مرة من العدم", QuestionDifficulty.HARD),
        NameOfAllah("الْمُعِيد", "الذي يعيد الخلق بعد الموت كما بدأهم", QuestionDifficulty.HARD),
        NameOfAllah("الْمُحْيِي", "واهب الحياة للأبدان والأرض بالماء", QuestionDifficulty.EASY),
        NameOfAllah("الْمُمِيت", "مقدّر الموت وقابض الأرواح بأجَلها", QuestionDifficulty.EASY),
        NameOfAllah("الْحَيّ", "صاحب الحياة الكاملة الأزلية الأبدية", QuestionDifficulty.EASY),
        NameOfAllah("الْقَيُّوم", "القائم بنفسه والمقيم لشؤون خلقه", QuestionDifficulty.EASY),
        NameOfAllah("الْوَاجِد", "الغني الذي لا يفتقر لشيء ولا يعجزه شيء", QuestionDifficulty.HARD),
        NameOfAllah("الْمَاجِد", "العظيم الرفيع الكثير الإحسان والمجد", QuestionDifficulty.HARD),
        NameOfAllah("الْوَاحِد", "المنفرد في ذاته وصفاته وأفعاله", QuestionDifficulty.EASY),
        NameOfAllah("الصَّمَد", "السيد الذي تصمد إليه الخلائق في حوائجها", QuestionDifficulty.EASY),
        NameOfAllah("الْقَادِر", "الذي لا يعجزه شيء مما يريد فعله", QuestionDifficulty.EASY),
        NameOfAllah("الْمُقْتَدِر", "النافذ القدرة على أكمل الوجوه", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْمُقَدِّم", "الذي يقدّم الأشياء والعباد بحكمته", QuestionDifficulty.HARD),
        NameOfAllah("الْمُؤَخِّر", "الذي يؤخر ما يشاء لحكمة بالغة", QuestionDifficulty.HARD),
        NameOfAllah("الْأَوَّل", "الذي ليس قبله شيء في الأزل", QuestionDifficulty.EASY),
        NameOfAllah("الْآخِر", "الذي ليس بعده شيء ويبقى بعد الفناء", QuestionDifficulty.EASY),
        NameOfAllah("الظَّاهِر", "العالي فوق كل شيء بظهور آياته", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْبَاطِن", "المحتجب عن الأبصار العالم بكل سر", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْوَالِي", "المالك للأشياء المتصرف فيها بتدبيره", QuestionDifficulty.HARD),
        NameOfAllah("الْمُتَعَالِي", "المتنزه عن صفات المخلوقين بعلوه", QuestionDifficulty.HARD),
        NameOfAllah("الْبَرّ", "كثير الإحسان واللطف الصادق في وعده", QuestionDifficulty.MEDIUM),
        NameOfAllah("التَّوَّاب", "الذي يوفق للتوبة ويقبلها من عباده", QuestionDifficulty.EASY),
        NameOfAllah("الْمُنْتَقِم", "المعاقب للعصاة والطغاة بعدله بعد الإعذار", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْعَفُوّ", "الذي يمحو آثار الذنوب ويتجاوز عنها", QuestionDifficulty.EASY),
        NameOfAllah("الرَّءُوف", "شديد الرحمة والرقة واللطف بعباده", QuestionDifficulty.MEDIUM),
        NameOfAllah("مَالِكُ الْمُلْك", "المنفرد بالتصرف في الملكوت كله", QuestionDifficulty.EASY),
        NameOfAllah("ذُو الْجَلَالِ وَالْإِكْرَام", "صاحب العظمة التامة والفضل والعطاء", QuestionDifficulty.EASY),
        NameOfAllah("الْمُقْسِط", "العادل المنصف في حكمه وقسمته", QuestionDifficulty.HARD),
        NameOfAllah("الْجَامِع", "الذي يجمع الخلائق ليوم لا ريب فيه", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْغَنِيّ", "المستغني بذاته عن جميع المخلوقات", QuestionDifficulty.EASY),
        NameOfAllah("الْمُغْنِي", "الذي يغني من يشاء من عباده بفضله", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْمَانِع", "الذي يمنع الأذى أو الرزق بحكمته ورحمته", QuestionDifficulty.HARD),
        NameOfAllah("الضَّارّ", "المقدّر لما فيه اختبار أو أذى بحكمته", QuestionDifficulty.HARD),
        NameOfAllah("النَّافِع", "الموصل للخير والنفع إلى من يشاء", QuestionDifficulty.MEDIUM),
        NameOfAllah("النُّور", "هادي القلوب بنوره ومضيء السماوات والأرض", QuestionDifficulty.EASY),
        NameOfAllah("الْهَادِي", "المرشد لعباده إلى طريق الحق والإيمان", QuestionDifficulty.EASY),
        NameOfAllah("الْبَدِيع", "موجد الكون على غير مثال سابق", QuestionDifficulty.MEDIUM),
        NameOfAllah("الْبَاقِي", "الدائم الوجود الذي لا يعتريه فناء", QuestionDifficulty.EASY),
        NameOfAllah("الْوَارِث", "الباقي بعد فناء الخلق وإليه يرجع الكل", QuestionDifficulty.MEDIUM),
        NameOfAllah("الرَّشِيد", "المصيب في تدبيره الهادي للرشد والصواب", QuestionDifficulty.MEDIUM),
        NameOfAllah("الصَّبُور", "الذي لا يعجل بالعقوبة على أهل المعاصي", QuestionDifficulty.EASY)
    )

    private val concepts = listOf(
        // الملائكة
        ConceptItem("جبريل عليه السلام", "المَلَك الموكل بالنزول بالوحي على الأنبياء", "الملائكة", QuestionDifficulty.EASY),
        ConceptItem("ميكائيل عليه السلام", "المَلَك الموكل بالمطر والنبات والأرزاق", "الملائكة", QuestionDifficulty.EASY),
        ConceptItem("إسرافيل عليه السلام", "المَلَك الموكل بالنفخ في الصور يوم القيامة", "الملائكة", QuestionDifficulty.EASY),
        ConceptItem("مالك عليه السلام", "خازن نار جهنم وكبير ملائكتها", "الملائكة", QuestionDifficulty.EASY),
        ConceptItem("رضوان عليه السلام", "خازن الجنة المذكور في التراث الإسلامي", "الملائكة", QuestionDifficulty.EASY),
        ConceptItem("ملك الموت", "المَلَك الموكل بقبض أرواح العباد بأمر الله", "الملائكة", QuestionDifficulty.EASY),
        ConceptItem("منكر ونكير", "الملكان اللذان يسألان الميت في قبره", "الملائكة", QuestionDifficulty.EASY),
        ConceptItem("الكرام الكاتبون", "الملائكة الموكلة بكتابة الحسنات والسيئات", "الملائكة", QuestionDifficulty.EASY),
        ConceptItem("حملة العرش", "الملائكة العظام الذين يحملون عرش الرحمن", "الملائكة", QuestionDifficulty.MEDIUM),
        ConceptItem("رقيب وعتيد", "الملكان الحاضران لتدوين أقوال الإنسان وأفعاله", "الملائكة", QuestionDifficulty.EASY),
        ConceptItem("المعقّبات", "ملائكة يحفظون الإنسان من بين يديه ومن خلفه بأمر الله", "الملائكة", QuestionDifficulty.HARD),
        ConceptItem("زبانِيَة جهنم", "ملائكة العذاب الشداد الغلاظ التسعة عشر", "الملائكة", QuestionDifficulty.HARD),

        // الكتب السماوية
        ConceptItem("القرآن الكريم", "آخر الكتب السماوية ونزل على محمد ﷺ", "الكتب السماوية", QuestionDifficulty.EASY),
        ConceptItem("التوراة", "الكتاب السماوي الذي أُنزل على موسى عليه السلام", "الكتب السماوية", QuestionDifficulty.EASY),
        ConceptItem("الإنجيل", "الكتاب السماوي الذي أُنزل على عيسى عليه السلام", "الكتب السماوية", QuestionDifficulty.EASY),
        ConceptItem("الزبور", "الكتاب السماوي الذي أُنزل على داود عليه السلام", "الكتب السماوية", QuestionDifficulty.EASY),
        ConceptItem("صحف إبراهيم", "الصحف التي أُنزلت على نبي الله إبراهيم عليه السلام", "الكتب السماوية", QuestionDifficulty.MEDIUM),
        ConceptItem("صحف موسى", "الصحف المذكورة مع صحف إبراهيم في سورة الأعلى", "الكتب السماوية", QuestionDifficulty.MEDIUM),
        ConceptItem("اللوح المحفوظ", "الكتاب الذي كتب الله فيه مقادير كل شيء", "الكتب السماوية", QuestionDifficulty.MEDIUM),

        // أركان الإسلام والإيمان والتوحيد
        ConceptItem("توحيد الربوبية", "إفراد الله تعالى بالخلق والملك والتدبير", "التوحيد", QuestionDifficulty.MEDIUM),
        ConceptItem("توحيد الألوهية", "إفراد الله تعالى بجميع أنواع العبادة", "التوحيد", QuestionDifficulty.MEDIUM),
        ConceptItem("توحيد الأسماء والصفات", "إثبات ما أثبته الله لنفسه من أسماء وصفات بلا تمثيل", "التوحيد", QuestionDifficulty.HARD),
        ConceptItem("الإخلاص", "إفراد الله بالقصد في الطاعة دون طلب مدح الناس", "التوحيد", QuestionDifficulty.EASY),
        ConceptItem("الإحسان", "أن تعبد الله كأنك تراه فإن لم تكن تراه فإنه يراك", "مراتب الدين", QuestionDifficulty.EASY),
        ConceptItem("الإيمان", "تصديق بالقلب وقول باللسان وعمل بالجوارح", "مراتب الدين", QuestionDifficulty.EASY),
        ConceptItem("الإسلام", "الاستسلام لله بالتوحيد والانقياد له بالطاعة", "مراتب الدين", QuestionDifficulty.EASY),
        ConceptItem("الشهادتان", "الركن الأول من أركان الإسلام الخمسة", "أركان الإسلام", QuestionDifficulty.EASY),
        ConceptItem("القدر خيره وشره", "الركن السادس من أركان الإيمان", "أركان الإيمان", QuestionDifficulty.EASY),
        ConceptItem("اليوم الآخر", "الإيمان بالبعث والحساب والجنة والنار", "أركان الإيمان", QuestionDifficulty.EASY),
        ConceptItem("الولاية والبراءة", "محبة أولياء الله ومناصرتهم وبغض الشرك وأهله", "التوحيد", QuestionDifficulty.HARD),
        ConceptItem("التوكل", "اعتماد القلب على الله مع الأخذ بالأسباب المشروعة", "أعمال القلوب", QuestionDifficulty.EASY),
        ConceptItem("الرجاء", "تعلق القلب بفضل الله ورحمته ومغفرته", "أعمال القلوب", QuestionDifficulty.MEDIUM),
        ConceptItem("الخوف من الله", "وجل القلب من عقوبة الله مما يبعث على الطاعة", "أعمال القلوب", QuestionDifficulty.MEDIUM),
        ConceptItem("الخشية", "خوف مقرون بعلم وتعظيم لجلال الله", "أعمال القلوب", QuestionDifficulty.HARD),
        ConceptItem("الإنابة", "الرجوع إلى الله بالطاعة والتوبة الدائمة", "أعمال القلوب", QuestionDifficulty.MEDIUM),
        ConceptItem("الاستعانة", "طلب العون والتوفيق من الله وحده", "أعمال القلوب", QuestionDifficulty.EASY),
        ConceptItem("الاستغاثة", "طلب الغوث وتفريج الكرب من الله في الشدائد", "أعمال القلوب", QuestionDifficulty.MEDIUM),
        ConceptItem("النذر", "إلزام الإنسان نفسه بقربة لم تجب عليه شرعاً", "العبادات القلبية", QuestionDifficulty.HARD),
        ConceptItem("الرياء", "إظهار العبادة ليراها الناس ويمدحوا صاحبها", "نواقض الإخلاص", QuestionDifficulty.EASY),
        ConceptItem("الشرك الأكبر", "صرف نوع من أنواع العبادة لغير الله تعالى", "التوحيد", QuestionDifficulty.MEDIUM),
        ConceptItem("النفاق الاعتقادي", "إظهار الإيمان باللسان وإبطان الكفر في القلب", "مباحث العقيدة", QuestionDifficulty.MEDIUM),
        ConceptItem("النفاق العملي", "مخالفة العمل لمقتضى الإيمان كالكذب والخيانة", "مباحث العقيدة", QuestionDifficulty.MEDIUM),

        // اليوم الآخر وأشراط الساعة
        ConceptItem("البرزخ", "الحياة الفاصلة بين الموت والبعث يوم القيامة", "اليوم الآخر", QuestionDifficulty.MEDIUM),
        ConceptItem("النفخة الأولى", "النفخة التي يُصعق بها من في السماوات والأرض", "اليوم الآخر", QuestionDifficulty.MEDIUM),
        ConceptItem("النفخة الثانية", "نفخة البعث والنشور للوقوف بين يدي الله", "اليوم الآخر", QuestionDifficulty.MEDIUM),
        ConceptItem("المحشر", "الأرض التي يُجمع فيها الأولون والآخرون للحساب", "اليوم الآخر", QuestionDifficulty.EASY),
        ConceptItem("الحوض المورود", "حوض النبي ﷺ في المحشر ماؤه أبيض من اللبن", "اليوم الآخر", QuestionDifficulty.MEDIUM),
        ConceptItem("الصراط", "الجسر المنصوب على متن جهنم يعبره الناس", "اليوم الآخر", QuestionDifficulty.EASY),
        ConceptItem("الميزان", "ما تُوزن به أعمال العباد بالعدل يوم القيامة", "اليوم الآخر", QuestionDifficulty.EASY),
        ConceptItem("القنطرة", "مكان بين الجنة والنار يُقاصّ فيه المؤمنون من المظالم", "اليوم الآخر", QuestionDifficulty.HARD),
        ConceptItem("الشفاعة العظمى", "شفاعة النبي ﷺ لأهل الموقف لبدء الحساب", "اليوم الآخر", QuestionDifficulty.MEDIUM),
        ConceptItem("سدرة المنتهى", "الشجرة العظيمة في السماء السابعة فوقها الجنة", "الغيب", QuestionDifficulty.MEDIUM),
        ConceptItem("الفردوس الأعلى", "أعلى درجات الجنة وأوسطها وفوقه عرش الرحمن", "الجنة", QuestionDifficulty.EASY),
        ConceptItem("الوسيلة", "أعلى منزلة في الجنة لا تنبغي إلا لعبد واحد هو النبي ﷺ", "الجنة", QuestionDifficulty.MEDIUM),
        ConceptItem("الكوثر", "نهر في الجنة أعطاه الله لنبيه محمد ﷺ", "الجنة", QuestionDifficulty.EASY),
        ConceptItem("الأعراف", "سور بين الجنة والنار يقف عليه من تساوت حسناته وسيئاته", "اليوم الآخر", QuestionDifficulty.HARD),
        ConceptItem("يأجوج ومأجوج", "قوم مفسدون يخرجون من أشراط الساعة الكبرى", "أشراط الساعة", QuestionDifficulty.MEDIUM),
        ConceptItem("طلوع الشمس من مغربها", "من أشراط الساعة الكبرى التي بعدها يُغلق باب التوبة", "أشراط الساعة", QuestionDifficulty.EASY),
        ConceptItem("الدجال", "أعظم فتنة على الأرض يظهر في آخر الزمان", "أشراط الساعة", QuestionDifficulty.EASY),
        ConceptItem("نزول عيسى عليه السلام", "ينزل في آخر الزمان حكماً عدلاً ويقتل الدجال", "أشراط الساعة", QuestionDifficulty.EASY),
        ConceptItem("الدخان", "من علامات الساعة الكبرى يغشى الناس", "أشراط الساعة", QuestionDifficulty.HARD),
        ConceptItem("دابة الأرض", "مخلوق يخرج آخر الزمان يكلم الناس", "أشراط الساعة", QuestionDifficulty.MEDIUM),

        // مباحث دقيقة
        ConceptItem("المعجزة", "أمر خارق للعادة يُجريه الله على يد نبي تأييداً له", "النبوات", QuestionDifficulty.EASY),
        ConceptItem("الكرامة", "أمر خارق للعادة يكرم الله به ولياً صالحاً غير نبي", "النبوات", QuestionDifficulty.MEDIUM),
        ConceptItem("أولو العزم", "نوح وإبراهيم وموسى وعيسى ومحمد عليهم السلام", "النبوات", QuestionDifficulty.EASY),
        ConceptItem("خاتم النبيين", "لقب النبي محمد ﷺ لانتهاء النبوة به", "النبوات", QuestionDifficulty.EASY),
        ConceptItem("العرش", "أعظم المخلوقات وسقف الكون وفوقه الرحمن سبحانه", "الغيب", QuestionDifficulty.MEDIUM),
        ConceptItem("الكرسي", "موضع القدمين كما ورد في الأثر ويوسع السماوات والأرض", "الغيب", QuestionDifficulty.HARD),
        ConceptItem("البيت المعمور", "بيت في السماء السابعة يطوف به الملائكة كل يوم", "الغيب", QuestionDifficulty.MEDIUM),
        ConceptItem("الميثاق الأول", "إشهاد الله لذرية آدم على ربوبيته في عالم الذر", "مباحث العقيدة", QuestionDifficulty.HARD),
        ConceptItem("التوبة النصوح", "الندم والإقلاع والعزم على عدم العودة إلى الذنب", "أعمال القلوب", QuestionDifficulty.EASY),
        ConceptItem("السماحة والوسطية", "ميزة أمة الإسلام بالاعتدال بلا غلو ولا تفريط", "مباحث العقيدة", QuestionDifficulty.EASY),
        ConceptItem("الحكمة الإلهية", "وضع كل شيء في موضعه اللائق به سبحانه", "أسماء وصفات", QuestionDifficulty.MEDIUM),
        ConceptItem("الأسماء الحسنى", "تسعة وتسعون اسماً من أحصاها دخل الجنة", "أسماء وصفات", QuestionDifficulty.EASY),
        ConceptItem("القدر السابق", "علم الله الأزلي وكتابته ومشيئته وخلقه لكل شيء", "أركان الإيمان", QuestionDifficulty.MEDIUM),
        ConceptItem("الاستعاذة", "الالتجاء والاعتصام بالله من شرور الشياطين والأذى", "التوحيد", QuestionDifficulty.EASY),
        ConceptItem("السؤال في القبر", "من ربك؟ وما دينك؟ ومن نبيك؟", "اليوم الآخر", QuestionDifficulty.EASY),
        ConceptItem("القنوت في العبادة", "دوام الطاعة والخضوع والخشوع لله", "مباحث العقيدة", QuestionDifficulty.HARD),
        ConceptItem("اليقين", "العلم الجازم الراسخ في القلب بلا شك ولا ريب", "أعمال القلوب", QuestionDifficulty.MEDIUM),
        ConceptItem("التصديق بالرسل", "الإيمان بأن الله أرسلهم بالحق لهداية البشر", "أركان الإيمان", QuestionDifficulty.EASY),
        ConceptItem("الإسراء", "رحلة النبي ﷺ الليلية من المسجد الحرام إلى الأقصى", "النبوات", QuestionDifficulty.EASY),
        ConceptItem("المعراج", "صعود النبي ﷺ من المسجد الأقصى إلى السماوات العلى", "النبوات", QuestionDifficulty.EASY)
    )

    val questions: List<QuizQuestion> by lazy {
        val list = mutableListOf<QuizQuestion>()
        val allNameStrings = namesOfAllah.map { it.name }
        val allNameMeanings = namesOfAllah.map { it.meaning }

        // 98/99 Names × 3 distinct question formats = ~294 questions
        namesOfAllah.forEachIndexed { idx, n ->
            DomainQuestionBuilder.makeQuestion(
                id = "aq_nm_$idx",
                domain = QuizDomain.AQEEDAH,
                difficulty = n.diff,
                categoryLabel = "الأسماء الحسنى",
                prompt = "ما معنى اسم الله تعالى «${n.name}»؟",
                correctOption = n.meaning,
                distractorPool = allNameMeanings,
                explanation = "«${n.name}» من أسماء الله الحسنى ويعني: ${n.meaning}",
                seed = 21000 + idx * 13
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "aq_mn_$idx",
                domain = QuizDomain.AQEEDAH,
                difficulty = n.diff,
                categoryLabel = "الأسماء الحسنى",
                prompt = "أي من أسماء الله الحسنى يعني: «${n.meaning}»؟",
                correctOption = n.name,
                distractorPool = allNameStrings,
                explanation = "الاسم الكريم هو «${n.name}»",
                seed = 22000 + idx * 17
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "aq_id_$idx",
                domain = QuizDomain.AQEEDAH,
                difficulty = if (n.diff == QuestionDifficulty.EASY) QuestionDifficulty.MEDIUM else QuestionDifficulty.HARD,
                categoryLabel = "تدبّر الأسماء",
                prompt = "عند الدعاء بطلب ما يدل على (${n.meaning}) أي اسم نُثني به على الله؟",
                correctOption = "يا ${n.name}",
                distractorPool = allNameStrings.map { "يا $it" },
                explanation = "التوسل إلى الله بأسمائه الحسنى من أعظم آداب الدعاء",
                seed = 23000 + idx * 19
            )?.let(list::add)
        }

        // Concepts × 3 distinct angles = ~240+ questions
        val allTerms = concepts.map { it.term }
        val allDefs = concepts.map { it.def }
        val allGroups = concepts.map { it.group }.distinct()

        concepts.forEachIndexed { idx, c ->
            DomainQuestionBuilder.makeQuestion(
                id = "aq_ct_$idx",
                domain = QuizDomain.AQEEDAH,
                difficulty = c.diff,
                categoryLabel = c.group,
                prompt = "ما المقصود بـ «${c.term}» في العقيدة الإسلامية؟",
                correctOption = c.def,
                distractorPool = allDefs,
                explanation = "${c.term}: ${c.def}",
                seed = 24000 + idx * 23
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "aq_cd_$idx",
                domain = QuizDomain.AQEEDAH,
                difficulty = c.diff,
                categoryLabel = c.group,
                prompt = "ما المصطلح العقائدي الذي يشير إلى: «${c.def}»؟",
                correctOption = c.term,
                distractorPool = allTerms,
                explanation = "المصطلح الصحيح هو: ${c.term}",
                seed = 25000 + idx * 29
            )?.let(list::add)

            DomainQuestionBuilder.makeQuestion(
                id = "aq_cg_$idx",
                domain = QuizDomain.AQEEDAH,
                difficulty = if (c.diff == QuestionDifficulty.EASY) QuestionDifficulty.MEDIUM else QuestionDifficulty.HARD,
                categoryLabel = "تصنيف العقيدة",
                prompt = "إلى أي باب من أبواب العقيدة ينتمي مفهوم «${c.term}»؟",
                correctOption = c.group,
                distractorPool = allGroups,
                explanation = "يندرج «${c.term}» ضمن باب ${c.group}",
                seed = 26000 + idx * 31
            )?.let(list::add)
        }

        DomainQuestionBuilder.finalizeDomain(list)
    }
}
