package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: compiled from: CalendarStyle.java */
/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f27519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f27520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b f27521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b f27522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final b f27523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final b f27524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final b f27525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Paint f27526h;

    c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(G8.b.d(context, p243p8.b.f42476D, i.class.getCanonicalName()), p243p8.l.f43147q3);
        this.f27519a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p243p8.l.f43183u3, 0));
        this.f27525g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p243p8.l.f43165s3, 0));
        this.f27520b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p243p8.l.f43174t3, 0));
        this.f27521c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p243p8.l.f43192v3, 0));
        ColorStateList colorStateListA = G8.c.a(context, typedArrayObtainStyledAttributes, p243p8.l.f43201w3);
        this.f27522d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p243p8.l.f43219y3, 0));
        this.f27523e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p243p8.l.f43210x3, 0));
        this.f27524f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p243p8.l.f43228z3, 0));
        Paint paint = new Paint();
        this.f27526h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
