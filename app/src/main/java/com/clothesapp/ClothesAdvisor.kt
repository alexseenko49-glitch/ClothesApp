package com.clothesapp

/** Часть тела, для которой даётся совет. */
enum class BodyPart(val label: Tr) {
    HEAD(Tr("Голова", "Head", "Голова")),
    NECK(Tr("Шея", "Neck", "Шия")),
    TORSO(Tr("Туловище", "Torso", "Тулуб")),
    ARMS(Tr("Руки", "Arms", "Руки")),
    LEGS(Tr("Ноги", "Legs", "Ноги")),
    FEET(Tr("Обувь", "Shoes", "Взуття")),
}

/** Совет для одной части тела. */
data class Recommendation(
    val part: BodyPart,
    val title: String,
    val details: String,
)

/** Общий совет на день. */
data class Advice(
    val temperature: Int,
    val weather: String,
    val tip: String,
    val items: List<Recommendation>,
)

/**
 * Подбирает одежду по температуре воздуха (в градусах Цельсия).
 * Всё работает без интернета: правила зашиты прямо в приложение.
 */
object ClothesAdvisor {

    const val MIN_TEMP = -50
    const val MAX_TEMP = 50

    private class Rule(val part: BodyPart, val title: Tr, val details: Tr)

    fun advise(t: Int, lang: AppLanguage = AppLanguage.RU): Advice = Advice(
        temperature = t,
        weather = weather(t).get(lang),
        tip = tip(t).get(lang),
        items = listOf(head(t), neck(t), torso(t), arms(t), legs(t), feet(t)).map {
            Recommendation(it.part, it.title.get(lang), it.details.get(lang))
        },
    )

    private fun weather(t: Int): Tr = when {
        t <= -20 -> Tr("Лютый мороз", "Bitter frost", "Лютий мороз")
        t <= -10 -> Tr("Сильный мороз", "Hard frost", "Сильний мороз")
        t <= -1 -> Tr("Мороз", "Frost", "Мороз")
        t <= 7 -> Tr("Холодно", "Cold", "Холодно")
        t <= 14 -> Tr("Прохладно", "Cool", "Прохолодно")
        t <= 19 -> Tr("Свежо", "Fresh", "Свіжо")
        t <= 24 -> Tr("Тепло", "Warm", "Тепло")
        t <= 29 -> Tr("Жарко", "Hot", "Спекотно")
        else -> Tr("Очень жарко", "Very hot", "Дуже спекотно")
    }

    private fun tip(t: Int): Tr = when {
        t <= -20 -> Tr(
            "Оденьтесь в несколько слоёв и не задерживайтесь на улице надолго.",
            "Dress in several layers and don't stay outside for long.",
            "Одягніться в кілька шарів і не залишайтеся надовго на вулиці.",
        )
        t <= -10 -> Tr(
            "Главное сегодня: тёплые слои, закрытые уши, шея и руки.",
            "Most important today: warm layers and covered ears, neck and hands.",
            "Головне сьогодні: теплі шари, закриті вуха, шия та руки.",
        )
        t <= -1 -> Tr(
            "Нужна зимняя одежда, но без перегрева: в транспорте бывает жарко.",
            "Winter clothes are a must, but don't overheat: public transport can be warm.",
            "Потрібен зимовий одяг, але без перегріву: у транспорті буває спекотно.",
        )
        t <= 7 -> Tr(
            "Пригодится тёплая куртка, а шапку лучше не забывать.",
            "A warm jacket will come in handy, and don't forget a hat.",
            "Знадобиться тепла куртка, а шапку краще не забувати.",
        )
        t <= 14 -> Tr(
            "Утром и вечером бывает зябко, так что куртка не помешает.",
            "Mornings and evenings can be chilly, so a jacket won't hurt.",
            "Вранці та ввечері буває зябко, тож куртка не завадить.",
        )
        t <= 19 -> Tr(
            "Комфортно в кофте, лёгкая куртка по желанию.",
            "A sweater is comfortable, a light jacket is optional.",
            "Комфортно в кофті, легка куртка за бажанням.",
        )
        t <= 24 -> Tr(
            "Отличная погода для лёгкой одежды.",
            "Great weather for light clothes.",
            "Чудова погода для легкого одягу.",
        )
        t <= 29 -> Tr(
            "Выбирайте лёгкие ткани и светлые цвета.",
            "Choose light fabrics and light colours.",
            "Обирайте легкі тканини та світлі кольори.",
        )
        else -> Tr(
            "Одежда из льна и хлопка, головной убор и вода с собой.",
            "Linen and cotton clothes, a hat, and water with you.",
            "Одяг із льону та бавовни, головний убір і вода з собою.",
        )
    }

