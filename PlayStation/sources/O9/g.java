package O9;

import G9.C0728i;
import java.util.List;
import java.util.concurrent.Executor;
import p108g8.C2449i7;
import p108g8.C2471k7;
import p108g8.J9;
import p108g8.M9;
import p108g8.T6;
import p108g8.V6;
import p108g8.W6;
import p108g8.Y9;
import p213n8.AbstractC3022l;
import p213n8.C3025o;
import p213n8.InterfaceC3021k;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends Q9.e implements L9.a {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final L9.b f6631F = new L9.b.a().a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final boolean f6632A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final L9.b f6633B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final Y9 f6634C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f6635D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f6636E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(L9.b bVar, k kVar, Executor executor, J9 j10, C0728i c0728i) {
        super(kVar, executor);
        bVar.b();
        this.f6633B = bVar;
        boolean zF = b.f();
        this.f6632A = zF;
        C2449i7 c2449i7 = new C2449i7();
        c2449i7.i(b.c(bVar));
        C2471k7 c2471k7J = c2449i7.j();
        W6 w10 = new W6();
        w10.e(zF ? T6.TYPE_THICK : T6.TYPE_THIN);
        w10.g(c2471k7J);
        j10.d(M9.e(w10, 1), V6.ON_DEVICE_BARCODE_CREATE);
    }

    private final AbstractC3022l S(AbstractC3022l abstractC3022l, final int i10, final int i11) {
        return abstractC3022l.q(new InterfaceC3021k() { // from class: O9.e
            @Override // p213n8.InterfaceC3021k
            public final AbstractC3022l a(Object obj) {
                return this.f6625a.I(i10, i11, (List) obj);
            }
        });
    }

    final /* synthetic */ AbstractC3022l I(int i10, int i11, List list) {
        return C3025o.f(list);
    }

    @Override // L9.a
    public final AbstractC3022l<List<M9.a>> U(P9.a aVar) {
        return S(super.t(aVar), aVar.j(), aVar.f());
    }

    @Override // L7.h
    public final com.google.android.gms.common.c[] c() {
        return this.f6632A ? G9.m.f3375a : new com.google.android.gms.common.c[]{G9.m.f3376b};
    }

    @Override // Q9.e, java.io.Closeable, java.lang.AutoCloseable, L9.a
    public final synchronized void close() {
        super.close();
    }
}
