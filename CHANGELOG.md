# Changelog

<!--
Telegram: end each version's section with a hidden block for the StillCraft chat. Start it with a
line "<!-- tg", then 2-4 short lines in Russian for users (what is new, what is fixed), no markdown,
then close it like any HTML comment. The release notes carry it, and the chat bot posts those lines.
-->

## [1.9.0] - 2026-12-22

### Added
- **What was left when it eased (#49).** After «It eased» the app asks how much is left, with «All gone» for nothing. The diary and the doctor's report show it as «7 → 2», and it can be changed later on the spell's page.
- **Medicine with breaks (#46).** «With breaks» in the medicine card: 10 days on and 20 off, 21/7, 5/2, every other day or any numbers. No reminders on the days off, and they don't count as missed.
- **A course can be made longer (#46).** Its last day is shown as a date that can be moved, and +7, +10, +14 or +30 days go on top, for a course that has already ended too. The days in between don't count as missed. A note on the windowsill says when a course has ended.
- **A cold has its own symptoms (#44).** Sore throat, headache, runny nose, cough, fever, body aches, weakness.

### Changed
- **The pet's words can be put away (#42).** Tap or swipe them; they stay away until the pet has something else to say.

### Fixed
- **Blood pressure fields (#50).** A cleared field stays empty instead of turning into 0, and the last values are only a pale hint in a new entry.
- **The weekly letter names each trouble (#48).** It no longer calls every spell a headache; neither does the detective.
- A new dosing cycle counts from the day it is set and no longer changes the doses of the days before.

<!-- tg
В «Заботогочи» у лекарств появился приём с перерывами, например 10 дней через 20, а курс можно продлить, даже если он уже закончился.
Когда приступ отпустил, можно отметить, сколько боли ещё осталось. У простуды теперь свои симптомы: горло, насморк, кашель и другие.
Фразу питомца можно убрать тапом или смахнуть, чтобы не закрывала комнату.
Исправили ввод давления, а в письме питомца теперь названы все болячки, а не только голова.
-->

## [1.8.1] - 2026-12-19

### Fixed
- **Badges in the hollow (#45).** Badges no longer cover the quilt or the socks in the winter hollow. All earned badges are still in the Pets tab.

<!-- tg
В «Заботогочи» убрали нашивки с одеяла. Теперь в зимнем дупле снова видны носочки.
Все заработанные нашивки остались в разделе «Жильцы».
-->

## [1.8.0] - 2026-12-16

### Added
- **The view from the window (#40).** Six painted landscapes for the round window in the shop (Rooms tab): sea at sunset with glints on the water, mountains and a lake, a meadow with a windmill, an autumn forest with falling leaves, an orchard in bloom with falling petals, northern lights with twinkling stars. Clouds drift over the day views.
- **The pet's colours (#40).** Six coats in the shop (Special tab): moonlight, mint, lilac, caramel, rose, snow. Its own colours come back any time.
- **The bed is slept in (#40).** At night the pet sleeps in its bed under the quilt, not on the rug.
- **Badges on the quilt (#40).** Earned badges are sewn onto the bed's quilt.

### Changed
- **Fewer things, if you like (#40).** Tap a thing in the hollow to see how to move it or put it in the cupboard; the shop's «In the hollow» tab can put everything away at once.

### Fixed
- **Water at midnight (#41).** A glass drunk at 23:55 no longer vanishes at 00:00: until the morning the night still counts with the evening's water. A new day of water begins when the pet wakes up.

<!-- tg
В «Заботогочи» в лавке появились виды для круглого окна: море, горы, сад в цвету, северное сияние – с облаками, лепестками и звёздами. Ещё там можно купить новые окрасы для питомца.
Ночью питомец теперь спит в кроватке под одеялом, а на одеяле видны ваши нашивки.
Вещи можно убрать из дупла прямо нажатием. И вода больше не обнуляется в полночь.
-->

## [1.7.0] - 2026-12-11

### Added
- **Long states (#38).** Set up a state that lasts days or weeks – a depressive episode, a flare-up – with your own symptoms (Settings → Health). It sits in «I feel bad» next to the period: switch it on and off, tick the day's symptoms, see two weeks at a glance. When its symptoms come three days running while it is off, the pet asks whether it is back. The doctor's PDF gets the episodes and the symptoms day by day.
- **Move the furniture (#37).** Hold any bought thing in the hollow and drag it anywhere; it stays there. «Put everything back» is in the shop's «In the hollow» tab.

### Fixed
- **A broken night counts whole (#39).** Woke up in the night and went back to sleep: the sleep is all its pieces added up, not only the first one. The diary shows «woke 1 time in the night», and the pet has its own words for the night.

<!-- tg
В «Заботогочи» появились долгие состояния: депрессивный эпизод, обострение – со своими симптомами, как месячные. Если симптомы идут три дня подряд, питомец спросит, не вернулось ли состояние; в отчёте для врача – симптомы по дням.
Мебель в дупле теперь можно двигать: удержи вещь и перетащи куда хочешь.
Прерванный сон считается целиком: все кусочки ночи складываются.
-->

## [1.6.1] - 2026-12-08

### Fixed
- **A dose noted late (#34):** a dose more than an hour past offers two answers in «Medicine» – «at 8:00», taken on time and noted only now, or «now». A past cell of today's pill box goes on its own time. A mark moved in time stays the same dose: on the way from evening to morning it no longer slipped into «Extra», dropped out of the pill box and wilted its pot.
- **The whole pill box (#35):** every dose time of the day is shown, not the first four; with many rows the cells get lower.
- **The period's last day (#36):** «It ended – the last day was: Yesterday / Today», on the record's page too. It used to put today as the last day.

<!-- tg
Забытую утреннюю таблетку можно отметить «в 8:00» – она засчитается вовремя, а при правке времени больше не пропадает из таблетницы
Таблетница показывает все приёмы дня, а не первые четыре
Месячные можно закончить вчерашним днём, если отмечаете утром
-->

## [1.6.0] - 2026-12-04

### Added
- **Your own care (#32):** a «Your own» button by the coffee keeps the kinds of care that matter to you – breathing exercises, hand cream, a stretch: add them, mark one with a tap, take them away.
- **Numbers (#32):** a new diary tab for this week or this month – how many times and on how many days each trouble came, the days the water was enough, meals, scheduled medicine, sleep, moving, caffeine and your own kinds of care.

### Fixed
- **The pet's size (#33):** it grows with its stage – a baby is no longer as big as a grown-up – and round kinds like the raccoon and the newt are drawn a little smaller, as big as the fox looks.
- **Hunger (#30):** a meal keeps the pet full for an hour, and it's hungry again in about seven; four and a half hours after breakfast it's under half, not still full.

<!-- tg
В дневнике появилась вкладка «Цифры»: сколько раз за неделю или месяц болело, сколько дней хватило воды, сон, лекарства и движение
Можно добавить свою заботу – дыхательные упражнения, крем для рук – и отмечать её одним нажатием
Питомец растёт по стадиям, а круглые зверьки больше не выглядят огромными; сытость теперь честно убывает за несколько часов
-->

## [1.5.0] - 2026-11-28

### Added
- **Other rooms (#25).** A «Rooms» tab in Badger's shop: a spring hollow, a winter hollow, a burrow under the roots and a starry attic, each with the same layout, so every bought thing keeps its place. You move in when you buy one and can go back to any room you own at any time.
- **Several bad spells at once (#27).** «I feel bad» shows what is going on now and lets another one start beside it – pressure and a racing heart can begin together and ease apart, each with its own medicine and its own «eased».

### Fixed
- **A changed schedule no longer rewrites the past (#28).** A second daily dose added to a medicine showed up as missed on every earlier day and wilted its pot. A change of times now counts from the day it was made; the days before keep the doses they had. Schedules changed before this version are guessed once from the marks: a dose first taken days after the others was added then.
- **Bought things fit the room (#25).** They were drawn finer and brighter than the hollow and stood without a shadow. In the room they are now on its own pixel grid, a little muted to its lamplight, with a shadow under the ones on the floor; the shop keeps the fine pictures.

<!-- tg
В лавке появились комнаты: весеннее и зимнее дупло, нора под корнями и чердак под звёздами. Все вещи переезжают вместе с вами
Можно отметить сразу несколько «мне плохо», например давление и тахикардию, и у каждого своё лекарство
Если поменять схему приёма, прошлые дни больше не портятся: новое расписание действует с того дня, когда его изменили
Купленные вещи больше не выделяются в комнате: они нарисованы в том же стиле и стоят с тенью
-->

## [1.4.4] - 2026-11-26

### Fixed
- **No more «medicine time» half a day early (#26).** An alarm that came at the wrong hour – a time zone that flipped, or the system letting it out early or holding it back – said the 20:00 doses at half past eleven. A reminder now checks the phone's own clock: it speaks only of what is due within five minutes or overdue by three hours at most.

<!-- tg
Напоминания о лекарствах больше не приходят за полдня до приёма: если система разбудит приложение не вовремя, лишнего оно не скажет
-->

## [1.4.3] - 2026-11-25

### Added
- **«Carbs» on the plate (#14):** porridge, pasta, bread – a fifth thing to tick after a meal, beside vegetables, fruit, protein and sweets.
- **Tomorrow's tasks (#23):** the tasks window shows tomorrow's three under today's, so you can get ready for them.

### Changed
- **«Up on time» keeps to your own morning (#23):** the task asks to be up by half an hour after the wake-up time in the settings, not by eight for everyone.
- **The Sunday letter speaks of your breakfasts (#24):** what was most often in them – porridge and bread, protein, vegetables – instead of a porridge the pet made up.

### Fixed
- **Words agree with numbers (#24):** «4 хороших дня» in the letter, «1 хороший» on the quilt, «ещё один хороший день» on the egg.

<!-- tg
В еде появились «Углеводы» – каша, макароны, хлеб
В заданиях видно, что будет завтра, а «встать вовремя» считается от вашего времени подъёма
Письмо питомца теперь рассказывает о ваших завтраках и пишет «4 хороших дня» без ошибок
-->

## [1.4.2] - 2026-11-23

### Fixed
- **A medicine's page no longer closes the app (#21):** a course that began before today, with the pills counted and the same dose every day, crashed on opening its pot.
- **A dose missed in the morning isn't asked for all day (#21):** three hours after its time the pet stops calling for it, and «Pill» on the widget notes the dose nearest now, not that morning one.
- **«Pill» lets you note several medicines (#22):** «Taken» no longer closes the list – a dose taken gets a tick with its time, and «Done» closes it.
- **The leaves count is seen by candlelight (#16):** on the home screen and in the shop it was light on light paper.
- **The fairy lights hang over the window (#17):** they were drawn a fifth of their size behind the top bar. The hammock and the rocking chair now keep their full size too.

<!-- tg
Исправили вылет при нажатии на растение на подоконнике
Пропущенное утром лекарство больше не требуется весь день
В «Таблетке» можно отметить несколько лекарств подряд – список закрывается кнопкой «Готово»
Листики видно в теме «При свече», а гирлянда висит над окном во всю ширину
-->

## [1.4.1] - 2026-11-22

### Fixed
- **Meals are named by your own times (#19):** with meals at 11:30 and 14:00 both were called lunch, so the 11:30 reminder spoke of lunch. Now the first meal is breakfast, the last dinner, the one nearest midday lunch and the rest snacks – in reminders, settings and the diary.
- **«Pill» always shows the list from the sill (#20):** you pick what you took, with the doses due now on top. Before, with a dose due, the button noted the first one at once.

<!-- tg
Напоминания о еде теперь называются по вашему расписанию: если обед в 14:00, в 11:30 придёт напоминание о перекусе, а не об обеде
Кнопка «Таблетка» всегда открывает список лекарств с подоконника – отмечаете то, что приняли
-->

## [1.4.0] - 2026-11-22

### Added
- **How the pain went (#11):** change the strength while a spell lasts and each change is kept with its time – «8:00 – 3 → 9:10 – 5 → 10:00 – 3 · eased at 11:00». The line is in «I feel bad», in the diary and in the report for the doctor; the spell's strength is its worst point.
- **What you took, in your own words (#11):** «+ Other» under «Took» for something that isn't on the sill.

### Changed
- **The widget fills its space:** the pet with its name and state on top, five buttons across the whole width below, and it can be stretched in height.
- **Food on the widget opens the app** and is noted there, with «How did you eat?» at once. Water, a pill and sleep are still noted on the widget itself.

### Fixed
- **A press on the widget is seen to work (#13):** the widget is redrawn before the press is let go – before, the system could freeze the app first, the sleep button looked untouched and a second press undid it. While the pet sleeps the widget says «✓ Asleep since …» with the button lit, and water or a pill just noted says so too. An accidental double tap no longer undoes the first one.

<!-- tg
Виджет теперь показывает, что нажатие сработало: «✓ Спит с …», «✓ Вода записана», – и занимает всё своё место; еда открывает приложение с вопросом «Как поел?»
При приступе можно менять силу – время каждого изменения сохранится и попадёт в отчёт для врача
В «Принял» появилось «+ Другое» для того, чего нет на подоконнике
-->

## [1.3.1] - 2026-11-20

### Fixed
- «Today is day N» on a medicine with a dose that changes by the day was lost: for a course that began today it went back to day 1, and for a running one the days got new numbers. The cycle is now kept in the order you gave it, with the day of it the course began on. (#10)

<!-- tg
Исправили разную дозу по дням: выбранный «сегодня – день 2» больше не слетает на первый день.
-->

## [1.3.0] - 2026-11-20

### Added
- **Put a record right, or add one afterwards.** Tap any mark on the day's thread or in a need's sheet to change its day and time and what it was – the meal and how wholesome, the sport and minutes, the drink and milligrams, the blood pressure, the medicine and its scheduled time – or to delete it. «Add something earlier» (in the sheets and «+ Add to this day» on a day's page) asks when first, then what, and opens the new record to fill in. A bad spell's start can now move to another day too. (#7)
- **Your own meal times, and medicine tied to them.** Settings → Reminders lists the meals with − and + by a quarter of an hour, a cross to drop one and «+ one more meal» (up to six); the meal reminder comes at those times when nothing was eaten yet. A medicine can be taken before a meal, with it or after it, 15 minutes to 2 hours, at the meals you pick: its times follow the meal times, and an after-meal reminder moves along when the meal was later. (#6)
- **A course planned ahead.** A new medicine can start today, tomorrow, next Monday, on the 1st or any day; the course length counts from then. Until it starts its pot stands pale with the date, a slip says «Starting soon», and the evening before the pet writes ««…» starts tomorrow». (#5)
- **The period as a state, not a spell.** With periods on, «I feel bad» has its own row: it began today, yesterday or the day before, it ended, the cycle day and the next one expected, the average cycle. Symptoms – a headache, the stomach, the back, anxiety and the new **insomnia** – are written apart, with their start and end. The detective shows which of them keep to a part of the cycle (the three days before, the first day, the days of it) and how long they usually last, and whether spells come more often around the period; a spell then gets «Cycle» as a likely trigger. The quilt marks the period's days with a rose bead and the next expected one with a ring. The period no longer counts among the spells, on the home screen or in the doctor's report. (#8)
- **Half pills, a course of any length, a dose that changes by the day.** The dose and the stock go by halves: ½, 1, 1½. Besides 7–90 days, «Other» sets any length, 20 days or 45. «Different by day» gives a cycle of up to 14 days (1 / 1 / ½, or a day off) that repeats from the first day; for a running medicine you say which day today is. Reminders, the pill sheet and the doctor's report say the day's dose, and «lasts N days» follows the cycle. (#9)

### Fixed
- The pots on a medicine's page, and other picture tiles, stood at different heights when a name took two lines; they now keep one height in a row, and the pots are three to a row.

<!-- tg
Записи можно исправлять: время, день и что именно было. А забытое – вносить задним числом.
Своё время еды для тех, кто ест по часам, и лекарства «за 30 минут до еды» или «через час после»: напоминание сдвинется следом за обедом.
Курс лекарства можно запланировать заранее, например с 1 декабря, – накануне питомец напомнит.
Месячные теперь не приступ, а состояние: начало, конец и день цикла. Симптомы пишутся отдельно, и сыщик покажет, в какие дни цикла они приходят.
Можно принимать по половинке таблетки, задать курс любой длины, например 20 дней, и разную дозу по дням: 1, 1, ½ и снова по кругу.
-->

## [1.2.0] - 2026-11-19

### Added
- **Caffeine.** A «Coffee» button next to «I feel bad» opens drawn drinks – espresso, coffee, latte, cappuccino, black and green tea, an energy drink, cola – each with its usual milligrams, and a double. The button shows today's milligrams; the sheet shows them against 400. After four the pet mentions sleep, and over 400 it suggests water. The detective now checks days with 300 mg or more and, for coffee drinkers, days without any (withdrawal headaches); a spell on a heavy coffee day gets «Coffee» as a likely trigger by itself. Drinks show on the day's thread. (#4)

<!-- tg
Появился кофеин: кнопка «Кофе» рядом с «Мне плохо» – эспрессо, латте, чай, энергетик и другие напитки, у каждого свои миллиграммы.
Питомец показывает, сколько кофеина набралось за день, а сыщик проверяет, не связаны ли приступы с лишним кофе или с днями совсем без него.
-->

## [1.1.0] - 2026-11-19

### Added
- **Blood pressure, morning and evening.** A reminder at two times you choose (8:00 and 20:00 by default) with a «Write it down» button, and a sheet for the upper and lower numbers and the pulse, filled with the last reading. Readings show on the day's thread and go into the doctor's PDF with morning and evening averages. «I feel bad» → «Blood pressure» opens the same sheet. (#2)
- **A bed / wake-up button on the widget.** It shows a moon in the evening and a sun in the morning, like the one in the hollow. (#3)

### Fixed
- **«Allow notifications» did nothing.** The app now shows whether notifications are really on. When they are off, the button asks Android, and when Android no longer shows its question, it opens the app's notification settings. A warning appears in Settings while notifications are off. (#1)
- **A meal rating, a workout or a pill picked in a sheet could be lost** when the sheet closed before it was saved.

<!-- tg
Можно записывать давление: утром и вечером питомец напомнит измерить, а в шторке остаётся ввести верхнее, нижнее и пульс. Измерения видны в дневнике и попадают в отчёт для врача.
На виджете появилась кнопка «Отбой / Подъём».
Кнопка «Разрешить уведомления» теперь работает: если Android больше не спрашивает, откроются настройки уведомлений.
Исправлено: оценка еды, тренировка или таблетка из шторки иногда не сохранялись.
-->

## [1.0.0] - 2026-11-19

First release.

- A pet in a tree hollow that lives on your self-care: meals (and how wholesome they were), water, medicine, moving and sleep.
- «I feel bad»: migraine and other troubles; a dimmed dark room for headaches, a drawn head to show where it hurts, «Feeling better?» two hours after medicine.
- Medicine as pots on the windowsill, reminders with a «Taken» button, a weekly pill box, the stock and a count of painkiller days.
- The detective: links between spells and sleep, meals, water, moving, medicine and air pressure.
- The diary: a patchwork quilt for the month, a page for each day, the pet's Sunday letters, a PDF report for the doctor.
- 12 pets, levels, leaves, the Badger's shop, daily tasks, a weekly chest, 16 badges, a home-screen widget.
- A backup file to move to another phone. Russian and English.

<!-- tg
«Заботогочи» – тамагочи, которого кормит ваша забота о себе: еда, вода, лекарства, движение и сон.
Можно записывать мигрень и другие болячки. Питомец от этого не страдает, а сыщик ищет, что их вызывает.
Лекарства растут горшками на подоконнике, по воскресеньям приходит письмо от питомца, а врачу можно отправить отчёт в PDF.
-->
