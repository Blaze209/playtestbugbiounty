package F8;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.C1366v;
import androidx.core.widget.c;
import com.google.android.material.internal.r;
import p243p8.b;
import p243p8.k;
import p243p8.l;

/* JADX INFO: compiled from: MaterialRadioButton.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends C1366v {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ColorStateList f2542x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f2543y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f2541z = k.f42757x;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int[][] f2540A = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.f42494V);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f2542x == null) {
            int iD = p393z8.a.d(this, b.f42513h);
            int iD2 = p393z8.a.d(this, b.f42519m);
            int iD3 = p393z8.a.d(this, b.f42525s);
            int[][] iArr = f2540A;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = p393z8.a.j(iD3, iD, 1.0f);
            iArr2[1] = p393z8.a.j(iD3, iD2, 0.54f);
            iArr2[2] = p393z8.a.j(iD3, iD2, 0.38f);
            iArr2[3] = p393z8.a.j(iD3, iD2, 0.38f);
            this.f2542x = new ColorStateList(iArr, iArr2);
        }
        return this.f2542x;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2543y && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f2543y = z10;
        if (z10) {
            c.d(this, getMaterialThemeColorsTintList());
        } else {
            c.d(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f2541z;
        super(N8.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayI = r.i(context2, attributeSet, l.f42989Z3, i10, i11, new int[0]);
        if (typedArrayI.hasValue(l.f42999a4)) {
            c.d(this, G8.c.a(context2, typedArrayI, l.f42999a4));
        }
        this.f2543y = typedArrayI.getBoolean(l.f43009b4, false);
        typedArrayI.recycle();
    }
}
