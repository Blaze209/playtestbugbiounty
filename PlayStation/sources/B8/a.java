package B8;

import G8.b;
import android.content.Context;
import android.graphics.Color;
import androidx.core.graphics.c;

/* JADX INFO: compiled from: ElevationOverlayProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f1013f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f1014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f1018e;

    public a(Context context) {
        this(b.b(context, p243p8.b.f42530x, false), p393z8.a.b(context, p243p8.b.f42529w, 0), p393z8.a.b(context, p243p8.b.f42528v, 0), p393z8.a.b(context, p243p8.b.f42525s, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean e(int i10) {
        return c.k(i10, 255) == this.f1017d;
    }

    public float a(float f10) {
        float f11 = this.f1018e;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i10, float f10) {
        int i11;
        float fA = a(f10);
        int iAlpha = Color.alpha(i10);
        int iJ = p393z8.a.j(c.k(i10, 255), this.f1015b, fA);
        if (fA > 0.0f && (i11 = this.f1016c) != 0) {
            iJ = p393z8.a.i(iJ, c.k(i11, f1013f));
        }
        return c.k(iJ, iAlpha);
    }

    public int c(int i10, float f10) {
        return (this.f1014a && e(i10)) ? b(i10, f10) : i10;
    }

    public boolean d() {
        return this.f1014a;
    }

    public a(boolean z10, int i10, int i11, int i12, float f10) {
        this.f1014a = z10;
        this.f1015b = i10;
        this.f1016c = i11;
        this.f1017d = i12;
        this.f1018e = f10;
    }
}
