package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h f16254b = a(new Locale[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f16255a;

    /* JADX INFO: compiled from: LocaleListCompat.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Locale[] f16256a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }

        private static boolean b(Locale locale) {
            for (Locale locale2 : f16256a) {
                if (locale2.equals(locale)) {
                    return true;
                }
            }
            return false;
        }

        static boolean c(Locale locale, Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage()) || b(locale) || b(locale2)) {
                return false;
            }
            String strA = androidx.core.text.c.a(locale);
            if (!strA.isEmpty()) {
                return strA.equals(androidx.core.text.c.a(locale2));
            }
            String country = locale.getCountry();
            return country.isEmpty() || country.equals(locale2.getCountry());
        }
    }

    /* JADX INFO: compiled from: LocaleListCompat.java */
    static class b {
        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        static LocaleList b() {
            return LocaleList.getAdjustedDefault();
        }

        static LocaleList c() {
            return LocaleList.getDefault();
        }
    }

    private h(i iVar) {
        this.f16255a = iVar;
    }

    public static h a(Locale... localeArr) {
        return i(b.a(localeArr));
    }

    public static h b(String str) {
        if (str == null || str.isEmpty()) {
            return d();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            localeArr[i10] = a.a(strArrSplit[i10]);
        }
        return a(localeArr);
    }

    public static h d() {
        return f16254b;
    }

    public static h i(LocaleList localeList) {
        return new h(new j(localeList));
    }

    public Locale c(int i10) {
        return this.f16255a.get(i10);
    }

    public boolean e() {
        return this.f16255a.isEmpty();
    }

    public boolean equals(Object obj) {
        return (obj instanceof h) && this.f16255a.equals(((h) obj).f16255a);
    }

    public int f() {
        return this.f16255a.size();
    }

    public String g() {
        return this.f16255a.a();
    }

    public Object h() {
        return this.f16255a.b();
    }

    public int hashCode() {
        return this.f16255a.hashCode();
    }

    public String toString() {
        return this.f16255a.toString();
    }
}
