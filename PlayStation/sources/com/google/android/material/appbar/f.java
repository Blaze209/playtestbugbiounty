package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.C1382f0;

/* JADX INFO: compiled from: ViewOffsetHelper.java */
/* JADX INFO: loaded from: classes2.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f27082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f27087f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f27088g = true;

    public f(View view) {
        this.f27082a = view;
    }

    void a() {
        View view = this.f27082a;
        C1382f0.Y(view, this.f27085d - (view.getTop() - this.f27083b));
        View view2 = this.f27082a;
        C1382f0.X(view2, this.f27086e - (view2.getLeft() - this.f27084c));
    }

    public int b() {
        return this.f27085d;
    }

    void c() {
        this.f27083b = this.f27082a.getTop();
        this.f27084c = this.f27082a.getLeft();
    }

    public boolean d(int i10) {
        if (!this.f27088g || this.f27086e == i10) {
            return false;
        }
        this.f27086e = i10;
        a();
        return true;
    }

    public boolean e(int i10) {
        if (!this.f27087f || this.f27085d == i10) {
            return false;
        }
        this.f27085d = i10;
        a();
        return true;
    }
}
