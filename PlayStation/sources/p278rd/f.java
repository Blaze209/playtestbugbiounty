package p278rd;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p248pd.c;
import p248pd.i;
import p248pd.n;
import p248pd.q;
import p248pd.r;
import p248pd.s;
import p248pd.u;
import p277rc.C3181o;

/* JADX INFO: compiled from: protoTypeTableUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static final q a(q qVar, g typeTable) {
        l.g(qVar, "<this>");
        l.g(typeTable, "typeTable");
        if (qVar.l0()) {
            return qVar.T();
        }
        if (qVar.m0()) {
            return typeTable.a(qVar.U());
        }
        return null;
    }

    public static final List<q> b(c cVar, g typeTable) {
        l.g(cVar, "<this>");
        l.g(typeTable, "typeTable");
        List<q> listZ0 = cVar.z0();
        if (listZ0.isEmpty()) {
            listZ0 = null;
        }
        if (listZ0 == null) {
            List<Integer> listY0 = cVar.y0();
            l.f(listY0, "getContextReceiverTypeIdList(...)");
            listZ0 = new ArrayList<>(C3181o.w(listY0, 10));
            for (Integer num : listY0) {
                l.d(num);
                listZ0.add(typeTable.a(num.intValue()));
            }
        }
        return listZ0;
    }

    public static final List<q> c(i iVar, g typeTable) {
        l.g(iVar, "<this>");
        l.g(typeTable, "typeTable");
        List<q> listA0 = iVar.a0();
        if (listA0.isEmpty()) {
            listA0 = null;
        }
        if (listA0 == null) {
            List<Integer> listZ = iVar.Z();
            l.f(listZ, "getContextReceiverTypeIdList(...)");
            listA0 = new ArrayList<>(C3181o.w(listZ, 10));
            for (Integer num : listZ) {
                l.d(num);
                listA0.add(typeTable.a(num.intValue()));
            }
        }
        return listA0;
    }

    public static final List<q> d(n nVar, g typeTable) {
        l.g(nVar, "<this>");
        l.g(typeTable, "typeTable");
        List<q> listZ = nVar.Z();
        if (listZ.isEmpty()) {
            listZ = null;
        }
        if (listZ == null) {
            List<Integer> listY = nVar.Y();
            l.f(listY, "getContextReceiverTypeIdList(...)");
            listZ = new ArrayList<>(C3181o.w(listY, 10));
            for (Integer num : listY) {
                l.d(num);
                listZ.add(typeTable.a(num.intValue()));
            }
        }
        return listZ;
    }

    public static final q e(r rVar, g typeTable) {
        l.g(rVar, "<this>");
        l.g(typeTable, "typeTable");
        if (rVar.f0()) {
            q qVarV = rVar.V();
            l.f(qVarV, "getExpandedType(...)");
            return qVarV;
        }
        if (rVar.g0()) {
            return typeTable.a(rVar.W());
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
    }

    public static final q f(q qVar, g typeTable) {
        l.g(qVar, "<this>");
        l.g(typeTable, "typeTable");
        if (qVar.q0()) {
            return qVar.d0();
        }
        if (qVar.r0()) {
            return typeTable.a(qVar.e0());
        }
        return null;
    }

    public static final boolean g(i iVar) {
        l.g(iVar, "<this>");
        return iVar.x0() || iVar.y0();
    }

    public static final boolean h(n nVar) {
        l.g(nVar, "<this>");
        return nVar.u0() || nVar.v0();
    }

    public static final q i(c cVar, g typeTable) {
        l.g(cVar, "<this>");
        l.g(typeTable, "typeTable");
        if (cVar.q1()) {
            return cVar.L0();
        }
        if (cVar.r1()) {
            return typeTable.a(cVar.M0());
        }
        return null;
    }

    public static final q j(q qVar, g typeTable) {
        l.g(qVar, "<this>");
        l.g(typeTable, "typeTable");
        if (qVar.t0()) {
            return qVar.g0();
        }
        if (qVar.u0()) {
            return typeTable.a(qVar.h0());
        }
        return null;
    }

    public static final q k(i iVar, g typeTable) {
        l.g(iVar, "<this>");
        l.g(typeTable, "typeTable");
        if (iVar.x0()) {
            return iVar.h0();
        }
        if (iVar.y0()) {
            return typeTable.a(iVar.i0());
        }
        return null;
    }

    public static final q l(n nVar, g typeTable) {
        l.g(nVar, "<this>");
        l.g(typeTable, "typeTable");
        if (nVar.u0()) {
            return nVar.g0();
        }
        if (nVar.v0()) {
            return typeTable.a(nVar.h0());
        }
        return null;
    }

    public static final q m(i iVar, g typeTable) {
        l.g(iVar, "<this>");
        l.g(typeTable, "typeTable");
        if (iVar.z0()) {
            q qVarJ0 = iVar.j0();
            l.f(qVarJ0, "getReturnType(...)");
            return qVarJ0;
        }
        if (iVar.A0()) {
            return typeTable.a(iVar.k0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    public static final q n(n nVar, g typeTable) {
        l.g(nVar, "<this>");
        l.g(typeTable, "typeTable");
        if (nVar.w0()) {
            q qVarI0 = nVar.i0();
            l.f(qVarI0, "getReturnType(...)");
            return qVarI0;
        }
        if (nVar.x0()) {
            return typeTable.a(nVar.j0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    public static final List<q> o(c cVar, g typeTable) {
        l.g(cVar, "<this>");
        l.g(typeTable, "typeTable");
        List<q> listC1 = cVar.c1();
        if (listC1.isEmpty()) {
            listC1 = null;
        }
        if (listC1 == null) {
            List<Integer> listB1 = cVar.b1();
            l.f(listB1, "getSupertypeIdList(...)");
            listC1 = new ArrayList<>(C3181o.w(listB1, 10));
            for (Integer num : listB1) {
                l.d(num);
                listC1.add(typeTable.a(num.intValue()));
            }
        }
        return listC1;
    }

    public static final q p(q.b bVar, g typeTable) {
        l.g(bVar, "<this>");
        l.g(typeTable, "typeTable");
        if (bVar.D()) {
            return bVar.A();
        }
        if (bVar.E()) {
            return typeTable.a(bVar.B());
        }
        return null;
    }

    public static final q q(u uVar, g typeTable) {
        l.g(uVar, "<this>");
        l.g(typeTable, "typeTable");
        if (uVar.U()) {
            q qVarO = uVar.O();
            l.f(qVarO, "getType(...)");
            return qVarO;
        }
        if (uVar.V()) {
            return typeTable.a(uVar.P());
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }

    public static final q r(r rVar, g typeTable) {
        l.g(rVar, "<this>");
        l.g(typeTable, "typeTable");
        if (rVar.j0()) {
            q qVarC0 = rVar.c0();
            l.f(qVarC0, "getUnderlyingType(...)");
            return qVarC0;
        }
        if (rVar.k0()) {
            return typeTable.a(rVar.d0());
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
    }

    public static final List<q> s(s sVar, g typeTable) {
        l.g(sVar, "<this>");
        l.g(typeTable, "typeTable");
        List<q> listU = sVar.U();
        if (listU.isEmpty()) {
            listU = null;
        }
        if (listU == null) {
            List<Integer> listT = sVar.T();
            l.f(listT, "getUpperBoundIdList(...)");
            listU = new ArrayList<>(C3181o.w(listT, 10));
            for (Integer num : listT) {
                l.d(num);
                listU.add(typeTable.a(num.intValue()));
            }
        }
        return listU;
    }

    public static final q t(u uVar, g typeTable) {
        l.g(uVar, "<this>");
        l.g(typeTable, "typeTable");
        if (uVar.W()) {
            return uVar.Q();
        }
        if (uVar.X()) {
            return typeTable.a(uVar.R());
        }
        return null;
    }
}
