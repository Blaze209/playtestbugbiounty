package Uc;

import Vc.InterfaceC1166e;
import java.util.Collection;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: JavaToKotlinClassMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f9591a = new d();

    private d() {
    }

    public static /* synthetic */ InterfaceC1166e f(d dVar, p323ud.c cVar, Sc.j jVar, Integer num, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        return dVar.e(cVar, jVar, num);
    }

    public final InterfaceC1166e a(InterfaceC1166e mutable) {
        kotlin.jvm.internal.l.g(mutable, "mutable");
        p323ud.c cVarO = c.f9571a.o(p383yd.i.m(mutable));
        if (cVarO != null) {
            InterfaceC1166e interfaceC1166eO = Cd.e.m(mutable).o(cVarO);
            kotlin.jvm.internal.l.f(interfaceC1166eO, "getBuiltInClassByFqName(...)");
            return interfaceC1166eO;
        }
        throw new IllegalArgumentException("Given class " + mutable + " is not a mutable collection");
    }

    public final InterfaceC1166e b(InterfaceC1166e readOnly) {
        kotlin.jvm.internal.l.g(readOnly, "readOnly");
        p323ud.c cVarP = c.f9571a.p(p383yd.i.m(readOnly));
        if (cVarP != null) {
            InterfaceC1166e interfaceC1166eO = Cd.e.m(readOnly).o(cVarP);
            kotlin.jvm.internal.l.f(interfaceC1166eO, "getBuiltInClassByFqName(...)");
            return interfaceC1166eO;
        }
        throw new IllegalArgumentException("Given class " + readOnly + " is not a read-only collection");
    }

    public final boolean c(InterfaceC1166e mutable) {
        kotlin.jvm.internal.l.g(mutable, "mutable");
        return c.f9571a.k(p383yd.i.m(mutable));
    }

    public final boolean d(InterfaceC1166e readOnly) {
        kotlin.jvm.internal.l.g(readOnly, "readOnly");
        return c.f9571a.l(p383yd.i.m(readOnly));
    }

    public final InterfaceC1166e e(p323ud.c fqName, Sc.j builtIns, Integer num) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        p323ud.b bVarM = (num == null || !kotlin.jvm.internal.l.c(fqName, c.f9571a.h())) ? c.f9571a.m(fqName) : Sc.p.a(num.intValue());
        if (bVarM != null) {
            return builtIns.o(bVarM.a());
        }
        return null;
    }

    public final Collection<InterfaceC1166e> g(p323ud.c fqName, Sc.j builtIns) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        InterfaceC1166e interfaceC1166eF = f(this, fqName, builtIns, null, 4, null);
        if (interfaceC1166eF == null) {
            return Q.d();
        }
        p323ud.c cVarP = c.f9571a.p(Cd.e.p(interfaceC1166eF));
        return cVarP == null ? Q.c(interfaceC1166eF) : C3181o.o(interfaceC1166eF, builtIns.o(cVarP));
    }
}
