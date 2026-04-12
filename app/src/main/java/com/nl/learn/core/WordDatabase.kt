package com.nl.learn.core

import com.nl.learn.data.db.WordEntity

/**
 * База данных слов для подготовки к Inburgeringsexamen (A2).
 * 1000+ слов по темам экзамена.
 */
object WordDatabase {

    fun getAllWords(): List<WordEntity> = buildList {
        addAll(greetings())
        addAll(numbers())
        addAll(timeAndDate())
        addAll(family())
        addAll(bodyAndHealth())
        addAll(food())
        addAll(shopping())
        addAll(transport())
        addAll(work())
        addAll(home())
        addAll(city())
        addAll(school())
        addAll(government())
        addAll(society())
        addAll(weather())
        addAll(colors())
        addAll(emotions())
        addAll(verbs())
        addAll(adjectives())
        addAll(questions())
        // Новые темы
        addAll(banking())
        addAll(housing())
        addAll(emergency())
        addAll(rights())
        addAll(municipality())
        addAll(netherlands())
        addAll(nature())
        addAll(sports())
        addAll(clothing())
        addAll(technology())
        addAll(prepositions())
        addAll(conjunctions())
        addAll(moreVerbs())
        addAll(moreAdjectives())
        addAll(professions())
        addAll(education())
        addAll(democracy())
        addAll(drinkFood())
        addAll(directions())
        addAll(animals())
        addAll(bodyParts())
        addAll(householdItems())
        addAll(timeExpressions())
        addAll(socialLife())
        addAll(dutchPhrases())
        addAll(mediaEntertainment())
        addAll(grammarWords())
        addAll(shopPhrases())
    }

    // ─── ПРИВЕТСТВИЯ И БАЗОВОЕ ОБЩЕНИЕ ────────────────────────
    private fun greetings() = listOf(
        w("Hallo", "Привет", "Hallo! Hoe gaat het?", "Привет! Как дела?", "greetings", "A0"),
        w("Goedemorgen", "Доброе утро", "Goedemorgen! Hoe gaat het?", "Доброе утро! Как дела?", "greetings", "A0"),
        w("Goedemiddag", "Добрый день", "Goedemiddag, meneer.", "Добрый день, господин.", "greetings", "A0"),
        w("Goedenavond", "Добрый вечер", "Goedenavond, mevrouw.", "Добрый вечер, госпожа.", "greetings", "A0"),
        w("Goedenacht", "Спокойной ночи", "Goedenacht, slaap lekker.", "Спокойной ночи, спи хорошо.", "greetings", "A0"),
        w("Dag", "Пока / Здравствуйте", "Dag! Tot ziens!", "Пока! До свидания!", "greetings", "A0"),
        w("Tot ziens", "До свидания", "Tot ziens! Tot morgen.", "До свидания! До завтра.", "greetings", "A0"),
        w("Tot morgen", "До завтра", "Tot morgen! Slaap lekker.", "До завтра! Спи хорошо.", "greetings", "A0"),
        w("Hoe gaat het?", "Как дела?", "Hoe gaat het met jou?", "Как у тебя дела?", "greetings", "A0"),
        w("Goed, dank je", "Хорошо, спасибо", "Goed, dank je. En jij?", "Хорошо, спасибо. А ты?", "greetings", "A0"),
        w("Ja", "Да", "Ja, dat klopt.", "Да, это верно.", "greetings", "A0"),
        w("Nee", "Нет", "Nee, dat weet ik niet.", "Нет, я не знаю.", "greetings", "A0"),
        w("Alsjeblieft", "Пожалуйста (просьба)", "Kun je me helpen, alsjeblieft?", "Можешь мне помочь, пожалуйста?", "greetings", "A0"),
        w("Dank je wel", "Большое спасибо", "Dank je wel voor je hulp.", "Большое спасибо за помощь.", "greetings", "A0"),
        w("Graag gedaan", "Пожалуйста (ответ)", "Graag gedaan! Geen probleem.", "Пожалуйста! Нет проблем.", "greetings", "A0"),
        w("Sorry", "Извините", "Sorry, ik begrijp het niet.", "Извините, я не понимаю.", "greetings", "A0"),
        w("Pardon", "Простите", "Pardon, waar is het toilet?", "Простите, где туалет?", "greetings", "A0"),
        w("Spreekt u Nederlands?", "Вы говорите по-нидерландски?", "Spreekt u Nederlands?", "Вы говорите по-нидерландски?", "greetings", "A1"),
        w("Ik spreek een beetje Nederlands", "Я немного говорю по-нидерландски", "Ik spreek een beetje Nederlands.", "Я немного говорю по-нидерландски.", "greetings", "A1"),
        w("Kunt u dat herhalen?", "Можете повторить?", "Kunt u dat herhalen, alsjeblieft?", "Можете повторить, пожалуйста?", "greetings", "A1"),
        w("Ik begrijp het niet", "Я не понимаю", "Sorry, ik begrijp het niet.", "Извините, я не понимаю.", "greetings", "A1"),
        w("Mijn naam is...", "Меня зовут...", "Mijn naam is Anna.", "Меня зовут Анна.", "greetings", "A0"),
        w("Ik kom uit Rusland", "Я из России", "Ik kom uit Rusland.", "Я из России.", "greetings", "A1"),
        w("Ik woon in Nederland", "Я живу в Нидерландах", "Ik woon al vijf jaar in Nederland.", "Я уже пять лет живу в Нидерландах.", "greetings", "A1"),
        w("Aangenaam", "Приятно познакомиться", "Aangenaam kennis te maken.", "Приятно познакомиться.", "greetings", "A1"),
    )

    // ─── ЧИСЛА ────────────────────────────────────────────────
    private fun numbers() = listOf(
        w("nul", "ноль", "Het is nul graden.", "Ноль градусов.", "numbers", "A0"),
        w("één", "один", "Één koffie, alsjeblieft.", "Один кофе, пожалуйста.", "numbers", "A0"),
        w("twee", "два", "Twee kaartjes, alsjeblieft.", "Два билета, пожалуйста.", "numbers", "A0"),
        w("drie", "три", "Ik heb drie kinderen.", "У меня трое детей.", "numbers", "A0"),
        w("vier", "четыре", "Vier uur 's middags.", "Четыре часа дня.", "numbers", "A0"),
        w("vijf", "пять", "Vijf euro, alsjeblieft.", "Пять евро, пожалуйста.", "numbers", "A0"),
        w("zes", "шесть", "De winkel sluit om zes uur.", "Магазин закрывается в шесть.", "numbers", "A0"),
        w("zeven", "семь", "Zeven dagen in een week.", "Семь дней в неделе.", "numbers", "A0"),
        w("acht", "восемь", "Acht uur 's ochtends.", "Восемь часов утра.", "numbers", "A0"),
        w("negen", "девять", "Negen maanden.", "Девять месяцев.", "numbers", "A0"),
        w("tien", "десять", "Tien minuten lopen.", "Десять минут ходьбы.", "numbers", "A0"),
        w("elf", "одиннадцать", "Elf uur 's avonds.", "Одиннадцать вечера.", "numbers", "A0"),
        w("twaalf", "двенадцать", "Twaalf maanden in een jaar.", "Двенадцать месяцев в году.", "numbers", "A0"),
        w("twintig", "двадцать", "Twintig euro.", "Двадцать евро.", "numbers", "A0"),
        w("dertig", "тридцать", "Dertig minuten.", "Тридцать минут.", "numbers", "A0"),
        w("veertig", "сорок", "Veertig graden.", "Сорок градусов.", "numbers", "A0"),
        w("vijftig", "пятьдесят", "Vijftig procent korting.", "Пятьдесят процентов скидки.", "numbers", "A0"),
        w("honderd", "сто", "Honderd euro.", "Сто евро.", "numbers", "A0"),
        w("duizend", "тысяча", "Duizend inwoners.", "Тысяча жителей.", "numbers", "A1"),
        w("eerste", "первый", "De eerste dag.", "Первый день.", "numbers", "A1"),
        w("tweede", "второй", "De tweede etage.", "Второй этаж.", "numbers", "A1"),
        w("derde", "третий", "De derde straat links.", "Третья улица налево.", "numbers", "A1"),
    )

    // ─── ВРЕМЯ И ДАТА ─────────────────────────────────────────
    private fun timeAndDate() = listOf(
        w("vandaag", "сегодня", "Vandaag ga ik naar de dokter.", "Сегодня я иду к врачу.", "time", "A0"),
        w("morgen", "завтра", "Morgen heb ik een afspraak.", "Завтра у меня встреча.", "time", "A0"),
        w("gisteren", "вчера", "Gisteren was het mooi weer.", "Вчера была хорошая погода.", "time", "A0"),
        w("nu", "сейчас", "Nu ben ik thuis.", "Сейчас я дома.", "time", "A0"),
        w("later", "позже", "Ik bel je later.", "Я позвоню тебе позже.", "time", "A0"),
        w("vroeg", "рано", "Ik sta vroeg op.", "Я встаю рано.", "time", "A1"),
        w("laat", "поздно", "Het is al laat.", "Уже поздно.", "time", "A1"),
        w("ochtend", "утро", "In de ochtend drink ik koffie.", "Утром я пью кофе.", "time", "A0"),
        w("middag", "день", "In de middag werk ik.", "Днём я работаю.", "time", "A0"),
        w("avond", "вечер", "In de avond kijk ik tv.", "Вечером я смотрю телевизор.", "time", "A0"),
        w("nacht", "ночь", "In de nacht slaap ik.", "Ночью я сплю.", "time", "A0"),
        w("week", "неделя", "Deze week ben ik ziek.", "На этой неделе я болен.", "time", "A0"),
        w("maand", "месяц", "Volgende maand ga ik op vakantie.", "В следующем месяце я иду в отпуск.", "time", "A0"),
        w("jaar", "год", "Dit jaar leer ik Nederlands.", "В этом году я учу нидерландский.", "time", "A0"),
        w("maandag", "понедельник", "Op maandag werk ik.", "В понедельник я работаю.", "time", "A0"),
        w("dinsdag", "вторник", "Op dinsdag heb ik les.", "Во вторник у меня урок.", "time", "A0"),
        w("woensdag", "среда", "Op woensdag ga ik boodschappen doen.", "В среду я иду за покупками.", "time", "A0"),
        w("donderdag", "четверг", "Op donderdag heb ik vrij.", "В четверг у меня выходной.", "time", "A0"),
        w("vrijdag", "пятница", "Op vrijdag gaan we uit eten.", "В пятницу мы идём ужинать.", "time", "A0"),
        w("zaterdag", "суббота", "Op zaterdag slaap ik uit.", "В субботу я сплю дольше.", "time", "A0"),
        w("zondag", "воскресенье", "Op zondag gaan we naar de kerk.", "В воскресенье мы идём в церковь.", "time", "A0"),
        w("januari", "январь", "In januari is het koud.", "В январе холодно.", "time", "A1"),
        w("februari", "февраль", "In februari is carnaval.", "В феврале карнавал.", "time", "A1"),
        w("maart", "март", "In maart begint de lente.", "В марте начинается весна.", "time", "A1"),
        w("april", "апрель", "In april regent het veel.", "В апреле много дождя.", "time", "A1"),
        w("mei", "май", "In mei bloeit alles.", "В мае всё цветёт.", "time", "A1"),
        w("juni", "июнь", "In juni is het warm.", "В июне тепло.", "time", "A1"),
        w("augustus", "август", "In augustus gaan we op vakantie.", "В августе мы идём в отпуск.", "time", "A1"),
        w("september", "сентябрь", "In september begint school.", "В сентябре начинается школа.", "time", "A1"),
        w("december", "декабрь", "In december is Sinterklaas.", "В декабре Синтерклас.", "time", "A1"),
        w("hoe laat is het?", "Который час?", "Hoe laat is het?", "Который час?", "time", "A1"),
        w("half", "половина", "Het is half drie.", "Половина третьего.", "time", "A1"),
        w("kwart over", "четверть после", "Kwart over twee.", "Четверть третьего.", "time", "A1"),
        w("kwart voor", "четверть до", "Kwart voor vier.", "Без четверти четыре.", "time", "A1"),
    )

    // ─── СЕМЬЯ ────────────────────────────────────────────────
    private fun family() = listOf(
        w("vader", "отец", "Mijn vader werkt in Amsterdam.", "Мой отец работает в Амстердаме.", "family", "A0"),
        w("moeder", "мать", "Mijn moeder kookt goed.", "Моя мать хорошо готовит.", "family", "A0"),
        w("kind / kinderen", "ребёнок / дети", "Ik heb twee kinderen.", "У меня двое детей.", "family", "A0"),
        w("zoon", "сын", "Mijn zoon gaat naar school.", "Мой сын ходит в школу.", "family", "A0"),
        w("dochter", "дочь", "Mijn dochter is drie jaar.", "Моей дочери три года.", "family", "A0"),
        w("man / echtgenoot", "муж", "Mijn man werkt als chauffeur.", "Мой муж работает водителем.", "family", "A0"),
        w("vrouw / echtgenote", "жена", "Mijn vrouw is verpleegster.", "Моя жена медсестра.", "family", "A0"),
        w("broer", "брат", "Ik heb één broer.", "У меня один брат.", "family", "A0"),
        w("zus", "сестра", "Mijn zus woont in Rotterdam.", "Моя сестра живёт в Роттердаме.", "family", "A0"),
        w("opa", "дедушка", "Mijn opa is tachtig jaar.", "Моему дедушке восемьдесят лет.", "family", "A0"),
        w("oma", "бабушка", "Mijn oma maakt lekker eten.", "Моя бабушка вкусно готовит.", "family", "A0"),
        w("oom", "дядя", "Mijn oom woont in Rusland.", "Мой дядя живёт в России.", "family", "A1"),
        w("tante", "тётя", "Mijn tante belt elke week.", "Моя тётя звонит каждую неделю.", "family", "A1"),
        w("neef", "племянник / двоюродный брат", "Mijn neef is student.", "Мой племянник студент.", "family", "A1"),
        w("nicht", "племянница / двоюродная сестра", "Mijn nicht woont in Den Haag.", "Моя племянница живёт в Гааге.", "family", "A1"),
        w("partner", "партнёр", "Mijn partner werkt in Utrecht.", "Мой партнёр работает в Утрехте.", "family", "A1"),
        w("gezin", "семья (нуклеарная)", "Mijn gezin bestaat uit vier mensen.", "Моя семья состоит из четырёх человек.", "family", "A1"),
        w("familie", "семья / родственники", "Mijn familie komt uit Rusland.", "Моя семья из России.", "family", "A1"),
        w("baby", "младенец", "De baby huilt.", "Младенец плачет.", "family", "A0"),
        w("getrouwd", "женат/замужем", "Ik ben getrouwd.", "Я женат/замужем.", "family", "A1"),
        w("gescheiden", "разведён/а", "Hij is gescheiden.", "Он разведён.", "family", "A1"),
        w("alleenstaand", "одинокий", "Ik ben alleenstaand.", "Я одинок/одинока.", "family", "A1"),
    )

