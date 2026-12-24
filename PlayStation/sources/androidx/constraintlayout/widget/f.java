package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Constraints.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends ViewGroup {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    e f15494q;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public e getConstraintSet() {
        if (this.f15494q == null) {
            this.f15494q = new e();
        }
        this.f15494q.g(this);
        return this.f15494q;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.b(layoutParams);
    }

    /* JADX INFO: compiled from: Constraints.java */
    public static class a extends ConstraintLayout.b {

        /* JADX INFO: renamed from: A0, reason: collision with root package name */
        public float f15495A0;

        /* JADX INFO: renamed from: B0, reason: collision with root package name */
        public float f15496B0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public float f15497p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public boolean f15498q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public float f15499r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public float f15500s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public float f15501t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public float f15502u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public float f15503v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public float f15504w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public float f15505x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public float f15506y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public float f15507z0;

        public a(int i10, int i11) {
            super(i10, i11);
            this.f15497p0 = 1.0f;
            this.f15498q0 = false;
            this.f15499r0 = 0.0f;
            this.f15500s0 = 0.0f;
            this.f15501t0 = 0.0f;
            this.f15502u0 = 0.0f;
            this.f15503v0 = 1.0f;
            this.f15504w0 = 1.0f;
            this.f15505x0 = 0.0f;
            this.f15506y0 = 0.0f;
            this.f15507z0 = 0.0f;
            this.f15495A0 = 0.0f;
            this.f15496B0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f15497p0 = 1.0f;
            this.f15498q0 = false;
            this.f15499r0 = 0.0f;
            this.f15500s0 = 0.0f;
            this.f15501t0 = 0.0f;
            this.f15502u0 = 0.0f;
            this.f15503v0 = 1.0f;
            this.f15504w0 = 1.0f;
            this.f15505x0 = 0.0f;
            this.f15506y0 = 0.0f;
            this.f15507z0 = 0.0f;
            this.f15495A0 = 0.0f;
            this.f15496B0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f15600N2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == k.f15606O2) {
                    this.f15497p0 = typedArrayObtainStyledAttributes.getFloat(index, this.f15497p0);
                } else if (index == k.f15672Z2) {
                    this.f15499r0 = typedArrayObtainStyledAttributes.getFloat(index, this.f15499r0);
                    this.f15498q0 = true;
                } else if (index == k.f15654W2) {
                    this.f15501t0 = typedArrayObtainStyledAttributes.getFloat(index, this.f15501t0);
                } else if (index == k.f15660X2) {
                    this.f15502u0 = typedArrayObtainStyledAttributes.getFloat(index, this.f15502u0);
                } else if (index == k.f15648V2) {
                    this.f15500s0 = typedArrayObtainStyledAttributes.getFloat(index, this.f15500s0);
                } else if (index == k.f15636T2) {
                    this.f15503v0 = typedArrayObtainStyledAttributes.getFloat(index, this.f15503v0);
                } else if (index == k.f15642U2) {
                    this.f15504w0 = typedArrayObtainStyledAttributes.getFloat(index, this.f15504w0);
                } else if (index == k.f15612P2) {
                    this.f15505x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f15505x0);
                } else if (index == k.f15618Q2) {
                    this.f15506y0 = typedArrayObtainStyledAttributes.getFloat(index, this.f15506y0);
                } else if (index == k.f15624R2) {
                    this.f15507z0 = typedArrayObtainStyledAttributes.getFloat(index, this.f15507z0);
                } else if (index == k.f15630S2) {
                    this.f15495A0 = typedArrayObtainStyledAttributes.getFloat(index, this.f15495A0);
                } else if (index == k.f15666Y2) {
                    this.f15496B0 = typedArrayObtainStyledAttributes.getFloat(index, this.f15496B0);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
