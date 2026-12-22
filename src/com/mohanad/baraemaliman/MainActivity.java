package com.mohanad.baraemaliman;

import android.app.*;
import android.os.*;
import android.view.*;
import android.widget.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.database.*;
import android.database.sqlite.*;
import android.content.*;
import java.util.*;

public class MainActivity extends Activity {

    SQLiteDatabase db;
    SharedPreferences prefs;
    LinearLayout page;
    String player = "";

    int navy = Color.rgb(18, 52, 83);
    int green = Color.rgb(0, 129, 107);
    int blue = Color.rgb(31, 114, 199);
    int purple = Color.rgb(129, 75, 190);
    int orange = Color.rgb(207, 99, 15);
    int gold = Color.rgb(230, 174, 53);

    Random random = new Random();

    String[] gifts = {
        "👑 تاج بطل الإيمان",
        "🏆 كأس التفوق",
        "🥇 الميدالية الذهبية",
        "💎 جوهرة المعرفة",
        "🌟 نجمة التميز",
        "🎖️ وسام المثابرة",
        "🕌 وسام الطفل المتميز",
        "🌈 نجمة الأمل"
    };

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        getWindow().setStatusBarColor(navy);
        getWindow().setNavigationBarColor(navy);

        prefs = getSharedPreferences("settings", MODE_PRIVATE);
        db = openOrCreateDatabase("BaraemAlIman.db", MODE_PRIVATE, null);

