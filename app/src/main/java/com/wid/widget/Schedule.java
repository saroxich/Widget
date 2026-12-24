package com.wid.widget;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public final class Schedule {

    public static final String WEEK = "Неделя 7";

    private static final String[] TAG = {
        "🏋️ ДЕНЬ A",
        "💪 ДЕНЬ B",
        "🔥 ДЕНЬ C"
    };

    private static final String[] SUB = {
        "ТЯГА  ·  ГРУДЬ",
        "ПЛЕЧИ  ·  РУКИ",
        "ЖИМ  ·  СПИНА  ·  РУКИ"
    };

    private static final String[][] EX = {
        {
            "🔹 Подтягивания прямым — 5×4",
            "🔹 Тяга штанги в наклоне — 3×8–10",
            "🔹 Тяга гантели 1 рукой — 3×10 · 9 кг",
            "🔹 Жим гантелей лёжа (пол) — 4×8 · 6 кг",
            "🔹 Отжимания — 3×15",
            "🔹 Dead Bug — 2×15 / сторону"
        },
        {
            "🔹 Подтягивания обратным — 3×6–7",
            "🔹 Жим гантелей сидя — 3×10–12 · 6 кг",
            "🔹 Разведения в стороны — 3×12 · 3 кг",
            "🔹 Обратные лёжа на полу — 2×10 · 3 кг",
            "🔹 Молотковые — 3×10 · 6 кг",
            "🔹 Dead Bug / планка — 2 подхода"
        },
        {
            "🔹 Отжимания узким хватом — 3×8–12",
            "🔹 Подтягивания обратным — 3×5",
            "🔹 Тяга гантели 1 рукой — 3×8 · 9 кг",
            "🔹 Жим гантелей лёжа (пол) — 3×10–12 · 6 кг",
            "🔹 Сгибания с супинацией — 3×10–12 · 6 кг",
            "🔹 Гоблет-присед (частично) — 3×10–12 · 6 кг",
            "🔹 Ягодичный мост — 3×12–15"
        }
    };

    private static final String[] NOTE = {
        "⚡ Не в отказ. Цель — 20 чистых повторов.",
        "⚡ Тяжёлое первым. Обратным хватом объём не растим.",
        "⚡ Ноги: свой вес / лёгкий. Без прыжков и выпадов."
    };

    private static final String RULES =
            "Разминка 7–10 мин  ·  отдых 60–120 с  ·  2–3 повтора в запасе";

    private Schedule() {}

    /** 0 = A (Пн), 1 = B (Ср), 2 = C (Пт), -1 = не тренировочный день */
    public static int todayIndex() {
        int d = Calendar.getInstance().get(Calendar.DAY_OF_WEEK);
        if (d == Calendar.MONDAY) return 0;
        if (d == Calendar.WEDNESDAY) return 1;
        if (d == Calendar.FRIDAY) return 2;
        return -1;
    }

    private static String date() {
        return new SimpleDateFormat("d MMM", new Locale("ru"))
                .format(new Date());
    }

    private static String line() {
        return "─────────────";
    }

    public static String header() {
        int t = todayIndex();
        if (t < 0) {
            return "😴  СЕГОДНЯ ОТДЫХ\n" + date() + "  ·  " + WEEK;
        }
        return TAG[t] + "  ·  " + date() + "\n" + SUB[t];
    }

    public static String body() {
        int t = todayIndex();
        if (t < 0) {
            return "Пн — День A\nСр — День B\nПт — День C\n\n" + RULES;
        }
        StringBuilder sb = new StringBuilder();
        for (String s : EX[t]) sb.append(s).append('\n');
        sb.append(line()).append('\n').append(NOTE[t]);
        return sb.toString();
    }

    public static String full() {
        int today = todayIndex();
        StringBuilder sb = new StringBuilder();

        sb.append("ТРЕНИРОВКИ  ·  ").append(WEEK).append('\n');
        sb.append(RULES).append("\n\n");

        for (int i = 0; i < 3; i++) {
            sb.append(TAG[i]).append("   —   ").append(SUB[i]);
            if (i == today) sb.append("    ← СЕГОДНЯ");
            sb.append('\n');
            sb.append(line()).append('\n');
            for (String s : EX[i]) sb.append(s).append('\n');
            sb.append(NOTE[i]).append("\n\n");
        }

        sb.append(line()).append('\n');
        sb.append("⚠️  Боль в колене = стоп.\n");
        sb.append("⛔  Без резинок, без Chin Tucks, без Neck Curls.");
        return sb.toString();
    }
}

