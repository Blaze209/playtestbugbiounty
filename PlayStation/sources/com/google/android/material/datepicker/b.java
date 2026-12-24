package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.view.C1382f0;

/* JADX INFO: compiled from: CalendarItemStyle.java */
/* JADX INFO: loaded from: classes2.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f27513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f27514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorStateList f27515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ColorStateList f27516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f27517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final J8.k f27518f;

    private b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, J8.k kVar, Rect rect) {
        p340w0.f.d(rect.left);
        p340w0.f.d(rect.top);
        p340w0.f.d(rect.right);
        p340w0.f.d(rect.bottom);
        this.f27513a = rect;
        this.f27514b = colorStateList2;
        this.f27515c = colorStateList;
        this.f27516d = colorStateList3;
        this.f27517e = i10;
        this.f27518f = kVar;
    }

    static b a(Context context, int i10) {
        p340w0.f.b(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, p243p8.l.f42764A3);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(p243p8.l.f42773B3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(p243p8.l.f42791D3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(p243p8.l.f42782C3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(p243p8.l.f42800E3, 0));
        ColorStateList colorStateListA = G8.c.a(context, typedArrayObtainStyledAttributes, p243p8.l.f42809F3);
        ColorStateList colorStateListA2 = G8.c.a(context, typedArrayObtainStyledAttributes, p243p8.l.f42854K3);
        ColorStateList colorStateListA3 = G8.c.a(context, typedArrayObtainStyledAttributes, p243p8.l.f42836I3);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(p243p8.l.f42845J3, 0);
        J8.k kVarM = J8.k.b(context, typedArrayObtainStyledAttributes.getResourceId(p243p8.l.f42818G3, 0), typedArrayObtainStyledAttributes.getResourceId(p243p8.l.f42827H3, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, kVarM, rect);
    }

    int b() {
        return this.f27513a.bottom;
    }

    int c() {
        return this.f27513a.top;
    }

    void d(TextView textView) {
        e(textView, null, null);
    }

    void e(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        J8.g gVar = new J8.g();
        J8.g gVar2 = new J8.g();
        gVar.setShapeAppearanceModel(this.f27518f);
        gVar2.setShapeAppearanceModel(this.f27518f);
        if (colorStateList == null) {
            colorStateList = this.f27515c;
        }
        gVar.Z(colorStateList);
        gVar.e0(this.f27517e, this.f27516d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f27514b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f27514b.withAlpha(30), gVar, gVar2);
        Rect rect = this.f27513a;
        C1382f0.r0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
