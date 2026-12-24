package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: ViewBoundsCheck.java */
/* JADX INFO: loaded from: classes.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f20729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f20730b = new a();

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20731a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20733c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f20734d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f20735e;

        a() {
        }

        void a(int i10) {
            this.f20731a = i10 | this.f20731a;
        }

        boolean b() {
            int i10 = this.f20731a;
            if ((i10 & 7) != 0 && (i10 & c(this.f20734d, this.f20732b)) == 0) {
                return false;
            }
            int i11 = this.f20731a;
            if ((i11 & 112) != 0 && (i11 & (c(this.f20734d, this.f20733c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f20731a;
            if ((i12 & 1792) != 0 && (i12 & (c(this.f20735e, this.f20732b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f20731a;
            return (i13 & 28672) == 0 || (i13 & (c(this.f20735e, this.f20733c) << 12)) != 0;
        }

        int c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        void d() {
            this.f20731a = 0;
        }

        void e(int i10, int i11, int i12, int i13) {
            this.f20732b = i10;
            this.f20733c = i11;
            this.f20734d = i12;
            this.f20735e = i13;
        }
    }

    /* JADX INFO: compiled from: ViewBoundsCheck.java */
    interface b {
        int a(View view);

        int b();

        int c();

        int d(View view);

        View getChildAt(int i10);
    }

    o(b bVar) {
        this.f20729a = bVar;
    }

    View a(int i10, int i11, int i12, int i13) {
        int iB = this.f20729a.b();
        int iC = this.f20729a.c();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View childAt = this.f20729a.getChildAt(i10);
            this.f20730b.e(iB, iC, this.f20729a.a(childAt), this.f20729a.d(childAt));
            if (i12 != 0) {
                this.f20730b.d();
                this.f20730b.a(i12);
                if (this.f20730b.b()) {
                    return childAt;
                }
            }
            if (i13 != 0) {
                this.f20730b.d();
                this.f20730b.a(i13);
                if (this.f20730b.b()) {
                    view = childAt;
                }
            }
            i10 += i14;
        }
        return view;
    }

    boolean b(View view, int i10) {
        this.f20730b.e(this.f20729a.b(), this.f20729a.c(), this.f20729a.a(view), this.f20729a.d(view));
        if (i10 == 0) {
            return false;
        }
        this.f20730b.d();
        this.f20730b.a(i10);
        return this.f20730b.b();
    }
}