    // ─── ЗДОРОВЬЕ И ТЕЛО ──────────────────────────────────────
    private fun bodyAndHealth() = listOf(
        w("dokter", "врач", "Ik moet naar de dokter.", "Мне нужно к врачу.", "health", "A0"),
        w("ziekenhuis", "больница", "Hij ligt in het ziekenhuis.", "Он лежит в больнице.", "health", "A0"),
        w("apotheek", "аптека", "De apotheek is op de hoek.", "Аптека на углу.", "health", "A0"),
        w("recept", "рецепт", "Ik heb een recept nodig.", "Мне нужен рецепт.", "health", "A1"),
        w("afspraak", "запись/встреча", "Ik wil een afspraak maken.", "Я хочу записаться.", "health", "A1"),
        w("pijn", "боль", "Ik heb pijn in mijn buik.", "У меня болит живот.", "health", "A1"),
        w("hoofdpijn", "головная боль", "Ik heb hoofdpijn.", "У меня болит голова.", "health", "A1"),
        w("koorts", "температура/жар", "Ik heb koorts, 38 graden.", "У меня жар, 38 градусов.", "health", "A1"),
        w("ziek", "больной", "Ik ben ziek.", "Я болен.", "health", "A0"),
        w("gezond", "здоровый", "Ik wil gezond leven.", "Я хочу вести здоровую жизнь.", "health", "A0"),
        w("medicijn", "лекарство", "Ik neem medicijnen.", "Я принимаю лекарства.", "health", "A1"),
        w("tablet / pil", "таблетка", "Neem twee tabletten per dag.", "Принимайте две таблетки в день.", "health", "A1"),
        w("allergie", "аллергия", "Ik heb een allergie voor noten.", "У меня аллергия на орехи.", "health", "A1"),
        w("huisarts", "семейный врач", "Mijn huisarts heet dokter Jansen.", "Мой семейный врач — доктор Янсен.", "health", "A1"),
        w("spoedeisende hulp", "скорая помощь / приёмный покой", "Bel 112 voor spoedeisende hulp.", "Звоните 112 для скорой помощи.", "health", "A1"),
        w("verzekering", "страховка", "Ik heb een zorgverzekering.", "У меня медицинская страховка.", "health", "A1"),
        w("zorgverzekering", "медицинская страховка", "In Nederland heb je een zorgverzekering nodig.", "В Нидерландах нужна медицинская страховка.", "health", "A2"),
        w("hoofd", "голова", "Mijn hoofd doet pijn.", "У меня болит голова.", "health", "A0"),
        w("hand", "рука (кисть)", "Mijn hand is gebroken.", "Моя рука сломана.", "health", "A0"),
        w("been", "нога", "Mijn been doet pijn.", "У меня болит нога.", "health", "A0"),
        w("rug", "спина", "Ik heb rugpijn.", "У меня болит спина.", "health", "A1"),
        w("buik", "живот", "Ik heb buikpijn.", "У меня болит живот.", "health", "A1"),
        w("keel", "горло", "Ik heb keelpijn.", "У меня болит горло.", "health", "A1"),
        w("oog / ogen", "глаз / глаза", "Mijn ogen zijn moe.", "Мои глаза устали.", "health", "A0"),
        w("oor / oren", "ухо / уши", "Mijn oor doet pijn.", "У меня болит ухо.", "health", "A0"),
    )

    // ─── ЕДА ──────────────────────────────────────────────────
    private fun food() = listOf(
        w("brood", "хлеб", "Ik eet elke dag brood.", "Я каждый день ем хлеб.", "food", "A0"),
        w("melk", "молоко", "Een liter melk, alsjeblieft.", "Литр молока, пожалуйста.", "food", "A0"),
        w("water", "вода", "Ik drink veel water.", "Я пью много воды.", "food", "A0"),
        w("koffie", "кофе", "Ik drink 's ochtends koffie.", "Утром я пью кофе.", "food", "A0"),
        w("thee", "чай", "Wil je een kopje thee?", "Хочешь чашку чая?", "food", "A0"),
        w("vlees", "мясо", "Ik eet niet veel vlees.", "Я не ем много мяса.", "food", "A0"),
        w("groente", "овощи", "Eet meer groente!", "Ешь больше овощей!", "food", "A0"),
        w("fruit", "фрукты", "Appels en sinaasappels zijn fruit.", "Яблоки и апельсины — это фрукты.", "food", "A0"),
        w("kaas", "сыр", "Nederland is beroemd om zijn kaas.", "Нидерланды известны своим сыром.", "food", "A0"),
        w("ei / eieren", "яйцо / яйца", "Ik wil twee eieren.", "Я хочу два яйца.", "food", "A0"),
        w("aardappel", "картофель", "Aardappels zijn typisch Nederlands.", "Картофель — типично нидерландский продукт.", "food", "A0"),
        w("rijst", "рис", "Ik kook rijst voor het avondeten.", "Я готовлю рис на ужин.", "food", "A0"),
        w("soep", "суп", "Ik maak tomatensoep.", "Я готовлю томатный суп.", "food", "A0"),
        w("ontbijt", "завтрак", "Ik eet altijd ontbijt.", "Я всегда завтракаю.", "food", "A1"),
        w("lunch", "обед", "We eten lunch om twaalf uur.", "Мы обедаем в двенадцать.", "food", "A1"),
        w("avondeten", "ужин", "Het avondeten is om zes uur.", "Ужин в шесть часов.", "food", "A1"),
        w("restaurant", "ресторан", "We gaan naar een restaurant.", "Мы идём в ресторан.", "food", "A1"),
        w("menu", "меню", "Mag ik het menu zien?", "Можно посмотреть меню?", "food", "A1"),
        w("rekening", "счёт", "De rekening, alsjeblieft.", "Счёт, пожалуйста.", "food", "A1"),
        w("lekker", "вкусный", "Dit eten is erg lekker.", "Эта еда очень вкусная.", "food", "A0"),
        w("honger", "голод", "Ik heb honger.", "Я голоден.", "food", "A0"),
        w("dorst", "жажда", "Ik heb dorst.", "Я хочу пить.", "food", "A0"),
        w("allergisch", "аллергичен", "Ik ben allergisch voor gluten.", "У меня аллергия на глютен.", "food", "A1"),
    )

    // ─── МАГАЗИН ──────────────────────────────────────────────
    private fun shopping() = listOf(
        w("winkel", "магазин", "De winkel is open tot acht uur.", "Магазин открыт до восьми.", "shopping", "A0"),
        w("supermarkt", "супермаркет", "Ik ga naar de supermarkt.", "Я иду в супермаркет.", "shopping", "A0"),
        w("kopen", "покупать", "Ik wil dit kopen.", "Я хочу это купить.", "shopping", "A0"),
        w("betalen", "платить", "Hoe wil je betalen?", "Как ты хочешь платить?", "shopping", "A0"),
        w("pin / pinnen", "оплата картой", "Kan ik pinnen?", "Можно оплатить картой?", "shopping", "A1"),
        w("contant", "наличные", "Ik betaal contant.", "Я плачу наличными.", "shopping", "A1"),
        w("prijs", "цена", "Wat is de prijs?", "Какая цена?", "shopping", "A0"),
        w("goedkoop", "дешёвый", "Dit is goedkoop.", "Это дёшево.", "shopping", "A0"),
        w("duur", "дорогой", "Dit is te duur.", "Это слишком дорого.", "shopping", "A0"),
        w("korting", "скидка", "Er is 20% korting.", "Скидка 20%.", "shopping", "A1"),
        w("kassa", "касса", "Bij de kassa staat een rij.", "У кассы стоит очередь.", "shopping", "A1"),
        w("boodschappen", "покупки (продукты)", "Ik ga boodschappen doen.", "Я иду за покупками.", "shopping", "A1"),
        w("tas", "сумка", "Wil je een plastic tas?", "Хочешь пластиковый пакет?", "shopping", "A1"),
        w("maat", "размер (одежда)", "Welke maat heeft u?", "Какой у вас размер?", "shopping", "A1"),
        w("passen", "примерять", "Mag ik dit passen?", "Можно это примерить?", "shopping", "A1"),
        w("teruggeven", "вернуть", "Ik wil dit teruggeven.", "Я хочу это вернуть.", "shopping", "A2"),
        w("bon", "чек", "Heeft u de bon nog?", "У вас ещё есть чек?", "shopping", "A2"),
        w("uitverkoop", "распродажа", "Er is uitverkoop!", "Идёт распродажа!", "shopping", "A1"),
        w("open", "открыт", "De winkel is open.", "Магазин открыт.", "shopping", "A0"),
        w("gesloten", "закрыт", "De apotheek is gesloten.", "Аптека закрыта.", "shopping", "A0"),
    )

    // ─── ТРАНСПОРТ ────────────────────────────────────────────
    private fun transport() = listOf(
        w("bus", "автобус", "Ik neem de bus naar het werk.", "Я еду на автобусе на работу.", "transport", "A0"),
        w("trein", "поезд", "De trein vertrekt om negen uur.", "Поезд отправляется в девять.", "transport", "A0"),
        w("tram", "трамвай", "De tram rijdt door het centrum.", "Трамвай едет через центр.", "transport", "A0"),
        w("metro", "метро", "In Amsterdam is er een metro.", "В Амстердаме есть метро.", "transport", "A0"),
        w("fiets", "велосипед", "In Nederland rijden veel mensen op de fiets.", "В Нидерландах многие ездят на велосипеде.", "transport", "A0"),
        w("auto", "машина", "Ik heb geen auto.", "У меня нет машины.", "transport", "A0"),
        w("station", "вокзал/станция", "Het station is dichtbij.", "Вокзал рядом.", "transport", "A0"),
        w("halte", "остановка", "De bushalte is om de hoek.", "Остановка автобуса за углом.", "transport", "A1"),
        w("kaartje", "билет", "Een enkel kaartje, alsjeblieft.", "Один билет в одну сторону, пожалуйста.", "transport", "A1"),
        w("ov-chipkaart", "проездная карта OV", "Ik betaal met de ov-chipkaart.", "Я плачу картой OV.", "transport", "A1"),
        w("rijden", "ехать", "We rijden naar Utrecht.", "Мы едем в Утрехт.", "transport", "A0"),
        w("lopen", "идти пешком", "Het is tien minuten lopen.", "Десять минут пешком.", "transport", "A0"),
        w("links", "налево", "Sla hier links af.", "Поверни здесь налево.", "transport", "A0"),
        w("rechts", "направо", "De winkel is rechts.", "Магазин справа.", "transport", "A0"),
        w("rechtdoor", "прямо", "Ga rechtdoor.", "Иди прямо.", "transport", "A0"),
        w("vliegtuig", "самолёт", "Ik ga met het vliegtuig.", "Я лечу на самолёте.", "transport", "A1"),
        w("vlucht", "рейс/полёт", "Mijn vlucht is om tien uur.", "Мой рейс в десять.", "transport", "A1"),
        w("paspoort", "паспорт", "Laat uw paspoort zien.", "Покажите паспорт.", "transport", "A1"),
        w("rijbewijs", "водительские права", "Ik heb een rijbewijs.", "У меня есть водительские права.", "transport", "A1"),
        w("parkeren", "парковаться", "Hier mag je niet parkeren.", "Здесь нельзя парковаться.", "transport", "A1"),
    )

    // ─── РАБОТА ───────────────────────────────────────────────
    private fun work() = listOf(
        w("werk", "работа", "Ik zoek werk.", "Я ищу работу.", "work", "A1"),
        w("baan", "должность/работа", "Ik heb een nieuwe baan.", "У меня новая работа.", "work", "A1"),
        w("werken", "работать", "Ik werk vijf dagen per week.", "Я работаю пять дней в неделю.", "work", "A0"),
        w("collega", "коллега", "Mijn collega is erg aardig.", "Мой коллега очень приятный.", "work", "A1"),
        w("baas / manager", "начальник", "Mijn baas is streng.", "Мой начальник строгий.", "work", "A1"),
        w("salaris / loon", "зарплата", "Mijn salaris is goed.", "Моя зарплата хорошая.", "work", "A1"),
        w("solliciteren", "подавать заявление о приёме", "Ik wil solliciteren.", "Я хочу подать заявление.", "work", "A2"),
        w("cv", "резюме", "Stuur uw cv op.", "Пришлите ваше резюме.", "work", "A2"),
        w("contract", "контракт", "Ik heb een tijdelijk contract.", "У меня временный контракт.", "work", "A2"),
        w("vakantie", "отпуск", "Ik ga op vakantie.", "Я иду в отпуск.", "work", "A1"),
        w("ziek melden", "заявить о болезни", "Ik moet me ziek melden.", "Мне нужно заявить о болезни.", "work", "A2"),
        w("uitzendbureau", "агентство временной занятости", "Ik zoek werk via een uitzendbureau.", "Я ищу работу через агентство.", "work", "A2"),
        w("uitkering", "пособие", "Ik ontvang een uitkering.", "Я получаю пособие.", "work", "A2"),
        w("UWV", "служба занятости", "Ik ben ingeschreven bij het UWV.", "Я зарегистрирован в UWV.", "work", "A2"),
        w("belasting", "налог", "Ik betaal belasting.", "Я плачу налоги.", "work", "A2"),
        w("deeltijd", "неполный рабочий день", "Ik werk in deeltijd.", "Я работаю неполный день.", "work", "A2"),
        w("voltijd", "полный рабочий день", "Ik wil voltijd werken.", "Я хочу работать полный день.", "work", "A2"),
        w("pensioen", "пенсия", "Mijn opa heeft pensioen.", "Мой дедушка на пенсии.", "work", "A2"),
        w("werkgever", "работодатель", "Mijn werkgever is een groot bedrijf.", "Мой работодатель — большая компания.", "work", "A2"),
        w("werknemer", "работник", "Als werknemer heb je rechten.", "Как работник у тебя есть права.", "work", "A2"),
    )

    // ─── ДОМ ──────────────────────────────────────────────────
    private fun home() = listOf(
        w("huis", "дом", "Ik woon in een huis.", "Я живу в доме.", "home", "A0"),
        w("appartement", "квартира", "Ik huur een appartement.", "Я снимаю квартиру.", "home", "A0"),
        w("kamer", "комната", "Ik heb een slaapkamer.", "У меня есть спальня.", "home", "A0"),
        w("woonkamer", "гостиная", "We zitten in de woonkamer.", "Мы сидим в гостиной.", "home", "A0"),
        w("keuken", "кухня", "Ik kook in de keuken.", "Я готовлю на кухне.", "home", "A0"),
        w("badkamer", "ванная", "Het toilet is in de badkamer.", "Туалет в ванной комнате.", "home", "A0"),
        w("slaapkamer", "спальня", "De kinderen slapen in de slaapkamer.", "Дети спят в спальне.", "home", "A0"),
        w("huren", "снимать", "Ik huur een huis voor 900 euro.", "Я снимаю дом за 900 евро.", "home", "A1"),
        w("huurbaas", "арендодатель", "Mijn huurbaas is aardig.", "Мой арендодатель приятный.", "home", "A1"),
        w("huur", "аренда/плата", "De huur is 800 euro per maand.", "Аренда 800 евро в месяц.", "home", "A1"),
        w("gas", "газ", "De gasprijs is hoog.", "Цена на газ высокая.", "home", "A1"),
        w("elektriciteit", "электричество", "De elektriciteitsrekening is hoog.", "Счёт за электричество высокий.", "home", "A1"),
        w("internet", "интернет", "Het internet werkt niet.", "Интернет не работает.", "home", "A0"),
        w("buren", "соседи", "Mijn buren zijn rustig.", "Мои соседи тихие.", "home", "A1"),
        w("sleutel", "ключ", "Ik ben mijn sleutel kwijt.", "Я потерял ключ.", "home", "A1"),
        w("deur", "дверь", "Doe de deur dicht.", "Закрой дверь.", "home", "A0"),
        w("raam", "окно", "Open het raam, alsjeblieft.", "Открой окно, пожалуйста.", "home", "A0"),
        w("verwarming", "отопление", "De verwarming werkt niet.", "Отопление не работает.", "home", "A1"),
        w("gemeubileerd", "меблированный", "Het appartement is gemeubileerd.", "Квартира меблирована.", "home", "A2"),
        w("woningcorporatie", "жилищная корпорация", "Ik heb een woning van de woningcorporatie.", "У меня жильё от жилищной корпорации.", "home", "A2"),
    )

    // ─── ГОРОД И МЕСТА ────────────────────────────────────────
    private fun city() = listOf(
        w("straat", "улица", "Ik woon in de Hoofdstraat.", "Я живу на Главной улице.", "city", "A0"),
        w("plein", "площадь", "Het plein is in het centrum.", "Площадь в центре.", "city", "A0"),
        w("park", "парк", "De kinderen spelen in het park.", "Дети играют в парке.", "city", "A0"),
        w("markt", "рынок", "Op zaterdag is er markt.", "В субботу есть рынок.", "city", "A0"),
        w("bibliotheek", "библиотека", "Ik leen boeken in de bibliotheek.", "Я беру книги в библиотеке.", "city", "A1"),
        w("gemeentehuis", "ратуша/муниципалитет", "Ik ga naar het gemeentehuis.", "Я иду в муниципалитет.", "city", "A1"),
        w("politiebureau", "полицейский участок", "Het politiebureau is dichtbij.", "Полицейский участок рядом.", "city", "A1"),
        w("postkantoor", "почтовое отделение", "Ik ga een pakket sturen.", "Я иду отправить посылку.", "city", "A1"),
        w("bank", "банк", "Ik ga geld ophalen bij de bank.", "Я иду снять деньги в банке.", "city", "A1"),
        w("school", "школа", "De school is dicht bij huis.", "Школа рядом с домом.", "city", "A0"),
        w("ziekenhuis", "больница", "Het ziekenhuis is in het centrum.", "Больница в центре.", "city", "A0"),
        w("adres", "адрес", "Wat is uw adres?", "Какой у вас адрес?", "city", "A0"),
        w("postcode", "почтовый индекс", "Mijn postcode is 1234 AB.", "Мой индекс 1234 AB.", "city", "A1"),
        w("stad", "город", "Amsterdam is een grote stad.", "Амстердам — большой город.", "city", "A0"),
        w("dorp", "деревня", "Ik woon in een klein dorp.", "Я живу в маленькой деревне.", "city", "A1"),
        w("provincie", "провинция", "Ik woon in de provincie Utrecht.", "Я живу в провинции Утрехт.", "city", "A1"),
        w("Nederland", "Нидерланды", "Ik woon in Nederland.", "Я живу в Нидерландах.", "city", "A0"),
    )

