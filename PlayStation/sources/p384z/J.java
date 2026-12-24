package p384z;

import A.InterfaceC0645v0;
import A.i1;
import G.c;
import P.m;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.n;
import androidx.camera.core.r;
import java.util.concurrent.Executor;
import p340w0.f;

/* JADX INFO: compiled from: NoMetadataImageReader.java */
/* JADX INFO: loaded from: classes.dex */
public class J implements InterfaceC0645v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0645v0 f50214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V f50215b;

    J(InterfaceC0645v0 interfaceC0645v0) {
        this.f50214a = interfaceC0645v0;
    }

    private n k(n nVar) {
        if (nVar == null) {
            return null;
        }
        i1 i1VarB = this.f50215b == null ? i1.b() : i1.a(new Pair(this.f50215b.j(), this.f50215b.i().get(0)));
        this.f50215b = null;
        return new r(nVar, new Size(nVar.getWidth(), nVar.getHeight()), new c(new m(i1VarB, nVar.l().b())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(InterfaceC0645v0.a aVar, InterfaceC0645v0 interfaceC0645v0) {
        aVar.a(this);
    }

    @Override // A.InterfaceC0645v0
    public Surface a() {
        return this.f50214a.a();
    }

    @Override // A.InterfaceC0645v0
    public n b() {
        return k(this.f50214a.b());
    }

    @Override // A.InterfaceC0645v0
    public void close() {
        this.f50214a.close();
    }

    @Override // A.InterfaceC0645v0
    public int d() {
        return this.f50214a.d();
    }

    @Override // A.InterfaceC0645v0
    public void e() {
        this.f50214a.e();
    }

    @Override // A.InterfaceC0645v0
    public void f(final InterfaceC0645v0.a aVar, Executor executor) {
        this.f50214a.f(new InterfaceC0645v0.a() { // from class: z.I
            @Override // A.InterfaceC0645v0.a
            public final void a(InterfaceC0645v0 interfaceC0645v0) {
                this.f50212a.l(aVar, interfaceC0645v0);
            }
        }, executor);
    }

    @Override // A.InterfaceC0645v0
    public int g() {
        return this.f50214a.g();
    }

    @Override // A.InterfaceC0645v0
    public int getHeight() {
        return this.f50214a.getHeight();
    }

    @Override // A.InterfaceC0645v0
    public int getWidth() {
        return this.f50214a.getWidth();
    }

    @Override // A.InterfaceC0645v0
    public n h() {
        return k(this.f50214a.h());
    }

    void i(V v10) {
        f.j(this.f50215b == null, "Pending request should be null");
        this.f50215b = v10;
    }

    void j() {
        this.f50215b = null;
    }
}
