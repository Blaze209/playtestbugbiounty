package G8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import p243p8.l;

/* JADX INFO: compiled from: TextAppearance.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f3310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f3311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f3312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f3318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f3319j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3320k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f3321l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f3322m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f3323n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f3324o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f3325p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Typeface f3326q;

    /* JADX INFO: compiled from: TextAppearance.java */
    class a extends androidx.core.content.res.h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f3327a;

        a(f fVar) {
            this.f3327a = fVar;
        }

        @Override // androidx.core.content.res.h.e
        /* JADX INFO: renamed from: h */
        public void f(int i10) {
            d.this.f3325p = true;
            this.f3327a.a(i10);
        }

        @Override // androidx.core.content.res.h.e
        /* JADX INFO: renamed from: i */
        public void g(Typeface typeface) {
            d dVar = d.this;
            dVar.f3326q = Typeface.create(typeface, dVar.f3314e);
            d.this.f3325p = true;
            this.f3327a.b(d.this.f3326q, false);
        }
    }

    /* JADX INFO: compiled from: TextAppearance.java */
    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f3329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextPaint f3330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f3331c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f3329a = context;
            this.f3330b = textPaint;
            this.f3331c = fVar;
        }

        @Override // G8.f
        public void a(int i10) {
            this.f3331c.a(i10);
        }

        @Override // G8.f
        public void b(Typeface typeface, boolean z10) {
            d.this.p(this.f3329a, this.f3330b, typeface);
            this.f3331c.b(typeface, z10);
        }
    }

    public d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, l.f43069h6);
        l(typedArrayObtainStyledAttributes.getDimension(l.f43078i6, 0.0f));
        k(c.a(context, typedArrayObtainStyledAttributes, l.f43105l6));
        this.f3310a = c.a(context, typedArrayObtainStyledAttributes, l.f43114m6);
        this.f3311b = c.a(context, typedArrayObtainStyledAttributes, l.f43123n6);
        this.f3314e = typedArrayObtainStyledAttributes.getInt(l.f43096k6, 0);
        this.f3315f = typedArrayObtainStyledAttributes.getInt(l.f43087j6, 1);
        int iG = c.g(typedArrayObtainStyledAttributes, l.f43177t6, l.f43168s6);
        this.f3324o = typedArrayObtainStyledAttributes.getResourceId(iG, 0);
        this.f3313d = typedArrayObtainStyledAttributes.getString(iG);
        this.f3316g = typedArrayObtainStyledAttributes.getBoolean(l.f43186u6, false);
        this.f3312c = c.a(context, typedArrayObtainStyledAttributes, l.f43132o6);
        this.f3317h = typedArrayObtainStyledAttributes.getFloat(l.f43141p6, 0.0f);
        this.f3318i = typedArrayObtainStyledAttributes.getFloat(l.f43150q6, 0.0f);
        this.f3319j = typedArrayObtainStyledAttributes.getFloat(l.f43159r6, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, l.f43058g4);
        this.f3320k = typedArrayObtainStyledAttributes2.hasValue(l.f43067h4);
        this.f3321l = typedArrayObtainStyledAttributes2.getFloat(l.f43067h4, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f3326q == null && (str = this.f3313d) != null) {
            this.f3326q = Typeface.create(str, this.f3314e);
        }
        if (this.f3326q == null) {
            int i10 = this.f3315f;
            if (i10 == 1) {
                this.f3326q = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f3326q = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f3326q = Typeface.DEFAULT;
            } else {
                this.f3326q = Typeface.MONOSPACE;
            }
            this.f3326q = Typeface.create(this.f3326q, this.f3314e);
        }
    }

    private boolean m(Context context) {
        if (e.a()) {
            return true;
        }
        int i10 = this.f3324o;
        return (i10 != 0 ? androidx.core.content.res.h.c(context, i10) : null) != null;
    }

    public Typeface e() {
        d();
        return this.f3326q;
    }

    public Typeface f(Context context) {
        if (this.f3325p) {
            return this.f3326q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceH = androidx.core.content.res.h.h(context, this.f3324o);
                this.f3326q = typefaceH;
                if (typefaceH != null) {
                    this.f3326q = Typeface.create(typefaceH, this.f3314e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f3313d, e10);
            }
        }
        d();
        this.f3325p = true;
        return this.f3326q;
    }

    public void g(Context context, f fVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i10 = this.f3324o;
        if (i10 == 0) {
            this.f3325p = true;
        }
        if (this.f3325p) {
            fVar.b(this.f3326q, true);
            return;
        }
        try {
            androidx.core.content.res.h.j(context, i10, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f3325p = true;
            fVar.a(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f3313d, e10);
            this.f3325p = true;
            fVar.a(-3);
        }
    }

    public void h(Context context, TextPaint textPaint, f fVar) {
        p(context, textPaint, e());
        g(context, new b(context, textPaint, fVar));
    }

    public ColorStateList i() {
        return this.f3322m;
    }

    public float j() {
        return this.f3323n;
    }

    public void k(ColorStateList colorStateList) {
        this.f3322m = colorStateList;
    }

    public void l(float f10) {
        this.f3323n = f10;
    }

    public void n(Context context, TextPaint textPaint, f fVar) {
        o(context, textPaint, fVar);
        ColorStateList colorStateList = this.f3322m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f3319j;
        float f11 = this.f3317h;
        float f12 = this.f3318i;
        ColorStateList colorStateList2 = this.f3312c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void o(Context context, TextPaint textPaint, f fVar) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            h(context, textPaint, fVar);
        }
    }

    public void p(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceA = i.a(context, typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f3314e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f3323n);
        if (this.f3320k) {
            textPaint.setLetterSpacing(this.f3321l);
        }
    }
}
