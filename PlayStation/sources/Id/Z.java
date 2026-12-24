package Id;

import Vc.s0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: ValueClassUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class Z {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends Qd.j> s0<T> a(p248pd.c cVar, p278rd.c nameResolver, p278rd.g typeTable, Function1<? super p248pd.q, ? extends T> typeDeserializer, Function1<? super p323ud.f, ? extends T> typeOfPublicProperty) {
        T tInvoke;
        List<p248pd.q> listT0;
        kotlin.jvm.internal.l.g(cVar, "<this>");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(typeTable, "typeTable");
        kotlin.jvm.internal.l.g(typeDeserializer, "typeDeserializer");
        kotlin.jvm.internal.l.g(typeOfPublicProperty, "typeOfPublicProperty");
        if (cVar.N0() <= 0) {
            if (!cVar.p1()) {
                return null;
            }
            p323ud.f fVarB = L.b(nameResolver, cVar.K0());
            p248pd.q qVarI = p278rd.f.i(cVar, typeTable);
            if ((qVarI != null && (tInvoke = typeDeserializer.invoke(qVarI)) != null) || (tInvoke = typeOfPublicProperty.invoke(fVarB)) != null) {
                return new Vc.A(fVarB, tInvoke);
            }
            throw new IllegalStateException(("cannot determine underlying type for value class " + L.b(nameResolver, cVar.G0()) + " with property " + fVarB).toString());
        }
        List<Integer> listO0 = cVar.O0();
        kotlin.jvm.internal.l.f(listO0, "getMultiFieldValueClassUnderlyingNameList(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(listO0, 10));
        for (Integer num : listO0) {
            kotlin.jvm.internal.l.d(num);
            arrayList.add(L.b(nameResolver, num.intValue()));
        }
        p262qc.n nVarA = p262qc.t.a(Integer.valueOf(cVar.R0()), Integer.valueOf(cVar.Q0()));
        if (kotlin.jvm.internal.l.c(nVarA, p262qc.t.a(Integer.valueOf(arrayList.size()), 0))) {
            List<Integer> listS0 = cVar.S0();
            kotlin.jvm.internal.l.f(listS0, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
            listT0 = new ArrayList<>(C3181o.w(listS0, 10));
            for (Integer num2 : listS0) {
                kotlin.jvm.internal.l.d(num2);
                listT0.add(typeTable.a(num2.intValue()));
            }
        } else {
            if (!kotlin.jvm.internal.l.c(nVarA, p262qc.t.a(0, Integer.valueOf(arrayList.size())))) {
                throw new IllegalStateException(("class " + L.b(nameResolver, cVar.G0()) + " has illegal multi-field value class representation").toString());
            }
            listT0 = cVar.T0();
        }
        kotlin.jvm.internal.l.d(listT0);
        ArrayList arrayList2 = new ArrayList(C3181o.w(listT0, 10));
        Iterator<T> it = listT0.iterator();
        while (it.hasNext()) {
            arrayList2.add(typeDeserializer.invoke(it.next()));
        }
        return new Vc.J(C3181o.W0(arrayList, arrayList2));
    }
}