    // ─── ШКОЛА И ОБРАЗОВАНИЕ ──────────────────────────────────
    private fun school() = listOf(
        w("school", "школа", "Mijn kind gaat naar school.", "Мой ребёнок ходит в школу.", "school", "A0"),
        w("leraar / lerares", "учитель / учительница", "De lerares is aardig.", "Учительница приятная.", "school", "A0"),
        w("les", "урок", "De les begint om negen uur.", "Урок начинается в девять.", "school", "A0"),
        w("huiswerk", "домашнее задание", "Ik maak mijn huiswerk.", "Я делаю домашнее задание.", "school", "A0"),
        w("boek", "книга", "Ik lees een boek.", "Я читаю книгу.", "school", "A0"),
        w("taal", "язык", "Ik leer de Nederlandse taal.", "Я учу нидерландский язык.", "school", "A0"),
        w("cursus", "курс", "Ik volg een taalcursus.", "Ik volg een taalcursus.", "school", "A1"),
        w("inburgeren", "интегрироваться", "Ik moet inburgeren.", "Я должен интегрироваться.", "school", "A1"),
        w("examen", "экзамен", "Ik doe examen volgend jaar.", "Я сдаю экзамен в следующем году.", "school", "A1"),
        w("slagen", "сдать (экзамен)", "Ik hoop te slagen.", "Я надеюсь сдать.", "school", "A1"),
        w("zakken", "провалить (экзамен)", "Ik wil niet zakken.", "Я не хочу провалить.", "school", "A1"),
        w("leren", "учиться/учить", "Ik leer elke dag Nederlands.", "Я каждый день учу нидерландский.", "school", "A0"),
        w("begrijpen", "понимать", "Ik begrijp het niet.", "Я не понимаю.", "school", "A0"),
        w("oefenen", "тренироваться", "Ik oefen elke dag.", "Ik oefen elke dag.", "school", "A0"),
        w("schrijven", "писать", "Ik schrijf een brief.", "Я пишу письмо.", "school", "A0"),
        w("lezen", "читать", "Ik lees de krant.", "Я читаю газету.", "school", "A0"),
        w("luisteren", "слушать", "Ik luister naar de radio.", "Я слушаю радио.", "school", "A0"),
        w("spreken", "говорить", "Ik spreek Nederlands.", "Я говорю по-нидерландски.", "school", "A0"),
        w("diploma", "диплом", "Ik heb een diploma.", "У меня есть диплом.", "school", "A2"),
    )

    // ─── ГОСУДАРСТВО И ОБЩЕСТВО (KNM) ─────────────────────────
    private fun government() = listOf(
        w("gemeente", "муниципалитет", "Ik ga naar de gemeente.", "Я иду в муниципалитет.", "government", "A1"),
        w("DigiD", "DigiD (электронное удостоверение)", "Ik log in met DigiD.", "Я вхожу с DigiD.", "government", "A1"),
        w("BSN", "Номер гражданина (BSN)", "Mijn BSN is nodig.", "Мне нужен мой BSN.", "government", "A1"),
        w("verblijfsvergunning", "вид на жительство", "Ik heb een verblijfsvergunning.", "У меня есть вид на жительство.", "government", "A2"),
        w("naturalisatie", "натурализация", "Ik wil naturalisatie aanvragen.", "Я хочу подать на натурализацию.", "government", "A2"),
        w("inschrijven", "зарегистрироваться", "Ik moet me inschrijven bij de gemeente.", "Я должен зарегистрироваться в муниципалитете.", "government", "A2"),
        w("uitschrijven", "выписаться", "Ik schrijf me uit.", "Я выписываюсь.", "government", "A2"),
        w("belastingdienst", "налоговая служба", "De belastingdienst stuurt een brief.", "Налоговая служба присылает письмо.", "government", "A2"),
        w("toeslagen", "субсидии/льготы", "Ik vraag toeslagen aan.", "Я подаю на субсидии.", "government", "A2"),
        w("zorgtoeslag", "медицинская субсидия", "Ik ontvang zorgtoeslag.", "Я получаю медицинскую субсидию.", "government", "A2"),
        w("huurtoeslag", "жилищная субсидия", "Ik heb recht op huurtoeslag.", "Я имею право на жилищную субсидию.", "government", "A2"),
        w("wet", "закон", "In Nederland zijn er veel wetten.", "В Нидерландах много законов.", "government", "A2"),
        w("recht", "право", "Iedereen heeft rechten.", "У каждого есть права.", "government", "A2"),
        w("plicht", "обязанность", "Belasting betalen is een plicht.", "Платить налоги — обязанность.", "government", "A2"),
        w("stemmen", "голосовать", "Ik mag stemmen na naturalisatie.", "Я могу голосовать после натурализации.", "government", "A2"),
        w("politie", "полиция", "Bel de politie: 112.", "Звони в полицию: 112.", "government", "A1"),
        w("brandweer", "пожарные", "De brandweer blust het vuur.", "Пожарные тушат огонь.", "government", "A1"),
        w("ambulance", "скорая помощь", "Bel een ambulance!", "Вызови скорую помощь!", "government", "A1"),
        w("noodnummer", "номер экстренной службы", "112 is het noodnummer.", "112 — номер экстренной службы.", "government", "A1"),
    )

    // ─── НИДЕРЛАНДСКОЕ ОБЩЕСТВО (KNM) ─────────────────────────
    private fun society() = listOf(
        w("vrijheid", "свобода", "Vrijheid is belangrijk in Nederland.", "Свобода важна в Нидерландах.", "society", "A2"),
        w("gelijkheid", "равенство", "Gelijkheid voor de wet.", "Равенство перед законом.", "society", "A2"),
        w("tolerantie", "толерантность", "Nederland staat bekend om tolerantie.", "Нидерланды известны толерантностью.", "society", "A2"),
        w("democratie", "демократия", "Nederland is een democratie.", "Нидерланды — демократия.", "society", "A2"),
        w("koningshuis", "королевская семья", "Het koningshuis is populair.", "Королевская семья популярна.", "society", "A2"),
        w("minister-president", "премьер-министр", "De minister-president leidt de regering.", "Премьер-министр возглавляет правительство.", "society", "A2"),
        w("tweede kamer", "нижняя палата парламента", "De Tweede Kamer maakt wetten.", "Нижняя палата парламента принимает законы.", "society", "A2"),
        w("gezondheidszorg", "здравоохранение", "Nederland heeft goede gezondheidszorg.", "В Нидерландах хорошее здравоохранение.", "society", "A2"),
        w("onderwijs", "образование", "Onderwijs is gratis tot 18 jaar.", "Образование бесплатно до 18 лет.", "society", "A2"),
        w("milieu", "окружающая среда", "Het milieu is belangrijk.", "Окружающая среда важна.", "society", "A2"),
        w("fietspad", "велосипедная дорожка", "In Nederland zijn veel fietspaden.", "В Нидерландах много велодорожек.", "society", "A1"),
        w("molens", "мельницы", "Molens zijn typisch Nederlands.", "Мельницы — типично нидерландское.", "society", "A1"),
        w("tulpen", "тюльпаны", "Nederland is beroemd om zijn tulpen.", "Нидерланды известны тюльпанами.", "society", "A1"),
        w("Sinterklaas", "Синтерклас", "Sinterklaas is op 5 december.", "Синтерклас 5 декабря.", "society", "A1"),
        w("Koningsdag", "День короля", "Koningsdag is op 27 april.", "День короля 27 апреля.", "society", "A1"),
    )

    // ─── ПОГОДА ───────────────────────────────────────────────
    private fun weather() = listOf(
        w("weer", "погода", "Het weer is slecht.", "Погода плохая.", "weather", "A0"),
        w("zon", "солнце", "De zon schijnt.", "Светит солнце.", "weather", "A0"),
        w("regen", "дождь", "Het regent.", "Идёт дождь.", "weather", "A0"),
        w("wind", "ветер", "Het waait hard.", "Дует сильный ветер.", "weather", "A0"),
        w("sneeuw", "снег", "Het sneeuwt.", "Идёт снег.", "weather", "A0"),
        w("warm", "тёплый", "Het is warm vandaag.", "Сегодня тепло.", "weather", "A0"),
        w("koud", "холодный", "Het is koud buiten.", "На улице холодно.", "weather", "A0"),
        w("graden", "градусы", "Het is twintig graden.", "Двадцать градусов.", "weather", "A0"),
        w("bewolkt", "облачный", "Het is bewolkt.", "Облачно.", "weather", "A1"),
        w("onweer", "гроза", "Er is onweer.", "Идёт гроза.", "weather", "A1"),
        w("mist", "туман", "Er is mist op de weg.", "На дороге туман.", "weather", "A1"),
        w("paraplu", "зонт", "Neem je paraplu mee!", "Возьми зонт!", "weather", "A0"),
        w("jas", "пальто/куртка", "Trek je jas aan.", "Надень куртку.", "weather", "A0"),
    )

    // ─── ЦВЕТА ────────────────────────────────────────────────
    private fun colors() = listOf(
        w("rood", "красный", "De auto is rood.", "Машина красная.", "colors", "A0"),
        w("blauw", "синий", "De lucht is blauw.", "Небо синее.", "colors", "A0"),
        w("geel", "жёлтый", "De banaan is geel.", "Банан жёлтый.", "colors", "A0"),
        w("groen", "зелёный", "Het gras is groen.", "Трава зелёная.", "colors", "A0"),
        w("wit", "белый", "De sneeuw is wit.", "Снег белый.", "colors", "A0"),
        w("zwart", "чёрный", "Mijn jas is zwart.", "Моя куртка чёрная.", "colors", "A0"),
        w("oranje", "оранжевый", "Oranje is de kleur van Nederland.", "Оранжевый — цвет Нидерландов.", "colors", "A0"),
        w("roze", "розовый", "Het meisje draagt roze.", "Девочка одета в розовое.", "colors", "A0"),
        w("paars", "фиолетовый", "Haar jurk is paars.", "Её платье фиолетовое.", "colors", "A1"),
        w("bruin", "коричневый", "De hond is bruin.", "Собака коричневая.", "colors", "A0"),
        w("grijs", "серый", "De lucht is grijs.", "Небо серое.", "colors", "A0"),
    )

    // ─── ЭМОЦИИ ───────────────────────────────────────────────
    private fun emotions() = listOf(
        w("blij", "рад/радостный", "Ik ben blij!", "Я рад!", "emotions", "A0"),
        w("verdrietig", "грустный", "Ik ben verdrietig.", "Мне грустно.", "emotions", "A0"),
        w("boos", "злой/сердитый", "Ik ben boos.", "Я злюсь.", "emotions", "A0"),
        w("bang", "напуганный", "Ik ben bang.", "Мне страшно.", "emotions", "A0"),
        w("moe", "усталый", "Ik ben moe.", "Я устал.", "emotions", "A0"),
        w("gelukkig", "счастливый", "Ik ben gelukkig.", "Я счастлив.", "emotions", "A0"),
        w("nerveus", "нервный", "Ik ben nerveus voor het examen.", "Я нервничаю перед экзаменом.", "emotions", "A1"),
        w("trots", "гордый", "Ik ben trots op mijn kind.", "Я горжусь своим ребёнком.", "emotions", "A1"),
        w("teleurgesteld", "разочарованный", "Ik ben teleurgesteld.", "Я разочарован.", "emotions", "A1"),
        w("verrast", "удивлённый", "Ik ben verrast!", "Я удивлён!", "emotions", "A1"),
    )

    // ─── ВАЖНЫЕ ГЛАГОЛЫ ───────────────────────────────────────
    private fun verbs() = listOf(
        w("zijn", "быть", "Ik ben thuis.", "Я дома.", "verbs", "A0"),
        w("hebben", "иметь", "Ik heb een vraag.", "У меня есть вопрос.", "verbs", "A0"),
        w("gaan", "идти/ехать", "Ik ga naar huis.", "Я иду домой.", "verbs", "A0"),
        w("komen", "приходить", "Wanneer kom je?", "Когда ты придёшь?", "verbs", "A0"),
        w("willen", "хотеть", "Ik wil water.", "Я хочу воды.", "verbs", "A0"),
        w("kunnen", "мочь/уметь", "Kunt u mij helpen?", "Вы можете мне помочь?", "verbs", "A0"),
        w("moeten", "должен/обязан", "Ik moet werken.", "Я должен работать.", "verbs", "A0"),
        w("mogen", "разрешено/можно", "Mag ik binnenkomen?", "Можно войти?", "verbs", "A0"),
        w("weten", "знать (факт)", "Ik weet het niet.", "Я не знаю.", "verbs", "A0"),
        w("zeggen", "говорить/сказать", "Wat zegt u?", "Что вы говорите?", "verbs", "A0"),
        w("vragen", "спрашивать", "Ik wil iets vragen.", "Я хочу кое-что спросить.", "verbs", "A0"),
        w("helpen", "помогать", "Kunt u mij helpen?", "Вы можете мне помочь?", "verbs", "A0"),
        w("wonen", "жить/проживать", "Ik woon in Amsterdam.", "Я живу в Амстердаме.", "verbs", "A0"),
        w("heten", "называться/зваться", "Ik heet Anna.", "Меня зовут Анна.", "verbs", "A0"),
        w("zoeken", "искать", "Ik zoek werk.", "Я ищу работу.", "verbs", "A0"),
        w("vinden", "находить/считать", "Ik vind het leuk.", "Мне это нравится.", "verbs", "A0"),
        w("zien", "видеть", "Ik zie de dokter morgen.", "Я вижу врача завтра.", "verbs", "A0"),
        w("horen", "слышать", "Ik hoor de muziek.", "Я слышу музыку.", "verbs", "A0"),
        w("denken", "думать", "Ik denk dat het goed is.", "Я думаю, что это хорошо.", "verbs", "A1"),
        w("wachten", "ждать", "Ik wacht op de bus.", "Я жду автобус.", "verbs", "A1"),
        w("betalen", "платить", "Ik betaal met pin.", "Я плачу картой.", "verbs", "A1"),
        w("reserveren", "бронировать", "Ik wil reserveren.", "Я хочу забронировать.", "verbs", "A1"),
        w("bellen", "звонить", "Ik bel de dokter.", "Я звоню врачу.", "verbs", "A1"),
        w("sturen", "посылать", "Ik stuur een e-mail.", "Я отправляю email.", "verbs", "A1"),
    )

    // ─── ПРИЛАГАТЕЛЬНЫЕ ───────────────────────────────────────
    private fun adjectives() = listOf(
        w("groot", "большой", "Amsterdam is een grote stad.", "Амстердам — большой город.", "adjectives", "A0"),
        w("klein", "маленький", "Dit is een klein appartement.", "Это маленькая квартира.", "adjectives", "A0"),
        w("oud", "старый/пожилой", "Het huis is oud.", "Дом старый.", "adjectives", "A0"),
        w("nieuw", "новый", "Ik heb een nieuwe baan.", "У меня новая работа.", "adjectives", "A0"),
        w("aardig", "приятный/милый", "De buren zijn aardig.", "Соседи приятные.", "adjectives", "A0"),
        w("moeilijk", "трудный", "Nederlands is moeilijk.", "Нидерландский трудный.", "adjectives", "A0"),
        w("makkelijk", "лёгкий", "Dit is makkelijk.", "Это легко.", "adjectives", "A0"),
        w("ver", "далеко", "Het is ver lopen.", "Далеко идти пешком.", "adjectives", "A0"),
        w("dichtbij", "близко/рядом", "De school is dichtbij.", "Школа рядом.", "adjectives", "A0"),
        w("snel", "быстрый", "De trein is snel.", "Поезд быстрый.", "adjectives", "A1"),
        w("langzaam", "медленный", "Praat langzamer, alsjeblieft.", "Говорите медленнее, пожалуйста.", "adjectives", "A1"),
        w("rustig", "спокойный/тихий", "Het is een rustige buurt.", "Это спокойный район.", "adjectives", "A1"),
        w("druk", "занятой/оживлённый", "Het centrum is druk.", "Центр оживлённый.", "adjectives", "A1"),
        w("gezellig", "уютный/приятный", "Het café is gezellig.", "Кафе уютное.", "adjectives", "A1"),
        w("belangrijk", "важный", "Dit is heel belangrijk.", "Это очень важно.", "adjectives", "A1"),
    )

