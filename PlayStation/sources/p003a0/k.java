package p003a0;

import A.InterfaceC0628m0;
import A.j1;
import U.AbstractC1124s;
import U.K0;
import W.i;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p020b0.p0;
import p020b0.q0;
import p036c0.b;
import p340w0.f;
import p354x.C;
import p354x.C3236g0;

/* JADX INFO: compiled from: VideoConfigUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Map<Integer, q0>> f12989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j1 f12990b;

    static {
        HashMap map = new HashMap();
        f12989a = map;
        f12990b = j1.UPTIME;
        HashMap map2 = new HashMap();
        q0 q0Var = q0.f21708a;
        map2.put(1, q0Var);
        q0 q0Var2 = q0.f21710c;
        map2.put(2, q0Var2);
        q0 q0Var3 = q0.f21711d;
        map2.put(4096, q0Var3);
        map2.put(8192, q0Var3);
        HashMap map3 = new HashMap();
        map3.put(1, q0Var);
        map3.put(2, q0Var2);
        map3.put(4096, q0Var3);
        map3.put(8192, q0Var3);
        HashMap map4 = new HashMap();
        map4.put(1, q0Var);
        map4.put(4, q0Var2);
        map4.put(4096, q0Var3);
        map4.put(16384, q0Var3);
        map4.put(2, q0Var);
        map4.put(8, q0Var2);
        map4.put(8192, q0Var3);
        map4.put(32768, q0Var3);
        HashMap map5 = new HashMap();
        map5.put(256, q0Var2);
        map5.put(512, q0.f21709b);
        map.put("video/hevc", map2);
        map.put("video/av01", map3);
        map.put("video/x-vnd.on2.vp9", map4);
        map.put("video/dolby-vision", map5);
    }

    private static String a(C c10) {
        int iB = c10.b();
        if (iB == 1) {
            return "video/avc";
        }
        if (iB == 3 || iB == 4 || iB == 5) {
            return "video/hevc";
        }
        if (iB == 6) {
            return "video/dolby-vision";
        }
        throw new UnsupportedOperationException("Unsupported dynamic range: " + c10 + "\nNo supported default mime type available.");
    }

    public static q0 b(String str, int i10) {
        q0 q0Var;
        Map<Integer, q0> map = f12989a.get(str);
        if (map != null && (q0Var = map.get(Integer.valueOf(i10))) != null) {
            return q0Var;
        }
        C3236g0.l("VideoConfigUtil", String.format("Unsupported mime type %s or profile level %d. Data space is unspecified.", str, Integer.valueOf(i10)));
        return q0.f21708a;
    }

    public static p0 c(n nVar, j1 j1Var, K0 k10, Size size, C c10, Range<Integer> range) {
        InterfaceC0628m0.c cVarD = nVar.d();
        return (p0) (cVarD != null ? new m(nVar.a(), j1Var, k10, size, cVarD, c10, range) : new l(nVar.a(), j1Var, k10, size, c10, range)).get();
    }

    public static n d(AbstractC1124s abstractC1124s, C c10, i iVar) {
        InterfaceC0628m0.c next;
        f.j(c10.e(), "Dynamic range must be a fully specified dynamic range [provided dynamic range: " + c10 + "]");
        String strH = AbstractC1124s.h(abstractC1124s.c());
        if (iVar != null) {
            Set<Integer> setC = b.c(c10);
            Set<Integer> setB = b.b(c10);
            Iterator<InterfaceC0628m0.c> it = iVar.d().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (setC.contains(Integer.valueOf(next.g())) && setB.contains(Integer.valueOf(next.b()))) {
                        String strI = next.i();
                        if (Objects.equals(strH, strI)) {
                            C3236g0.a("VideoConfigUtil", "MediaSpec video mime matches EncoderProfiles. Using EncoderProfiles to derive VIDEO settings [mime type: " + strH + "]");
                        } else if (abstractC1124s.c() == -1) {
                            C3236g0.a("VideoConfigUtil", "MediaSpec contains OUTPUT_FORMAT_AUTO. Using CamcorderProfile to derive VIDEO settings [mime type: " + strH + ", dynamic range: " + c10 + "]");
                        }
                        strH = strI;
                    }
                } else {
                    next = null;
                }
            }
        } else {
            next = null;
        }
        if (next == null) {
            if (abstractC1124s.c() == -1) {
                strH = a(c10);
            }
            if (iVar == null) {
                C3236g0.a("VideoConfigUtil", "No EncoderProfiles present. May rely on fallback defaults to derive VIDEO settings [chosen mime type: " + strH + ", dynamic range: " + c10 + "]");
            } else {
                C3236g0.a("VideoConfigUtil", "No video EncoderProfile is compatible with requested output format and dynamic range. May rely on fallback defaults to derive VIDEO settings [chosen mime type: " + strH + ", dynamic range: " + c10 + "]");
            }
        }
        n.a aVarC = n.c(strH);
        if (next != null) {
            aVarC.c(next);
        }
        return aVarC.b();
    }

    public static int e(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Range<Integer> range) {
        int iDoubleValue = (int) (((double) i10) * new Rational(i11, i12).doubleValue() * new Rational(i13, i14).doubleValue() * new Rational(i15, i16).doubleValue() * new Rational(i17, i18).doubleValue());
        String str = C3236g0.f("VideoConfigUtil") ? String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) * Frame Rate Ratio(%d / %d) * Width Ratio(%d / %d) * Height Ratio(%d / %d) = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(iDoubleValue)) : "";
        if (!K0.f9032b.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(iDoubleValue));
            int iIntValue = num.intValue();
            if (C3236g0.f("VideoConfigUtil")) {
                str = str + String.format("\nClamped to range %s -> %dbps", range, num);
            }
            iDoubleValue = iIntValue;
        }
        C3236g0.a("VideoConfigUtil", str);
        return iDoubleValue;
    }

    public static p0 f(InterfaceC0628m0.c cVar) {
        return p0.d().h(cVar.i()).i(cVar.j()).j(new Size(cVar.k(), cVar.h())).e(cVar.f()).b(cVar.c()).g(f12990b).a();
    }
}
