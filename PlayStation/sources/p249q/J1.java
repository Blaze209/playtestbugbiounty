package p249q;

import A.AbstractC0616g0;
import A.C0647w0;
import A.G0;
import A.InterfaceC0641t0;
import A.Z;
import A.Z0;
import A.q1;
import A.r1;
import F.n;
import G.m;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p264r.B;
import p309u.w;
import p354x.C3236g0;
import p354x.K0;

/* JADX INFO: compiled from: MeteringRepeatingSession.java */
/* JADX INFO: loaded from: classes.dex */
class J1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractC0616g0 f44006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Z0 f44007b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f44009d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f44011f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f44010e = new w();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Z0.c f44012g = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f44008c = new b();

    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    class a implements F.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Surface f44013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f44014b;

        a(Surface surface, SurfaceTexture surfaceTexture) {
            this.f44013a = surface;
            this.f44014b = surfaceTexture;
        }

        @Override // F.c
        public void a(Throwable th) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
        }

        @Override // F.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f44013a.release();
            this.f44014b.release();
        }
    }

    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    private static class b implements q1<K0> {

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        private final Z f44016K;

        b() {
            G0 g0F0 = G0.f0();
            g0F0.W(q1.f318w, new N0());
            g0F0.W(InterfaceC0641t0.f370h, 34);
            b0(g0F0);
            this.f44016K = g0F0;
        }

        private void b0(G0 g10) {
            g10.W(m.f2671I, J1.class);
            g10.W(m.f2670H, J1.class.getCanonicalName() + "-" + UUID.randomUUID());
        }

        @Override // A.q1
        public r1.b F() {
            return r1.b.METERING_REPEATING;
        }

        @Override // A.U0
        public Z p() {
            return this.f44016K;
        }
    }

    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    interface c {
        void a();
    }

    J1(B b10, C3090j1 c3090j1, c cVar) {
        this.f44011f = cVar;
        Size sizeG = g(b10, c3090j1);
        this.f44009d = sizeG;
        C3236g0.a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + sizeG);
        this.f44007b = d();
    }

    private Size g(B b10, C3090j1 c3090j1) {
        Size[] sizeArrC = b10.d().c(34);
        if (sizeArrC == null) {
            C3236g0.c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] sizeArrA = this.f44010e.a(sizeArrC);
        List listAsList = Arrays.asList(sizeArrA);
        Collections.sort(listAsList, new Comparator() { // from class: q.I1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return J1.k((Size) obj, (Size) obj2);
            }
        });
        Size sizeF = c3090j1.f();
        long jMin = Math.min(((long) sizeF.getWidth()) * ((long) sizeF.getHeight()), 307200L);
        int length = sizeArrA.length;
        Size size = null;
        int i10 = 0;
        while (i10 < length) {
            Size size2 = sizeArrA[i10];
            long width = ((long) size2.getWidth()) * ((long) size2.getHeight());
            if (width == jMin) {
                return size2;
            }
            if (width > jMin) {
                if (size == null) {
                    break;
                }
                return size;
            }
            i10++;
            size = size2;
        }
        return (Size) listAsList.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(Z0 z10, Z0.g gVar) {
        this.f44007b = d();
        c cVar = this.f44011f;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int k(Size size, Size size2) {
        return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
    }

    void c() {
        C3236g0.a("MeteringRepeating", "MeteringRepeating clear!");
        AbstractC0616g0 abstractC0616g0 = this.f44006a;
        if (abstractC0616g0 != null) {
            abstractC0616g0.d();
        }
        this.f44006a = null;
    }

    Z0 d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.f44009d.getWidth(), this.f44009d.getHeight());
        Surface surface = new Surface(surfaceTexture);
        Z0.b bVarQ = Z0.b.q(this.f44008c, this.f44009d);
        bVarQ.z(1);
        C0647w0 c0647w0 = new C0647w0(surface);
        this.f44006a = c0647w0;
        n.j(c0647w0.k(), new a(surface, surfaceTexture), E.c.b());
        bVarQ.l(this.f44006a);
        Z0.c cVar = this.f44012g;
        if (cVar != null) {
            cVar.b();
        }
        Z0.c cVar2 = new Z0.c(new Z0.d() { // from class: q.H1
            @Override // A.Z0.d
            public final void a(Z0 z10, Z0.g gVar) {
                this.f43995a.j(z10, gVar);
            }
        });
        this.f44012g = cVar2;
        bVarQ.t(cVar2);
        return bVarQ.o();
    }

    Size e() {
        return this.f44009d;
    }

    String f() {
        return "MeteringRepeating";
    }

    Z0 h() {
        return this.f44007b;
    }

    q1<?> i() {
        return this.f44008c;
    }
}