    private fun head(t: Int) = when {
        t <= -20 -> rule(BodyPart.HEAD,
            Tr("Тёплая шапка-ушанка", "Warm hat with ear flaps", "Тепла шапка-вушанка"),
            Tr("Или шапка с подкладкой, плотно закрывающая уши", "Or a lined hat that covers your ears well", "Або шапка з підкладкою, що щільно закриває вуха"))
        t <= -10 -> rule(BodyPart.HEAD,
            Tr("Тёплая зимняя шапка", "Warm winter hat", "Тепла зимова шапка"),
            Tr("Лучше с флисовой подкладкой", "Preferably fleece-lined", "Краще з флісовою підкладкою"))
        t <= -1 -> rule(BodyPart.HEAD,
            Tr("Зимняя шапка", "Winter hat", "Зимова шапка"),
            Tr("Вязаная или с утеплителем", "Knitted or insulated", "В'язана або утеплена"))
        t <= 7 -> rule(BodyPart.HEAD,
            Tr("Шапка", "Hat", "Шапка"),
            Tr("Лёгкая вязаная шапка или капюшон", "A light knitted hat or a hood", "Легка в'язана шапка або капюшон"))
        t <= 14 -> rule(BodyPart.HEAD,
            Tr("Можно без шапки", "No hat needed", "Можна без шапки"),
            Tr("Если ветрено, подойдёт тонкая шапка или капюшон", "If it's windy, a thin hat or a hood will do", "Якщо вітряно, підійде тонка шапка або капюшон"))
        t <= 24 -> rule(BodyPart.HEAD,
            Tr("Головной убор не нужен", "No headwear needed", "Головний убір не потрібен"),
            Tr("По желанию можно надеть кепку", "A cap if you like", "За бажанням можна вдягнути кепку"))
        else -> rule(BodyPart.HEAD,
            Tr("Кепка или панама", "Cap or sun hat", "Кепка або панама"),
            Tr("Защитит от солнца и перегрева", "Protects from the sun and overheating", "Захистить від сонця та перегріву"))
    }

    private fun neck(t: Int) = when {
        t <= -10 -> rule(BodyPart.NECK,
            Tr("Тёплый шарф", "Warm scarf", "Теплий шарф"),
            Tr("Шерстяной, им можно закрыть лицо от ветра", "Wool, so you can cover your face from the wind", "Вовняний, ним можна закрити обличчя від вітру"))
        t <= -1 -> rule(BodyPart.NECK,
            Tr("Шарф", "Scarf", "Шарф"),
            Tr("Тёплый вязаный шарф или снуд", "A warm knitted scarf or snood", "Теплий в'язаний шарф або снуд"))
        t <= 7 -> rule(BodyPart.NECK,
            Tr("Шарф или снуд", "Scarf or snood", "Шарф або снуд"),
            Tr("Лёгкий, но закрывающий шею", "Light, but covering your neck", "Легкий, але щоб закривав шию"))
        t <= 14 -> rule(BodyPart.NECK,
            Tr("Лёгкий шарф по желанию", "Light scarf, optional", "Легкий шарф за бажанням"),
            Tr("Пригодится, если дует ветер", "Useful if it's windy", "Знадобиться, якщо дме вітер"))
        else -> rule(BodyPart.NECK,
            Tr("Ничего не нужно", "Nothing needed", "Нічого не потрібно"),
            Tr("Шея может оставаться открытой", "Your neck can stay uncovered", "Шия може залишатися відкритою"))
    }

