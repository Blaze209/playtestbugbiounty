package p092f8;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class O4 implements S4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f32708a;

    public O4(Context context, N4 n10) {
        ArrayList arrayList = new ArrayList();
        this.f32708a = arrayList;
        if (n10.c()) {
            arrayList.add(new b5(context, n10));
        }
    }

    @Override // p092f8.S4
    public final void a(L4 l10) {
        Iterator it = this.f32708a.iterator();
        while (it.hasNext()) {
            ((S4) it.next()).a(l10);
        }
    }
}
