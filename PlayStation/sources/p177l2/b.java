package p177l2;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p037c1.C;
import p037c1.C1774a;
import p037c1.C1780g;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: WebvttCssParser.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f38988c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f38989d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f38990a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f38991b = new StringBuilder();

    private void a(c cVar, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f38988c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                cVar.z((String) C1774a.f(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrC1 = S.C1(str, "\\.");
        String str2 = strArrC1[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            cVar.y(str2.substring(0, iIndexOf2));
            cVar.x(str2.substring(iIndexOf2 + 1));
        } else {
            cVar.y(str2);
        }
        if (strArrC1.length > 1) {
            cVar.w((String[]) S.i1(strArrC1, 1, strArrC1.length));
        }
    }

    private static boolean b(C c10) {
        int iF = c10.f();
        int iG = c10.g();
        byte[] bArrE = c10.e();
        if (iF + 2 > iG) {
            return false;
        }
        int i10 = iF + 1;
        if (bArrE[iF] != 47) {
            return false;
        }
        int i11 = iF + 2;
        if (bArrE[i10] != 42) {
            return false;
        }
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iG) {
                c10.V(iG - c10.f());
                return true;
            }
            if (((char) bArrE[i11]) == '*' && ((char) bArrE[i12]) == '/') {
                i11 += 2;
                iG = i11;
            } else {
                i11 = i12;
            }
        }
    }

    private static boolean c(C c10) {
        char cK = k(c10, c10.f());
        if (cK != '\t' && cK != '\n' && cK != '\f' && cK != '\r' && cK != ' ') {
            return false;
        }
        c10.V(1);
        return true;
    }

    private static void e(String str, c cVar) {
        Matcher matcher = f38989d.matcher(S8.b.e(str));
        if (!matcher.matches()) {
            r.i("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) C1774a.f(matcher.group(2));
        str2.hashCode();
        switch (str2) {
            case "%":
                cVar.t(3);
                break;
            case "em":
                cVar.t(2);
                break;
            case "px":
                cVar.t(1);
                break;
            default:
                throw new IllegalStateException();
        }
        cVar.s(Float.parseFloat((String) C1774a.f(matcher.group(1))));
    }

    private static String f(C c10, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int iF = c10.f();
        int iG = c10.g();
        while (iF < iG && !z10) {
            char c11 = (char) c10.e()[iF];
            if ((c11 < 'A' || c11 > 'Z') && ((c11 < 'a' || c11 > 'z') && !((c11 >= '0' && c11 <= '9') || c11 == '#' || c11 == '-' || c11 == '.' || c11 == '_'))) {
                z10 = true;
            } else {
                iF++;
                sb2.append(c11);
            }
        }
        c10.V(iF - c10.f());
        return sb2.toString();
    }

    static String g(C c10, StringBuilder sb2) {
        n(c10);
        if (c10.a() == 0) {
            return null;
        }
        String strF = f(c10, sb2);
        if (!"".equals(strF)) {
            return strF;
        }
        return "" + ((char) c10.H());
    }

    private static String h(C c10, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = false;
        while (!z10) {
            int iF = c10.f();
            String strG = g(c10, sb2);
            if (strG == null) {
                return null;
            }
            if ("}".equals(strG) || ";".equals(strG)) {
                c10.U(iF);
                z10 = true;
            } else {
                sb3.append(strG);
            }
        }
        return sb3.toString();
    }

    private static String i(C c10, StringBuilder sb2) {
        n(c10);
        if (c10.a() < 5 || !"::cue".equals(c10.E(5))) {
            return null;
        }
        int iF = c10.f();
        String strG = g(c10, sb2);
        if (strG == null) {
            return null;
        }
        if ("{".equals(strG)) {
            c10.U(iF);
            return "";
        }
        String strL = "(".equals(strG) ? l(c10) : null;
        if (")".equals(g(c10, sb2))) {
            return strL;
        }
        return null;
    }

    private static void j(C c10, c cVar, StringBuilder sb2) {
        n(c10);
        String strF = f(c10, sb2);
        if (!"".equals(strF) && ":".equals(g(c10, sb2))) {
            n(c10);
            String strH = h(c10, sb2);
            if (strH == null || "".equals(strH)) {
                return;
            }
            int iF = c10.f();
            String strG = g(c10, sb2);
            if (!";".equals(strG)) {
                if (!"}".equals(strG)) {
                    return;
                } else {
                    c10.U(iF);
                }
            }
            if ("color".equals(strF)) {
                cVar.q(C1780g.b(strH));
                return;
            }
            if ("background-color".equals(strF)) {
                cVar.n(C1780g.b(strH));
                return;
            }
            boolean z10 = true;
            if ("ruby-position".equals(strF)) {
                if ("over".equals(strH)) {
                    cVar.v(1);
                    return;
                } else {
                    if ("under".equals(strH)) {
                        cVar.v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strF)) {
                if (!"all".equals(strH) && !strH.startsWith("digits")) {
                    z10 = false;
                }
                cVar.p(z10);
                return;
            }
            if ("text-decoration".equals(strF)) {
                if ("underline".equals(strH)) {
                    cVar.A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strF)) {
                cVar.r(strH);
                return;
            }
            if ("font-weight".equals(strF)) {
                if ("bold".equals(strH)) {
                    cVar.o(true);
                }
            } else if ("font-style".equals(strF)) {
                if ("italic".equals(strH)) {
                    cVar.u(true);
                }
            } else if ("font-size".equals(strF)) {
                e(strH, cVar);
            }
        }
    }

    private static char k(C c10, int i10) {
        return (char) c10.e()[i10];
    }

    private static String l(C c10) {
        int iF = c10.f();
        int iG = c10.g();
        boolean z10 = false;
        while (iF < iG && !z10) {
            int i10 = iF + 1;
            z10 = ((char) c10.e()[iF]) == ')';
            iF = i10;
        }
        return c10.E((iF - 1) - c10.f()).trim();
    }

    static void m(C c10) {
        while (!TextUtils.isEmpty(c10.s())) {
        }
    }

    static void n(C c10) {
        while (true) {
            for (boolean z10 = true; c10.a() > 0 && z10; z10 = false) {
                if (!c(c10) && !b(c10)) {
                }
            }
            return;
        }
    }

    public List<c> d(C c10) {
        this.f38991b.setLength(0);
        int iF = c10.f();
        m(c10);
        this.f38990a.S(c10.e(), c10.f());
        this.f38990a.U(iF);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strI = i(this.f38990a, this.f38991b);
            if (strI == null) {
                return arrayList;
            }
            if (!"{".equals(g(this.f38990a, this.f38991b))) {
                return arrayList;
            }
            c cVar = new c();
            a(cVar, strI);
            String str = null;
            boolean z10 = false;
            while (!z10) {
                int iF2 = this.f38990a.f();
                String strG = g(this.f38990a, this.f38991b);
                boolean z11 = strG == null || "}".equals(strG);
                if (!z11) {
                    this.f38990a.U(iF2);
                    j(this.f38990a, cVar, this.f38991b);
                }
                str = strG;
                z10 = z11;
            }
            if ("}".equals(str)) {
                arrayList.add(cVar);
            }
        }
    }
}