    // ─── ВОПРОСЫ ──────────────────────────────────────────────
    private fun questions() = listOf(
        w("wat?", "что?", "Wat wil je?", "Что ты хочешь?", "questions", "A0"),
        w("wie?", "кто?", "Wie bent u?", "Кто вы?", "questions", "A0"),
        w("waar?", "где?", "Waar is de supermarkt?", "Где супермаркет?", "questions", "A0"),
        w("wanneer?", "когда?", "Wanneer vertrekt de bus?", "Когда отправляется автобус?", "questions", "A0"),
        w("hoe?", "как?", "Hoe gaat het?", "Как дела?", "questions", "A0"),
        w("waarom?", "почему?", "Waarom ben je ziek?", "Почему ты болен?", "questions", "A0"),
        w("hoeveel?", "сколько?", "Hoeveel kost dit?", "Сколько это стоит?", "questions", "A0"),
        w("welk / welke?", "какой/какая?", "Welke bus rijdt naar het centrum?", "Какой автобус едет в центр?", "questions", "A1"),
        w("hoe ver?", "как далеко?", "Hoe ver is het station?", "Как далеко вокзал?", "questions", "A1"),
        w("hoe laat?", "в котором часу?", "Hoe laat begint de les?", "В котором часу начинается урок?", "questions", "A1"),
    )

    // ─── БАНК И ФИНАНСЫ ───────────────────────────────────────
    private fun banking() = listOf(
        w("de bank", "банк", "Ik ga naar de bank.", "Я иду в банк.", "banking", "A1"),
        w("de rekening", "счёт", "Mijn rekening is leeg.", "Мой счёт пуст.", "banking", "A1"),
        w("de bankpas", "банковская карта", "Betaal je met de bankpas?", "Ты платишь картой?", "banking", "A1"),
        w("het geld", "деньги", "Ik heb geen geld.", "У меня нет денег.", "banking", "A0"),
        w("de euro", "евро", "Het kost vijf euro.", "Это стоит пять евро.", "banking", "A0"),
        w("het cent", "цент", "Tien cent wisselgeld.", "Десять центов сдачи.", "banking", "A0"),
        w("het wisselgeld", "сдача", "Uw wisselgeld is twee euro.", "Ваша сдача два евро.", "banking", "A1"),
        w("de pin", "ПИН-код / оплата картой", "Ik betaal met pin.", "Я плачу картой.", "banking", "A1"),
        w("overmaken", "перевести (деньги)", "Ik maak geld over.", "Я перевожу деньги.", "banking", "A1"),
        w("het saldo", "баланс/остаток", "Mijn saldo is positief.", "Мой баланс положительный.", "banking", "A1"),
        w("de rente", "процент/проценты", "De rente is laag.", "Процент низкий.", "banking", "A2"),
        w("de lening", "кредит/заём", "Ik heb een lening.", "У меня есть кредит.", "banking", "A2"),
        w("sparen", "копить деньги", "Ik spaar voor een auto.", "Я коплю на машину.", "banking", "A1"),
        w("de spaarrekening", "сберегательный счёт", "Ik heb een spaarrekening.", "У меня есть сберегательный счёт.", "banking", "A2"),
        w("de iDEAL", "iDEAL (онлайн-оплата)", "Ik betaal via iDEAL.", "Я плачу через iDEAL.", "banking", "A1"),
        w("het contant", "наличные", "Betaalt u contant?", "Вы платите наличными?", "banking", "A1"),
        w("de factuur", "счёт-фактура", "Ik ontvang de factuur.", "Я получаю счёт.", "banking", "A2"),
        w("het belasting", "налог", "Ik betaal belasting.", "Я плачу налоги.", "banking", "A2"),
        w("de belastingdienst", "налоговая служба", "De Belastingdienst stuurt een brief.", "Налоговая служба прислала письмо.", "banking", "A2"),
        w("het inkomen", "доход", "Mijn inkomen is goed.", "Мой доход хороший.", "banking", "A2"),
        w("de schuld", "долг", "Ik heb geen schulden.", "У меня нет долгов.", "banking", "A2"),
        w("gratis", "бесплатно", "Dit is gratis.", "Это бесплатно.", "banking", "A0"),
        w("duur", "дорогой", "Dit is te duur.", "Это слишком дорого.", "banking", "A0"),
        w("goedkoop", "дешёвый", "Dit is goedkoop.", "Это дёшево.", "banking", "A0"),
        w("de korting", "скидка", "Er is tien procent korting.", "Есть десять процентов скидки.", "banking", "A1"),
    )

    // ─── ЖИЛЬЁ И АРЕНДА ───────────────────────────────────────
    private fun housing() = listOf(
        w("huren", "снимать/арендовать", "Ik huur een appartement.", "Я снимаю квартиру.", "housing", "A1"),
        w("het huurcontract", "договор аренды", "Ik teken het huurcontract.", "Я подписываю договор аренды.", "housing", "A1"),
        w("de huurprijs", "арендная плата", "De huurprijs is hoog.", "Арендная плата высокая.", "housing", "A1"),
        w("de verhuurder", "арендодатель", "De verhuurder repareert het.", "Арендодатель ремонтирует.", "housing", "A1"),
        w("de huurder", "арендатор/жилец", "Ik ben de huurder.", "Я арендатор.", "housing", "A1"),
        w("de borgsom", "залог (депозит)", "De borgsom is twee maanden huur.", "Залог — два месяца аренды.", "housing", "A2"),
        w("de huurtoeslag", "субсидия на жильё", "Ik ontvang huurtoeslag.", "Я получаю субсидию на жильё.", "housing", "A2"),
        w("de sociale huur", "социальное жильё", "Ik wacht op sociale huur.", "Ik wacht op sociale huur.", "housing", "A2"),
        w("de woonkamer", "гостиная", "De woonkamer is groot.", "Гостиная большая.", "housing", "A0"),
        w("de slaapkamer", "спальня", "We hebben twee slaapkamers.", "У нас две спальни.", "housing", "A0"),
        w("de keuken", "кухня", "De keuken is modern.", "Кухня современная.", "housing", "A0"),
        w("de badkamer", "ванная комната", "De badkamer is klein.", "Ванная маленькая.", "housing", "A0"),
        w("het toilet", "туалет", "Waar is het toilet?", "Где туалет?", "housing", "A0"),
        w("de tuin", "сад/двор", "We hebben een kleine tuin.", "У нас маленький сад.", "housing", "A0"),
        w("het balkon", "балкон", "Het balkon heeft uitzicht.", "С балкона красивый вид.", "housing", "A1"),
        w("de buren", "соседи", "De buren zijn vriendelijk.", "Соседи дружелюбные.", "housing", "A0"),
        w("de buurt", "район", "Dit is een goede buurt.", "Это хороший район.", "housing", "A1"),
        w("de sleutel", "ключ", "Ik heb de sleutel.", "У меня есть ключ.", "housing", "A0"),
        w("het adres", "адрес", "Wat is uw adres?", "Какой ваш адрес?", "housing", "A0"),
        w("de postcode", "почтовый индекс", "Wat is uw postcode?", "Какой ваш почтовый индекс?", "housing", "A0"),
        w("inschrijven", "зарегистрироваться", "Ik schrijf me in bij de gemeente.", "Я регистрируюсь в муниципалитете.", "housing", "A1"),
        w("verhuizen", "переезжать", "Ik ga verhuizen.", "Я собираюсь переехать.", "housing", "A1"),
        w("de flat", "квартира (в блоке)", "Ik woon in een flat.", "Ik woon in een flat.", "housing", "A0"),
        w("het appartement", "апартаменты", "Het appartement is op de derde etage.", "Квартира на третьем этаже.", "housing", "A0"),
        w("de etage", "этаж", "Op welke etage woon je?", "На каком этаже ты живёшь?", "housing", "A1"),
    )

    // ─── ЭКСТРЕННЫЕ СЛУЖБЫ ────────────────────────────────────
    private fun emergency() = listOf(
        w("112", "телефон экстренной помощи", "Bel 112 in een noodgeval.", "Звони 112 в экстренном случае.", "emergency", "A0"),
        w("het ziekenhuis", "больница", "Ik ga naar het ziekenhuis.", "Я еду в больницу.", "emergency", "A0"),
        w("de ambulance", "скорая помощь", "De ambulance komt eraan.", "Скорая помощь едет.", "emergency", "A0"),
        w("de politie", "полиция", "Ik bel de politie.", "Я звоню в полицию.", "emergency", "A0"),
        w("de brandweer", "пожарные", "De brandweer blust het vuur.", "Пожарные тушат огонь.", "emergency", "A0"),
        w("het ongeluk", "авария/несчастный случай", "Er is een ongeluk.", "Произошла авария.", "emergency", "A1"),
        w("helpen", "помогать", "Help me, alsjeblieft!", "Помогите мне, пожалуйста!", "emergency", "A0"),
        w("gevaarlijk", "опасный", "Dit is gevaarlijk.", "Это опасно.", "emergency", "A1"),
        w("het vuur / brand", "огонь / пожар", "Er is brand!", "Пожар!", "emergency", "A0"),
        w("de dief", "вор", "Er is een dief!", "Здесь вор!", "emergency", "A1"),
        w("gestolen", "украден", "Mijn telefoon is gestolen.", "Мой телефон украли.", "emergency", "A1"),
        w("verloren", "потерян", "Ik ben mijn paspoort verloren.", "Я потерял паспорт.", "emergency", "A1"),
        w("het paspoort", "паспорт", "Ik heb mijn paspoort nodig.", "Мне нужен паспорт.", "emergency", "A0"),
        w("de verzekering", "страховка", "Ik heb een ziektekostenverzekering.", "У меня есть медицинская страховка.", "emergency", "A1"),
        w("de EHBO", "первая помощь", "EHBO is eerste hulp.", "EHBO — это первая помощь.", "emergency", "A1"),
        w("pijn", "боль", "Ik heb pijn.", "У меня болит.", "emergency", "A0"),
        w("ziek", "больной", "Ik ben ziek.", "Ik ben ziek.", "emergency", "A0"),
        w("dringend", "срочно", "Dit is dringend.", "Это срочно.", "emergency", "A1"),
        w("het noodgeval", "чрезвычайная ситуация", "Dit is een noodgeval.", "Это чрезвычайная ситуация.", "emergency", "A1"),
        w("veilig", "безопасный", "Het is hier veilig.", "Здесь безопасно.", "emergency", "A1"),
    )

    // ─── ПРАВА И ОБЯЗАННОСТИ ──────────────────────────────────
    private fun rights() = listOf(
        w("het recht", "право", "Iedereen heeft rechten.", "У каждого есть права.", "rights", "A2"),
        w("de plicht", "обязанность", "Belasting betalen is een plicht.", "Платить налоги — это обязанность.", "rights", "A2"),
        w("de vrijheid", "свобода", "Vrijheid van meningsuiting.", "Свобода слова.", "rights", "A2"),
        w("gelijkheid", "равенство", "Gelijkheid voor de wet.", "Равенство перед законом.", "rights", "A2"),
        w("de wet", "закон", "De wet beschermt ons.", "Закон защищает нас.", "rights", "A1"),
        w("verboden", "запрещено", "Roken is hier verboden.", "Здесь запрещено курить.", "rights", "A1"),
        w("verplicht", "обязательно", "Dit is verplicht.", "Это обязательно.", "rights", "A1"),
        w("de vergunning", "разрешение/лицензия", "Ik heb een verblijfsvergunning.", "У меня есть вид на жительство.", "rights", "A2"),
        w("de verblijfsvergunning", "вид на жительство", "Mijn verblijfsvergunning is geldig.", "Мой вид на жительство действителен.", "rights", "A2"),
        w("het burgerschap", "гражданство", "Ik vraag het burgerschap aan.", "Я подаю на гражданство.", "rights", "A2"),
        w("naturalisatie", "натурализация", "Naturalisatie duurt vijf jaar.", "Натурализация занимает пять лет.", "rights", "A2"),
        w("inburgeren", "интегрироваться", "Ik ben aan het inburgeren.", "Я интегрируюсь.", "rights", "A2"),
        w("het inburgeringsexamen", "экзамен по интеграции", "Ik studeer voor het inburgeringsexamen.", "Я готовлюсь к экзамену по интеграции.", "rights", "A2"),
        w("de stemmen", "голосовать", "Ik ga stemmen.", "Я иду голосовать.", "rights", "A2"),
        w("discriminatie", "дискриминация", "Discriminatie is verboden.", "Дискриминация запрещена.", "rights", "A2"),
        w("de klacht", "жалоба", "Ik dien een klacht in.", "Я подаю жалобу.", "rights", "A2"),
        w("aanvragen", "подать заявление", "Ik vraag een document aan.", "Я подаю заявление на документ.", "rights", "A1"),
        w("het formulier", "форма/анкета", "Ik vul het formulier in.", "Ik vul het formulier in.", "rights", "A1"),
        w("de handtekening", "подпись", "Zet hier uw handtekening.", "Поставьте здесь подпись.", "rights", "A1"),
        w("geldig", "действительный", "Mijn paspoort is geldig.", "Мой паспорт действителен.", "rights", "A1"),
    )

    // ─── МУНИЦИПАЛИТЕТ И ГОСУДАРСТВО ─────────────────────────
    private fun municipality() = listOf(
        w("de gemeente", "муниципалитет/город", "Ik ga naar de gemeente.", "Я иду в муниципалитет.", "municipality", "A1"),
        w("het gemeentehuis", "ратуша/мэрия", "Het gemeentehuis is in het centrum.", "Мэрия в центре.", "municipality", "A1"),
        w("het BSN", "номер BSN (социальный)", "Mijn BSN is nodig.", "Мне нужен мой BSN.", "municipality", "A1"),
        w("de DigiD", "DigiD (цифровое удостоверение)", "Ik log in met DigiD.", "Я вхожу через DigiD.", "municipality", "A1"),
        w("het paspoort", "паспорт", "Ik verleng mijn paspoort.", "Я продлеваю паспорт.", "municipality", "A0"),
        w("de identiteitskaart", "удостоверение личности", "Ik heb een identiteitskaart.", "У меня есть удостоверение личности.", "municipality", "A1"),
        w("de uitkering", "пособие/выплата", "Ik vraag een uitkering aan.", "Я подаю на пособие.", "municipality", "A2"),
        w("de bijstand", "социальная помощь", "Ik ontvang bijstand.", "Ik ontvang bijstand.", "municipality", "A2"),
        w("het UWV", "служба занятости", "Het UWV helpt werklozen.", "UWV помогает безработным.", "municipality", "A2"),
        w("de WW", "пособие по безработице", "Ik krijg WW.", "Ik krijg WW.", "municipality", "A2"),
        w("de zorgverzekering", "медицинская страховка", "Zorgverzekering is verplicht.", "Медстраховка обязательна.", "municipality", "A1"),
        w("de zorgtoeslag", "субсидия на страховку", "Ik ontvang zorgtoeslag.", "Ik ontvang zorgtoeslag.", "municipality", "A2"),
        w("de kinderbijslag", "детское пособие", "Ik ontvang kinderbijslag.", "Ik ontvang детское пособие.", "municipality", "A2"),
        w("registreren", "зарегистрировать", "Ik registreer mijn adres.", "Я регистрирую свой адрес.", "municipality", "A1"),
        w("de brief", "письмо", "Ik ontvang een brief van de gemeente.", "Я получил письмо от муниципалитета.", "municipality", "A0"),
        w("het loket", "окошко/стойка", "Ga naar het loket.", "Идите к стойке.", "municipality", "A1"),
        w("de afspraak", "встреча/запись", "Ik heb een afspraak bij de gemeente.", "У меня встреча в муниципалитете.", "municipality", "A1"),
        w("de ambtenaar", "чиновник/госслужащий", "De ambtenaar helpt mij.", "Чиновник мне помогает.", "municipality", "A2"),
        w("het rijbewijs", "водительское удостоверение", "Mijn rijbewijs is geldig.", "Моё водительское удостоверение действительно.", "municipality", "A1"),
        w("de tolk", "переводчик", "Ik heb een tolk nodig.", "Мне нужен переводчик.", "municipality", "A1"),
    )

