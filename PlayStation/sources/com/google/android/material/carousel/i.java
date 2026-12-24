package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MultiBrowseCarouselStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f27398d = {1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f27399e = {1, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27400c = 0;

    @Override // com.google.android.material.carousel.d
    f g(b bVar, View view) {
        float fB = bVar.b();
        if (bVar.f()) {
            fB = bVar.a();
        }
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        float f10 = ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (bVar.f()) {
            f10 = ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f11 = f10;
        float fD = d() + f11;
        float fMax = Math.max(c() + f11, fD);
        float fMin = Math.min(measuredHeight + f11, fB);
        float fA = p295t0.a.a((measuredHeight / 3.0f) + f11, fD + f11, fMax + f11);
        float f12 = (fMin + fA) / 2.0f;
        int[] iArrA = f27398d;
        if (fB < 2.0f * fD) {
            iArrA = new int[]{0};
        }
        int[] iArrA2 = f27399e;
        if (bVar.d() == 1) {
            iArrA = d.a(iArrA);
            iArrA2 = d.a(iArrA2);
        }
        int[] iArr = iArrA;
        int[] iArr2 = iArrA2;
        int iMax = (int) Math.max(1.0d, Math.floor(((fB - (e.i(iArr2) * f12)) - (e.i(iArr) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(fB / fMin);
        int i10 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = iCeil - i11;
        }
        a aVarC = a.c(fB, fA, fD, fMax, iArr, f12, iArr2, fMin, iArr3);
        this.f27400c = aVarC.e();
        if (i(aVarC, bVar.e())) {
            aVarC = a.c(fB, fA, fD, fMax, new int[]{aVarC.f27359c}, f12, new int[]{aVarC.f27360d}, fMin, new int[]{aVarC.f27363g});
        }
        return e.d(view.getContext(), f11, fB, aVarC, bVar.d());
    }

    @Override // com.google.android.material.carousel.d
    boolean h(b bVar, int i10) {
        return (i10 < this.f27400c && bVar.e() >= this.f27400c) || (i10 >= this.f27400c && bVar.e() < this.f27400c);
    }

    boolean i(a aVar, int i10) {
        int iE = aVar.e() - i10;
        boolean z10 = iE > 0 && (aVar.f27359c > 0 || aVar.f27360d > 1);
        while (iE > 0) {
            int i11 = aVar.f27359c;
            if (i11 > 0) {
                aVar.f27359c = i11 - 1;
            } else {
                int i12 = aVar.f27360d;
                if (i12 > 1) {
                    aVar.f27360d = i12 - 1;
                }
            }
            iE--;
        }
        return z10;
    }
}
