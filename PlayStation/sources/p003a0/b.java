package p003a0;

import A.InterfaceC0628m0;
import A.j1;
import U.AbstractC1096a;
import U.AbstractC1124s;
import W.i;
import X.AbstractC1187a;
import X.n;
import android.util.Range;
import android.util.Rational;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;
import p020b0.AbstractC1711a;
import p354x.C3236g0;

/* JADX INFO: compiled from: AudioConfigUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(int i10, Integer num, Integer num2) {
        int iAbs = Math.abs(num.intValue() - i10) - Math.abs(num2.intValue() - i10);
        return (int) (iAbs == 0 ? Math.signum(num.intValue() - num2.intValue()) : Math.signum(iAbs));
    }

    public static AbstractC1711a c(e eVar, j1 j1Var, AbstractC1187a abstractC1187a, AbstractC1096a abstractC1096a) {
        InterfaceC0628m0.a aVarD = eVar.d();
        return (AbstractC1711a) (aVarD != null ? new c(eVar.a(), eVar.b(), j1Var, abstractC1096a, abstractC1187a, aVarD) : new d(eVar.a(), eVar.b(), j1Var, abstractC1096a, abstractC1187a)).get();
    }

    public static e d(AbstractC1124s abstractC1124s, i iVar) {
        InterfaceC0628m0.a aVarJ;
        String strE = AbstractC1124s.e(abstractC1124s.c());
        int iF = AbstractC1124s.f(abstractC1124s.c());
        if (iVar == null || iVar.j() == null) {
            aVarJ = null;
        } else {
            aVarJ = iVar.j();
            String strE2 = aVarJ.e();
            int iF2 = aVarJ.f();
            if (Objects.equals(strE2, "audio/none")) {
                C3236g0.a("AudioConfigUtil", "EncoderProfiles contains undefined AUDIO mime type so cannot be used. May rely on fallback defaults to derive settings [chosen mime type: " + strE + "(profile: " + iF + ")]");
            } else if (abstractC1124s.c() == -1) {
                C3236g0.a("AudioConfigUtil", "MediaSpec contains OUTPUT_FORMAT_AUTO. Using EncoderProfiles to derive AUDIO settings [mime type: " + strE2 + "(profile: " + iF2 + ")]");
                strE = strE2;
                iF = iF2;
            } else if (Objects.equals(strE, strE2) && iF == iF2) {
                C3236g0.a("AudioConfigUtil", "MediaSpec audio mime/profile matches EncoderProfiles. Using EncoderProfiles to derive AUDIO settings [mime type: " + strE2 + "(profile: " + iF + ")]");
                strE = strE2;
            } else {
                C3236g0.a("AudioConfigUtil", "MediaSpec audio mime or profile does not match EncoderProfiles, so EncoderProfiles settings cannot be used. May rely on fallback defaults to derive AUDIO settings [EncoderProfiles mime type: " + strE2 + "(profile: " + iF2 + "), chosen mime type: " + strE + "(profile: " + iF + ")]");
            }
            aVarJ = null;
        }
        e.a aVarA = e.c(strE).a(iF);
        if (aVarJ != null) {
            aVarA.c(aVarJ);
        }
        return aVarA.b();
    }

    public static AbstractC1187a e(e eVar, AbstractC1096a abstractC1096a) {
        InterfaceC0628m0.a aVarD = eVar.d();
        return (AbstractC1187a) (aVarD != null ? new f(abstractC1096a, aVarD) : new g(abstractC1096a)).get();
    }

    static int f(AbstractC1096a abstractC1096a) {
        int iE = abstractC1096a.e();
        if (iE == -1) {
            C3236g0.a("AudioConfigUtil", "Using default AUDIO source: 5");
            return 5;
        }
        C3236g0.a("AudioConfigUtil", "Using provided AUDIO source: " + iE);
        return iE;
    }

    static int g(AbstractC1096a abstractC1096a) {
        int iF = abstractC1096a.f();
        if (iF == -1) {
            C3236g0.a("AudioConfigUtil", "Using default AUDIO source format: 2");
            return 2;
        }
        C3236g0.a("AudioConfigUtil", "Using provided AUDIO source format: " + iF);
        return iF;
    }

    static int h(int i10, int i11, int i12, int i13, int i14, Range<Integer> range) {
        int iDoubleValue = (int) (((double) i10) * new Rational(i11, i12).doubleValue() * new Rational(i13, i14).doubleValue());
        String str = C3236g0.f("AudioConfigUtil") ? String.format("Base Bitrate(%dbps) * Channel Count Ratio(%d / %d) * Sample Rate Ratio(%d / %d) = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(iDoubleValue)) : "";
        if (!AbstractC1096a.f9189a.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(iDoubleValue));
            iDoubleValue = num.intValue();
            if (C3236g0.f("AudioConfigUtil")) {
                str = str + String.format("\nClamped to range %s -> %dbps", range, num);
            }
        }
        C3236g0.a("AudioConfigUtil", str);
        return iDoubleValue;
    }

    static int i(Range<Integer> range, int i10, int i11, final int i12) {
        ArrayList arrayList = null;
        int i13 = 0;
        int iIntValue = i12;
        while (true) {
            if (!range.contains(Integer.valueOf(iIntValue))) {
                C3236g0.a("AudioConfigUtil", "Sample rate " + iIntValue + "Hz is not in target range " + range);
            } else {
                if (n.o(iIntValue, i10, i11)) {
                    return iIntValue;
                }
                C3236g0.a("AudioConfigUtil", "Sample rate " + iIntValue + "Hz is not supported by audio source with channel count " + i10 + " and source format " + i11);
            }
            if (arrayList == null) {
                C3236g0.a("AudioConfigUtil", "Trying common sample rates in proximity order to target " + i12 + "Hz");
                arrayList = new ArrayList(AbstractC1187a.f10495a);
                Collections.sort(arrayList, new Comparator() { // from class: a0.a
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return b.b(i12, (Integer) obj, (Integer) obj2);
                    }
                });
            }
            if (i13 >= arrayList.size()) {
                C3236g0.a("AudioConfigUtil", "No sample rate found in target range or supported by audio source. Falling back to default sample rate of 44100Hz");
                return 44100;
            }
            iIntValue = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }
}
