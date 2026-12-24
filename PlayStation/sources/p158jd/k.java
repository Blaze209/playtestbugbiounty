package p158jd;

import Md.AbstractC0880f0;
import Md.D0;
import Md.E0;
import Md.InterfaceC0878e0;
import Md.K;
import Md.U;
import Md.u0;
import Nd.e;
import Nd.g;
import Rd.d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p368xd.n;
import p368xd.w;

/* JADX INFO: compiled from: RawType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends K implements InterfaceC0878e0 {
    private k(AbstractC0880f0 abstractC0880f0, AbstractC0880f0 abstractC0880f1, boolean z10) {
        super(abstractC0880f0, abstractC0880f1);
        if (z10) {
            return;
        }
        e.f6346a.b(abstractC0880f0, abstractC0880f1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence b1(String it) {
        l.g(it, "it");
        return "(raw) " + it;
    }

    private static final boolean c1(String str, String str2) {
        return l.c(str, Zd.l.q0(str2, "out ")) || l.c(str2, "*");
    }

    private static final List<String> d1(n nVar, U u10) {
        List<E0> listL0 = u10.L0();
        ArrayList arrayList = new ArrayList(C3181o.w(listL0, 10));
        Iterator<T> it = listL0.iterator();
        while (it.hasNext()) {
            arrayList.add(nVar.V((E0) it.next()));
        }
        return arrayList;
    }

    private static final String e1(String str, String str2) {
        if (!Zd.l.L(str, '<', false, 2, null)) {
            return str;
        }
        return Zd.l.U0(str, '<', null, 2, null) + '<' + str2 + '>' + Zd.l.Q0(str, '>', null, 2, null);
    }

    @Override // Md.K
    public AbstractC0880f0 U0() {
        return V0();
    }

    @Override // Md.K
    public String X0(n renderer, w options) {
        p262qc.n nVar;
        l.g(renderer, "renderer");
        l.g(options, "options");
        String strU = renderer.U(V0());
        String strU2 = renderer.U(W0());
        if (options.p()) {
            return "raw (" + strU + ".." + strU2 + ')';
        }
        if (W0().L0().isEmpty()) {
            return renderer.R(strU, strU2, d.n(this));
        }
        List<String> listD1 = d1(renderer, V0());
        List<String> listD2 = d1(renderer, W0());
        String strP0 = C3181o.p0(listD1, ", ", null, null, 0, null, j.f37741q, 30, null);
        List listW0 = C3181o.W0(listD1, listD2);
        if (listW0 != null && listW0.isEmpty()) {
            strU2 = e1(strU2, strP0);
            break;
        }
        Iterator it = listW0.iterator();
        do {
            if (!it.hasNext()) {
                strU2 = e1(strU2, strP0);
                break;
            }
            nVar = (p262qc.n) it.next();
        } while (c1((String) nVar.c(), (String) nVar.d()));
        String strE1 = e1(strU, strP0);
        return l.c(strE1, strU2) ? strE1 : renderer.R(strE1, strU2, d.n(this));
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public k R0(boolean z10) {
        return new k(V0().R0(z10), W0().R0(z10));
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public K X0(g kotlinTypeRefiner) {
        l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        U uA = kotlinTypeRefiner.a(V0());
        l.e(uA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        U uA2 = kotlinTypeRefiner.a(W0());
        l.e(uA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new k((AbstractC0880f0) uA, (AbstractC0880f0) uA2, true);
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public k T0(u0 newAttributes) {
        l.g(newAttributes, "newAttributes");
        return new k(V0().T0(newAttributes), W0().T0(newAttributes));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Md.K, Md.U
    public Fd.k r() {
        InterfaceC1169h interfaceC1169hT = N0().t();
        D0 d10 = null;
        Object[] objArr = 0;
        InterfaceC1166e interfaceC1166e = interfaceC1169hT instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hT : null;
        if (interfaceC1166e != null) {
            Fd.k kVarH0 = interfaceC1166e.h0(new i(d10, 1, objArr == true ? 1 : 0));
            l.f(kVarH0, "getMemberScope(...)");
            return kVarH0;
        }
        throw new IllegalStateException(("Incorrect classifier: " + N0().t()).toString());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(AbstractC0880f0 lowerBound, AbstractC0880f0 upperBound) {
        this(lowerBound, upperBound, false);
        l.g(lowerBound, "lowerBound");
        l.g(upperBound, "upperBound");
    }
}