        createDatabase();
        home();
    }

    int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    GradientDrawable box(int color, int border) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(21));
        d.setStroke(dp(2), border);
        return d;
    }

    void screen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);

        GradientDrawable bg = new GradientDrawable(
            GradientDrawable.Orientation.TOP_BOTTOM,
            new int[]{
                Color.rgb(190, 240, 255),
                Color.rgb(244, 255, 247),
                Color.rgb(255, 241, 198)
            }
        );
        scroll.setBackground(bg);

        page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        page.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        page.setPadding(dp(17), dp(18), dp(17), dp(24));

        scroll.addView(page);
        setContentView(scroll);

        text("✦  🌙  ✦  🕌  ✦  🌙  ✦", 25, green);
        text("بِسْمِ اللَّهِ الرَّحْمَنِ الرَّحِيمِ", 18, navy);
        text("براعم الإيمان", 32, green);
        text("المسابقة الإسلامية للأطفال", 17, navy);
        text("❖ ━━━━━ ✦ ━━━━━ ❖", 19, orange);
    }

    TextView text(String s, int size, int color) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setPadding(dp(5), dp(7), dp(5), dp(7));
        page.addView(t, new LinearLayout.LayoutParams(-1, -2));
        return t;
    }

    TextView panel(String s, int size) {
        TextView t = text(s, size, navy);
        t.setBackground(box(Color.WHITE, gold));
        t.setPadding(dp(14), dp(20), dp(14), dp(20));
        return t;
    }

    Button button(String title, int color, View.OnClickListener action) {
        Button b = new Button(this);
        b.setText(title);
        b.setTextSize(19);
        b.setTextColor(Color.WHITE);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setAllCaps(false);
        b.setMinHeight(dp(59));
        b.setPadding(dp(8), dp(12), dp(8), dp(12));
        b.setBackground(box(color, Color.WHITE));
        b.setOnClickListener(action);

        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(dp(3), dp(7), dp(3), dp(7));
        page.addView(b, p);
        return b;
    }

    void footer() {
        text("✦  🌴  🕌  🌴  ✦", 22, green);

        TextView sign = text("برمجة المهندس مهند النابلسي", 17, Color.WHITE);
        sign.setBackground(box(navy, gold));
        sign.setPadding(dp(8), dp(14), dp(8), dp(14));
    }

    String ar(int n) {
        String s = String.valueOf(n);
        String a = "٠١٢٣٤٥٦٧٨٩";
        StringBuilder r = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c >= '0' && c <= '9') r.append(a.charAt(c - '0'));
            else r.append(c);
        }
        return r.toString();
    }

    void createDatabase() {

        db.execSQL(
            "CREATE TABLE IF NOT EXISTS questions(" +
            "id INTEGER PRIMARY KEY," +
            "q TEXT UNIQUE," +
            "a TEXT,b TEXT,c TEXT)"
        );

        db.execSQL(
            "CREATE TABLE IF NOT EXISTS seen(" +
            "name TEXT,qid INTEGER," +
            "PRIMARY KEY(name,qid))"
        );

        db.execSQL(
            "CREATE TABLE IF NOT EXISTS players(" +
            "name TEXT PRIMARY KEY," +
            "n INTEGER DEFAULT 0," +
            "score INTEGER DEFAULT 0," +
            "qid INTEGER DEFAULT 0," +
            "gift TEXT DEFAULT '')"
        );

        db.execSQL(
            "CREATE TABLE IF NOT EXISTS results(" +
            "name TEXT,score INTEGER,gift TEXT)"
        );

        String[] bank = {
            "من ربنا؟|الله سبحانه وتعالى|الإنسان|الشمس",
            "ما ديننا؟|الإسلام|الهندوسية|البوذية",
            "من خاتم الأنبياء؟|محمد ﷺ|موسى عليه السلام|نوح عليه السلام",
            "ما كتاب المسلمين؟|القرآن الكريم|التوراة|الزبور",
            "كم عدد أركان الإسلام؟|خمسة|ستة|سبعة",
            "كم عدد أركان الإيمان؟|ستة|خمسة|أربعة",
            "كم عدد الصلوات المفروضة يومياً؟|خمس|ثلاث|ست",
            "ما قبلة المسلمين؟|الكعبة المشرفة|جبل أحد|غار حراء",
            "في أي شهر نصوم؟|رمضان|شوال|رجب",
            "كم عدد سور القرآن الكريم؟|١١٤|١٢٠|١٠٠",
            "كم عدد أجزاء القرآن الكريم؟|٣٠|٢٠|٤٠",
            "ما أطول سورة في القرآن؟|البقرة|النساء|المائدة",
            "ما أقصر سورة في القرآن؟|الكوثر|الفلق|الناس",
            "أين ولد الرسول ﷺ؟|مكة المكرمة|المدينة المنورة|الطائف",
            "ما اسم أم الرسول ﷺ؟|آمنة بنت وهب|خديجة بنت خويلد|حفصة بنت عمر",
            "ما اسم والد الرسول ﷺ؟|عبد الله|أبو طالب|عبد المطلب",
            "من أول الخلفاء الراشدين؟|أبو بكر الصديق|عمر بن الخطاب|علي بن أبي طالب",
            "من النبي الذي بنى السفينة بأمر الله؟|نوح|موسى|عيسى",
            "من النبي الذي ابتلعه الحوت؟|يونس|يوسف|يعقوب",
            "من النبي الذي ألقي في النار؟|إبراهيم|سليمان|داود",
            "ما اسم الكتاب المنزل على داود؟|الزبور|الإنجيل|التوراة",
            "ما الكتاب المنزل على موسى؟|التوراة|الزبور|الإنجيل",
            "ما الكتاب المنزل على عيسى؟|الإنجيل|التوراة|الزبور",
            "من أول البشر؟|آدم|نوح|إبراهيم",
            "من النبي الذي أرسل الله له ناقة آية لقومه؟|صالح|هود|شعيب",
            "كم عدد ركعات فرض الفجر؟|ركعتان|ثلاث ركعات|أربع ركعات",
            "كم عدد ركعات فرض المغرب؟|ثلاث ركعات|ركعتان|أربع ركعات",
            "كم عدد ركعات فرض الظهر للمقيم؟|أربع ركعات|ثلاث ركعات|ركعتان",
            "كم عدد ركعات فرض العصر للمقيم؟|أربع ركعات|ثلاث ركعات|ركعتان",
            "كم عدد ركعات فرض العشاء للمقيم؟|أربع ركعات|ركعتان|ثلاث ركعات",
            "ما أول شهر هجري؟|محرم|رمضان|شوال",
            "ما الشهر الذي يلي رمضان؟|شوال|شعبان|رجب",
            "ما الشهر الذي يسبق رمضان؟|شعبان|شوال|محرم",
            "ما العيد الذي يأتي بعد رمضان؟|عيد الفطر|عيد الأضحى|رأس السنة",
            "في أي شهر تؤدى مناسك الحج الأساسية؟|ذو الحجة|رمضان|شوال",
            "ماذا نقول قبل الطعام؟|بسم الله|تصبحون على خير|مع السلامة",
            "ماذا نقول بعد الانتهاء من الطعام؟|الحمد لله|أهلاً وسهلاً|إلى اللقاء",
            "ما تحية الإسلام؟|السلام عليكم|صباح الخير|أهلاً فقط",
            "ما الخلق الذي يعني قول الحقيقة؟|الصدق|الكذب|الغش",
            "كيف نتعامل مع الوالدين؟|بالبر والإحسان|برفع الصوت|بالإهمال",
            "ماذا نفعل إذا أخطأنا في حق صديق؟|نعتذر إليه|نسخر منه|نؤذيه",
            "من الملك الذي نزل بالوحي على النبي ﷺ؟|جبريل|ميكائيل|إسرافيل",
            "إلى أين هاجر النبي ﷺ من مكة؟|المدينة المنورة|الطائف|القدس",
            "ما اسم الغار الذي نزل فيه أول الوحي؟|حراء|ثور|أصحاب الكهف",
            "ما اسم بئر الماء المشهور في مكة؟|زمزم|بدر|أحد",
            "كم عدد الأشهر الهجرية؟|اثنا عشر|عشرة|أربعة عشر"
        };

        String[] surahs = (
            "الفاتحة|البقرة|آل عمران|النساء|المائدة|" +
            "الأنعام|الأعراف|الأنفال|التوبة|يونس|" +
            "هود|يوسف|الرعد|إبراهيم|الحجر|النحل|" +
            "الإسراء|الكهف|مريم|طه|الأنبياء|الحج|" +
            "المؤمنون|النور|الفرقان|الشعراء|النمل|" +
            "القصص|العنكبوت|الروم|لقمان|السجدة|" +
            "الأحزاب|سبأ|فاطر|يس|الصافات|ص|الزمر|" +
            "غافر|فصلت|الشورى|الزخرف|الدخان|" +
            "الجاثية|الأحقاف|محمد|الفتح|الحجرات|" +
            "ق|الذاريات|الطور|النجم|القمر|الرحمن|" +
            "الواقعة|الحديد|المجادلة|الحشر|الممتحنة|" +
            "الصف|الجمعة|المنافقون|التغابن|الطلاق|" +
            "التحريم|الملك|القلم|الحاقة|المعارج|" +
            "نوح|الجن|المزمل|المدثر|القيامة|الإنسان|" +
            "المرسلات|النبأ|النازعات|عبس|التكوير|" +
            "الانفطار|المطففين|الانشقاق|البروج|" +
            "الطارق|الأعلى|الغاشية|الفجر|البلد|" +
            "الشمس|الليل|الضحى|الشرح|التين|العلق|" +
            "القدر|البينة|الزلزلة|العاديات|القارعة|" +
            "التكاثر|العصر|الهمزة|الفيل|قريش|" +
            "الماعون|الكوثر|الكافرون|النصر|المسد|" +
            "الإخلاص|الفلق|الناس"
        ).split("[|]");

        db.beginTransaction();
        try {
            for (String row : bank) {
                String[] x = row.split("[|]");
                addQuestion(x[0], x[1], x[2], x[3]);
            }

            for (int i = 0; i < surahs.length; i++) {
                addQuestion(
                    "ما اسم السورة رقم " + ar(i + 1) +
                    " في ترتيب المصحف الشريف؟",
                    surahs[i],
                    surahs[(i + 3) % surahs.length],
                    surahs[(i + 7) % surahs.length]
                );
            }

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
    }

    void addQuestion(String q, String a, String b, String c) {
        db.execSQL(
            "INSERT OR IGNORE INTO questions(q,a,b,c) VALUES(?,?,?,?)",
            new Object[]{q, a, b, c}
        );
    }

    int count(String sql, String... args) {
        try (Cursor c = db.rawQuery(sql, args)) {
            return c.moveToFirst() ? c.getInt(0) : 0;
        }
    }

    String value(String field) {
        try (Cursor c = db.rawQuery(
            "SELECT " + field + " FROM players WHERE name=?",
            new String[]{player}
        )) {
            return c.moveToFirst() ? c.getString(0) : "";
        }
    }

    int number(String field) {
        return Integer.parseInt(value(field));
    }

    void home() {
        screen();

        text("أهلاً وسهلاً يا بطل 🌷", 23, green);
        text("اكتب اسمك للبدء", 18, navy);

        final EditText name = new EditText(this);
        name.setHint("اسم الطفل");
        name.setText(prefs.getString("lastName", ""));
        name.setTextSize(22);
        name.setTextColor(navy);
        name.setSingleLine(true);
        name.setGravity(Gravity.CENTER);
        name.setBackground(box(Color.WHITE, gold));
        name.setPadding(dp(12), dp(14), dp(12), dp(14));

        page.addView(name, new LinearLayout.LayoutParams(-1, -2));

        button("🚀 ابدأ المسابقة", green, v -> {
            if (selectPlayer(name)) quiz();
        });

        button("🏆 سجل النتائج", blue, v -> {
            if (selectPlayer(name)) history();
        });

        button("🎁 خزانة هداياي", purple, v -> {
            if (selectPlayer(name)) giftHistory();
        });

        text("📚 عدد الأسئلة: " +
            ar(count("SELECT COUNT(*) FROM questions")), 17, navy);

        text("١٠ أسئلة • العلامة من ١٠٠", 17, green);
        footer();
    }

    boolean selectPlayer(EditText name) {
        player = name.getText().toString().trim();

        if (player.length() == 0) {
            Toast.makeText(this, "الرجاء كتابة اسم الطفل",
                Toast.LENGTH_SHORT).show();
            return false;
        }

        prefs.edit().putString("lastName", player).apply();

        db.execSQL(
            "INSERT OR IGNORE INTO players(name) VALUES(?)",
            new Object[]{player}
        );
        return true;
    }

    void quiz() {

        final int n = number("n");
        final int score = number("score");

        if (n >= 10) {
            result();
            return;
        }

        int id = number("qid");

        if (id == 0) {
            id = count(
                "SELECT id FROM questions WHERE id NOT IN " +
                "(SELECT qid FROM seen WHERE name=?) " +
                "ORDER BY RANDOM() LIMIT 1",
                player
            );

            if (id == 0) {
                db.execSQL("DELETE FROM seen WHERE name=?",
                    new Object[]{player});

                id = count("SELECT id FROM questions " +
                    "ORDER BY RANDOM() LIMIT 1");

                Toast.makeText(this,
                    "أحسنت! أكملت بنك الأسئلة. بدأت دورة جديدة.",
                    Toast.LENGTH_LONG).show();
            }

            db.execSQL("UPDATE players SET qid=? WHERE name=?",
                new Object[]{id, player});
        }

        final int currentId = id;

        String question = "";
        String right = "";
        String wrong1 = "";
        String wrong2 = "";

        try (Cursor c = db.rawQuery(
            "SELECT q,a,b,c FROM questions WHERE id=?",
            new String[]{String.valueOf(id)}
        )) {
            if (!c.moveToFirst()) {
                home();
                return;
            }
            question = c.getString(0);
            right = c.getString(1);
            wrong1 = c.getString(2);
            wrong2 = c.getString(3);
        }

        final String correct = right;

        screen();

        text("👦 " + player + "     ⭐ " + ar(score) + " / ١٠٠", 20, green);
        text("السؤال " + ar(n + 1) + " من ١٠", 19, navy);

        StringBuilder progress = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            progress.append(i < n ? "● " : i == n ? "◆ " : "○ ");
        }
        text(progress.toString(), 20, purple);

        panel(question, 22);

        List<String> answers = new ArrayList<>(
            Arrays.asList(correct, wrong1, wrong2));
        Collections.shuffle(answers);

        int[] colors = {blue, purple, orange};
        final boolean[] answered = {false};

        for (int i = 0; i < answers.size(); i++) {
            final String answer = answers.get(i);

            button(answer, colors[i], v -> {
                if (answered[0]) return;
                answered[0] = true;
                answerQuestion(currentId, n, score,
                    answer.equals(correct), correct);
            });
        }

        button("🏠 الرئيسية وحفظ التقدم", navy, v -> home());
        footer();
    }

    void answerQuestion(int id, int n, int score,
                        boolean ok, String correct) {

        int newScore = score + (ok ? 10 : 0);

        db.beginTransaction();
        try {
            db.execSQL(
                "INSERT OR IGNORE INTO seen(name,qid) VALUES(?,?)",
                new Object[]{player, id}
            );

            db.execSQL(
                "UPDATE players SET n=?,score=?,qid=0 WHERE name=?",
                new Object[]{n + 1, newScore, player}
            );

            if (n + 1 == 10) {
                String gift;

                if (newScore == 100) gift = gifts[0];
                else if (newScore >= 90) gift = gifts[1];
                else if (newScore >= 80) gift = gifts[2];
                else gift = gifts[3 + random.nextInt(5)];

                db.execSQL(
                    "UPDATE players SET gift=? WHERE name=?",
                    new Object[]{gift, player}
                );

                db.execSQL(
                    "INSERT INTO results(name,score,gift) VALUES(?,?,?)",
                    new Object[]{player, newScore, gift}
                );
            }

            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }

        new AlertDialog.Builder(this)
            .setTitle(ok ? "🎉 أحسنت يا بطل!" : "🌷 محاولة جميلة")
            .setMessage(ok
                ? "ما شاء الله!\nإجابة صحيحة\n+١٠ درجات"
                : "لا بأس، سنتعلم معاً.\nالإجابة الصحيحة:\n" + correct)
            .setCancelable(false)
            .setPositiveButton(
                n == 9 ? "عرض النتيجة" : "السؤال التالي",
                (dialog, which) -> quiz())
            .show();
    }

    void result() {
        int score = number("score");

        screen();

        text("🎊 🎉 🎊 🎉 🎊", 27, orange);
        text("مبارك يا " + player, 25, green);

        panel(ar(score) + " / ١٠٠", 38);

        String rating =
            score == 100 ? "👑 بطل الأبطال" :
            score >= 90 ? "🏆 ممتاز" :
            score >= 80 ? "🥇 جيد جداً" :
            score >= 70 ? "🥈 جيد" :
            score >= 60 ? "⭐ أحسنت" :
            "🌷 استمر يا بطل";

        text(rating, 25, purple);

        text("✅ الإجابات الصحيحة: " + ar(score / 10), 19, green);
        text("📚 إجابات للمراجعة: " + ar(10 - score / 10), 19, orange);

        button("🎁 افتح هديتك", purple, v -> showGift());
        button("📜 شهادة التفوق", blue, v -> certificate());

        button("🔄 مسابقة جديدة", green, v -> {
            db.execSQL(
                "UPDATE players SET n=0,score=0,qid=0,gift='' WHERE name=?",
                new Object[]{player}
            );
            quiz();
        });

        button("🏠 الصفحة الرئيسية", navy, v -> home());
        footer();
    }

    void showGift() {
        screen();

        text("✨ مفاجأة جميلة ✨", 25, purple);

        TextView gift = panel(value("gift"), 29);
        gift.setScaleX(0.2f);
        gift.setScaleY(0.2f);
        gift.animate().scaleX(1f).scaleY(1f).setDuration(750).start();

        text("🎈 🎊 ⭐ 🎊 🎈", 29, orange);
        text("بارك الله فيك يا " + player, 21, green);
        text("تم حفظ هديتك في خزانة الجوائز", 17, navy);

        button("🏆 العودة للنتيجة", green, v -> result());
        footer();
    }

    void certificate() {
        screen();

        text("❖ شهادة تقدير ❖", 28, orange);
        text("تمنح هذه الشهادة للبطل", 19, navy);

        panel(player, 29);

        text("لمشاركته المتميزة في مسابقة", 18, navy);
        text("براعم الإيمان", 25, green);
        text("وحصوله على درجة", 18, navy);

        panel(ar(number("score")) + " / ١٠٠", 30);

        text("﴿ وَقُلْ رَبِّ زِدْنِي عِلْمًا ﴾", 21, purple);
        text("بارك الله في علمك ونفع بك", 18, green);

        button("العودة", blue, v -> result());
        footer();
    }

    void history() {
        screen();

        text("🏆 سجل نتائج " + player, 23, green);

        int total = count(
            "SELECT COUNT(*) FROM results WHERE name=?", player);
        text("عدد المسابقات المكتملة: " + ar(total), 19, navy);

        int seen = count(
            "SELECT COUNT(*) FROM seen WHERE name=?", player);
        text("أسئلة الدورة الحالية: " + ar(seen), 17, navy);

        try (Cursor c = db.rawQuery(
            "SELECT score FROM results WHERE name=? " +
            "ORDER BY rowid DESC LIMIT 30",
            new String[]{player}
        )) {
            while (c.moveToNext()) {
                panel("⭐ " + ar(c.getInt(0)) + " / ١٠٠", 20);
            }
        }

        button("🏠 الرئيسية", green, v -> home());
        footer();
    }

    void giftHistory() {
        screen();

        text("🎁 خزانة هدايا " + player, 23, purple);

        try (Cursor c = db.rawQuery(
            "SELECT gift,COUNT(*) FROM results " +
            "WHERE name=? GROUP BY gift",
            new String[]{player}
        )) {
            if (c.getCount() == 0)
                text("أكمل مسابقة لتحصل على هديتك", 19, green);

            while (c.moveToNext()) {
                panel(c.getString(0) + " × " + ar(c.getInt(1)), 20);
            }
        }

        button("🏠 الرئيسية", green, v -> home());
        footer();
    }
}
