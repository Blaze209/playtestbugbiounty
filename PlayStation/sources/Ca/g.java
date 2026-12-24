package Ca;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.core.view.C1382f0;
import androidx.core.view.C1411u0;
import androidx.core.view.H0;
import androidx.core.view.M;
import com.facebook.react.uimanager.C1950e0;
import java.util.List;

/* JADX INFO: compiled from: Keyboard.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f1372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f1374d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f1376f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1371a = 100;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f1375e = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: Keyboard.java */
    class a implements M {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(int i10) {
            g.this.k(i10);
            g.this.n(i10);
        }

        @Override // androidx.core.view.M
        public H0 a(View view, H0 h10) {
            final int iJ;
            if (g.this.f1372b != b.OPEN || (iJ = g.this.j(h10)) == 0 || iJ == g.this.f1373c) {
                return h10;
            }
            if (g.this.f1376f != null) {
                g.this.f1375e.removeCallbacks(g.this.f1376f);
            }
            g.this.f1376f = new Runnable() { // from class: Ca.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1369q.c(iJ);
                }
            };
            g.this.f1375e.postDelayed(g.this.f1376f, 100L);
            return H0.f16315b;
        }
    }

    /* JADX INFO: compiled from: Keyboard.java */
    enum b {
        UNKNOWN(0),
        OPENING(1),
        OPEN(2),
        CLOSING(3),
        CLOSED(4);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f1384q;

        b(int i10) {
            this.f1384q = i10;
        }
    }

    /* JADX INFO: compiled from: Keyboard.java */
    private class c extends C1411u0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1385a;

        public c() {
            super(1);
            this.f1385a = 0;
        }

        @Override // androidx.core.view.C1411u0.b
        public void onEnd(C1411u0 c1411u0) {
            g.this.f1372b = this.f1385a == 0 ? b.CLOSED : b.OPEN;
            g.this.n(this.f1385a);
        }

        @Override // androidx.core.view.C1411u0.b
        public H0 onProgress(H0 h10, List<C1411u0> list) {
            int iJ = g.this.j(h10);
            this.f1385a = iJ;
            g.this.n(iJ);
            return h10;
        }

        @Override // androidx.core.view.C1411u0.b
        public C1411u0.a onStart(C1411u0 c1411u0, C1411u0.a aVar) {
            g.this.f1372b = this.f1385a == 0 ? b.OPENING : b.CLOSING;
            g.this.n(this.f1385a);
            return super.onStart(c1411u0, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j(H0 h10) {
        return (int) C1950e0.f(Math.max(0, h10.f(H0.m.b()).f16214d - h10.f(H0.m.g()).f16214d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(int i10) {
        h hVar = this.f1374d;
        if (hVar != null) {
            hVar.onKeyboardHeightChange(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(int i10) {
        this.f1373c = i10;
    }

    public void l(h hVar) {
        this.f1374d = hVar;
    }

    public void m(View view) {
        C1382f0.B0(view, new a());
        C1382f0.J0(view, new c());
    }
}