    // ─── НИДЕРЛАНДЫ: СТРАНА И КУЛЬТУРА ───────────────────────
    private fun netherlands() = listOf(
        w("Nederland", "Нидерланды", "Ik woon in Nederland.", "Я живу в Нидерландах.", "netherlands", "A0"),
        w("de Nederlander", "нидерландец", "Hij is een Nederlander.", "Он нидерландец.", "netherlands", "A0"),
        w("het Nederlands", "нидерландский язык", "Ik leer Nederlands.", "Я учу нидерландский.", "netherlands", "A0"),
        w("de hoofdstad", "столица", "Amsterdam is de hoofdstad.", "Амстердам — столица.", "netherlands", "A0"),
        w("de koning", "король", "De koning heet Willem-Alexander.", "Короля зовут Виллем-Александр.", "netherlands", "A1"),
        w("de koningin", "королева", "De koningin heet Máxima.", "Королеву зовут Максима.", "netherlands", "A1"),
        w("de provincie", "провинция", "Nederland heeft twaalf provincies.", "В Нидерландах двенадцать провинций.", "netherlands", "A2"),
        w("de fiets", "велосипед", "Nederlanders rijden graag fiets.", "Нидерландцы любят ездить на велосипеде.", "netherlands", "A0"),
        w("de tulp", "тюльпан", "Tulpen zijn typisch Nederlands.", "Тюльпаны — типично нидерландские.", "netherlands", "A1"),
        w("de molen", "мельница", "De molen is een symbool.", "Мельница — символ Нидерландов.", "netherlands", "A1"),
        w("Koningsdag", "День короля", "Koningsdag is op 27 april.", "День короля — 27 апреля.", "netherlands", "A1"),
        w("Sinterklaas", "Синтерклаас", "Sinterklaas is op 5 december.", "Синтерклаас — 5 декабря.", "netherlands", "A1"),
        w("de polder", "польдер", "Polders liggen onder zeeniveau.", "Польдеры ниже уровня моря.", "netherlands", "A2"),
        w("de dijk", "дамба/плотина", "De dijk beschermt het land.", "Дамба защищает страну.", "netherlands", "A1"),
        w("tolerantie", "толерантность", "Nederland staat bekend om tolerantie.", "Нидерланды известны толерантностью.", "netherlands", "A2"),
        w("gezelligheid", "уют/душевность", "Gezelligheid is typisch Nederlands.", "Уют — типично нидерландское.", "netherlands", "A2"),
        w("de Randstad", "Рандстад (агломерация)", "De Randstad is druk bevolkt.", "Рандстад густонаселён.", "netherlands", "A2"),
        w("de Tweede Kamer", "Вторая палата парламента", "De Tweede Kamer maakt wetten.", "Вторая палата принимает законы.", "netherlands", "A2"),
        w("de premier", "премьер-министр", "De premier leidt de regering.", "Премьер-министр возглавляет правительство.", "netherlands", "A2"),
        w("de grondwet", "конституция", "De Grondwet beschermt rechten.", "Конституция защищает права.", "netherlands", "A2"),
    )

    // ─── ПРИРОДА ──────────────────────────────────────────────
    private fun nature() = listOf(
        w("de zee", "море", "Nederland grenst aan de zee.", "Нидерланды граничат с морем.", "nature", "A0"),
        w("de rivier", "река", "De Rijn is een grote rivier.", "Рейн — большая река.", "nature", "A0"),
        w("het bos", "лес", "We wandelen in het bos.", "Мы гуляем в лесу.", "nature", "A0"),
        w("het park", "парк", "Ik loop in het park.", "Я гуляю в парке.", "nature", "A0"),
        w("de bloem", "цветок", "De bloemen zijn mooi.", "Цветы красивые.", "nature", "A0"),
        w("de boom", "дерево", "De boom is groot.", "Дерево большое.", "nature", "A0"),
        w("het gras", "трава", "Het gras is groen.", "Трава зелёная.", "nature", "A0"),
        w("de zon", "солнце", "De zon schijnt.", "Солнце светит.", "nature", "A0"),
        w("de maan", "луна", "De maan is vol.", "Луна полная.", "nature", "A0"),
        w("de ster", "звезда", "Ik zie veel sterren.", "Я вижу много звёзд.", "nature", "A0"),
        w("het water", "вода", "Mag ik wat water?", "Можно мне воды?", "nature", "A0"),
        w("de lucht", "воздух / небо", "De lucht is blauw.", "Небо голубое.", "nature", "A0"),
        w("het strand", "пляж", "We gaan naar het strand.", "Мы идём на пляж.", "nature", "A0"),
        w("de natuur", "природа", "Ik houd van de natuur.", "Я люблю природу.", "nature", "A0"),
        w("het klimaat", "климат", "Het klimaat in Nederland is nat.", "Климат в Нидерландах влажный.", "nature", "A1"),
        w("de aarde", "земля/Земля", "We moeten de aarde beschermen.", "Мы должны защищать Землю.", "nature", "A1"),
        w("het milieu", "окружающая среда", "Het milieu is belangrijk.", "Окружающая среда важна.", "nature", "A1"),
        w("recyclen", "перерабатывать", "We recyclen ons afval.", "Мы перерабатываем мусор.", "nature", "A1"),
        w("het afval", "мусор/отходы", "Gooi het afval weg.", "Выброси мусор.", "nature", "A1"),
        w("de berg", "гора", "In Nederland zijn geen bergen.", "В Нидерландах нет гор.", "nature", "A0"),
    )

    // ─── СПОРТ ────────────────────────────────────────────────
    private fun sports() = listOf(
        w("sporten", "заниматься спортом", "Ik sport drie keer per week.", "Я занимаюсь спортом три раза в неделю.", "sports", "A1"),
        w("voetbal", "футбол", "Voetbal is populair in Nederland.", "Футбол популярен в Нидерландах.", "sports", "A0"),
        w("zwemmen", "плавать", "Ik ga zwemmen.", "Ik ga zwemmen.", "sports", "A0"),
        w("fietsen", "ездить на велосипеде", "We gaan fietsen.", "Мы едем кататься на велосипеде.", "sports", "A0"),
        w("hardlopen", "бегать", "Ik ga hardlopen in het park.", "Я бегаю в парке.", "sports", "A1"),
        w("het zwembad", "бассейн", "Het zwembad is dichtbij.", "Бассейн рядом.", "sports", "A0"),
        w("de sportschool", "спортзал", "Ik ga naar de sportschool.", "Я иду в спортзал.", "sports", "A1"),
        w("tennis", "теннис", "Ik speel tennis.", "Ik speel tennis.", "sports", "A1"),
        w("basketbal", "баскетбол", "Hij speelt basketbal.", "Он играет в баскетбол.", "sports", "A1"),
        w("hockey", "хоккей/хоккей на траве", "Hockey is populair in Nederland.", "Хоккей популярен в Нидерландах.", "sports", "A1"),
        w("schaatsen", "кататься на коньках", "In de winter schaatsen we.", "Зимой мы катаемся на коньках.", "sports", "A1"),
        w("winnen", "побеждать", "Ons team heeft gewonnen.", "Наша команда победила.", "sports", "A1"),
        w("verliezen", "проигрывать", "We hebben verloren.", "Мы проиграли.", "sports", "A1"),
        w("het team", "команда", "Ik speel in een team.", "Я играю в команде.", "sports", "A0"),
        w("de wedstrijd", "матч/соревнование", "De wedstrijd begint om drie uur.", "Матч начинается в три часа.", "sports", "A1"),
        w("de training", "тренировка", "Ik heb vanavond training.", "У меня сегодня вечером тренировка.", "sports", "A1"),
        w("de coach", "тренер", "De coach is streng.", "Тренер строгий.", "sports", "A1"),
        w("gezond", "здоровый", "Sporten is gezond.", "Спорт полезен для здоровья.", "sports", "A0"),
        w("fit", "в форме/здоровый", "Ik wil fit blijven.", "Я хочу оставаться в форме.", "sports", "A1"),
        w("de club", "клуб", "Ik ben lid van een club.", "Я член клуба.", "sports", "A1"),
    )

    // ─── ОДЕЖДА ───────────────────────────────────────────────
    private fun clothing() = listOf(
        w("de kleren", "одежда", "Ik koop nieuwe kleren.", "Я покупаю новую одежду.", "clothing", "A0"),
        w("het shirt", "рубашка/футболка", "Ik draag een wit shirt.", "Я ношу белую рубашку.", "clothing", "A0"),
        w("de broek", "брюки", "Mijn broek is te klein.", "Мои брюки слишком маленькие.", "clothing", "A0"),
        w("de jurk", "платье", "Ze draagt een mooie jurk.", "Она носит красивое платье.", "clothing", "A0"),
        w("de jas", "пальто/куртка", "Trek je jas aan.", "Надень куртку.", "clothing", "A0"),
        w("de schoenen", "ботинки/туфли", "Mijn schoenen zijn nieuw.", "Мои туфли новые.", "clothing", "A0"),
        w("de sokken", "носки", "Ik draag warme sokken.", "Я ношу тёплые носки.", "clothing", "A0"),
        w("de muts", "шапка", "Doe je muts op.", "Надень шапку.", "clothing", "A0"),
        w("de sjaal", "шарф", "Ik heb een warme sjaal.", "У меня тёплый шарф.", "clothing", "A0"),
        w("de handschoenen", "перчатки", "Ik heb handschoenen nodig.", "Мне нужны перчатки.", "clothing", "A0"),
        w("passen", "примерять/подходить по размеру", "Kan ik dit passen?", "Могу ik это примерить?", "clothing", "A1"),
        w("de maat", "размер", "Welke maat heeft u?", "Какой у вас размер?", "clothing", "A1"),
        w("dragen", "носить/надевать", "Wat draag jij vandaag?", "Что ты сегодня наденешь?", "clothing", "A0"),
        w("de trui", "свитер", "Ik draag een dikke trui.", "Я ношу толстый свитер.", "clothing", "A0"),
        w("de regenjas", "дождевик", "Ik pak mijn regenjas.", "Я беру дождевик.", "clothing", "A1"),
        w("de laarzen", "сапоги", "Mijn laarzen zijn waterdicht.", "Мои сапоги водонепроницаемые.", "clothing", "A1"),
        w("de paraplu", "зонт", "Ik neem een paraplu mee.", "Я беру зонт.", "clothing", "A0"),
        w("het vest", "жилет/кардиган", "Een vest is warm.", "Кардиган тёплый.", "clothing", "A1"),
        w("de riem", "ремень", "Ik heb een riem nodig.", "Мне нужен ремень.", "clothing", "A1"),
        w("de tas", "сумка", "Mijn tas is zwaar.", "Моя сумка тяжёлая.", "clothing", "A0"),
    )

    // ─── ТЕХНОЛОГИИ ───────────────────────────────────────────
    private fun technology() = listOf(
        w("de computer", "компьютер", "Ik werk op de computer.", "Я работаю за компьютером.", "technology", "A0"),
        w("de telefoon", "телефон", "Mijn telefoon is kapot.", "Мой телефон сломан.", "technology", "A0"),
        w("het internet", "интернет", "Ik gebruik het internet.", "Я пользуюсь интернетом.", "technology", "A0"),
        w("de website", "сайт", "Ga naar onze website.", "Зайдите на наш сайт.", "technology", "A0"),
        w("het wachtwoord", "пароль", "Mijn wachtwoord is vergeten.", "Я забыл пароль.", "technology", "A1"),
        w("de app", "приложение", "Download de app.", "Скачай приложение.", "technology", "A0"),
        w("sturen", "отправлять", "Ik stuur een berichtje.", "Я отправляю сообщение.", "technology", "A0"),
        w("het bericht", "сообщение", "Ik heb een nieuw bericht.", "У меня новое сообщение.", "technology", "A0"),
        w("de e-mail", "электронная почта", "Stuur me een e-mail.", "Пришли мне email.", "technology", "A0"),
        w("opladen", "заряжать", "Mijn telefoon is leeg, ik moet opladen.", "Телефон разряжен, нужно зарядить.", "technology", "A1"),
        w("de batterij", "батарея", "De batterij is leeg.", "Батарея разряжена.", "technology", "A1"),
        w("wifi", "вай-фай", "Is er wifi hier?", "Здесь есть вай-фай?", "technology", "A0"),
        w("zoeken", "искать (в интернете)", "Ik zoek het op internet.", "Я ищу это в интернете.", "technology", "A0"),
        w("downloaden", "скачивать", "Ik download het bestand.", "Я скачиваю файл.", "technology", "A1"),
        w("de printer", "принтер", "De printer werkt niet.", "Принтер не работает.", "technology", "A1"),
        w("printen", "печатать (на принтере)", "Ik moet dit printen.", "Мне нужно это распечатать.", "technology", "A1"),
        w("het scherm", "экран", "Het scherm is gebroken.", "Экран разбит.", "technology", "A1"),
        w("de camera", "камера", "Ik maak een foto.", "Я делаю фото.", "technology", "A0"),
        w("de foto", "фото", "Ik stuur een foto.", "Я отправляю фото.", "technology", "A0"),
        w("social media", "социальные сети", "Ik gebruik social media.", "Я пользуюсь соцсетями.", "technology", "A1"),
    )

    // ─── ПРЕДЛОГИ ─────────────────────────────────────────────
    private fun prepositions() = listOf(
        w("in", "в (внутри)", "Ik woon in Nederland.", "Я живу в Нидерландах.", "prepositions", "A0"),
        w("op", "на (поверхности)", "Het boek ligt op tafel.", "Книга лежит на столе.", "prepositions", "A0"),
        w("aan", "у / на (прикреплён)", "Het schilderij hangt aan de muur.", "Картина висит на стене.", "prepositions", "A0"),
        w("voor", "перед / для", "Ik doe dit voor jou.", "Я делаю это для тебя.", "prepositions", "A0"),
        w("achter", "за / позади", "De auto staat achter het huis.", "Машина стоит за домом.", "prepositions", "A0"),
        w("naast", "рядом с", "De bank is naast de supermarkt.", "Банк рядом с супермаркетом.", "prepositions", "A0"),
        w("tussen", "между", "Het café is tussen twee winkels.", "Кафе между двумя магазинами.", "prepositions", "A0"),
        w("onder", "под", "De kat zit onder de stoel.", "Кот сидит под стулом.", "prepositions", "A0"),
        w("boven", "над", "De lamp hangt boven de tafel.", "Лампа висит над столом.", "prepositions", "A0"),
        w("bij", "у / около", "Ik ben bij de dokter.", "Я у врача.", "prepositions", "A0"),
        w("naar", "к / в (направление)", "Ik ga naar huis.", "Я иду домой.", "prepositions", "A0"),
        w("van", "от / из / принадлежащий", "Dit is de tas van mijn moeder.", "Это сумка моей матери.", "prepositions", "A0"),
        w("met", "с / вместе с", "Ik ga met de bus.", "Я еду на автобусе.", "prepositions", "A0"),
        w("zonder", "без", "Koffie zonder suiker.", "Кофе без сахара.", "prepositions", "A0"),
        w("door", "через / по причине", "Ik loop door het park.", "Я иду через парк.", "prepositions", "A1"),
        w("over", "через / о (теме)", "We praten over het werk.", "Мы говорим о работе.", "prepositions", "A1"),
        w("uit", "из / из (происхождение)", "Ik kom uit Rusland.", "Я из России.", "prepositions", "A0"),
        w("tot", "до (времени/места)", "De winkel is open tot zes uur.", "Магазин открыт до шести.", "prepositions", "A0"),
        w("om", "в (время) / вокруг", "De les begint om negen uur.", "Урок начинается в девять.", "prepositions", "A0"),
        w("vanaf", "начиная с", "Vanaf maandag werk ik.", "С понедельника я работаю.", "prepositions", "A1"),
    )

