package p177l2;

import Z0.J;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037c1.C;
import p037c1.S;

/* JADX INFO: compiled from: WebvttParserUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f39038a = Pattern.compile("^NOTE([ \t].*)?$");

    public static Matcher a(C c10) {
        String strS;
        while (true) {
            String strS2 = c10.s();
            if (strS2 == null) {
                return null;
            }
            if (f39038a.matcher(strS2).matches()) {
                do {
                    strS = c10.s();
                    if (strS == null) {
                        break;
                    }
                } while (!strS.isEmpty());
            } else {
                Matcher matcher = e.f39012a.matcher(strS2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean b(C c10) {
        String strS = c10.s();
        return strS != null && strS.startsWith("WEBVTT");
    }

    public static float c(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long d(String str) {
        String[] strArrD1 = S.D1(str, "\\.");
        long j10 = 0;
        for (String str2 : S.C1(strArrD1[0], ":")) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (strArrD1.length == 2) {
            j11 += Long.parseLong(strArrD1[1]);
        }
        return j11 * 1000;
    }

    public static void e(C c10) throws J {
        int iF = c10.f();
        if (b(c10)) {
            return;
        }
        c10.U(iF);
        throw J.a("Expected WEBVTT. Got " + c10.s(), null);
    }
}
