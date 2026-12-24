package p123h8;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: h8.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2776t5 implements InterfaceC2756q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f36431a;

    public C2776t5(Context context, AbstractC2769s5 abstractC2769s5) {
        ArrayList arrayList = new ArrayList();
        this.f36431a = arrayList;
        if (abstractC2769s5.c()) {
            arrayList.add(new D5(context, abstractC2769s5));
        }
    }

    @Override // p123h8.InterfaceC2756q5
    public final void a(InterfaceC2749p5 interfaceC2749p5) {
        Iterator it = this.f36431a.iterator();
        while (it.hasNext()) {
            ((InterfaceC2756q5) it.next()).a(interfaceC2749p5);
        }
    }
}
