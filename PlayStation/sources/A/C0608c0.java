package A;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import p354x.C3236g0;

/* JADX INFO: renamed from: A.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConvergenceUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class C0608c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<EnumC0644v> f159a = Collections.unmodifiableSet(EnumSet.of(EnumC0644v.PASSIVE_FOCUSED, EnumC0644v.PASSIVE_NOT_FOCUSED, EnumC0644v.LOCKED_FOCUSED, EnumC0644v.LOCKED_NOT_FOCUSED));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<EnumC0648x> f160b = Collections.unmodifiableSet(EnumSet.of(EnumC0648x.CONVERGED, EnumC0648x.UNKNOWN));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<EnumC0640t> f161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<EnumC0640t> f162d;

    static {
        EnumC0640t enumC0640t = EnumC0640t.CONVERGED;
        EnumC0640t enumC0640t2 = EnumC0640t.FLASH_REQUIRED;
        EnumC0640t enumC0640t3 = EnumC0640t.UNKNOWN;
        Set<EnumC0640t> setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(enumC0640t, enumC0640t2, enumC0640t3));
        f161c = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(enumC0640t2);
        enumSetCopyOf.remove(enumC0640t3);
        f162d = Collections.unmodifiableSet(enumSetCopyOf);
    }

    public static boolean a(InterfaceC0652z interfaceC0652z, boolean z10) {
        boolean z11 = interfaceC0652z.h() == EnumC0642u.OFF || interfaceC0652z.h() == EnumC0642u.UNKNOWN || f159a.contains(interfaceC0652z.l());
        boolean z12 = interfaceC0652z.k() == EnumC0638s.OFF;
        boolean z13 = !z10 ? !(z12 || f161c.contains(interfaceC0652z.i())) : !(z12 || f162d.contains(interfaceC0652z.i()));
        boolean z14 = interfaceC0652z.g() == EnumC0646w.OFF || f160b.contains(interfaceC0652z.e());
        C3236g0.a("ConvergenceUtils", "checkCaptureResult, AE=" + interfaceC0652z.i() + " AF =" + interfaceC0652z.l() + " AWB=" + interfaceC0652z.e());
        return z11 && z13 && z14;
    }
}