    // ─── СОЮЗЫ И СВЯЗКИ ───────────────────────────────────────
    private fun conjunctions() = listOf(
        w("en", "и", "Ik drink koffie en thee.", "Я пью кофе и чай.", "conjunctions", "A0"),
        w("maar", "но", "Ik wil, maar ik kan niet.", "Я хочу, но не могу.", "conjunctions", "A0"),
        w("of", "или", "Koffie of thee?", "Кофе или чай?", "conjunctions", "A0"),
        w("want", "потому что (разг.)", "Ik ben moe, want ik heb gewerkt.", "Я устал, потому что работал.", "conjunctions", "A1"),
        w("omdat", "потому что", "Ik leer Nederlands omdat ik hier woon.", "Я учу нидерландский, потому что живу здесь.", "conjunctions", "A1"),
        w("dat", "что (союз)", "Ik denk dat het goed is.", "Я думаю, что это хорошо.", "conjunctions", "A1"),
        w("als", "если / когда", "Als het regent, blijf ik thuis.", "Если дождь, я остаюсь дома.", "conjunctions", "A1"),
        w("toen", "когда (прошлое)", "Toen ik kind was.", "Когда я был ребёнком.", "conjunctions", "A1"),
        w("terwijl", "пока / в то время как", "Terwijl ik werk, luister ik muziek.", "Пока я работаю, я слушаю музыку.", "conjunctions", "A2"),
        w("dus", "значит / поэтому", "Ik ben ziek, dus ik blijf thuis.", "Я болен, поэтому остаюсь дома.", "conjunctions", "A1"),
        w("toch", "всё же / ведь", "Het is toch niet zo moeilijk.", "Это всё же не так сложно.", "conjunctions", "A2"),
        w("ook", "тоже / также", "Ik werk ook.", "Я тоже работаю.", "conjunctions", "A0"),
        w("niet", "не (отрицание)", "Ik begrijp het niet.", "Я не понимаю.", "conjunctions", "A0"),
        w("geen", "никакой / нет (с существ.)", "Ik heb geen auto.", "У меня нет машины.", "conjunctions", "A0"),
        w("al", "уже", "Ik woon hier al vijf jaar.", "Я живу здесь уже пять лет.", "conjunctions", "A1"),
        w("nog", "ещё / ещё не", "Ik ben nog niet klaar.", "Я ещё не готов.", "conjunctions", "A1"),
        w("heel", "очень / целый", "Het is heel moeilijk.", "Это очень сложно.", "conjunctions", "A0"),
        w("erg", "очень / сильно", "Ik ben erg moe.", "Я очень устал.", "conjunctions", "A0"),
    )

    // ─── ДОПОЛНИТЕЛЬНЫЕ ГЛАГОЛЫ ───────────────────────────────
    private fun moreVerbs() = listOf(
        w("beginnen", "начинать", "De les begint om negen uur.", "Урок начинается в девять.", "verbs", "A1"),
        w("eindigen", "заканчивать", "De les eindigt om twaalf uur.", "Урок заканчивается в двенадцать.", "verbs", "A1"),
        w("uitleggen", "объяснять", "Kunt u dat uitleggen?", "Можете объяснить?", "verbs", "A1"),
        w("begrijpen", "понимать", "Ik begrijp het.", "Я понимаю.", "verbs", "A1"),
        w("herhalen", "повторять", "Kunt u dat herhalen?", "Можете повторить?", "verbs", "A1"),
        w("leren", "учиться / учить", "Ik leer Nederlands.", "Я учу нидерландский.", "verbs", "A0"),
        w("oefenen", "практиковаться", "Ik oefen elke dag.", "Я практикуюсь каждый день.", "verbs", "A1"),
        w("onthouden", "запоминать", "Ik kan dit niet onthouden.", "Я не могу это запомнить.", "verbs", "A1"),
        w("schrijven", "писать", "Ik schrijf een brief.", "Ik schrijf een brief.", "verbs", "A0"),
        w("tekenen", "рисовать / подписывать", "Het kind tekent een huis.", "Ребёнок рисует дом.", "verbs", "A1"),
        w("rekenen", "считать/вычислять", "Ik kan goed rekenen.", "Я хорошо считаю.", "verbs", "A1"),
        w("luisteren", "слушать", "Luister goed naar mij.", "Слушайте меня внимательно.", "verbs", "A0"),
        w("praten", "разговаривать", "We praten veel.", "Мы много разговариваем.", "verbs", "A0"),
        w("antwoorden", "отвечать", "Antwoord op de vraag.", "Ответь на вопрос.", "verbs", "A1"),
        w("vragen", "спрашивать", "Ik vraag om hulp.", "Я прошу о помощи.", "verbs", "A0"),
        w("rijden", "ехать/водить", "Ik rijd naar het werk.", "Я еду на работу.", "verbs", "A0"),
        w("lopen", "идти пешком", "Ik loop naar school.", "Ik loop naar school.", "verbs", "A0"),
        w("rennen", "бежать", "Het kind rent.", "Ребёнок бежит.", "verbs", "A1"),
        w("zwemmen", "плавать", "Ik zwem graag.", "Я люблю плавать.", "verbs", "A0"),
        w("slapen", "спать", "Ik slaap acht uur.", "Я сплю восемь часов.", "verbs", "A0"),
        w("opstaan", "вставать", "Ik sta om zeven uur op.", "Я встаю в семь часов.", "verbs", "A1"),
        w("eten", "есть/кушать", "Ik eet 's middags.", "Я ем в обед.", "verbs", "A0"),
        w("drinken", "пить", "Ik drink elke dag water.", "Я пью воду каждый день.", "verbs", "A0"),
        w("koken", "готовить", "Ik kook elke avond.", "Я готовлю каждый вечер.", "verbs", "A0"),
        w("schoonmaken", "убирать/чистить", "Ik maak het huis schoon.", "Я убираю дом.", "verbs", "A1"),
        w("wassen", "стирать/мыть", "Ik was mijn kleren.", "Я стираю одежду.", "verbs", "A1"),
        w("bouwen", "строить", "Ze bouwen een nieuwe woning.", "Они строят новое жильё.", "verbs", "A1"),
        w("repareren", "ремонтировать", "Ik repareer de fiets.", "Я ремонтирую велосипед.", "verbs", "A1"),
        w("vergeten", "забывать", "Ik vergeet altijd mijn sleutels.", "Я всегда забываю ключи.", "verbs", "A1"),
        w("herinneren", "вспоминать", "Ik herinner me jou.", "Я вспоминаю тебя.", "verbs", "A1"),
    )

    // ─── ДОПОЛНИТЕЛЬНЫЕ ПРИЛАГАТЕЛЬНЫЕ ───────────────────────
    private fun moreAdjectives() = listOf(
        w("blij", "рад/счастлив", "Ik ben blij met jou.", "Я рад тебе.", "adjectives", "A0"),
        w("boos", "злой/сердитый", "Ik ben boos.", "Ik ben boos.", "adjectives", "A0"),
        w("bang", "испуганный/боязливый", "Ik ben bang voor honden.", "Я боюсь собак.", "adjectives", "A0"),
        w("moe", "усталый", "Ik ben heel moe.", "Я очень устал.", "adjectives", "A0"),
        w("ziek", "больной", "Mijn kind is ziek.", "Мой ребёнок болен.", "adjectives", "A0"),
        w("gezond", "здоровый", "Eet gezond!", "Питайся правильно!", "adjectives", "A0"),
        w("lekker", "вкусный / хорошо себя чувствующий", "Dit is lekker.", "Это вкусно.", "adjectives", "A0"),
        w("vers", "свежий", "Ik koop vers brood.", "Я покупаю свежий хлеб.", "adjectives", "A1"),
        w("warm", "тёплый", "Het is warm vandaag.", "Сегодня тепло.", "adjectives", "A0"),
        w("koud", "холодный", "Mijn handen zijn koud.", "Мои руки холодные.", "adjectives", "A0"),
        w("vol", "полный", "De trein is vol.", "Поезд переполнен.", "adjectives", "A0"),
        w("leeg", "пустой", "Het glas is leeg.", "Стакан пуст.", "adjectives", "A0"),
        w("schoon", "чистый", "Het huis is schoon.", "Дом чистый.", "adjectives", "A0"),
        w("vuil", "грязный", "Mijn handen zijn vuil.", "Мои руки грязные.", "adjectives", "A0"),
        w("luid", "громкий", "De muziek is te luid.", "Музыка слишком громкая.", "adjectives", "A1"),
        w("stil", "тихий", "Het is stil hier.", "Здесь тихо.", "adjectives", "A1"),
        w("zwaar", "тяжёлый / трудный", "De tas is zwaar.", "Сумка тяжёлая.", "adjectives", "A1"),
        w("licht", "лёгкий / светлый", "Het is een licht pakket.", "Это лёгкий пакет.", "adjectives", "A1"),
        w("mooi", "красивый", "Wat een mooie dag!", "Какой красивый день!", "adjectives", "A0"),
        w("lelijk", "некрасивый/уродливый", "Het is een lelijk gebouw.", "Это некрасивое здание.", "adjectives", "A1"),
        w("jong", "молодой", "Hij is nog jong.", "Он ещё молодой.", "adjectives", "A0"),
        w("rijk", "богатый", "Hij is heel rijk.", "Он очень богатый.", "adjectives", "A1"),
        w("arm", "бедный", "Niet iedereen is rijk.", "Не все богаты.", "adjectives", "A1"),
        w("zeker", "уверенный / конечно", "Ik ben zeker.", "Ik ben zeker.", "adjectives", "A1"),
        w("mogelijk", "возможный", "Is dat mogelijk?", "Это возможно?", "adjectives", "A1"),
    )

    // ─── ПРОФЕССИИ ────────────────────────────────────────────
    private fun professions() = listOf(
        w("de dokter", "врач", "Ik ga naar de dokter.", "Я иду к врачу.", "professions", "A0"),
        w("de tandarts", "стоматолог", "Ik heb een afspraak bij de tandarts.", "У меня запись к стоматологу.", "professions", "A0"),
        w("de verpleegkundige", "медсестра/медбрат", "De verpleegkundige helpt mij.", "Медсестра помогает мне.", "professions", "A1"),
        w("de leraar / lerares", "учитель", "De leraar legt het uit.", "Учитель объясняет.", "professions", "A0"),
        w("de politieagent", "полицейский", "De politieagent helpt mij.", "Полицейский мне помогает.", "professions", "A0"),
        w("de brandweerman", "пожарный", "De brandweerman blust het vuur.", "Пожарный тушит огонь.", "professions", "A1"),
        w("de bestuurder", "водитель", "De bestuurder rijdt voorzichtig.", "Водитель едет осторожно.", "professions", "A1"),
        w("de chauffeur", "шофёр", "De chauffeur wacht op ons.", "Шофёр нас ждёт.", "professions", "A1"),
        w("de kok", "повар", "De kok maakt lekker eten.", "Повар готовит вкусную еду.", "professions", "A1"),
        w("de electricien", "электрик", "Ik ben electricien.", "Я электрик.", "professions", "A1"),
        w("de loodgieter", "сантехник", "De loodgieter repareert de kraan.", "Сантехник ремонтирует кран.", "professions", "A1"),
        w("de bouwvakker", "строитель", "De bouwvakker werkt op de bouw.", "Строитель работает на стройке.", "professions", "A1"),
        w("de kassamedewerker", "кассир", "De kassa is bezet.", "Касса занята.", "professions", "A1"),
        w("de accountant", "бухгалтер", "De accountant doet de boekhouding.", "Бухгалтер ведёт учёт.", "professions", "A2"),
        w("de advocaat", "адвокат", "Ik heb een advocaat nodig.", "Мне нужен адвокат.", "professions", "A2"),
        w("de ingenieur", "инженер", "Hij is ingenieur.", "Он инженер.", "professions", "A1"),
        w("de programmeur", "программист", "Zij is programmeur.", "Она программист.", "professions", "A1"),
        w("de tuinman", "садовник", "De tuinman snijdt de heggen.", "Садовник стрижёт кусты.", "professions", "A1"),
        w("de schoonmaker", "уборщик", "De schoonmaker werkt 's nachts.", "Уборщик работает ночью.", "professions", "A1"),
        w("de werknemer", "сотрудник", "Hij is een goede werknemer.", "Он хороший сотрудник.", "professions", "A1"),
        w("de werkgever", "работодатель", "Mijn werkgever is aardig.", "Мой работодатель добрый.", "professions", "A1"),
        w("de zelfstandige", "самозанятый/ИП", "Ik ben zelfstandige.", "Я самозанятый.", "professions", "A2"),
        w("de vrijwilliger", "волонтёр", "Ik werk als vrijwilliger.", "Я работаю волонтёром.", "professions", "A2"),
        w("de maatschappelijk werker", "социальный работник", "De maatschappelijk werker helpt.", "Социальный работник помогает.", "professions", "A2"),
        w("de tolk", "переводчик/устный", "De tolk vertaalt voor mij.", "Переводчик переводит для меня.", "professions", "A1"),
    )

    // ─── ОБРАЗОВАНИЕ ──────────────────────────────────────────
    private fun education() = listOf(
        w("de school", "школа", "Mijn kind gaat naar school.", "Мой ребёнок ходит в школу.", "education", "A0"),
        w("de basisschool", "начальная школа", "De basisschool duurt acht jaar.", "Начальная школа длится восемь лет.", "education", "A1"),
        w("de middelbare school", "средняя школа", "Hij gaat naar de middelbare school.", "Он ходит в среднюю школу.", "education", "A1"),
        w("de universiteit", "университет", "Zij studeert aan de universiteit.", "Она учится в университете.", "education", "A1"),
        w("de opleiding", "образование/обучение", "Ik volg een opleiding.", "Я прохожу обучение.", "education", "A1"),
        w("de cursus", "курс", "Ik doe een taalcursus.", "Я прохожу языковой курс.", "education", "A1"),
        w("het examen", "экзамен", "Ik doe examen morgen.", "Завтра я сдаю экзамен.", "education", "A1"),
        w("slagen", "сдать (экзамен)", "Ik ben geslaagd!", "Я сдал(а)!", "education", "A1"),
        w("zakken", "провалить (экзамен)", "Hij is gezakt.", "Он провалил экзамен.", "education", "A1"),
        w("het diploma", "диплом", "Ik heb mijn diploma gehaald.", "Я получил диплом.", "education", "A1"),
        w("het certificaat", "сертификат", "Ik heb een certificaat.", "У меня есть сертификат.", "education", "A1"),
        w("de les", "урок", "De les begint om negen uur.", "Урок начинается в девять.", "education", "A0"),
        w("het huiswerk", "домашнее задание", "Ik maak mijn huiswerk.", "Я делаю домашнее задание.", "education", "A0"),
        w("de student", "студент", "Ik ben student.", "Я студент.", "education", "A0"),
        w("studeren", "учиться/изучать", "Ik studeer Nederlands.", "Ik studeer Nederlands.", "education", "A0"),
        w("de bibliotheek", "библиотека", "Ik ga naar de bibliotheek.", "Я иду в библиотеку.", "education", "A0"),
        w("het boek", "книга", "Ik lees een boek.", "Я читаю книгу.", "education", "A0"),
        w("de pen", "ручка", "Ik heb een pen nodig.", "Мне нужна ручка.", "education", "A0"),
        w("het schrift", "тетрадь", "Schrijf in je schrift.", "Пиши в тетрадь.", "education", "A0"),
        w("de inburgering", "интеграционная программа", "Ik volg de inburgering.", "Я прохожу программу интеграции.", "education", "A2"),
    )

    // ─── ДЕМОКРАТИЯ И ОБЩЕСТВО ────────────────────────────────
    private fun democracy() = listOf(
        w("de democratie", "демократия", "Nederland is een democratie.", "Нидерланды — демократия.", "democracy", "A2"),
        w("de rechtsstaat", "правовое государство", "Nederland is een rechtsstaat.", "Нидерланды — правовое государство.", "democracy", "A2"),
        w("de grondwet", "конституция", "De Grondwet is de basis.", "Конституция — основа.", "democracy", "A2"),
        w("de partij", "партия", "Er zijn veel politieke partijen.", "Есть много политических партий.", "democracy", "A2"),
        w("de verkiezing", "выборы", "Eens in de vier jaar zijn er verkiezingen.", "Раз в четыре года проходят выборы.", "democracy", "A2"),
        w("het parlement", "парламент", "Het parlement maakt de wetten.", "Парламент принимает законы.", "democracy", "A2"),
        w("de minister", "министр", "De minister spreekt op tv.", "Министр выступает по телевидению.", "democracy", "A2"),
        w("de premier", "премьер-министр", "De premier leidt de vergadering.", "Премьер-министр ведёт заседание.", "democracy", "A2"),
        w("de burgemeester", "мэр/бургомистр", "De burgemeester van Amsterdam.", "Мэр Амстердама.", "democracy", "A2"),
        w("de politiek", "политика", "Ik volg de politiek.", "Я слежу за политикой.", "democracy", "A2"),
        w("de vrijheid van meningsuiting", "свобода слова", "Vrijheid van meningsuiting is een recht.", "Свобода слова — это право.", "democracy", "A2"),
        w("de gelijkheid", "равенство", "Gelijkheid voor de wet.", "Равенство перед законом.", "democracy", "A2"),
        w("de mensenrechten", "права человека", "Mensenrechten zijn universeel.", "Права человека универсальны.", "democracy", "A2"),
        w("tolerantie", "толерантность", "Tolerantie is een Nederlandse waarde.", "Толерантность — нидерландская ценность.", "democracy", "A2"),
        w("de solidariteit", "солидарность", "Solidariteit is belangrijk.", "Солидарность важна.", "democracy", "A2"),
        w("de belasting", "налог", "Belasting financiert de zorg.", "Налоги финансируют здравоохранение.", "democracy", "A2"),
        w("de sociale zekerheid", "социальное обеспечение", "Nederland heeft goede sociale zekerheid.", "В Нидерландах хорошее соцобеспечение.", "democracy", "A2"),
        w("de overheid", "правительство/власти", "De overheid helpt burgers.", "Власти помогают гражданам.", "democracy", "A2"),
        w("de burger", "гражданин", "Elke burger heeft rechten.", "У каждого гражданина есть права.", "democracy", "A1"),
        w("de samenleving", "общество", "We leven samen in de samenleving.", "Мы живём вместе в обществе.", "democracy", "A2"),
    )

