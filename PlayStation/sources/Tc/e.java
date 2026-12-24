package Tc;

import Md.AbstractC0880f0;
import Md.J0;
import Md.Q0;
import Md.U;
import Sc.i;
import Td.t;
import Vc.C1180t;
import Vc.F;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.d0;
import Vc.i0;
import Vc.n0;
import Vc.u0;
import Wc.h;
import Yc.AbstractC1250s;
import Yc.O;
import Yc.V;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.n;
import p277rc.C3181o;
import p277rc.IndexedValue;

/* JADX INFO: compiled from: FunctionInvokeDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends O {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final a f8841X = new a(null);

    /* JADX INFO: compiled from: FunctionInvokeDescriptor.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final u0 b(e eVar, int i10, n0 n0Var) {
            String lowerCase;
            String strD = n0Var.getName().d();
            l.f(strD, "asString(...)");
            if (l.c(strD, "T")) {
                lowerCase = "instance";
            } else if (l.c(strD, "E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strD.toLowerCase(Locale.ROOT);
                l.f(lowerCase, "toLowerCase(...)");
            }
            h hVarB = h.f10353d.b();
            p323ud.f fVarJ = p323ud.f.j(lowerCase);
            l.f(fVarJ, "identifier(...)");
            AbstractC0880f0 abstractC0880f0T = n0Var.t();
            l.f(abstractC0880f0T, "getDefaultType(...)");
            i0 NO_SOURCE = i0.f10124a;
            l.f(NO_SOURCE, "NO_SOURCE");
            return new V(eVar, null, i10, hVarB, fVarJ, abstractC0880f0T, false, false, false, null, NO_SOURCE);
        }

        public final e a(b functionClass, boolean z10) {
            l.g(functionClass, "functionClass");
            List<n0> listV = functionClass.v();
            e eVar = new e(functionClass, null, InterfaceC1163b.a.DECLARATION, z10, null);
            d0 d0VarJ0 = functionClass.J0();
            List<d0> listL = C3181o.l();
            List<? extends n0> listL2 = C3181o.l();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listV) {
                if (((n0) obj).p() != Q0.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            Iterable<IndexedValue> iterableV0 = C3181o.V0(arrayList);
            ArrayList arrayList2 = new ArrayList(C3181o.w(iterableV0, 10));
            for (IndexedValue indexedValue : iterableV0) {
                arrayList2.add(e.f8841X.b(eVar, indexedValue.c(), (n0) indexedValue.d()));
            }
            eVar.R0(null, d0VarJ0, listL, listL2, arrayList2, ((n0) C3181o.r0(listV)).t(), F.ABSTRACT, C1180t.f10136e);
            eVar.Z0(true);
            return eVar;
        }

        private a() {
        }
    }

    public /* synthetic */ e(InterfaceC1174m interfaceC1174m, e eVar, InterfaceC1163b.a aVar, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1174m, eVar, aVar, z10);
    }

    private final InterfaceC1186z p1(List<p323ud.f> list) {
        p323ud.f fVar;
        int size = h().size() - list.size();
        boolean z10 = true;
        if (size == 0) {
            List<u0> listH = h();
            l.f(listH, "getValueParameters(...)");
            List<n> listW0 = C3181o.W0(list, listH);
            if (listW0 == null || !listW0.isEmpty()) {
                for (n nVar : listW0) {
                    if (!l.c((p323ud.f) nVar.a(), ((u0) nVar.b()).getName())) {
                    }
                }
            }
            return this;
        }
        List<u0> listH2 = h();
        l.f(listH2, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(listH2, 10));
        for (u0 u0Var : listH2) {
            p323ud.f name = u0Var.getName();
            l.f(name, "getName(...)");
            int index = u0Var.getIndex();
            int i10 = index - size;
            if (i10 >= 0 && (fVar = list.get(i10)) != null) {
                name = fVar;
            }
            arrayList.add(u0Var.f0(this, name, index));
        }
        AbstractC1250s.c cVarS0 = S0(J0.f6066b);
        if (list.isEmpty()) {
            z10 = false;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((p323ud.f) it.next()) == null) {
                }
            }
            z10 = false;
        }
        AbstractC1250s.c cVarK = cVarS0.H(z10).f(arrayList).k(K0());
        l.f(cVarK, "setOriginal(...)");
        InterfaceC1186z interfaceC1186zM0 = super.M0(cVarK);
        l.d(interfaceC1186zM0);
        return interfaceC1186zM0;
    }

    @Override // Yc.O, Yc.AbstractC1250s
    /* JADX INFO: renamed from: L0 */
    protected AbstractC1250s o1(InterfaceC1174m newOwner, InterfaceC1186z interfaceC1186z, InterfaceC1163b.a kind, p323ud.f fVar, h annotations, i0 source) {
        l.g(newOwner, "newOwner");
        l.g(kind, "kind");
        l.g(annotations, "annotations");
        l.g(source, "source");
        return new e(newOwner, (e) interfaceC1186z, kind, isSuspend());
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1186z
    public boolean M() {
        return false;
    }

    @Override // Yc.AbstractC1250s
    protected InterfaceC1186z M0(AbstractC1250s.c configuration) {
        l.g(configuration, "configuration");
        e eVar = (e) super.M0(configuration);
        if (eVar == null) {
            return null;
        }
        List<u0> listH = eVar.h();
        l.f(listH, "getValueParameters(...)");
        if (listH != null && listH.isEmpty()) {
            return eVar;
        }
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            U type = ((u0) it.next()).getType();
            l.f(type, "getType(...)");
            if (i.d(type) != null) {
                List<u0> listH2 = eVar.h();
                l.f(listH2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList(C3181o.w(listH2, 10));
                Iterator<T> it2 = listH2.iterator();
                while (it2.hasNext()) {
                    U type2 = ((u0) it2.next()).getType();
                    l.f(type2, "getType(...)");
                    arrayList.add(i.d(type2));
                }
                return eVar.p1(arrayList);
            }
        }
        return eVar;
    }

    @Override // Yc.AbstractC1250s, Vc.E
    public boolean isExternal() {
        return false;
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1186z
    public boolean isInline() {
        return false;
    }

    private e(InterfaceC1174m interfaceC1174m, e eVar, InterfaceC1163b.a aVar, boolean z10) {
        super(interfaceC1174m, eVar, h.f10353d.b(), t.f8940i, aVar, i0.f10124a);
        f1(true);
        h1(z10);
        Y0(false);
    }
}
