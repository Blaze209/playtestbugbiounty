package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: LeftSheetDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SideSheetBehavior<? extends View> f28079a;

    a(SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f28079a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.d
    int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.google.android.material.sidesheet.d
    float b(int i10) {
        float fD = d();
        return (i10 - fD) / (c() - fD);
    }

    @Override // com.google.android.material.sidesheet.d
    int c() {
        return Math.max(0, this.f28079a.f0() + this.f28079a.d0());
    }

    @Override // com.google.android.material.sidesheet.d
    int d() {
        return (-this.f28079a.Y()) - this.f28079a.d0();
    }

    @Override // com.google.android.material.sidesheet.d
    int e() {
        return this.f28079a.d0();
    }

    @Override // com.google.android.material.sidesheet.d
    int f() {
        return -this.f28079a.Y();
    }

    @Override // com.google.android.material.sidesheet.d
    <V extends View> int g(V v10) {
        return v10.getRight() + this.f28079a.d0();
    }

    @Override // com.google.android.material.sidesheet.d
    public int h(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // com.google.android.material.sidesheet.d
    int i() {
        return 1;
    }

    @Override // com.google.android.material.sidesheet.d
    boolean j(float f10) {
        return f10 > 0.0f;
    }

    @Override // com.google.android.material.sidesheet.d
    boolean k(View view) {
        return view.getRight() < (c() - d()) / 2;
    }

    @Override // com.google.android.material.sidesheet.d
    boolean l(float f10, float f11) {
        return e.a(f10, f11) && Math.abs(f10) > ((float) this.f28079a.h0());
    }

    @Override // com.google.android.material.sidesheet.d
    boolean m(View view, float f10) {
        return Math.abs(((float) view.getLeft()) + (f10 * this.f28079a.b0())) > this.f28079a.c0();
    }

    @Override // com.google.android.material.sidesheet.d
    void n(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        if (i10 <= this.f28079a.g0()) {
            marginLayoutParams.leftMargin = i11;
        }
    }
}
