package com.example.plants.data.model

import com.example.plants.R

object DummyData {
    val plants = listOf(
        Plant(
            id = "1",
            name = "زنبق السلام",
            scientificName = "Spathiphyllum wallisii",
            description = "زنبق السلام هو نبات داخلي شهير يتميز بأوراقه الخضراء الداكنة اللامعة وأزهاره البيضاء الأنيقة التي تشبه الشراع. يعتبر خياراً ممتازاً لتنقية الهواء في الأماكن المغلقة وإضافة لمسة من الطبيعة الهادئة إلى منزلك.\n\nيفضل هذا النبات الإضاءة المتوسطة وغير المباشرة، ويحتاج إلى رطوبة معتدلة. يجب سقي النبات بانتظام كل 3 إلى 5 أيام عندما يجف الجزء العلوي من التربة، مع تجنب الإفراط في الري لمنع تعفن الجذور. يضفي لمسة من الهدوء والجمال الطبيعي على أي مساحة.",
            imageResId = R.drawable.plant2, // Placeholder
            needsWaterToday = false,
            waterIntervalDays = "كل 3 - 5 أيام",
            lightRequirement = "متوسطة وغير مباشرة"
        ),
        Plant(
            id = "2",
            name = "صبار",
            scientificName = "Cactaceae",
            description = "الصبار هو نبات صحراوي يتميز بقدرته العالية على تحمل الجفاف والظروف القاسية. يحتاج إلى القليل من العناية ويفضل الأماكن المشمسة.",
            imageResId = R.drawable.plant1, // Placeholder
            needsWaterToday = true,
            waterIntervalDays = "كل 14 - 21 يوم",
            lightRequirement = "شمس مباشرة"
        ),
        Plant(
            id = "3",
            name = "ألوفيرا",
            scientificName = "Aloe vera",
            description = "الألوفيرا نبات عصاري شهير بفوائده الطبية والتجميلية المتعددة. سهل العناية ويضفي لمسة جمالية على ديكور المنزل.",
            imageResId = R.drawable.plant3, // Placeholder
            needsWaterToday = false,
            waterIntervalDays = "كل 10 - 14 يوم",
            lightRequirement = "إضاءة ساطعة غير مباشرة"
        )
    )
}
