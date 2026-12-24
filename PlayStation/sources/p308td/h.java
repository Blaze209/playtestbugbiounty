package p308td;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p293sd.a;

/* JADX INFO: compiled from: JvmNameResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final List<a.e.c> a(List<a.e.c> list) {
        l.g(list, "<this>");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list.size());
        for (a.e.c cVar : list) {
            int iH = cVar.H();
            for (int i10 = 0; i10 < iH; i10++) {
                arrayList.add(cVar);
            }
        }
        arrayList.trimToSize();
        return arrayList;
    }
}
