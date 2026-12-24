package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.C1411u0;
import androidx.core.view.H0;
import java.util.List;

/* JADX INFO: compiled from: InsetsAnimationCallback.java */
/* JADX INFO: loaded from: classes2.dex */
class a extends C1411u0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f27263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f27266d;

    public a(View view) {
        super(0);
        this.f27266d = new int[2];
        this.f27263a = view;
    }

    @Override // androidx.core.view.C1411u0.b
    public void onEnd(C1411u0 c1411u0) {
        this.f27263a.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.C1411u0.b
    public void onPrepare(C1411u0 c1411u0) {
        this.f27263a.getLocationOnScreen(this.f27266d);
        this.f27264b = this.f27266d[1];
    }

    @Override // androidx.core.view.C1411u0.b
    public H0 onProgress(H0 h10, List<C1411u0> list) {
        for (C1411u0 c1411u0 : list) {
            if ((c1411u0.c() & H0.m.b()) != 0) {
                this.f27263a.setTranslationY(p258q8.a.c(this.f27265c, 0, c1411u0.b()));
                break;
            }
        }
        return h10;
    }

    @Override // androidx.core.view.C1411u0.b
    public C1411u0.a onStart(C1411u0 c1411u0, C1411u0.a aVar) {
        this.f27263a.getLocationOnScreen(this.f27266d);
        int i10 = this.f27264b - this.f27266d[1];
        this.f27265c = i10;
        this.f27263a.setTranslationY(i10);
        return aVar;
    }
}