    // ─── ЕДА И НАПИТКИ (ДОПОЛНИТЕЛЬНО) ───────────────────────
    private fun drinkFood() = listOf(
        w("het ontbijt", "завтрак", "Ik eet ontbijt om acht uur.", "Я завтракаю в восемь.", "food", "A0"),
        w("de lunch", "обед (лёгкий)", "Ik eet een boterham bij de lunch.", "На обед я ем бутерброд.", "food", "A0"),
        w("het avondeten", "ужин", "We eten om zes uur avondeten.", "Мы ужинаем в шесть.", "food", "A0"),
        w("de boterham", "бутерброд", "Een boterham met kaas.", "Бутерброд с сыром.", "food", "A0"),
        w("het brood", "хлеб", "Ik koop vers brood.", "Я покупаю свежий хлеб.", "food", "A0"),
        w("de kaas", "сыр", "Nederland is bekend om kaas.", "Нидерланды известны сыром.", "food", "A0"),
        w("de melk", "молоко", "Ik drink elke dag melk.", "Я пью молоко каждый день.", "food", "A0"),
        w("het ei", "яйцо", "Een ei per dag is gezond.", "Одно яйцо в день полезно.", "food", "A0"),
        w("de appel", "яблоко", "Een appel per dag.", "Одно яблоко в день.", "food", "A0"),
        w("de aardappel", "картофель", "We eten veel aardappelen.", "Мы много едим картофель.", "food", "A0"),
        w("de groente", "овощи", "Groente is gezond.", "Овощи полезны.", "food", "A0"),
        w("het fruit", "фрукты", "Eet elke dag fruit.", "Ешь фрукты каждый день.", "food", "A0"),
        w("het vlees", "мясо", "Ik eet weinig vlees.", "Я мало ем мяса.", "food", "A1"),
        w("de vis", "рыба", "Ik eet graag vis.", "Я люблю рыбу.", "food", "A0"),
        w("de soep", "суп", "Ik maak groentesoep.", "Я готовлю овощной суп.", "food", "A0"),
        w("het bier", "пиво", "Een glaasje bier.", "Стакан пива.", "food", "A1"),
        w("de wijn", "вино", "Een glas rode wijn.", "Стакан красного вина.", "food", "A1"),
        w("het sap", "сок", "Ik drink sinaasappelsap.", "Я пью апельсиновый сок.", "food", "A0"),
        w("de suiker", "сахар", "Zonder suiker, alsjeblieft.", "Без сахара, пожалуйста.", "food", "A0"),
        w("het zout", "соль", "Doe er zout op.", "Посыпь солью.", "food", "A0"),
    )

    // ─── НАПРАВЛЕНИЯ И ОРИЕНТАЦИЯ ─────────────────────────────
    private fun directions() = listOf(
        w("links", "налево", "Sla links af.", "Поверни налево.", "directions", "A0"),
        w("rechts", "направо", "Sla rechts af.", "Поверни направо.", "directions", "A0"),
        w("rechtdoor", "прямо", "Ga rechtdoor.", "Иди прямо.", "directions", "A0"),
        w("de hoek", "угол/поворот", "Op de hoek van de straat.", "На углу улицы.", "directions", "A0"),
        w("de straat", "улица", "Welke straat is dit?", "Что это за улица?", "directions", "A0"),
        w("de weg", "дорога/путь", "Kunt u mij de weg wijzen?", "Можете показать мне дорогу?", "directions", "A0"),
        w("het kruispunt", "перекрёсток", "Stop bij het kruispunt.", "Остановись на перекрёстке.", "directions", "A1"),
        w("de rotonde", "круговое движение", "Neem de rotonde.", "Заезжай на кольцевую.", "directions", "A1"),
        w("het stoplicht", "светофор", "Stop bij het rode stoplicht.", "Стой на красном светофоре.", "directions", "A1"),
        w("de brug", "мост", "Rij over de brug.", "Езжай через мост.", "directions", "A0"),
        w("het plein", "площадь", "We ontmoeten op het plein.", "Мы встречаемся на площади.", "directions", "A0"),
        w("noord", "север", "Het noorden van Nederland.", "Север Нидерландов.", "directions", "A1"),
        w("zuid", "юг", "In het zuiden is het warmer.", "На юге теплее.", "directions", "A1"),
        w("oost", "восток", "Het oosten van het land.", "Восток страны.", "directions", "A1"),
        w("west", "запад", "Amsterdam ligt in het westen.", "Амстердам на западе.", "directions", "A1"),
        w("hier", "здесь", "Kom hier.", "Иди сюда.", "directions", "A0"),
        w("daar", "там", "De winkel is daar.", "Магазин там.", "directions", "A0"),
        w("ver weg", "далеко", "Het is ver weg.", "Это далеко.", "directions", "A0"),
        w("vlakbij", "совсем рядом", "Het is vlakbij.", "Это совсем рядом.", "directions", "A0"),
        w("in de buurt", "поблизости", "Is er een apotheek in de buurt?", "Есть ли аптека поблизости?", "directions", "A1"),
    )

    // ─── ЖИВОТНЫЕ ─────────────────────────────────────────────
    private fun animals() = listOf(
        w("de hond", "собака", "Ik heb een hond.", "У меня есть собака.", "animals", "A0"),
        w("de kat", "кошка", "De kat slaapt.", "Кошка спит.", "animals", "A0"),
        w("de vogel", "птица", "De vogel zingt.", "Птица поёт.", "animals", "A0"),
        w("het paard", "лошадь", "Ik rijd graag paardrijden.", "Я люблю кататься верхом.", "animals", "A0"),
        w("de koe", "корова", "De koe geeft melk.", "Корова даёт молоко.", "animals", "A0"),
        w("het varken", "свинья", "Varkens leven op de boerderij.", "Свиньи живут на ферме.", "animals", "A1"),
        w("de kip", "курица", "We hebben kippen.", "У нас есть куры.", "animals", "A0"),
        w("de vis", "рыба", "De vis zwemt.", "Рыба плавает.", "animals", "A0"),
        w("het konijn", "кролик", "Mijn kind heeft een konijn.", "У моего ребёнка есть кролик.", "animals", "A1"),
        w("de muis", "мышь", "Er is een muis in huis.", "В доме мышь.", "animals", "A1"),
        w("de beer", "медведь", "Een beer leeft in het bos.", "Медведь живёт в лесу.", "animals", "A1"),
        w("de leeuw", "лев", "De leeuw is de koning.", "Лев — царь зверей.", "animals", "A1"),
        w("de olifant", "слон", "Een olifant is groot.", "Слон большой.", "animals", "A1"),
        w("de aap", "обезьяна", "Apen leven in de jungle.", "Обезьяны живут в джунглях.", "animals", "A1"),
        w("het huisdier", "домашнее животное", "Heb jij een huisdier?", "У тебя есть домашнее животное?", "animals", "A0"),
        w("de boerderij", "ферма", "We bezoeken de boerderij.", "Мы посещаем ферму.", "animals", "A1"),
        w("wild", "дикий", "Een wild dier.", "Дикое животное.", "animals", "A1"),
        w("tam", "ручной/домашний", "De kat is tam.", "Кошка ручная.", "animals", "A1"),
        w("het dierenasiel", "приют для животных", "Ik haal een hond uit het asiel.", "Я беру собаку из приюта.", "animals", "A1"),
        w("de dierentuin", "зоопарк", "We gaan naar de dierentuin.", "Мы идём в зоопарк.", "animals", "A0"),
    )

    // ─── ЧАСТИ ТЕЛА (РАСШИРЕННО) ──────────────────────────────
    private fun bodyParts() = listOf(
        w("het hoofd", "голова", "Mijn hoofd doet pijn.", "У меня болит голова.", "body", "A0"),
        w("het haar", "волосы", "Zij heeft lang haar.", "У неё длинные волосы.", "body", "A0"),
        w("het oog", "глаз", "Mijn ogen zijn blauw.", "Мои глаза голубые.", "body", "A0"),
        w("het oor", "ухо", "Ik hoor slecht uit mijn oor.", "Я плохо слышу этим ухом.", "body", "A0"),
        w("de neus", "нос", "Mijn neus loopt.", "У меня течёт нос.", "body", "A0"),
        w("de mond", "рот", "Open je mond.", "Открой рот.", "body", "A0"),
        w("de tand", "зуб", "Mijn tand doet pijn.", "У меня болит зуб.", "body", "A0"),
        w("de keel", "горло", "Ik heb keelpijn.", "У меня болит горло.", "body", "A0"),
        w("de schouder", "плечо", "Mijn schouder doet pijn.", "У меня болит плечо.", "body", "A1"),
        w("de arm", "рука (от плеча)", "Ik heb mijn arm gebroken.", "Я сломал руку.", "body", "A0"),
        w("de hand", "рука (кисть)", "Geef me een hand.", "Дай мне руку.", "body", "A0"),
        w("de vinger", "палец", "Ik heb mijn vinger gesneden.", "Я порезал палец.", "body", "A0"),
        w("de borst", "грудь", "Ik heb pijn op de borst.", "У меня боль в груди.", "body", "A1"),
        w("de rug", "спина", "Mijn rug doet pijn.", "У меня болит спина.", "body", "A0"),
        w("de buik", "живот", "Ik heb buikpijn.", "У меня болит живот.", "body", "A0"),
        w("het been", "нога (от бедра)", "Mijn been is gebroken.", "Моя нога сломана.", "body", "A0"),
        w("de knie", "колено", "Mijn knie doet pijn.", "У меня болит колено.", "body", "A1"),
        w("de voet", "стопа/нога (ступня)", "Mijn voet doet pijn.", "У меня болит нога.", "body", "A0"),
        w("het hart", "сердце", "Mijn hart klopt snel.", "Моё сердце бьётся быстро.", "body", "A1"),
        w("de longen", "лёгкие", "Roken is slecht voor je longen.", "Курение вредно для лёгких.", "body", "A1"),
        w("de bloeddruk", "кровяное давление", "Mijn bloeddruk is hoog.", "У меня высокое давление.", "body", "A2"),
        w("de temperatuur", "температура", "Ik heb koorts.", "У меня температура.", "body", "A1"),
        w("de koorts", "жар/лихорадка", "Ik heb 38 graden koorts.", "У меня температура 38.", "body", "A1"),
        w("de allergie", "аллергия", "Ik heb een allergie voor katten.", "У меня аллергия на кошек.", "body", "A1"),
        w("het recept", "рецепт (медицинский)", "Ik heb een recept nodig.", "Мне нужен рецепт.", "body", "A1"),
    )

    // ─── ПРЕДМЕТЫ ДОМАШНЕГО ОБИХОДА ───────────────────────────
    private fun householdItems() = listOf(
        w("de tafel", "стол", "Zet het op de tafel.", "Поставь на стол.", "household", "A0"),
        w("de stoel", "стул", "Ga op de stoel zitten.", "Сядь на стул.", "household", "A0"),
        w("het bed", "кровать", "Het bed is comfortabel.", "Кровать удобная.", "household", "A0"),
        w("de kast", "шкаф", "De kleren hangen in de kast.", "Одежда висит в шкафу.", "household", "A0"),
        w("de bank", "диван", "Ik zit op de bank.", "Я сижу на диване.", "household", "A0"),
        w("de lamp", "лампа", "Doe de lamp aan.", "Включи лампу.", "household", "A0"),
        w("het raam", "окно", "Open het raam.", "Открой окно.", "household", "A0"),
        w("de deur", "дверь", "Doe de deur dicht.", "Закрой дверь.", "household", "A0"),
        w("de vloer", "пол", "De vloer is schoon.", "Пол чистый.", "household", "A0"),
        w("het plafond", "потолок", "Het plafond is hoog.", "Потолок высокий.", "household", "A1"),
        w("de muur", "стена", "Hang het aan de muur.", "Повесь на стену.", "household", "A0"),
        w("de koelkast", "холодильник", "De koelkast is leeg.", "Холодильник пустой.", "household", "A0"),
        w("de oven", "духовка", "Verwarm de oven voor.", "Разогрей духовку.", "household", "A1"),
        w("de magnetron", "микроволновка", "Warm het op in de magnetron.", "Разогрей в микроволновке.", "household", "A1"),
        w("de vaatwasser", "посудомоечная машина", "De vaatwasser is vol.", "Посудомоечная машина полная.", "household", "A1"),
        w("de wasmachine", "стиральная машина", "De wasmachine draait.", "Стиральная машина работает.", "household", "A1"),
        w("het bad", "ванна", "Ik neem een bad.", "Я принимаю ванну.", "household", "A0"),
        w("de douche", "душ", "Ik douche elke ochtend.", "Я принимаю душ каждое утро.", "household", "A0"),
        w("de kraan", "кран", "De kraan lekt.", "Кран течёт.", "household", "A1"),
        w("het gordijn", "занавеска/штора", "Doe het gordijn dicht.", "Закрой штору.", "household", "A1"),
        w("de spiegel", "зеркало", "Ik kijk in de spiegel.", "Я смотрю в зеркало.", "household", "A0"),
        w("het tapijt", "ковёр", "Er ligt een tapijt op de vloer.", "На полу лежит ковёр.", "household", "A1"),
        w("de afstandsbediening", "пульт управления", "Geef me de afstandsbediening.", "Дай мне пульт.", "household", "A1"),
        w("de televisie / tv", "телевизор", "Ik kijk televisie.", "Я смотрю телевизор.", "household", "A0"),
        w("de sleutel", "ключ", "Vergeet je sleutel niet.", "Не забудь ключ.", "household", "A0"),
    )

    // ─── ВРЕМЕННЫЕ ВЫРАЖЕНИЯ ──────────────────────────────────
    private fun timeExpressions() = listOf(
        w("altijd", "всегда", "Ik ben altijd op tijd.", "Я всегда прихожу вовремя.", "time", "A0"),
        w("nooit", "никогда", "Ik rook nooit.", "Я никогда не курю.", "time", "A0"),
        w("soms", "иногда", "Soms ga ik fietsen.", "Иногда я езжу на велосипеде.", "time", "A0"),
        w("vaak", "часто", "Ik ga vaak naar de markt.", "Я часто хожу на рынок.", "time", "A0"),
        w("zelden", "редко", "Ik eet zelden vlees.", "Я редко ем мясо.", "time", "A1"),
        w("elke dag", "каждый день", "Ik oefen elke dag.", "Я занимаюсь каждый день.", "time", "A0"),
        w("elke week", "каждую неделю", "Ik bel mijn ouders elke week.", "Я звоню родителям каждую неделю.", "time", "A0"),
        w("per jaar", "в год", "Ik ga één keer per jaar op vakantie.", "Я хожу в отпуск раз в год.", "time", "A1"),
        w("de seconde", "секунда", "Wacht even een seconde.", "Подожди секунду.", "time", "A0"),
        w("de minuut", "минута", "Ik kom over vijf minuten.", "Я приду через пять минут.", "time", "A0"),
        w("het uur", "час", "Ik werk acht uur per dag.", "Я работаю восемь часов в день.", "time", "A0"),
        w("de week", "неделя", "Volgende week heb ik vakantie.", "На следующей неделе у меня отпуск.", "time", "A0"),
        w("de maand", "месяц", "Ik betaal huur per maand.", "Я плачу аренду в месяц.", "time", "A0"),
        w("het jaar", "год", "Volgend jaar ga ik naar Spanje.", "В следующем году я еду в Испанию.", "time", "A0"),
        w("vorig jaar", "в прошлом году", "Vorig jaar ben ik verhuisd.", "В прошлом году я переехал.", "time", "A0"),
        w("volgend jaar", "в следующем году", "Volgend jaar leer ik autorijden.", "В следующем году я учусь водить.", "time", "A0"),
        w("afgelopen week", "на прошлой неделе", "Afgelopen week was ik ziek.", "На прошлой неделе я болел.", "time", "A1"),
        w("over een uur", "через час", "Ik ben er over een uur.", "Я буду там через час.", "time", "A0"),
        w("zo meteen", "сейчас/скоро", "Ik kom zo meteen.", "Я приду сейчас.", "time", "A1"),
        w("op tijd", "вовремя", "De trein is op tijd.", "Поезд прибывает вовремя.", "time", "A0"),
    )

