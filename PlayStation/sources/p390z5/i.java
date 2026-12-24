package p390z5;

import android.icu.text.Collator;
import android.icu.text.NumberingSystem;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: UnicodeExtensionKeys.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f50651a = "calendar";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f50652b = "ca";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f50653c = "numbers";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f50654d = "nu";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f50655e = "hours";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f50656f = "hc";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f50657g = "collation";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f50658h = "co";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f50659i = "colnumeric";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f50660j = "kn";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f50661k = "colcasefirst";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f50662l = "kf";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static HashMap<String, String> f50663m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static HashMap<String, String> f50664n = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map<String, String> f50665o = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Map<String, String> f50666p = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static Map<String, String> f50667q = new e();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Map<String, String[]> f50668r = new f();

    /* JADX INFO: compiled from: UnicodeExtensionKeys.java */
    class a extends HashMap<String, String> {
        a() {
            put(i.f50652b, i.f50651a);
            put(i.f50654d, i.f50653c);
            put(i.f50656f, i.f50655e);
            put(i.f50658h, i.f50657g);
            put(i.f50660j, i.f50659i);
            put(i.f50662l, i.f50661k);
        }
    }

    /* JADX INFO: compiled from: UnicodeExtensionKeys.java */
    class b extends HashMap<String, String> {
        b() {
            put(i.f50651a, i.f50652b);
            put(i.f50653c, i.f50654d);
            put(i.f50655e, i.f50656f);
            put(i.f50657g, i.f50658h);
            put(i.f50659i, i.f50660j);
            put(i.f50661k, i.f50662l);
        }
    }

    /* JADX INFO: compiled from: UnicodeExtensionKeys.java */
    class c extends HashMap<String, String> {
        c() {
            put("dictionary", "dict");
            put("phonebook", "phonebk");
            put("traditional", "trad");
            put("gb2312han", "gb2312");
        }
    }

    /* JADX INFO: compiled from: UnicodeExtensionKeys.java */
    class d extends HashMap<String, String> {
        d() {
            put("gregorian", "gregory");
        }
    }

    /* JADX INFO: compiled from: UnicodeExtensionKeys.java */
    class e extends HashMap<String, String> {
        e() {
            put("traditional", "traditio");
        }
    }

    /* JADX INFO: compiled from: UnicodeExtensionKeys.java */
    class f extends HashMap<String, String[]> {
        f() {
            put("nu", new String[]{"adlm", "ahom", "arab", "arabext", "bali", "beng", "bhks", "brah", "cakm", "cham", "deva", "diak", "fullwide", "gong", "gonm", "gujr", "guru", "hanidec", "hmng", "hmnp", "java", "kali", "khmr", "knda", "lana", "lanatham", "laoo", "latn", "lepc", "limb", "mathbold", "mathdbl", "mathmono", "mathsanb", "mathsans", "mlym", "modi", "mong", "mroo", "mtei", "mymr", "mymrshan", "mymrtlng", "newa", "nkoo", "olck", "orya", "osma", "rohg", "saur", "segment", "shrd", "sind", "sinh", "sora", "sund", "takr", "talu", "tamldec", "telu", "thai", "tibt", "tirh", "vaii", "wara", "wcho"});
            put("co", new String[]{"big5han", "compat", "dict", "direct", "ducet", "emoji", "eor", "gb2312", "phonebk", "phonetic", "pinyin", "reformed", "searchjl", "stroke", "trad", "unihan", "zhuyin"});
            put("ca", new String[]{"buddhist", "chinese", "coptic", "dangi", "ethioaa", "ethiopic", "gregory", "hebrew", "indian", "islamic", "islamic-umalqura", "islamic-tbla", "islamic-civil", "islamic-rgsa", "iso8601", "japanese", "persian", "roc"});
        }
    }

    public static String a(String str) {
        return f50663m.containsKey(str) ? f50663m.get(str) : str;
    }

    public static String b(String str) {
        return f50664n.containsKey(str) ? f50664n.get(str) : str;
    }

    public static boolean c(String str, String str2, p390z5.b bVar) {
        ULocale uLocale = (ULocale) bVar.h();
        String[] availableNames = new String[0];
        if (str.equals("co")) {
            if (str2.equals("standard") || str2.equals("search")) {
                return false;
            }
            availableNames = Collator.getKeywordValuesForLocale("co", uLocale, false);
        } else if (str.equals("ca")) {
            availableNames = Calendar.getKeywordValuesForLocale("ca", uLocale, false);
        } else if (str.equals("nu")) {
            availableNames = NumberingSystem.getAvailableNames();
        }
        if (availableNames.length == 0) {
            return true;
        }
        return Arrays.asList(availableNames).contains(str2);
    }

    public static String d(String str) {
        return !f50666p.containsKey(str) ? str : f50666p.get(str);
    }

    public static String e(String str) {
        Map<String, String> map = f50665o;
        return !map.containsKey(str) ? str : map.get(str);
    }

    public static Object f(String str, Object obj) {
        if (str.equals("ca") && p390z5.d.m(obj)) {
            return d((String) obj);
        }
        if (str.equals("nu") && p390z5.d.m(obj)) {
            return g((String) obj);
        }
        if (str.equals("co") && p390z5.d.m(obj)) {
            return e((String) obj);
        }
        if (str.equals("kn") && p390z5.d.m(obj) && obj.equals("yes")) {
            return p390z5.d.r("true");
        }
        return ((str.equals("kn") || str.equals("kf")) && p390z5.d.m(obj) && obj.equals("no")) ? p390z5.d.r("false") : obj;
    }

    public static String g(String str) {
        return !f50667q.containsKey(str) ? str : f50667q.get(str);
    }
}
