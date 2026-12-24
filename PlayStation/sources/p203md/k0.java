package p203md;

import Md.U;
import Nd.u;
import Uc.d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Wc.h;
import Wc.o;
import java.util.List;
import kotlin.jvm.internal.l;
import p081ed.I;
import p277rc.C3181o;
import p323ud.c;

/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f40388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C2991f f40389b;

    /* JADX INFO: compiled from: typeEnhancement.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40390a;

        static {
            int[] iArr = new int[EnumC2996k.values().length];
            try {
                iArr[EnumC2996k.NULLABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2996k.NOT_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40390a = iArr;
        }
    }

    static {
        c ENHANCED_NULLABILITY_ANNOTATION = I.f32148v;
        l.f(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        f40388a = new C2991f(ENHANCED_NULLABILITY_ANNOTATION);
        c ENHANCED_MUTABILITY_ANNOTATION = I.f32149w;
        l.f(ENHANCED_MUTABILITY_ANNOTATION, "ENHANCED_MUTABILITY_ANNOTATION");
        f40389b = new C2991f(ENHANCED_MUTABILITY_ANNOTATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h e(List<? extends h> list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? new o((List<? extends h>) C3181o.P0(list)) : (h) C3181o.D0(list);
        }
        throw new IllegalStateException("At least one Annotations object expected");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1169h f(InterfaceC1169h interfaceC1169h, C2993h c2993h, h0 h0Var) {
        d dVar = d.f9591a;
        if (!i0.a(h0Var) || !(interfaceC1169h instanceof InterfaceC1166e)) {
            return null;
        }
        if (c2993h.e() == EnumC2994i.READ_ONLY && h0Var == h0.FLEXIBLE_LOWER) {
            InterfaceC1166e interfaceC1166e = (InterfaceC1166e) interfaceC1169h;
            if (dVar.c(interfaceC1166e)) {
                return dVar.a(interfaceC1166e);
            }
        }
        if (c2993h.e() != EnumC2994i.MUTABLE || h0Var != h0.FLEXIBLE_UPPER) {
            return null;
        }
        InterfaceC1166e interfaceC1166e2 = (InterfaceC1166e) interfaceC1169h;
        if (dVar.d(interfaceC1166e2)) {
            return dVar.b(interfaceC1166e2);
        }
        return null;
    }

    public static final h g() {
        return f40388a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean h(C2993h c2993h, h0 h0Var) {
        if (!i0.a(h0Var)) {
            return null;
        }
        EnumC2996k enumC2996kF = c2993h.f();
        int i10 = enumC2996kF == null ? -1 : a.f40390a[enumC2996kF.ordinal()];
        if (i10 == 1) {
            return Boolean.TRUE;
        }
        if (i10 != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    public static final boolean i(U u10) {
        l.g(u10, "<this>");
        return l0.c(u.f6374a, u10);
    }
}
