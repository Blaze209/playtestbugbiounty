package p356x1;

import C1.k;
import Z0.A;
import java.util.Objects;
import p037c1.C1774a;
import p037c1.S;
import p085f1.H;
import p221o1.w;

/* JADX INFO: renamed from: x1.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExternallyLoadedMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3281v extends AbstractC3261a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final InterfaceC3279t f49164A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final long f49165B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private A f49166C;

    @Override // p356x1.AbstractC3261a
    protected void D(H h10) {
        E(new e0(this.f49165B, true, false, false, null, l()));
    }

    @Override // p356x1.D
    public C b(D.b bVar, C1.b bVar2, long j10) {
        A aL = l();
        C1774a.f(aL.f11673b);
        C1774a.g(aL.f11673b.f11772b, "Externally loaded mediaItems require a MIME type.");
        A.h hVar = aL.f11673b;
        return new C3280u(hVar.f11771a, hVar.f11772b, this.f49164A);
    }

    @Override // p356x1.D
    public boolean c(A a10) {
        A.h hVar = a10.f11673b;
        A.h hVar2 = (A.h) C1774a.f(l().f11673b);
        if (hVar != null && hVar.f11771a.equals(hVar2.f11771a) && Objects.equals(hVar.f11772b, hVar2.f11772b)) {
            long j10 = hVar.f11780j;
            if (j10 == -9223372036854775807L || S.c1(j10) == this.f49165B) {
                return true;
            }
        }
        return false;
    }

    @Override // p356x1.D
    public void e(C c10) {
        ((C3280u) c10).j();
    }

    @Override // p356x1.D
    public synchronized A l() {
        return this.f49166C;
    }

    @Override // p356x1.D
    public synchronized void u(A a10) {
        this.f49166C = a10;
    }

    private C3281v(A a10, long j10, InterfaceC3279t interfaceC3279t) {
        this.f49166C = a10;
        this.f49165B = j10;
        this.f49164A = interfaceC3279t;
    }

    @Override // p356x1.AbstractC3261a
    protected void F() {
    }

    @Override // p356x1.D
    public void m() {
    }

    /* JADX INFO: renamed from: x1.v$b */
    /* JADX INFO: compiled from: ExternallyLoadedMediaSource.java */
    public static final class b implements D.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f49167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InterfaceC3279t f49168d;

        public b(long j10, InterfaceC3279t interfaceC3279t) {
            this.f49167c = j10;
            this.f49168d = interfaceC3279t;
        }

        @Override // x1.D.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public C3281v d(A a10) {
            return new C3281v(a10, this.f49167c, this.f49168d);
        }

        @Override // x1.D.a
        public D.a e(w wVar) {
            return this;
        }

        @Override // x1.D.a
        public D.a f(k kVar) {
            return this;
        }
    }
}