    private fun torso(t: Int) = when {
        t <= -20 -> rule(BodyPart.TORSO,
            Tr("Пуховик, свитер и термобельё", "Down jacket, sweater and thermals", "Пуховик, светр і термобілизна"),
            Tr("Три слоя: термобельё, тёплый свитер и длинный пуховик", "Three layers: thermals, a warm sweater and a long down jacket", "Три шари: термобілизна, теплий светр і довгий пуховик"))
        t <= -10 -> rule(BodyPart.TORSO,
            Tr("Пуховик и тёплый свитер", "Down jacket and warm sweater", "Пуховик і теплий светр"),
            Tr("Под низ можно надеть термобельё или водолазку", "Thermals or a turtleneck underneath", "Під низ можна вдягнути термобілизну або гольф"))
        t <= -1 -> rule(BodyPart.TORSO,
            Tr("Зимняя куртка и кофта", "Winter jacket and sweater", "Зимова куртка і кофта"),
            Tr("Кофта или свитер под куртку", "A sweater or jumper under the jacket", "Кофта або светр під куртку"))
        t <= 7 -> rule(BodyPart.TORSO,
            Tr("Тёплая куртка и кофта", "Warm jacket and sweater", "Тепла куртка і кофта"),
            Tr("Демисезонная куртка или пальто поверх кофты", "A mid-season jacket or coat over a sweater", "Демісезонна куртка або пальто поверх кофти"))
        t <= 14 -> rule(BodyPart.TORSO,
            Tr("Кофта и лёгкая куртка", "Sweater and light jacket", "Кофта і легка куртка"),
            Tr("Ветровка или джинсовка поверх кофты", "A windbreaker or denim jacket over a sweater", "Вітровка або джинсова куртка поверх кофти"))
        t <= 19 -> rule(BodyPart.TORSO,
            Tr("Кофта или толстовка", "Sweater or hoodie", "Кофта або худі"),
            Tr("Подойдёт и лонгслив, лёгкая куртка по желанию", "A long sleeve works too, light jacket optional", "Підійде й лонгслів, легка куртка за бажанням"))
        t <= 24 -> rule(BodyPart.TORSO,
            Tr("Футболка", "T-shirt", "Футболка"),
            Tr("Вечером может пригодиться лёгкая рубашка", "A light shirt may come in handy in the evening", "Увечері може знадобитися легка сорочка"))
        t <= 29 -> rule(BodyPart.TORSO,
            Tr("Лёгкая футболка", "Light T-shirt", "Легка футболка"),
            Tr("Из хлопка или льна", "Cotton or linen", "З бавовни або льону"))
        else -> rule(BodyPart.TORSO,
            Tr("Майка или лёгкая футболка", "Tank top or light T-shirt", "Майка або легка футболка"),
            Tr("Свободный крой и светлые цвета", "Loose fit and light colours", "Вільний крій і світлі кольори"))
    }

    private fun arms(t: Int) = when {
        t <= -20 -> rule(BodyPart.ARMS,
            Tr("Тёплые варежки", "Warm mittens", "Теплі рукавиці"),
            Tr("Варежки греют лучше перчаток", "Mittens are warmer than gloves", "Рукавиці гріють краще за рукавички"))
        t <= -10 -> rule(BodyPart.ARMS,
            Tr("Варежки или тёплые перчатки", "Mittens or warm gloves", "Рукавиці або теплі рукавички"),
            Tr("Рукава куртки должны закрывать запястья", "Jacket sleeves should cover your wrists", "Рукава куртки мають закривати зап'ястя"))
        t <= -1 -> rule(BodyPart.ARMS,
            Tr("Перчатки", "Gloves", "Рукавички"),
            Tr("Тёплые, лучше с утеплителем", "Warm, preferably insulated", "Теплі, краще утеплені"))
        t <= 7 -> rule(BodyPart.ARMS,
            Tr("Длинные рукава и перчатки", "Long sleeves and gloves", "Довгі рукава і рукавички"),
            Tr("Тонкие перчатки пригодятся утром", "Thin gloves will help in the morning", "Тонкі рукавички знадобляться зранку"))
        t <= 19 -> rule(BodyPart.ARMS,
            Tr("Длинные рукава", "Long sleeves", "Довгі рукава"),
            Tr("Кофта закроет руки, перчатки не нужны", "A sweater covers your arms, no gloves needed", "Кофта закриє руки, рукавички не потрібні"))
        t <= 24 -> rule(BodyPart.ARMS,
            Tr("Короткие рукава", "Short sleeves", "Короткі рукава"),
            Tr("Руки можно не закрывать", "No need to cover your arms", "Руки можна не закривати"))
        else -> rule(BodyPart.ARMS,
            Tr("Короткие рукава или без рукавов", "Short sleeves or sleeveless", "Короткі рукава або без рукавів"),
            Tr("Солнцезащитный крем не помешает", "Sunscreen won't hurt", "Сонцезахисний крем не завадить"))
    }

