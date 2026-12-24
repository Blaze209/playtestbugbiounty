package p117h2;

import W8.f;
import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037c1.C1774a;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: SsaStyle.java */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f35442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f35443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f35444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f35449j;

    /* JADX INFO: compiled from: SsaStyle.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f35451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f35452c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f35453d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f35454e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f35455f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f35456g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f35457h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f35458i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f35459j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f35460k;

        private a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
            this.f35450a = i10;
            this.f35451b = i11;
            this.f35452c = i12;
            this.f35453d = i13;
            this.f35454e = i14;
            this.f35455f = i15;
            this.f35456g = i16;
            this.f35457h = i17;
            this.f35458i = i18;
            this.f35459j = i19;
            this.f35460k = i20;
        }

        public static a a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            for (int i20 = 0; i20 < strArrSplit.length; i20++) {
                String strE = S8.b.e(strArrSplit[i20].trim());
                strE.hashCode();
                switch (strE) {
                    case "italic":
                        i16 = i20;
                        break;
                    case "underline":
                        i17 = i20;
                        break;
                    case "strikeout":
                        i18 = i20;
                        break;
                    case "primarycolour":
                        i12 = i20;
                        break;
                    case "bold":
                        i15 = i20;
                        break;
                    case "name":
                        i10 = i20;
                        break;
                    case "fontsize":
                        i14 = i20;
                        break;
                    case "borderstyle":
                        i19 = i20;
                        break;
                    case "alignment":
                        i11 = i20;
                        break;
                    case "outlinecolour":
                        i13 = i20;
                        break;
                }
            }
            if (i10 != -1) {
                return new a(i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, strArrSplit.length);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: SsaStyle.java */
    static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f35461c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Pattern f35462d = Pattern.compile(S.K("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Pattern f35463e = Pattern.compile(S.K("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Pattern f35464f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final PointF f35466b;

        private b(int i10, PointF pointF) {
            this.f35465a = i10;
            this.f35466b = pointF;
        }

        private static int a(String str) {
            Matcher matcher = f35464f.matcher(str);
            if (matcher.find()) {
                return c.e((String) C1774a.f(matcher.group(1)));
            }
            return -1;
        }

        public static b b(String str) {
            Matcher matcher = f35461c.matcher(str);
            PointF pointF = null;
            int i10 = -1;
            while (matcher.find()) {
                String str2 = (String) C1774a.f(matcher.group(1));
                try {
                    PointF pointFC = c(str2);
                    if (pointFC != null) {
                        pointF = pointFC;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iA = a(str2);
                    if (iA != -1) {
                        i10 = iA;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i10, pointF);
        }

        private static PointF c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f35462d.matcher(str);
            Matcher matcher2 = f35463e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    r.g("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) C1774a.f(strGroup)).trim()), Float.parseFloat(((String) C1774a.f(strGroup2)).trim()));
        }

        public static String d(String str) {
            return f35461c.matcher(str).replaceAll("");
        }
    }

    private c(String str, int i10, Integer num, Integer num2, float f10, boolean z10, boolean z11, boolean z12, boolean z13, int i11) {
        this.f35440a = str;
        this.f35441b = i10;
        this.f35442c = num;
        this.f35443d = num2;
        this.f35444e = f10;
        this.f35445f = z10;
        this.f35446g = z11;
        this.f35447h = z12;
        this.f35448i = z13;
        this.f35449j = i11;
    }

    public static c b(String str, a aVar) {
        C1774a.a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i10 = aVar.f35460k;
        if (length != i10) {
            r.i("SsaStyle", S.K("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i10), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.f35450a].trim();
            int i11 = aVar.f35451b;
            int iE = i11 != -1 ? e(strArrSplit[i11].trim()) : -1;
            int i12 = aVar.f35452c;
            Integer numH = i12 != -1 ? h(strArrSplit[i12].trim()) : null;
            int i13 = aVar.f35453d;
            Integer numH2 = i13 != -1 ? h(strArrSplit[i13].trim()) : null;
            int i14 = aVar.f35454e;
            float fI = i14 != -1 ? i(strArrSplit[i14].trim()) : -3.4028235E38f;
            int i15 = aVar.f35455f;
            boolean z10 = i15 != -1 && f(strArrSplit[i15].trim());
            int i16 = aVar.f35456g;
            boolean z11 = i16 != -1 && f(strArrSplit[i16].trim());
            int i17 = aVar.f35457h;
            boolean z12 = i17 != -1 && f(strArrSplit[i17].trim());
            int i18 = aVar.f35458i;
            boolean z13 = i18 != -1 && f(strArrSplit[i18].trim());
            int i19 = aVar.f35459j;
            return new c(strTrim, iE, numH, numH2, fI, z10, z11, z12, z13, i19 != -1 ? g(strArrSplit[i19].trim()) : -1);
        } catch (RuntimeException e10) {
            r.j("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e10);
            return null;
        }
    }

    private static boolean c(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private static boolean d(int i10) {
        return i10 == 1 || i10 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            if (c(i10)) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        r.i("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    private static boolean f(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 == 1 || i10 == -1;
        } catch (NumberFormatException e10) {
            r.j("SsaStyle", "Failed to parse boolean value: '" + str + "'", e10);
            return false;
        }
    }

    private static int g(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            if (d(i10)) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        r.i("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    public static Integer h(String str) {
        try {
            long j10 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            C1774a.a(j10 <= 4294967295L);
            return Integer.valueOf(Color.argb(f.d(((j10 >> 24) & 255) ^ 255), f.d(j10 & 255), f.d((j10 >> 8) & 255), f.d((j10 >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            r.j("SsaStyle", "Failed to parse color expression: '" + str + "'", e10);
            return null;
        }
    }

    private static float i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e10) {
            r.j("SsaStyle", "Failed to parse font size: '" + str + "'", e10);
            return -3.4028235E38f;
        }
    }
}
