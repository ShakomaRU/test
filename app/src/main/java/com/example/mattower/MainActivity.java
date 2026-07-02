package com.example.mattower;

import android.app.Activity;
import android.os.Bundle;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    private final Random rnd = new Random();
    private TextView result, floorsLabel, chaosLabel, history;
    private SeekBar floors, chaos;
    private Spinner mode, gender;
    private String current = "";
    private final ArrayList<String> last = new ArrayList<>();

    private final String[] maleAdj = {
            "кривожопый", "косорылый", "всратый", "припизднутый", "уебоватый", "обоссанный", "охуевший", "мохнатый",
            "ебанутый", "перекошенный", "конченый", "чумной", "сопливый", "недоделанный", "отбитый", "долбанутый",
            "пиздаблядский", "хероблядский", "жопоголовый", "говномордый", "пердокрылый", "залупоглазый", "дристозубый", "хуемазанный",
            "ссанокрылый", "мандоголовый", "блядошерстный", "спермолобый", "хуеподобный", "жопопузый", "хренорылый", "залупоносый"
    };
    private final String[] femaleAdj = {
            "неистовая", "кривожопая", "косорылая", "всратая", "припизднутая", "уебоватая", "обоссанная", "охуевшая",
            "мохнатая", "ебанутая", "перекошенная", "конченая", "чумная", "сопливая", "недоделанная", "отбитая",
            "пиздаблядская", "хероблядская", "жопоголовая", "говномордая", "пердокрылая", "залупоглазая", "дристозубая", "хуемазанная",
            "ссанокрылая", "мандоголовая", "блядошерстная", "спермолобая", "хуеподобная", "жопопузая", "хренорылая", "залупоносая"
    };
    private final String[] maleNouns = {
            "хуесос", "хуесосина", "хуесосище", "сперможуй", "членосос", "залупогрыз", "говноед", "говножуй",
            "жопоклюй", "соплежуй", "пердозвон", "дрисун", "хуеплёт", "пиздокрыл", "хреносос", "жопоморд",
            "хуерез", "калоед", "мохнохуй", "залупозавр", "мандоглот", "говнорез", "блядоклюв", "сракожуй",
            "хероверт", "пердодемон", "ссаномаг", "дристогрыз", "ебломорд", "пиздодрон", "хуеголов", "залупотрон"
    };
    private final String[] femaleNouns = {
            "хуесоска", "членососка", "сперможуйка", "соплежуйка", "мандавошка", "дрисня", "залупина", "жопорыла",
            "говножорка", "пердунья", "хреномордина", "сракоклюйка", "пиздюлина", "блядокрылка", "мандоглотка", "ссанодрищица",
            "жопомордина", "залупогрызка", "говномеска", "херовертка", "пердозвонка", "ебломордина", "пиздоклюйка", "хуемоталка"
    };
    private final String[] endings = {
            "международного класса", "районного масштаба", "восьмого уровня", "с турбонаддувом", "на минималках", "ультраредкий экземпляр",
            "элитной серии", "с пожизненной гарантией", "из помойной канавы", "с дипломом долбоёба", "премиум-сегмента", "боевого назначения",
            "с заводским браком", "из секретной лаборатории", "с пробегом по дурке", "в режиме берсерка", "легендарной сборки", "на максимальных настройках"
    };
    private final String[] towerStart = {"херо", "пиздо", "залупо", "хуе", "блядо", "мандо", "жопо", "уебано", "говно", "суче", "пердо", "мохно", "криво", "долбо", "хрено", "ебло", "ссано", "дристо", "спермо", "члено", "срако", "кало", "сопле", "бздо"};
    private final String[] towerMid = {"бляд", "пизд", "залуп", "хуес", "манд", "сук", "жоп", "говн", "перд", "мохн", "ебан", "дрыщ", "голов", "рыл", "клюй", "грыз", "сосн", "дрисн", "член", "сперм", "срак", "кал", "сопл", "вон"};
    private final String[] towerEndMale = {"ный", "овый", "оголовый", "омордый", "озавр", "оманд", "оглот", "окрыл", "оплёт", "орез", "одрыщ", "осос", "ища", "оид", "отрон", "одемон"};
    private final String[] towerEndFemale = {"ная", "овая", "оголовая", "омордая", "озавриха", "оманда", "оглотка", "окрылка", "осина", "одрищица", "ососка", "оидина", "отронка", "одемоница"};
    private final String[] epicTitles = {
            "верховный", "сертифицированный", "межгалактический", "подвальный", "турбированный", "легендарный", "карантинный", "помоечный",
            "необратимый", "пожизненный", "гиперзвуковой", "многоэтажный", "аварийный", "токсичный", "бронебойный", "ультраконченый"
    };
    private final String[] epicTitlesF = {
            "верховная", "сертифицированная", "межгалактическая", "подвальная", "турбированная", "легендарная", "карантинная", "помоечная",
            "необратимая", "пожизненная", "гиперзвуковая", "многоэтажная", "аварийная", "токсичная", "бронебойная", "ультраконченая"
    };

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(34, 38, 34, 24);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        setContentView(root);

        TextView title = tv("Мат-Этажерка 2.0", 30, true);
        title.setGravity(Gravity.CENTER);
        root.addView(title);
        TextView sub = tv("Классика, башня, роды, эпик-хаос и словесные мутанты", 14, false);
        sub.setGravity(Gravity.CENTER);
        root.addView(sub);

        mode = new Spinner(this);
        mode.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Классика", "Башня", "Смешанный", "Эпик", "100% хаос"}));
        root.addView(mode, new LinearLayout.LayoutParams(-1, -2));

        gender = new Spinner(this);
        gender.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Случайный род", "Мужской", "Женский"}));
        root.addView(gender, new LinearLayout.LayoutParams(-1, -2));

        floorsLabel = tv("Этажей: 5", 17, true);
        floorsLabel.setPadding(0, 20, 0, 0);
        root.addView(floorsLabel);
        floors = new SeekBar(this);
        floors.setMax(29); floors.setProgress(4);
        root.addView(floors, new LinearLayout.LayoutParams(-1, -2));
        floors.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean f) { floorsLabel.setText("Этажей: " + (p + 1)); }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });

        chaosLabel = tv("Безумие: 60%", 17, true);
        root.addView(chaosLabel);
        chaos = new SeekBar(this);
        chaos.setMax(100); chaos.setProgress(60);
        root.addView(chaos, new LinearLayout.LayoutParams(-1, -2));
        chaos.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean f) { chaosLabel.setText("Безумие: " + p + "%"); }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });

        result = tv("Жми кнопку, сейчас насрёт шедевр", 23, true);
        result.setGravity(Gravity.CENTER);
        result.setPadding(10, 30, 10, 30);
        root.addView(result, new LinearLayout.LayoutParams(-1, -2));

        Button gen = new Button(this); gen.setText("СГЕНЕРИРОВАТЬ"); root.addView(gen, new LinearLayout.LayoutParams(-1, -2));
        Button copy = new Button(this); copy.setText("КОПИРОВАТЬ"); root.addView(copy, new LinearLayout.LayoutParams(-1, -2));
        Button share = new Button(this); share.setText("ШАРИТЬ"); root.addView(share, new LinearLayout.LayoutParams(-1, -2));

        history = tv("История появится тут", 13, false);
        history.setPadding(0, 18, 0, 0);
        root.addView(history, new LinearLayout.LayoutParams(-1, -2));

        gen.setOnClickListener(v -> generate());
        copy.setOnClickListener(v -> copyText());
        share.setOnClickListener(v -> shareText());
        generate();
    }

    private TextView tv(String s, int sp, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(sp);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private void generate() {
        boolean female = chooseFemale();
        String m = (String) mode.getSelectedItem();
        int n = floors.getProgress() + 1;
        int c = chaos.getProgress();

        if ("Классика".equals(m)) current = classic(female);
        else if ("Башня".equals(m)) current = cap(tower(n, female));
        else if ("Смешанный".equals(m)) current = mixed(n, female);
        else if ("Эпик".equals(m)) current = epic(n, female);
        else current = chaos(n, female, c);

        result.setText(current);
        last.add(0, current);
        while (last.size() > 10) last.remove(last.size()-1);
        StringBuilder h = new StringBuilder("История:\n");
        for (String x : last) h.append("• ").append(x).append('\n');
        history.setText(h.toString());
    }

    private boolean chooseFemale() {
        int g = gender.getSelectedItemPosition();
        if (g == 1) return false;
        if (g == 2) return true;
        return rnd.nextBoolean();
    }

    private String classic(boolean f) {
        String adj = f ? pick(femaleAdj) : pick(maleAdj);
        String noun = f ? pick(femaleNouns) : pick(maleNouns);
        String tail = rnd.nextInt(100) < 70 ? " " + pick(endings) : "";
        return cap(adj + " " + noun + tail) + ".";
    }

    private String tower(int n, boolean f) {
        StringBuilder sb = new StringBuilder();
        sb.append(pick(towerStart));
        for (int i = 1; i < n; i++) sb.append(pick(towerMid));
        sb.append(f ? pick(towerEndFemale) : pick(towerEndMale));
        return sb.toString();
    }

    private String mixed(int n, boolean f) {
        String adj = f ? pick(femaleAdj) : pick(maleAdj);
        String noun = f ? pick(femaleNouns) : pick(maleNouns);
        return cap(adj + " " + tower(n, f) + " " + noun + " " + pick(endings)) + ".";
    }

    private String epic(int n, boolean f) {
        String title = f ? pick(epicTitlesF) : pick(epicTitles);
        String adj = f ? pick(femaleAdj) : pick(maleAdj);
        String noun = f ? pick(femaleNouns) : pick(maleNouns);
        return cap(title + " " + adj + " " + tower(n, f) + " " + noun + ", " + pick(endings) + ", " + tower(Math.max(2, n/2), f)) + ".";
    }

    private String chaos(int n, boolean f, int c) {
        StringBuilder sb = new StringBuilder();
        int parts = Math.max(2, n + rnd.nextInt(1 + Math.max(1, c / 10)));
        for (int i = 0; i < parts; i++) {
            int r = rnd.nextInt(6);
            if (r == 0) sb.append(pick(towerStart));
            else if (r == 1) sb.append(pick(towerMid));
            else if (r == 2) sb.append(f ? pick(femaleNouns) : pick(maleNouns));
            else if (r == 3) sb.append(f ? pick(femaleAdj) : pick(maleAdj));
            else if (r == 4) sb.append(pick(towerMid)).append("о");
            else sb.append(pick(towerStart)).append(pick(towerMid));
            if (rnd.nextInt(100) < 12) sb.append("-");
        }
        sb.append(f ? pick(towerEndFemale) : pick(towerEndMale));
        String tail = rnd.nextInt(100) < c ? " " + pick(endings) : "";
        return cap(sb.toString().replace("--", "-") + tail) + ".";
    }

    private String pick(String[] a) { return a[rnd.nextInt(a.length)]; }
    private String cap(String s) { return s.length() == 0 ? s : s.substring(0,1).toUpperCase() + s.substring(1); }
    private void copyText() {
        ((ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("mat", current));
        Toast.makeText(this, "Скопировано", Toast.LENGTH_SHORT).show();
    }
    private void shareText() {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain"); i.putExtra(Intent.EXTRA_TEXT, current);
        startActivity(Intent.createChooser(i, "Шарить шедевр"));
    }
}
