package O9;

import G9.AbstractC0724e;
import G9.C0728i;
import android.content.Context;
import p108g8.J9;
import p108g8.V9;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends AbstractC0724e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0728i f6637b;

    public h(C0728i c0728i) {
        this.f6637b = c0728i;
    }

    @Override // G9.AbstractC0724e
    protected final /* bridge */ /* synthetic */ Object a(Object obj) {
        L9.b bVar = (L9.b) obj;
        Context contextB = this.f6637b.b();
        J9 j9B = V9.b(b.d());
        return new k(this.f6637b, bVar, (n.b(contextB) || com.google.android.gms.common.e.f().a(contextB) >= 204500000) ? new n(contextB, bVar, j9B) : new p(contextB, bVar, j9B), j9B);
    }
}
