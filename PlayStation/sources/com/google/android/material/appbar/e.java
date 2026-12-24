package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: ViewOffsetBehavior.java */
/* JADX INFO: loaded from: classes2.dex */
class e<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f27079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27081c;

    public e() {
        this.f27080b = 0;
        this.f27081c = 0;
    }

    public int E() {
        f fVar = this.f27079a;
        if (fVar != null) {
            return fVar.b();
        }
        return 0;
    }

    protected void F(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        coordinatorLayout.K(v10, i10);
    }

    public boolean G(int i10) {
        f fVar = this.f27079a;
        if (fVar != null) {
            return fVar.e(i10);
        }
        this.f27080b = i10;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        F(coordinatorLayout, v10, i10);
        if (this.f27079a == null) {
            this.f27079a = new f(v10);
        }
        this.f27079a.c();
        this.f27079a.a();
        int i11 = this.f27080b;
        if (i11 != 0) {
            this.f27079a.e(i11);
            this.f27080b = 0;
        }
        int i12 = this.f27081c;
        if (i12 == 0) {
            return true;
        }
        this.f27079a.d(i12);
        this.f27081c = 0;
        return true;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27080b = 0;
        this.f27081c = 0;
    }
}
