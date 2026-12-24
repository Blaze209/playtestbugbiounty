package p383yd;

import Cd.e;
import Fd.d;
import Fd.k;
import Fd.n;
import Vc.F;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.O;
import Vc.m0;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p323ud.f;

/* JADX INFO: compiled from: SealedClassInheritorsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f50066a = new a();

    /* JADX INFO: renamed from: yd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    public static final class C0596a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return p322uc.a.d(e.o((InterfaceC1166e) t10).b(), e.o((InterfaceC1166e) t11).b());
        }
    }

    private a() {
    }

    private static final void b(InterfaceC1166e interfaceC1166e, LinkedHashSet<InterfaceC1166e> linkedHashSet, k kVar, boolean z10) {
        for (InterfaceC1174m interfaceC1174m : n.a.a(kVar, d.f2576t, null, 2, null)) {
            if (interfaceC1174m instanceof InterfaceC1166e) {
                InterfaceC1166e interfaceC1166eS = (InterfaceC1166e) interfaceC1174m;
                if (interfaceC1166eS.J()) {
                    f name = interfaceC1166eS.getName();
                    l.f(name, "getName(...)");
                    InterfaceC1169h interfaceC1169hG = kVar.g(name, p065dd.d.WHEN_GET_ALL_DESCRIPTORS);
                    interfaceC1166eS = interfaceC1169hG instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hG : interfaceC1169hG instanceof m0 ? ((m0) interfaceC1169hG).s() : null;
                }
                if (interfaceC1166eS != null) {
                    if (i.z(interfaceC1166eS, interfaceC1166e)) {
                        linkedHashSet.add(interfaceC1166eS);
                    }
                    if (z10) {
                        k kVarY0 = interfaceC1166eS.y0();
                        l.f(kVarY0, "getUnsubstitutedInnerClassesScope(...)");
                        b(interfaceC1166e, linkedHashSet, kVarY0, z10);
                    }
                }
            }
        }
    }

    public Collection<InterfaceC1166e> a(InterfaceC1166e sealedClass, boolean z10) {
        InterfaceC1174m next;
        InterfaceC1174m interfaceC1174mB;
        l.g(sealedClass, "sealedClass");
        if (sealedClass.m() != F.SEALED) {
            return C3181o.l();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z10) {
            Iterator<InterfaceC1174m> it = e.u(sealedClass).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(next instanceof O));
            interfaceC1174mB = next;
        } else {
            interfaceC1174mB = sealedClass.b();
        }
        if (interfaceC1174mB instanceof O) {
            b(sealedClass, linkedHashSet, ((O) interfaceC1174mB).r(), z10);
        }
        k kVarY0 = sealedClass.y0();
        l.f(kVarY0, "getUnsubstitutedInnerClassesScope(...)");
        b(sealedClass, linkedHashSet, kVarY0, true);
        return C3181o.J0(linkedHashSet, new C0596a());
    }
}
