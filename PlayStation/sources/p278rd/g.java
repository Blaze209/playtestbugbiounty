package p278rd;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p248pd.q;
import p248pd.t;
import p277rc.C3181o;

/* JADX INFO: compiled from: TypeTable.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<q> f45858a;

    public g(t typeTable) {
        l.g(typeTable, "typeTable");
        List<q> listC = typeTable.C();
        if (typeTable.D()) {
            int iZ = typeTable.z();
            List<q> listC2 = typeTable.C();
            l.f(listC2, "getTypeList(...)");
            ArrayList arrayList = new ArrayList(C3181o.w(listC2, 10));
            int i10 = 0;
            for (Object obj : listC2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C3181o.v();
                }
                q qVarW = (q) obj;
                if (i10 >= iZ) {
                    qVarW = qVarW.d().O(true).b();
                }
                arrayList.add(qVarW);
                i10 = i11;
            }
            listC = arrayList;
        }
        l.f(listC, "run(...)");
        this.f45858a = listC;
    }

    public final q a(int i10) {
        return this.f45858a.get(i10);
    }
}