    // ─── СОЦИАЛЬНАЯ ЖИЗНЬ ─────────────────────────────────────
    private fun socialLife() = listOf(
        w("de vriend", "друг", "Hij is mijn beste vriend.", "Он мой лучший друг.", "social", "A0"),
        w("de vriendin", "подруга / девушка", "Zij is mijn vriendin.", "Она моя подруга.", "social", "A0"),
        w("de buur", "сосед", "Mijn buur is heel aardig.", "Мой сосед очень добрый.", "social", "A0"),
        w("de collega", "коллега", "Mijn collega helpt mij.", "Мой коллега помогает мне.", "social", "A0"),
        w("de kennis", "знакомый", "Hij is een kennis van mij.", "Он мой знакомый.", "social", "A1"),
        w("ontmoeten", "встречать/познакомиться", "Ik ontmoet nieuwe mensen.", "Я знакомлюсь с новыми людьми.", "social", "A1"),
        w("uitnodigen", "приглашать", "Ik nodig je uit.", "Я тебя приглашаю.", "social", "A1"),
        w("de uitnodiging", "приглашение", "Dank je voor de uitnodiging.", "Спасибо за приглашение.", "social", "A1"),
        w("het feest", "праздник/вечеринка", "Er is een feest morgen.", "Завтра праздник.", "social", "A0"),
        w("de verjaardag", "день рождения", "Vandaag is mijn verjaardag.", "Сегодня мой день рождения.", "social", "A0"),
        w("gefeliciteerd", "поздравляю", "Gefeliciteerd met je verjaardag!", "Поздравляю с днём рождения!", "social", "A0"),
        w("het cadeau", "подарок", "Ik heb een cadeau voor jou.", "У меня есть подарок для тебя.", "social", "A0"),
        w("afspreken", "договориться/встретиться", "Zullen we afspreken?", "Встретимся?", "social", "A1"),
        w("de hobby", "хобби", "Wat is jouw hobby?", "Какое у тебя хобби?", "social", "A0"),
        w("het weekend", "выходные", "Wat doe je dit weekend?", "Что ты делаешь на выходных?", "social", "A0"),
        w("vakantie", "отпуск/каникулы", "Ik ga op vakantie.", "Я ухожу в отпуск.", "social", "A0"),
        w("reizen", "путешествовать", "Ik reis graag.", "Я люблю путешествовать.", "social", "A1"),
        w("het restaurant", "ресторан", "We gaan uit eten in een restaurant.", "Мы идём в ресторан.", "social", "A0"),
        w("reserveren", "бронировать", "Ik reserveer een tafel.", "Ik reserveer een tafel.", "social", "A1"),
        w("het café", "кафе", "We spreken af in het café.", "Мы встречаемся в кафе.", "social", "A0"),
    )

    // ─── ТИПИЧНЫЕ НИДЕРЛАНДСКИЕ ФРАЗЫ ────────────────────────
    private fun dutchPhrases() = listOf(
        w("Doe maar gewoon", "Просто будь собой / веди себя нормально", "Doe maar gewoon, dan doe je al gek genoeg.", "Просто будь собой — этого уже достаточно.", "phrases", "A2"),
        w("Gezellig!", "Уютно! / Здорово провели время!", "Het was heel gezellig.", "Было очень уютно.", "phrases", "A1"),
        w("Lekker!", "Вкусно! / Хорошо!", "Dat was lekker!", "Это было вкусно!", "phrases", "A0"),
        w("Prima!", "Отлично! / Хорошо!", "Prima, dat is goed.", "Отлично, договорились.", "phrases", "A0"),
        w("Klopt!", "Верно! / Правильно!", "Ja, dat klopt!", "Да, верно!", "phrases", "A0"),
        w("Dat weet ik niet", "Я не знаю", "Dat weet ik echt niet.", "Я правда не знаю.", "phrases", "A0"),
        w("Geen probleem", "Нет проблем", "Geen probleem, ik help je.", "Нет проблем, я тебе помогу.", "phrases", "A0"),
        w("Wat jammer!", "Как жаль!", "Wat jammer dat je niet kan komen.", "Как жаль, что ты не можешь прийти.", "phrases", "A1"),
        w("Ik snap het", "Я понимаю", "Ik snap het nu.", "Теперь я понимаю.", "phrases", "A1"),
        w("Ik snap het niet", "Я не понимаю", "Sorry, ik snap het niet.", "Извините, я не понимаю.", "phrases", "A1"),
        w("Wacht even", "Подожди", "Wacht even, ik kom eraan.", "Подожди, я иду.", "phrases", "A0"),
        w("Tot straks!", "До скорого!", "Tot straks! Doei!", "До скорого! Пока!", "phrases", "A0"),
        w("Doei!", "Пока! (неформально)", "Doei! Tot morgen!", "Пока! До завтра!", "phrases", "A0"),
        w("Hoe oud ben je?", "Сколько тебе лет?", "Hoe oud ben je?", "Сколько тебе лет?", "phrases", "A0"),
        w("Ik ben ... jaar oud", "Мне ... лет", "Ik ben dertig jaar oud.", "Мне тридцать лет.", "phrases", "A0"),
        w("Waar kom je vandaan?", "Откуда ты?", "Waar kom je vandaan?", "Откуда ты?", "phrases", "A0"),
        w("Mag ik ... ?", "Можно мне ... ?", "Mag ik een glas water?", "Можно мне стакан воды?", "phrases", "A0"),
        w("Kunt u mij helpen?", "Вы можете мне помочь?", "Kunt u mij helpen, alsjeblieft?", "Вы можете мне помочь, пожалуйста?", "phrases", "A0"),
        w("Spreekt u Engels?", "Вы говорите по-английски?", "Spreekt u ook Engels?", "Вы также говорите по-английски?", "phrases", "A1"),
        w("Ik ben op zoek naar...", "Я ищу...", "Ik ben op zoek naar de supermarkt.", "Я ищу супермаркет.", "phrases", "A1"),
    )

    // ─── МЕДИА И РАЗВЛЕЧЕНИЯ ──────────────────────────────────
    private fun mediaEntertainment() = listOf(
        w("de film", "фильм", "Ik kijk een film.", "Я смотрю фильм.", "media", "A0"),
        w("het boek", "книга", "Ik lees een spannend boek.", "Я читаю интересную книгу.", "media", "A0"),
        w("de muziek", "музыка", "Ik luister naar muziek.", "Я слушаю музыку.", "media", "A0"),
        w("het nieuws", "новости", "Ik kijk het nieuws.", "Я смотрю новости.", "media", "A0"),
        w("de krant", "газета", "Ik lees de krant.", "Я читаю газету.", "media", "A0"),
        w("het tijdschrift", "журнал", "Ik koop een tijdschrift.", "Я покупаю журнал.", "media", "A1"),
        w("het theater", "театр", "We gaan naar het theater.", "Мы идём в театр.", "media", "A1"),
        w("het concert", "концерт", "Ik ga naar een concert.", "Я иду на концерт.", "media", "A1"),
        w("het museum", "музей", "We bezoeken het museum.", "Мы посещаем музей.", "media", "A0"),
        w("de bioscoop", "кинотеатр", "Zullen we naar de bioscoop gaan?", "Пойдём в кино?", "media", "A0"),
        w("de radio", "радио", "Ik luister naar de radio.", "Я слушаю радио.", "media", "A0"),
        w("de podcast", "подкаст", "Ik luister naar een podcast.", "Я слушаю подкаст.", "media", "A1"),
        w("het spelletje", "игра", "We spelen een spelletje.", "Мы играем в игру.", "media", "A0"),
        w("de kaart", "карта / карточка", "Ik heb een kaart nodig.", "Мне нужна карта.", "media", "A0"),
        w("fotograferen", "фотографировать", "Ik fotografeer de stad.", "Ik fotografeer de stad.", "media", "A1"),
        w("tekenen", "рисовать", "Ik teken graag.", "Я люблю рисовать.", "media", "A1"),
        w("zingen", "петь", "Ik zing in een koor.", "Я пою в хоре.", "media", "A1"),
        w("dansen", "танцевать", "We dansen op het feest.", "Мы танцуем на вечеринке.", "media", "A1"),
        w("koken", "готовить", "Koken is mijn hobby.", "Готовка — моё хобби.", "media", "A0"),
        w("lezen", "читать", "Ik lees elke avond.", "Я читаю каждый вечер.", "media", "A0"),
    )

    // ─── ГРАММАТИЧЕСКИЕ СЛОВА ────────────────────────────────
    private fun grammarWords() = listOf(
        w("de", "определённый артикль (ж/м)", "De man loopt.", "Мужчина идёт.", "grammar", "A0"),
        w("het", "определённый артикль (ср)", "Het kind speelt.", "Ребёнок играет.", "grammar", "A0"),
        w("een", "неопределённый артикль", "Ik heb een hond.", "У меня есть собака.", "grammar", "A0"),
        w("ik", "я", "Ik woon hier.", "Я живу здесь.", "grammar", "A0"),
        w("jij / je", "ты", "Jij spreekt goed Nederlands.", "Ты хорошо говоришь по-нидерландски.", "grammar", "A0"),
        w("hij", "он", "Hij werkt als dokter.", "Он работает врачом.", "grammar", "A0"),
        w("zij / ze", "она / они", "Zij is mijn zus.", "Она моя сестра.", "grammar", "A0"),
        w("wij / we", "мы", "We wonen in Rotterdam.", "Мы живём в Роттердаме.", "grammar", "A0"),
        w("jullie", "вы (неформально)", "Wat doen jullie?", "Что вы делаете?", "grammar", "A0"),
        w("u", "Вы (вежливо)", "Hoe heet u?", "Как вас зовут?", "grammar", "A0"),
        w("mijn", "мой", "Dit is mijn huis.", "Это мой дом.", "grammar", "A0"),
        w("jouw / je", "твой", "Is dit jouw tas?", "Это твоя сумка?", "grammar", "A0"),
        w("zijn", "его / быть", "Dit is zijn boek.", "Это его книга.", "grammar", "A0"),
        w("haar", "её", "Dit is haar fiets.", "Это её велосипед.", "grammar", "A0"),
        w("ons / onze", "наш", "Dit is ons huis.", "Это наш дом.", "grammar", "A1"),
        w("hun", "их", "Dit is hun auto.", "Это их машина.", "grammar", "A1"),
        w("dit", "это (здесь)", "Dit is mijn vriend.", "Это мой друг.", "grammar", "A0"),
        w("dat", "то (там) / что", "Dat is mooi.", "Это красиво.", "grammar", "A0"),
        w("hier", "здесь", "Kom hier.", "Иди сюда.", "grammar", "A0"),
        w("daar", "там", "Kijk daar.", "Смотри туда.", "grammar", "A0"),
        w("iedereen", "все/каждый", "Iedereen is welkom.", "Все приветствуются.", "grammar", "A1"),
        w("niemand", "никто", "Niemand weet het.", "Никто не знает.", "grammar", "A1"),
        w("alles", "всё", "Alles is oké.", "Всё в порядке.", "grammar", "A0"),
        w("niets", "ничего", "Ik heb niets.", "У меня ничего нет.", "grammar", "A0"),
        w("veel", "много", "Ik heb veel werk.", "У меня много работы.", "grammar", "A0"),
        w("weinig", "мало", "Ik heb weinig tijd.", "У меня мало времени.", "grammar", "A0"),
        w("meer", "больше", "Ik wil meer leren.", "Я хочу учиться больше.", "grammar", "A1"),
        w("minder", "меньше", "Ik eet minder vlees.", "Ik eet minder vlees.", "grammar", "A1"),
        w("genoeg", "достаточно", "Dat is genoeg.", "Этого достаточно.", "grammar", "A1"),
        w("te veel", "слишком много", "Dat is te veel.", "Это слишком много.", "grammar", "A1"),
    )

    // ─── МАГАЗИН И ПОКУПКИ ────────────────────────────────────
    private fun shopPhrases() = listOf(
        w("de supermarkt", "супермаркет", "Ik ga naar de supermarkt.", "Я иду в супермаркет.", "shop", "A0"),
        w("de markt", "рынок", "Op zaterdag ga ik naar de markt.", "По субботам я хожу на рынок.", "shop", "A0"),
        w("de winkel", "магазин", "De winkel is gesloten.", "Магазин закрыт.", "shop", "A0"),
        w("de apotheek", "аптека", "Ik ga naar de apotheek.", "Я иду в аптеку.", "shop", "A0"),
        w("de bakkerij", "булочная", "Bij de bakkerij koop ik brood.", "В булочной я покупаю хлеб.", "shop", "A0"),
        w("de slager", "мясной магазин", "Ik koop vlees bij de slager.", "Я покупаю мясо в мясной лавке.", "shop", "A1"),
        w("kopen", "покупать", "Ik koop groente.", "Я покупаю овощи.", "shop", "A0"),
        w("verkopen", "продавать", "Hij verkoopt zijn auto.", "Он продаёт свою машину.", "shop", "A1"),
        w("zoeken", "искать", "Ik zoek een cadeau.", "Я ищу подарок.", "shop", "A0"),
        w("de prijs", "цена", "Wat is de prijs?", "Какова цена?", "shop", "A0"),
        w("betalen", "платить", "Ik wil betalen.", "Ik wil betalen.", "shop", "A0"),
        w("de kassa", "касса", "Waar is de kassa?", "Где касса?", "shop", "A0"),
        w("de bon", "чек", "Mag ik de bon?", "Можно чек?", "shop", "A1"),
        w("de aanbieding", "предложение/акция", "Er is een aanbieding.", "Есть акция.", "shop", "A1"),
        w("de uitverkoop", "распродажа", "Er is uitverkoop.", "Идёт распродажа.", "shop", "A1"),
        w("het pakket", "пакет/посылка", "Ik ontvang een pakket.", "Я получаю посылку.", "shop", "A1"),
        w("bezorgen", "доставлять", "Wordt het bezorgd?", "Это доставят?", "shop", "A1"),
        w("de bezorging", "доставка", "De bezorging duurt twee dagen.", "Доставка займёт два дня.", "shop", "A1"),
        w("ruilen", "обменивать", "Ik wil dit ruilen.", "Я хочу это обменять.", "shop", "A1"),
        w("terugbrengen", "вернуть (товар)", "Ik wil dit terugbrengen.", "Я хочу это вернуть.", "shop", "A1"),
        w("de garantie", "гарантия", "Het heeft twee jaar garantie.", "На это два года гарантии.", "shop", "A2"),
        w("de verpakking", "упаковка", "Doe het in een tasje.", "Положи в пакет.", "shop", "A1"),
        w("het tasje", "пакет/пакетик", "Een tasje, alsjeblieft.", "Пакет, пожалуйста.", "shop", "A0"),
        w("open", "открытый", "Is de winkel open?", "Магазин открыт?", "shop", "A0"),
        w("gesloten", "закрытый", "De winkel is gesloten.", "Магазин закрыт.", "shop", "A0"),
        w("de openingstijden", "часы работы", "Wat zijn de openingstijden?", "Каковы часы работы?", "shop", "A1"),
        w("de klantenservice", "служба поддержки", "Bel de klantenservice.", "Позвони в службу поддержки.", "shop", "A2"),
        w("bestellen", "заказывать", "Ik bestel online.", "Я заказываю онлайн.", "shop", "A1"),
        w("het artikel", "товар/артикул", "Dit artikel is uitverkocht.", "Этот товар распродан.", "shop", "A1"),
        w("vergelijken", "сравнивать", "Ik vergelijk de prijzen.", "Я сравниваю цены.", "shop", "A2"),
    )

    // ─── ВСПОМОГАТЕЛЬНЫЙ МЕТОД ────────────────────────────────
    private fun w(
        dutch: String,
        russian: String,
        example: String = "",
        exampleRu: String = "",
        topic: String = "general",
        level: String = "A1"
    ) = WordEntity(
        dutch = dutch,
        russian = russian,
        example = example,
        exampleRu = exampleRu,
        topic = topic,
        level = level
    )
}
