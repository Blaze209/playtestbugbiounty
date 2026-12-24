package p113gd;

import Cd.e;
import Fd.k;
import Md.U;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1166e;
import Vc.i0;
import Vc.u0;
import Yc.V;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p143id.a0;
import p262qc.n;
import p277rc.C3181o;
import p323ud.f;

/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final List<u0> a(Collection<? extends U> newValueParameterTypes, Collection<? extends u0> oldValueParameters, InterfaceC1162a newOwner) {
        l.g(newValueParameterTypes, "newValueParameterTypes");
        l.g(oldValueParameters, "oldValueParameters");
        l.g(newOwner, "newOwner");
        newValueParameterTypes.size();
        oldValueParameters.size();
        List<n> listW0 = C3181o.W0(newValueParameterTypes, oldValueParameters);
        ArrayList arrayList = new ArrayList(C3181o.w(listW0, 10));
        for (n nVar : listW0) {
            U u10 = (U) nVar.a();
            u0 u0Var = (u0) nVar.b();
            int index = u0Var.getIndex();
            Wc.h annotations = u0Var.getAnnotations();
            f name = u0Var.getName();
            l.f(name, "getName(...)");
            boolean zS0 = u0Var.s0();
            boolean zX = u0Var.X();
            boolean zU = u0Var.U();
            U uK = u0Var.i0() != null ? e.s(newOwner).q().k(u10) : null;
            i0 i0VarJ = u0Var.j();
            l.f(i0VarJ, "getSource(...)");
            arrayList.add(new V(newOwner, null, index, annotations, name, u10, zS0, zX, zU, uK, i0VarJ));
        }
        return arrayList;
    }

    public static final a0 b(InterfaceC1166e interfaceC1166e) {
        l.g(interfaceC1166e, "<this>");
        InterfaceC1166e interfaceC1166eX = e.x(interfaceC1166e);
        if (interfaceC1166eX == null) {
            return null;
        }
        k kVarO = interfaceC1166eX.O();
        a0 a0Var = kVarO instanceof a0 ? (a0) kVarO : null;
        return a0Var == null ? b(interfaceC1166eX) : a0Var;
    }
}
