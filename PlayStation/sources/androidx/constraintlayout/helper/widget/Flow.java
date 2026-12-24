package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.k;
import androidx.constraintlayout.widget.l;
import p220o0.e;
import p220o0.g;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends l {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private g f15250D;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.l, androidx.constraintlayout.widget.c
    protected void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f15250D = new g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, k.f15677a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == k.f15684b1) {
                    this.f15250D.S1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f15691c1) {
                    this.f15250D.Y0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f15761m1) {
                    this.f15250D.d1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f15768n1) {
                    this.f15250D.a1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f15698d1) {
                    this.f15250D.b1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f15705e1) {
                    this.f15250D.e1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f15712f1) {
                    this.f15250D.c1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f15719g1) {
                    this.f15250D.Z0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f15587L1) {
                    this.f15250D.X1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f15520B1) {
                    this.f15250D.M1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f15581K1) {
                    this.f15250D.W1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f15824v1) {
                    this.f15250D.G1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f15534D1) {
                    this.f15250D.O1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f15838x1) {
                    this.f15250D.I1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f15548F1) {
                    this.f15250D.Q1(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f15852z1) {
                    this.f15250D.K1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == k.f15817u1) {
                    this.f15250D.F1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == k.f15527C1) {
                    this.f15250D.N1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == k.f15831w1) {
                    this.f15250D.H1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == k.f15541E1) {
                    this.f15250D.P1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == k.f15569I1) {
                    this.f15250D.U1(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == k.f15845y1) {
                    this.f15250D.J1(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == k.f15562H1) {
                    this.f15250D.T1(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == k.f15513A1) {
                    this.f15250D.L1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f15575J1) {
                    this.f15250D.V1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == k.f15555G1) {
                    this.f15250D.R1(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
        }
        this.f15374w = this.f15250D;
        m();
    }

    @Override // androidx.constraintlayout.widget.c
    public void h(e eVar, boolean z10) {
        this.f15250D.K0(z10);
    }

    @Override // androidx.constraintlayout.widget.l
    public void n(p220o0.l lVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (lVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            lVar.S0(mode, size, mode2, size2);
            setMeasuredDimension(lVar.N0(), lVar.M0());
        }
    }

    @Override // androidx.constraintlayout.widget.c, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int i10, int i11) {
        n(this.f15250D, i10, i11);
    }

    public void setFirstHorizontalBias(float f10) {
        this.f15250D.F1(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f15250D.G1(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f15250D.H1(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f15250D.I1(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f15250D.J1(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f15250D.K1(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f15250D.L1(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f15250D.M1(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f15250D.R1(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f15250D.S1(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.f15250D.Y0(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f15250D.Z0(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f15250D.b1(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f15250D.c1(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f15250D.e1(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f15250D.T1(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f15250D.U1(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f15250D.V1(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f15250D.W1(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f15250D.X1(i10);
        requestLayout();
    }
}
