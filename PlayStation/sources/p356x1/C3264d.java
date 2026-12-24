package p356x1;

import G1.C0708i;
import G1.I;
import G1.InterfaceC0715p;
import G1.InterfaceC0716q;
import G1.r;
import G1.u;
import S8.f;
import S8.g;
import T8.AbstractC1093y;
import T8.G;
import Z0.InterfaceC1267k;
import android.net.Uri;
import java.io.EOFException;
import java.util.List;
import java.util.Map;
import p037c1.C1774a;

/* JADX INFO: renamed from: x1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BundledExtractorsAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3264d implements P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f49002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC0715p f49003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0716q f49004c;

    public C3264d(u uVar) {
        this.f49002a = uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String g(InterfaceC0715p interfaceC0715p) {
        return interfaceC0715p.d().getClass().getSimpleName();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    @Override // p356x1.P
    public void a(InterfaceC1267k interfaceC1267k, Uri uri, Map<String, List<String>> map, long j10, long j11, r rVar) throws n0 {
        C0708i c0708i = new C0708i(interfaceC1267k, j10, j11);
        this.f49004c = c0708i;
        if (this.f49003b != null) {
            return;
        }
        InterfaceC0715p[] interfaceC0715pArrF = this.f49002a.f(uri, map);
        AbstractC1093y.a aVarT = AbstractC1093y.t(interfaceC0715pArrF.length);
        if (interfaceC0715pArrF.length == 1) {
            this.f49003b = interfaceC0715pArrF[0];
        } else {
            for (InterfaceC0715p interfaceC0715p : interfaceC0715pArrF) {
                try {
                    if (interfaceC0715p.h(c0708i)) {
                        this.f49003b = interfaceC0715p;
                        C1774a.h(true);
                        c0708i.i();
                        break;
                    } else {
                        aVarT.j(interfaceC0715p.i());
                        boolean z10 = this.f49003b != null || c0708i.getPosition() == j10;
                        C1774a.h(z10);
                        c0708i.i();
                    }
                } catch (EOFException unused) {
                    if (this.f49003b != null || c0708i.getPosition() == j10) {
                    }
                } catch (Throwable th) {
                    C1774a.h(this.f49003b != null || c0708i.getPosition() == j10);
                    c0708i.i();
                    throw th;
                }
                C1774a.h(z10);
                c0708i.i();
            }
            if (this.f49003b == null) {
                throw new n0("None of the available extractors (" + g.g(", ").d(G.k(AbstractC1093y.w(interfaceC0715pArrF), new f() { // from class: x1.c
                    @Override // S8.f
                    public final Object apply(Object obj) {
                        return C3264d.g((InterfaceC0715p) obj);
                    }
                })) + ") could read the stream.", (Uri) C1774a.f(uri), aVarT.k());
            }
        }
        this.f49003b.b(rVar);
    }

    @Override // p356x1.P
    public long b() {
        InterfaceC0716q interfaceC0716q = this.f49004c;
        if (interfaceC0716q != null) {
            return interfaceC0716q.getPosition();
        }
        return -1L;
    }

    @Override // p356x1.P
    public void c(long j10, long j11) {
        ((InterfaceC0715p) C1774a.f(this.f49003b)).c(j10, j11);
    }

    @Override // p356x1.P
    public void d() {
        InterfaceC0715p interfaceC0715p = this.f49003b;
        if (interfaceC0715p == null) {
            return;
        }
        InterfaceC0715p interfaceC0715pD = interfaceC0715p.d();
        if (interfaceC0715pD instanceof Z1.f) {
            ((Z1.f) interfaceC0715pD).l();
        }
    }

    @Override // p356x1.P
    public int e(I i10) {
        return ((InterfaceC0715p) C1774a.f(this.f49003b)).g((InterfaceC0716q) C1774a.f(this.f49004c), i10);
    }

    @Override // p356x1.P
    public void release() {
        InterfaceC0715p interfaceC0715p = this.f49003b;
        if (interfaceC0715p != null) {
            interfaceC0715p.release();
            this.f49003b = null;
        }
        this.f49004c = null;
    }
}
