package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: compiled from: Barrier.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends c {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f15351B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f15352C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private p220o0.a f15353D;

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void o(p220o0.e eVar, int i10, boolean z10) {
        this.f15352C = i10;
        if (z10) {
            int i11 = this.f15351B;
            if (i11 == 5) {
                this.f15352C = 1;
            } else if (i11 == 6) {
                this.f15352C = 0;
            }
        } else {
            int i12 = this.f15351B;
            if (i12 == 5) {
                this.f15352C = 0;
            } else if (i12 == 6) {
                this.f15352C = 1;
            }
        }
        if (eVar instanceof p220o0.a) {
            ((p220o0.a) eVar).P0(this.f15352C);
        }
    }

    @Override // androidx.constraintlayout.widget.c
    protected void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f15353D = new p220o0.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, k.f15677a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == k.f15789q1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f15782p1) {
                    this.f15353D.O0(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == k.f15796r1) {
                    this.f15353D.Q0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
        }
        this.f15374w = this.f15353D;
        m();
    }

    public int getMargin() {
        return this.f15353D.M0();
    }

    public int getType() {
        return this.f15351B;
    }

    @Override // androidx.constraintlayout.widget.c
    public void h(p220o0.e eVar, boolean z10) {
        o(eVar, this.f15351B, z10);
    }

    public boolean n() {
        return this.f15353D.K0();
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f15353D.O0(z10);
    }

    public void setDpMargin(int i10) {
        this.f15353D.Q0((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f15353D.Q0(i10);
    }

    public void setType(int i10) {
        this.f15351B = i10;
    }
}
