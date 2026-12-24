package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: RightSheetDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SideSheetBehavior<? extends View> f28080a;

    b(SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f28080a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.d
    int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.sidesheet.d
    float b(int i10) {
        float fD = d();
        return (fD - i10) / (fD - c());
    }

    @Override // com.google.android.material.sidesheet.d
    int c() {
        return Math.max(0, (d() - this.f28080a.Y()) - this.f28080a.d0());
    }

    @Override // com.google.android.material.sidesheet.d
    int d() {
        return this.f28080a.g0();
    }

    @Override // com.google.android.material.sidesheet.d
    int e() {
        return this.f28080a.g0();
    }

    @Override // com.google.android.material.sidesheet.d
    int f() {
        return c();
    }

    @Override // com.google.android.material.sidesheet.d
    <V extends View> int g(V v10) {
        return v10.getLeft() - this.f28080a.d0();
    }

    @Override // com.google.android.material.sidesheet.d
    public int h(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // com.google.android.material.sidesheet.d
    int i() {
        return 0;
    }

    @Override // com.google.android.material.sidesheet.d
    boolean j(float f10) {
        return f10 < 0.0f;
    }

    @Override // com.google.android.material.sidesheet.d
    boolean k(View view) {
        return view.getLeft() > (d() + c()) / 2;
    }

    @Override // com.google.android.material.sidesheet.d
    boolean l(float f10, float f11) {
        return e.a(f10, f11) && Math.abs(f10) > ((float) this.f28080a.h0());
    }

    @Override // com.google.android.material.sidesheet.d
    boolean m(View view, float f10) {
        return Math.abs(((float) view.getRight()) + (f10 * this.f28080a.b0())) > this.f28080a.c0();
    }

    @Override // com.google.android.material.sidesheet.d
    void n(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int iG0 = this.f28080a.g0();
        if (i10 <= iG0) {
            marginLayoutParams.rightMargin = iG0 - i10;
        }
    }
}
