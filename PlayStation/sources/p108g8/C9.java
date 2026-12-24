package p108g8;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9 implements InterfaceC2637z9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f34096a;

    public C9(Context context, B9 b10) {
        ArrayList arrayList = new ArrayList();
        this.f34096a = arrayList;
        if (b10.c()) {
            arrayList.add(new R9(context, b10));
        }
    }

    @Override // p108g8.InterfaceC2637z9
    public final void a(InterfaceC2626y9 interfaceC2626y9) {
        Iterator it = this.f34096a.iterator();
        while (it.hasNext()) {
            ((InterfaceC2637z9) it.next()).a(interfaceC2626y9);
        }
    }
}
