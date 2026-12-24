package com.wid.widget;

import java.util.Calendar;

public final class Schedule {

    public static final String WEEK = "Неделя 7";

    private static final String[] TITLES = {
        "День A — Тяга + грудь",
        "День B — Плечи + руки",
        "День C — Жим + спина + руки"
    };

    private static final String[][] EX = {
        {
            "Подтягивания прямым — 5×4",
            "Тяга штанги в наклоне — 3×8–10",
            "Тяга гантели 1 рукой — 3×10 · 9 кг",
            "Жим гантелей лёжа (пол) — 4×8 · 6 кг",
            "Отжимания — 3×15",
            "Dead Bug — 2×15 / сторону"
        },
        {
            "Подтягивания обратным — 3×6–7",
            "Жим гантелей сидя — 3×10–12 · 6 кг",
            "Разведения в стороны — 3×12 · 3 кг",
            "Обратные лёжа на полу — 2×10 · 3 кг",
            "Молотковые — 3×10 · 6 кг",
            "Dead Bug / планка — 2 подхода"
        },
        {
            "Отжимания узким хватом — 3×8–12",
            "Подтягивания обратным — 3×5",
            "Тяга гантели 1 рукой — 3×8 · 9 кг",
            "Жим гантелей лёжа (пол) — 3×10–12 · 6 кг",
            "Сгибания с супинацией — 3×10–12 · 6 кг",
            "Гоблет-присед (частично) — 3×10–12 · 6 кг",
            "Ягодичный мост — 3×12–15"
        }
    };

    private static final String[] NOTES = {
        "Подтягивания не в отказ. Цель — 20 чистых повторов.",
        "Тяжёлое первым. Обратным хватом объём не растим.",
        "Ноги: только свой вес / лёгкий. Без прыжков и выпадов."
    };

    private Schedule() {}

    public static int todayIndex() {
        int d = Calendar.getInstance().get(Calendar.DAY_OF_WEEK);
        if (d == Calendar.MONDAY) return 0;
        if (d == Calendar.WEDNESDAY) return 1;
        if (d == Calendar.FRIDAY) return 2;
        return -1;
    }

    public static String header() {
        int t = todayIndex();
        if (t < 0) return "СЕГОДНЯ ОТДЫХ · " + WEEK;
        return TITLES[t] + " · " + WEEK;
    }

    public static String body() {
        int t = todayIndex();
        if (t < 0) return "Пн — A · Ср — B · Пт — C\nРазминка 7–10 мин · отдых 60–120 с";
        StringBuilder sb = new StringBuilder();
        for (String s : EX[t]) sb.append("• ").append(s).append('\n');
        sb.append('\n').append(NOTES[t]);
        return sb.toString();
    }

    public static String full() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append(TITLES[i]);
            if (i == todayIndex()) sb.append("   ← СЕГОДНЯ");
            sb.append('\n');
            for (String s : EX[i]) sb.append("   ").append(s).append('\n');
            sb.append("   ").append(NOTES[i]).append("\n\n");
        }
        sb.append("Правила: разминка 7–10 мин · отдых 60–120 с · 2–3 повтора в запасе.\n");
        sb.append("Боль в колене = стоп. Без резинок, без Chin Tucks, без Neck Curls.");
        return sb.toString();
    }
}
