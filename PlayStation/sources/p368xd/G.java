package p368xd;

import java.util.List;
import kotlin.jvm.internal.l;
import p323ud.d;
import p323ud.f;

/* JADX INFO: compiled from: RenderingUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class G {
    public static final String a(d dVar) {
        l.g(dVar, "<this>");
        List<f> listH = dVar.h();
        l.f(listH, "pathSegments(...)");
        return c(listH);
    }

    public static final String b(f fVar) {
        l.g(fVar, "<this>");
        if (!e(fVar)) {
            String strD = fVar.d();
            l.f(strD, "asString(...)");
            return strD;
        }
        StringBuilder sb2 = new StringBuilder();
        String strD2 = fVar.d();
        l.f(strD2, "asString(...)");
        sb2.append('`' + strD2);
        sb2.append('`');
        return sb2.toString();
    }

    public static final String c(List<f> pathSegments) {
        l.g(pathSegments, "pathSegments");
        StringBuilder sb2 = new StringBuilder();
        for (f fVar : pathSegments) {
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(b(fVar));
        }
        String string = sb2.toString();
        l.f(string, "toString(...)");
        return string;
    }

    public static final String d(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        l.g(lowerRendered, "lowerRendered");
        l.g(lowerPrefix, "lowerPrefix");
        l.g(upperRendered, "upperRendered");
        l.g(upperPrefix, "upperPrefix");
        l.g(foldedPrefix, "foldedPrefix");
        if (Zd.l.H(lowerRendered, lowerPrefix, false, 2, null) && Zd.l.H(upperRendered, upperPrefix, false, 2, null)) {
            String strSubstring = lowerRendered.substring(lowerPrefix.length());
            l.f(strSubstring, "substring(...)");
            String strSubstring2 = upperRendered.substring(upperPrefix.length());
            l.f(strSubstring2, "substring(...)");
            String str = foldedPrefix + strSubstring;
            if (l.c(strSubstring, strSubstring2)) {
                return str;
            }
            if (f(strSubstring, strSubstring2)) {
                return str + '!';
            }
        }
        return null;
    }

    private static final boolean e(f fVar) {
        String strD = fVar.d();
        l.f(strD, "asString(...)");
        if (!B.f49669a.contains(strD)) {
            for (int i10 = 0; i10 < strD.length(); i10++) {
                char cCharAt = strD.charAt(i10);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strD.length() != 0 && Character.isJavaIdentifierStart(strD.codePointAt(0))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x003e  */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x003e, please report this as an issue */
    public static final boolean f(String lower, String upper) {
        l.g(lower, "lower");
        l.g(upper, "upper");
        if (!l.c(lower, Zd.l.B(upper, "?", "", false, 4, null))) {
            if (Zd.l.s(upper, "?", false, 2, null)) {
                if (!l.c(lower + '?', upper)) {
                    if (l.c('(' + lower + ")?", upper)) {
                        return false;
                    }
                }
            } else {
                if (l.c('(' + lower + ")?", upper)) {
                    return false;
                }
            }
        }
        return true;
    }
}
