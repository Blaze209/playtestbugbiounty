package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.C1402p0;
import androidx.core.view.C1405r0;
import androidx.core.view.InterfaceC1404q0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f14036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    InterfaceC1404q0 f14037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14038e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f14035b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C1405r0 f14039f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<C1402p0> f14034a = new ArrayList<>();

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
    class a extends C1405r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f14040a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14041b = 0;

        a() {
        }

        @Override // androidx.core.view.InterfaceC1404q0
        public void b(View view) {
            int i10 = this.f14041b + 1;
            this.f14041b = i10;
            if (i10 == h.this.f14034a.size()) {
                InterfaceC1404q0 interfaceC1404q0 = h.this.f14037d;
                if (interfaceC1404q0 != null) {
                    interfaceC1404q0.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.C1405r0, androidx.core.view.InterfaceC1404q0
        public void c(View view) {
            if (this.f14040a) {
                return;
            }
            this.f14040a = true;
            InterfaceC1404q0 interfaceC1404q0 = h.this.f14037d;
            if (interfaceC1404q0 != null) {
                interfaceC1404q0.c(null);
            }
        }

        void d() {
            this.f14041b = 0;
            this.f14040a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f14038e) {
            Iterator<C1402p0> it = this.f14034a.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
            this.f14038e = false;
        }
    }

    void b() {
        this.f14038e = false;
    }

    public h c(C1402p0 c1402p0) {
        if (!this.f14038e) {
            this.f14034a.add(c1402p0);
        }
        return this;
    }

    public h d(C1402p0 c1402p0, C1402p0 c1402p1) {
        this.f14034a.add(c1402p0);
        c1402p1.j(c1402p0.d());
        this.f14034a.add(c1402p1);
        return this;
    }

    public h e(long j10) {
        if (!this.f14038e) {
            this.f14035b = j10;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f14038e) {
            this.f14036c = interpolator;
        }
        return this;
    }

    public h g(InterfaceC1404q0 interfaceC1404q0) {
        if (!this.f14038e) {
            this.f14037d = interfaceC1404q0;
        }
        return this;
    }

    public void h() {
        if (this.f14038e) {
            return;
        }
        for (C1402p0 c1402p0 : this.f14034a) {
            long j10 = this.f14035b;
            if (j10 >= 0) {
                c1402p0.f(j10);
            }
            Interpolator interpolator = this.f14036c;
            if (interpolator != null) {
                c1402p0.g(interpolator);
            }
            if (this.f14037d != null) {
                c1402p0.h(this.f14039f);
            }
            c1402p0.l();
        }
        this.f14038e = true;
    }
}
