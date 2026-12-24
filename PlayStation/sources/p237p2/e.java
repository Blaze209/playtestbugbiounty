package p237p2;

import Z0.C1276u;
import Z0.I;
import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Locale;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: DefaultTrackNameProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f42290a;

    public e(Resources resources) {
        this.f42290a = (Resources) C1774a.f(resources);
    }

    private String b(C1276u c1276u) {
        int i10 = c1276u.f12313B;
        if (i10 == -1 || i10 < 1) {
            return "";
        }
        if (i10 == 1) {
            return this.f42290a.getString(l.f42330j);
        }
        if (i10 == 2) {
            return this.f42290a.getString(l.f42338r);
        }
        if (i10 == 6 || i10 == 7) {
            return this.f42290a.getString(l.f42340t);
        }
        return i10 != 8 ? this.f42290a.getString(l.f42339s) : this.f42290a.getString(l.f42341u);
    }

    private String c(C1276u c1276u) {
        int i10 = c1276u.f12332i;
        return i10 == -1 ? "" : this.f42290a.getString(l.f42329i, Float.valueOf(i10 / 1000000.0f));
    }

    private String d(C1276u c1276u) {
        return TextUtils.isEmpty(c1276u.f12325b) ? "" : c1276u.f12325b;
    }

    private String e(C1276u c1276u) {
        String strJ = j(f(c1276u), h(c1276u));
        return TextUtils.isEmpty(strJ) ? d(c1276u) : strJ;
    }

    private String f(C1276u c1276u) {
        String str = c1276u.f12327d;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = S.f22447a >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
        Locale localeC0 = S.c0();
        String displayName = localeForLanguageTag.getDisplayName(localeC0);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeC0) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    private String g(C1276u c1276u) {
        int i10 = c1276u.f12343t;
        int i11 = c1276u.f12344u;
        return (i10 == -1 || i11 == -1) ? "" : this.f42290a.getString(l.f42331k, Integer.valueOf(i10), Integer.valueOf(i11));
    }

    private String h(C1276u c1276u) {
        String string = (c1276u.f12329f & 2) != 0 ? this.f42290a.getString(l.f42332l) : "";
        if ((c1276u.f12329f & 4) != 0) {
            string = j(string, this.f42290a.getString(l.f42335o));
        }
        if ((c1276u.f12329f & 8) != 0) {
            string = j(string, this.f42290a.getString(l.f42334n));
        }
        return (c1276u.f12329f & 1088) != 0 ? j(string, this.f42290a.getString(l.f42333m)) : string;
    }

    private static int i(C1276u c1276u) {
        int iK = I.k(c1276u.f12337n);
        if (iK != -1) {
            return iK;
        }
        if (I.n(c1276u.f12333j) != null) {
            return 2;
        }
        if (I.c(c1276u.f12333j) != null) {
            return 1;
        }
        if (c1276u.f12343t == -1 && c1276u.f12344u == -1) {
            return (c1276u.f12313B == -1 && c1276u.f12314C == -1) ? -1 : 1;
        }
        return 2;
    }

    private String j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.f42290a.getString(l.f42328h, string, str);
            }
        }
        return string;
    }

    @Override // p237p2.n
    public String a(C1276u c1276u) {
        String strJ;
        int i10 = i(c1276u);
        if (i10 == 2) {
            strJ = j(h(c1276u), g(c1276u), c(c1276u));
        } else {
            strJ = i10 == 1 ? j(e(c1276u), b(c1276u), c(c1276u)) : e(c1276u);
        }
        if (strJ.length() != 0) {
            return strJ;
        }
        String str = c1276u.f12327d;
        return (str == null || str.trim().isEmpty()) ? this.f42290a.getString(l.f42342v) : this.f42290a.getString(l.f42343w, str);
    }
}
