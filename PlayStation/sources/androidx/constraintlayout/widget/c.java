package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: ConstraintHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends View {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private HashMap<Integer, String> f15370A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected int[] f15371q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected int f15372u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected Context f15373v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected p220o0.i f15374w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected boolean f15375x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected String f15376y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View[] f15377z;

    public c(Context context) {
        super(context);
        this.f15371q = new int[32];
        this.f15375x = false;
        this.f15377z = null;
        this.f15370A = new HashMap<>();
        this.f15373v = context;
        g(null);
    }

    private void a(String str) {
        if (str == null || str.length() == 0 || this.f15373v == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iF = f(strTrim);
        if (iF != 0) {
            this.f15370A.put(Integer.valueOf(iF), strTrim);
            b(iF);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    private void b(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f15372u + 1;
        int[] iArr = this.f15371q;
        if (i11 > iArr.length) {
            this.f15371q = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f15371q;
        int i12 = this.f15372u;
        iArr2[i12] = i10;
        this.f15372u = i12 + 1;
    }

    private int e(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f15373v.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int f(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iE = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objF = constraintLayout.f(0, str);
            if (objF instanceof Integer) {
                iE = ((Integer) objF).intValue();
            }
        }
        if (iE == 0 && constraintLayout != null) {
            iE = e(constraintLayout, str);
        }
        if (iE == 0) {
            try {
                iE = j.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iE == 0 ? this.f15373v.getResources().getIdentifier(str, "id", this.f15373v.getPackageName()) : iE;
    }

    protected void c() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        d((ConstraintLayout) parent);
    }

    protected void d(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f15372u; i10++) {
            View viewH = constraintLayout.h(this.f15371q[i10]);
            if (viewH != null) {
                viewH.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewH.setTranslationZ(viewH.getTranslationZ() + elevation);
                }
            }
        }
    }

    protected void g(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, k.f15677a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == k.f15810t1) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f15376y = string;
                    setIds(string);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f15371q, this.f15372u);
    }

    public void l(ConstraintLayout constraintLayout) {
        String str;
        int iE;
        if (isInEditMode()) {
            setIds(this.f15376y);
        }
        p220o0.i iVar = this.f15374w;
        if (iVar == null) {
            return;
        }
        iVar.a();
        for (int i10 = 0; i10 < this.f15372u; i10++) {
            int i11 = this.f15371q[i10];
            View viewH = constraintLayout.h(i11);
            if (viewH == null && (iE = e(constraintLayout, (str = this.f15370A.get(Integer.valueOf(i11))))) != 0) {
                this.f15371q[i10] = iE;
                this.f15370A.put(Integer.valueOf(iE), str);
                viewH = constraintLayout.h(iE);
            }
            if (viewH != null) {
                this.f15374w.b(constraintLayout.i(viewH));
            }
        }
        this.f15374w.c(constraintLayout.f15269v);
    }

    public void m() {
        if (this.f15374w == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f15328n0 = (p220o0.e) this.f15374w;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f15376y;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f15375x) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void setIds(String str) {
        this.f15376y = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f15372u = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                a(str.substring(i10));
                return;
            } else {
                a(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f15376y = null;
        this.f15372u = 0;
        for (int i10 : iArr) {
            b(i10);
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15371q = new int[32];
        this.f15375x = false;
        this.f15377z = null;
        this.f15370A = new HashMap<>();
        this.f15373v = context;
        g(attributeSet);
    }

    public void i(ConstraintLayout constraintLayout) {
    }

    public void j(ConstraintLayout constraintLayout) {
    }

    public void k(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public void h(p220o0.e eVar, boolean z10) {
    }
}
