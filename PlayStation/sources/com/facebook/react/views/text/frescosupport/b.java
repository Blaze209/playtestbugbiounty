package com.facebook.react.views.text.frescosupport;

import T6.q;
import U5.c;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.TextView;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.views.image.d;
import p105g5.r;

/* JADX INFO: compiled from: FrescoBasedReactTextInlineImageSpan.java */
/* JADX INFO: loaded from: classes2.dex */
class b extends q {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Uri f25886A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f25887B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private ReadableMap f25888C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String f25889D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private TextView f25890E;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Drawable f25891u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p057d5.b f25892v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p165k5.b<p120h5.a> f25893w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Object f25894x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f25895y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f25896z;

    public b(Resources resources, int i10, int i11, int i12, Uri uri, ReadableMap readableMap, p057d5.b bVar, Object obj, String str) {
        this.f25893w = new p165k5.b<>(p120h5.b.t(resources).a());
        this.f25892v = bVar;
        this.f25894x = obj;
        this.f25896z = i12;
        this.f25886A = uri == null ? Uri.EMPTY : uri;
        this.f25888C = readableMap;
        this.f25887B = (int) C1950e0.h(i11);
        this.f25895y = (int) C1950e0.h(i10);
        this.f25889D = str;
    }

    private r i(String str) {
        return d.c(str);
    }

    @Override // T6.q
    public Drawable a() {
        return this.f25891u;
    }

    @Override // T6.q
    public int b() {
        return this.f25895y;
    }

    @Override // T6.q
    public void c() {
        this.f25893w.j();
    }

    @Override // T6.q
    public void d() {
        this.f25893w.k();
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        if (this.f25891u == null) {
            p376y6.b bVarA = p376y6.b.A(c.x(this.f25886A), this.f25888C);
            ((p120h5.a) this.f25893w.g()).t(i(this.f25889D));
            this.f25893w.o(this.f25892v.A().a(this.f25893w.f()).C(this.f25894x).E(bVarA).b());
            this.f25892v.A();
            Drawable drawableH = this.f25893w.h();
            this.f25891u = drawableH;
            drawableH.setBounds(0, 0, this.f25887B, this.f25895y);
            int i15 = this.f25896z;
            if (i15 != 0) {
                this.f25891u.setColorFilter(i15, PorterDuff.Mode.SRC_IN);
            }
            this.f25891u.setCallback(this.f25890E);
        }
        canvas.save();
        canvas.translate(f10, ((i13 + ((int) paint.descent())) - (((int) (paint.descent() - paint.ascent())) / 2)) - ((this.f25891u.getBounds().bottom - this.f25891u.getBounds().top) / 2));
        this.f25891u.draw(canvas);
        canvas.restore();
    }

    @Override // T6.q
    public void e() {
        this.f25893w.j();
    }

    @Override // T6.q
    public void f() {
        this.f25893w.k();
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            int i12 = -this.f25895y;
            fontMetricsInt.ascent = i12;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i12;
            fontMetricsInt.bottom = 0;
        }
        return this.f25887B;
    }

    @Override // T6.q
    public void h(TextView textView) {
        this.f25890E = textView;
    }
}
