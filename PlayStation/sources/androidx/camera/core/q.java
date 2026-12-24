package androidx.camera.core;

import A.InterfaceC0645v0;
import android.view.Surface;
import androidx.camera.core.n;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeCloseImageReaderProxy.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements InterfaceC0645v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC0645v0 f15169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Surface f15170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e.a f15171f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f15166a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15167b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15168c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e.a f15172g = new e.a() { // from class: x.w0
        @Override // androidx.camera.core.e.a
        public final void c(n nVar) {
            this.f48672a.k(nVar);
        }
    };

    public q(InterfaceC0645v0 interfaceC0645v0) {
        this.f15169d = interfaceC0645v0;
        this.f15170e = interfaceC0645v0.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(n nVar) {
        e.a aVar;
        synchronized (this.f15166a) {
            try {
                int i10 = this.f15167b - 1;
                this.f15167b = i10;
                if (this.f15168c && i10 == 0) {
                    close();
                }
                aVar = this.f15171f;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.c(nVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(InterfaceC0645v0.a aVar, InterfaceC0645v0 interfaceC0645v0) {
        aVar.a(this);
    }

    private n o(n nVar) {
        if (nVar == null) {
            return null;
        }
        this.f15167b++;
        s sVar = new s(nVar);
        sVar.b(this.f15172g);
        return sVar;
    }

    @Override // A.InterfaceC0645v0
    public Surface a() {
        Surface surfaceA;
        synchronized (this.f15166a) {
            surfaceA = this.f15169d.a();
        }
        return surfaceA;
    }

    @Override // A.InterfaceC0645v0
    public n b() {
        n nVarO;
        synchronized (this.f15166a) {
            nVarO = o(this.f15169d.b());
        }
        return nVarO;
    }

    @Override // A.InterfaceC0645v0
    public void close() {
        synchronized (this.f15166a) {
            try {
                Surface surface = this.f15170e;
                if (surface != null) {
                    surface.release();
                }
                this.f15169d.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // A.InterfaceC0645v0
    public int d() {
        int iD;
        synchronized (this.f15166a) {
            iD = this.f15169d.d();
        }
        return iD;
    }

    @Override // A.InterfaceC0645v0
    public void e() {
        synchronized (this.f15166a) {
            this.f15169d.e();
        }
    }

    @Override // A.InterfaceC0645v0
    public void f(final InterfaceC0645v0.a aVar, Executor executor) {
        synchronized (this.f15166a) {
            this.f15169d.f(new InterfaceC0645v0.a() { // from class: x.v0
                @Override // A.InterfaceC0645v0.a
                public final void a(InterfaceC0645v0 interfaceC0645v0) {
                    this.f48668a.l(aVar, interfaceC0645v0);
                }
            }, executor);
        }
    }

    @Override // A.InterfaceC0645v0
    public int g() {
        int iG;
        synchronized (this.f15166a) {
            iG = this.f15169d.g();
        }
        return iG;
    }

    @Override // A.InterfaceC0645v0
    public int getHeight() {
        int height;
        synchronized (this.f15166a) {
            height = this.f15169d.getHeight();
        }
        return height;
    }

    @Override // A.InterfaceC0645v0
    public int getWidth() {
        int width;
        synchronized (this.f15166a) {
            width = this.f15169d.getWidth();
        }
        return width;
    }

    @Override // A.InterfaceC0645v0
    public n h() {
        n nVarO;
        synchronized (this.f15166a) {
            nVarO = o(this.f15169d.h());
        }
        return nVarO;
    }

    public int j() {
        int iG;
        synchronized (this.f15166a) {
            iG = this.f15169d.g() - this.f15167b;
        }
        return iG;
    }

    public void m() {
        synchronized (this.f15166a) {
            try {
                this.f15168c = true;
                this.f15169d.e();
                if (this.f15167b == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(e.a aVar) {
        synchronized (this.f15166a) {
            this.f15171f = aVar;
        }
    }
}
