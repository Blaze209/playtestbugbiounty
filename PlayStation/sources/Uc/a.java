package Uc;

import Vc.C1180t;
import Vc.F;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1186z;
import Vc.i0;
import Yc.O;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: CloneableClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Fd.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0136a f9567e = new C0136a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final p323ud.f f9568f;

    /* JADX INFO: renamed from: Uc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CloneableClassScope.kt */
    public static final class C0136a {
        public /* synthetic */ C0136a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p323ud.f a() {
            return a.f9568f;
        }

        private C0136a() {
        }
    }

    static {
        p323ud.f fVarJ = p323ud.f.j("clone");
        kotlin.jvm.internal.l.f(fVarJ, "identifier(...)");
        f9568f = fVarJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Ld.n storageManager, InterfaceC1166e containingClass) {
        super(storageManager, containingClass);
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(containingClass, "containingClass");
    }

    @Override // Fd.f
    protected List<InterfaceC1186z> j() {
        O oL1 = O.l1(m(), Wc.h.f10353d.b(), f9568f, InterfaceC1163b.a.DECLARATION, i0.f10124a);
        oL1.R0(null, m().J0(), C3181o.l(), C3181o.l(), C3181o.l(), Cd.e.m(m()).i(), F.OPEN, C1180t.f10134c);
        return C3181o.e(oL1);
    }
}
