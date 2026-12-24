package com.google.android.material.textfield;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: CutoutDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
class h extends J8.g {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    b f28260S;

    /* JADX INFO: compiled from: CutoutDrawable.java */
    @TargetApi(18)
    private static class c extends h {
        c(b bVar) {
            super(bVar);
        }

        @Override // J8.g
        protected void r(Canvas canvas) {
            if (this.f28260S.f28261w.isEmpty()) {
                super.r(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.f28260S.f28261w);
            super.r(canvas);
            canvas.restore();
        }
    }

    static h l0(J8.k kVar) {
        if (kVar == null) {
            kVar = new J8.k();
        }
        return m0(new b(kVar, new RectF()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h m0(b bVar) {
        return new c(bVar);
    }

    @Override // J8.g, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f28260S = new b(this.f28260S);
        return this;
    }

    boolean n0() {
        return !this.f28260S.f28261w.isEmpty();
    }

    void o0() {
        p0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void p0(float f10, float f11, float f12, float f13) {
        if (f10 == this.f28260S.f28261w.left && f11 == this.f28260S.f28261w.top && f12 == this.f28260S.f28261w.right && f13 == this.f28260S.f28261w.bottom) {
            return;
        }
        this.f28260S.f28261w.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    void q0(RectF rectF) {
        p0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: compiled from: CutoutDrawable.java */
    private static final class b extends J8.g.c {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final RectF f28261w;

        @Override // J8.g.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h hVarM0 = h.m0(this);
            hVarM0.invalidateSelf();
            return hVarM0;
        }

        private b(J8.k kVar, RectF rectF) {
            super(kVar, null);
            this.f28261w = rectF;
        }

        private b(b bVar) {
            super(bVar);
            this.f28261w = bVar.f28261w;
        }
    }

    private h(b bVar) {
        super(bVar);
        this.f28260S = bVar;
    }
}
