package com.google.android.material.timepicker;

import J8.g;
import J8.i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.C1382f0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p243p8.h;
import p243p8.l;

/* JADX INFO: compiled from: RadialViewGroup.java */
/* JADX INFO: loaded from: classes2.dex */
class d extends ConstraintLayout {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final Runnable f28436Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f28437R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private g f28438S;

    public d(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f28436Q);
            handler.post(this.f28436Q);
        }
    }

    private void t(List<View> list, androidx.constraintlayout.widget.e eVar, int i10) {
        Iterator<View> it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            eVar.h(it.next().getId(), p243p8.f.f42656c, i10, size);
            size += 360.0f / list.size();
        }
    }

    private Drawable u() {
        g gVar = new g();
        this.f28438S = gVar;
        gVar.X(new i(0.5f));
        this.f28438S.Z(ColorStateList.valueOf(-1));
        return this.f28438S;
    }

    private static boolean y(View view) {
        return "skip".equals(view.getTag());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            view.setId(C1382f0.k());
        }
        A();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        z();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        A();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f28438S.Z(ColorStateList.valueOf(i10));
    }

    int v(int i10) {
        return i10 == 2 ? Math.round(this.f28437R * 0.66f) : this.f28437R;
    }

    public int w() {
        return this.f28437R;
    }

    public void x(int i10) {
        this.f28437R = i10;
        z();
    }

    protected void z() {
        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
        eVar.f(this);
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() != p243p8.f.f42656c && !y(childAt)) {
                int i11 = (Integer) childAt.getTag(p243p8.f.f42664k);
                if (i11 == null) {
                    i11 = 1;
                }
                if (!map.containsKey(i11)) {
                    map.put(i11, new ArrayList());
                }
                ((List) map.get(i11)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            t((List) entry.getValue(), eVar, v(((Integer) entry.getKey()).intValue()));
        }
        eVar.c(this);
    }

    public d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(h.f42689g, this);
        C1382f0.r0(this, u());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f43077i5, i10, 0);
        this.f28437R = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.f43086j5, 0);
        this.f28436Q = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f28435q.z();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }
}