    private fun legs(t: Int) = when {
        t <= -20 -> rule(BodyPart.LEGS,
            Tr("Утеплённые штаны и термобельё", "Insulated trousers and thermals", "Утеплені штани і термобілизна"),
            Tr("Зимние брюки поверх термобелья", "Winter trousers over thermals", "Зимові штани поверх термобілизни"))
        t <= -10 -> rule(BodyPart.LEGS,
            Tr("Тёплые штаны", "Warm trousers", "Теплі штани"),
            Tr("Утеплённые джинсы или джинсы с термобельём", "Insulated jeans or jeans with thermals", "Утеплені джинси або джинси з термобілизною"))
        t <= -1 -> rule(BodyPart.LEGS,
            Tr("Утеплённые джинсы", "Insulated jeans", "Утеплені джинси"),
            Tr("Или обычные джинсы с тонким термобельём", "Or regular jeans with thin thermals", "Або звичайні джинси з тонкою термобілизною"))
        t <= 14 -> rule(BodyPart.LEGS,
            Tr("Джинсы", "Jeans", "Джинси"),
            Tr("Плотные джинсы или брюки", "Thick jeans or trousers", "Щільні джинси або штани"))
        t <= 19 -> rule(BodyPart.LEGS,
            Tr("Джинсы или брюки", "Jeans or trousers", "Джинси або штани"),
            Tr("Подойдут чиносы или лёгкие джинсы", "Chinos or light jeans will do", "Підійдуть чиноси або легкі джинси"))
        t <= 24 -> rule(BodyPart.LEGS,
            Tr("Лёгкие брюки или шорты", "Light trousers or shorts", "Легкі штани або шорти"),
            Tr("По настроению", "Whatever you feel like", "За настроєм"))
        else -> rule(BodyPart.LEGS,
            Tr("Шорты", "Shorts", "Шорти"),
            Tr("Или лёгкие льняные брюки", "Or light linen trousers", "Або легкі лляні штани"))
    }

    private fun feet(t: Int) = when {
        t <= -10 -> rule(BodyPart.FEET,
            Tr("Зимние ботинки с мехом", "Fur-lined winter boots", "Зимові черевики з хутром"),
            Tr("И тёплые шерстяные носки", "And warm wool socks", "І теплі вовняні шкарпетки"))
        t <= -1 -> rule(BodyPart.FEET,
            Tr("Зимние ботинки", "Winter boots", "Зимові черевики"),
            Tr("С тёплыми носками", "With warm socks", "З теплими шкарпетками"))
        t <= 7 -> rule(BodyPart.FEET,
            Tr("Демисезонные ботинки", "Mid-season boots", "Демісезонні черевики"),
            Tr("Лучше непромокаемые", "Waterproof ones are best", "Краще непромокальні"))
        t <= 14 -> rule(BodyPart.FEET,
            Tr("Кроссовки или лёгкие ботинки", "Sneakers or light boots", "Кросівки або легкі черевики"),
            Tr("Закрытая обувь и носки потеплее", "Closed shoes and warmer socks", "Закрите взуття і тепліші шкарпетки"))
        t <= 19 -> rule(BodyPart.FEET,
            Tr("Кроссовки", "Sneakers", "Кросівки"),
            Tr("Или кеды", "Or canvas shoes", "Або кеди"))
        t <= 24 -> rule(BodyPart.FEET,
            Tr("Кеды или кроссовки", "Canvas shoes or sneakers", "Кеди або кросівки"),
            Tr("Лёгкие и дышащие", "Light and breathable", "Легкі та дихаючі"))
        else -> rule(BodyPart.FEET,
            Tr("Сандалии", "Sandals", "Сандалі"),
            Tr("Открытая лёгкая обувь", "Open, light shoes", "Відкрите легке взуття"))
    }

    private fun rule(part: BodyPart, title: Tr, details: Tr) = Rule(part, title, details)
}
