package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ChildHelper.java */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC0252b f20588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f20589b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<View> f20590c = new ArrayList();

    /* JADX INFO: compiled from: ChildHelper.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f20591a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f20592b;

        a() {
        }

        private void c() {
            if (this.f20592b == null) {
                this.f20592b = new a();
            }
        }

        void a(int i10) {
            if (i10 < 64) {
                this.f20591a &= ~(1 << i10);
                return;
            }
            a aVar = this.f20592b;
            if (aVar != null) {
                aVar.a(i10 - 64);
            }
        }

        int b(int i10) {
            a aVar = this.f20592b;
            if (aVar == null) {
                return i10 >= 64 ? Long.bitCount(this.f20591a) : Long.bitCount(this.f20591a & ((1 << i10) - 1));
            }
            return i10 < 64 ? Long.bitCount(this.f20591a & ((1 << i10) - 1)) : aVar.b(i10 - 64) + Long.bitCount(this.f20591a);
        }

        boolean d(int i10) {
            if (i10 < 64) {
                return (this.f20591a & (1 << i10)) != 0;
            }
            c();
            return this.f20592b.d(i10 - 64);
        }

        void e(int i10, boolean z10) {
            if (i10 >= 64) {
                c();
                this.f20592b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f20591a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f20591a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f20592b != null) {
                c();
                this.f20592b.e(0, z11);
            }
        }

        boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f20592b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f20591a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f20591a = j12;
            long j13 = j10 - 1;
            this.f20591a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f20592b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f20592b.f(0);
            }
            return z10;
        }

        void g() {
            this.f20591a = 0L;
            a aVar = this.f20592b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i10) {
            if (i10 < 64) {
                this.f20591a |= 1 << i10;
            } else {
                c();
                this.f20592b.h(i10 - 64);
            }
        }

        public String toString() {
            if (this.f20592b == null) {
                return Long.toBinaryString(this.f20591a);
            }
            return this.f20592b.toString() + "xx" + Long.toBinaryString(this.f20591a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChildHelper.java */
    interface InterfaceC0252b {
        void a(View view);

        void b();

        int c(View view);

        RecyclerView.F d(View view);

        void e(int i10);

        void f(View view);

        void g(View view, int i10);

        View getChildAt(int i10);

        int getChildCount();

        void h(int i10);

        void i(View view, int i10, ViewGroup.LayoutParams layoutParams);
    }

    b(InterfaceC0252b interfaceC0252b) {
        this.f20588a = interfaceC0252b;
    }

    private int h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int childCount = this.f20588a.getChildCount();
        int i11 = i10;
        while (i11 < childCount) {
            int iB = i10 - (i11 - this.f20589b.b(i11));
            if (iB == 0) {
                while (this.f20589b.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iB;
        }
        return -1;
    }

    private void l(View view) {
        this.f20590c.add(view);
        this.f20588a.a(view);
    }

    private boolean t(View view) {
        if (!this.f20590c.remove(view)) {
            return false;
        }
        this.f20588a.f(view);
        return true;
    }

    void a(View view, int i10, boolean z10) {
        int childCount = i10 < 0 ? this.f20588a.getChildCount() : h(i10);
        this.f20589b.e(childCount, z10);
        if (z10) {
            l(view);
        }
        this.f20588a.g(view, childCount);
    }

    void b(View view, boolean z10) {
        a(view, -1, z10);
    }

    void c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int childCount = i10 < 0 ? this.f20588a.getChildCount() : h(i10);
        this.f20589b.e(childCount, z10);
        if (z10) {
            l(view);
        }
        this.f20588a.i(view, childCount, layoutParams);
    }

    void d(int i10) {
        int iH = h(i10);
        this.f20589b.f(iH);
        this.f20588a.e(iH);
    }

    View e(int i10) {
        int size = this.f20590c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = this.f20590c.get(i11);
            RecyclerView.F fD = this.f20588a.d(view);
            if (fD.m() == i10 && !fD.t() && !fD.v()) {
                return view;
            }
        }
        return null;
    }

    View f(int i10) {
        return this.f20588a.getChildAt(h(i10));
    }

    int g() {
        return this.f20588a.getChildCount() - this.f20590c.size();
    }

    View i(int i10) {
        return this.f20588a.getChildAt(i10);
    }

    int j() {
        return this.f20588a.getChildCount();
    }

    void k(View view) {
        int iC = this.f20588a.c(view);
        if (iC >= 0) {
            this.f20589b.h(iC);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int iC = this.f20588a.c(view);
        if (iC == -1 || this.f20589b.d(iC)) {
            return -1;
        }
        return iC - this.f20589b.b(iC);
    }

    boolean n(View view) {
        return this.f20590c.contains(view);
    }

    void o() {
        this.f20589b.g();
        for (int size = this.f20590c.size() - 1; size >= 0; size--) {
            this.f20588a.f(this.f20590c.get(size));
            this.f20590c.remove(size);
        }
        this.f20588a.b();
    }

    void p(View view) {
        int iC = this.f20588a.c(view);
        if (iC < 0) {
            return;
        }
        if (this.f20589b.f(iC)) {
            t(view);
        }
        this.f20588a.h(iC);
    }

    void q(int i10) {
        int iH = h(i10);
        View childAt = this.f20588a.getChildAt(iH);
        if (childAt == null) {
            return;
        }
        if (this.f20589b.f(iH)) {
            t(childAt);
        }
        this.f20588a.h(iH);
    }

    boolean r(View view) {
        int iC = this.f20588a.c(view);
        if (iC == -1) {
            t(view);
            return true;
        }
        if (!this.f20589b.d(iC)) {
            return false;
        }
        this.f20589b.f(iC);
        t(view);
        this.f20588a.h(iC);
        return true;
    }

    void s(View view) {
        int iC = this.f20588a.c(view);
        if (iC < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f20589b.d(iC)) {
            this.f20589b.a(iC);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f20589b.toString() + ", hidden list:" + this.f20590c.size();
    }
}
