package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: renamed from: androidx.appcompat.widget.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatDrawableManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1356k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f14857b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C1356k f14858c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private X f14859a;

    /* JADX INFO: renamed from: androidx.appcompat.widget.k$a */
    /* JADX INFO: compiled from: AppCompatDrawableManager.java */
    class a implements X.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f14860a = {p067e.e.f31311R, p067e.e.f31309P, p067e.e.f31313a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f14861b = {p067e.e.f31327o, p067e.e.f31295B, p067e.e.f31332t, p067e.e.f31328p, p067e.e.f31329q, p067e.e.f31331s, p067e.e.f31330r};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f14862c = {p067e.e.f31308O, p067e.e.f31310Q, p067e.e.f31323k, p067e.e.f31304K, p067e.e.f31305L, p067e.e.f31306M, p067e.e.f31307N};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f14863d = {p067e.e.f31335w, p067e.e.f31321i, p067e.e.f31334v};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f14864e = {p067e.e.f31303J, p067e.e.f31312S};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f14865f = {p067e.e.f31315c, p067e.e.f31319g, p067e.e.f31316d, p067e.e.f31320h};

        a() {
        }

        private boolean f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i10) {
            int iC = c0.c(context, p067e.a.f31270w);
            return new ColorStateList(new int[][]{c0.f14801b, c0.f14804e, c0.f14802c, c0.f14808i}, new int[]{c0.b(context, p067e.a.f31268u), androidx.core.graphics.c.g(iC, i10), androidx.core.graphics.c.g(iC, i10), i10});
        }

        private ColorStateList i(Context context) {
            return h(context, c0.c(context, p067e.a.f31267t));
        }

        private ColorStateList j(Context context) {
            return h(context, c0.c(context, p067e.a.f31268u));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListE = c0.e(context, p067e.a.f31273z);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = c0.f14801b;
                iArr2[0] = c0.b(context, p067e.a.f31273z);
                iArr[1] = c0.f14805f;
                iArr2[1] = c0.c(context, p067e.a.f31269v);
                iArr[2] = c0.f14808i;
                iArr2[2] = c0.c(context, p067e.a.f31273z);
            } else {
                int[] iArr3 = c0.f14801b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = c0.f14805f;
                iArr2[1] = c0.c(context, p067e.a.f31269v);
                iArr[2] = c0.f14808i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(X x10, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableI = x10.i(context, p067e.e.f31299F);
            Drawable drawableI2 = x10.i(context, p067e.e.f31300G);
            if ((drawableI instanceof BitmapDrawable) && drawableI.getIntrinsicWidth() == dimensionPixelSize && drawableI.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableI;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableI2 instanceof BitmapDrawable) && drawableI2.getIntrinsicWidth() == dimensionPixelSize && drawableI2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableI2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C1356k.f14857b;
            }
            drawableMutate.setColorFilter(C1356k.e(i10, mode));
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0051  */
        /* JADX WARN: Code duplicated, block: B:24:0x0062  */
        /* JADX WARN: Code duplicated, block: B:26:0x0066 A[RETURN] */
        @Override // androidx.appcompat.widget.X.c
        public boolean a(Context context, int i10, Drawable drawable) {
            int i11;
            boolean z10;
            int iRound;
            Drawable drawableMutate;
            PorterDuff.Mode mode = C1356k.f14857b;
            if (!f(this.f14860a, i10)) {
                if (f(this.f14862c, i10)) {
                    i11 = p067e.a.f31269v;
                } else {
                    if (f(this.f14863d, i10)) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    } else if (i10 == p067e.e.f31333u) {
                        z10 = true;
                        iRound = Math.round(40.8f);
                        i11 = 16842800;
                        mode = mode;
                    } else if (i10 != p067e.e.f31324l) {
                        i11 = 0;
                        z10 = false;
                        iRound = -1;
                    }
                    mode = mode;
                    iRound = -1;
                    i11 = 16842801;
                    z10 = true;
                }
                if (z10) {
                    return false;
                }
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(C1356k.e(c0.c(context, i11), mode));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            i11 = p067e.a.f31271x;
            z10 = true;
            iRound = -1;
            if (z10) {
                return false;
            }
            drawableMutate = drawable.mutate();
            drawableMutate.setColorFilter(C1356k.e(c0.c(context, i11), mode));
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.X.c
        public PorterDuff.Mode b(int i10) {
            if (i10 == p067e.e.f31301H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.X.c
        public Drawable c(X x10, Context context, int i10) {
            if (i10 == p067e.e.f31322j) {
                return new LayerDrawable(new Drawable[]{x10.i(context, p067e.e.f31321i), x10.i(context, p067e.e.f31323k)});
            }
            if (i10 == p067e.e.f31337y) {
                return l(x10, context, p067e.d.f31291i);
            }
            if (i10 == p067e.e.f31336x) {
                return l(x10, context, p067e.d.f31292j);
            }
            if (i10 == p067e.e.f31338z) {
                return l(x10, context, p067e.d.f31293k);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.X.c
        public ColorStateList d(Context context, int i10) {
            if (i10 == p067e.e.f31325m) {
                return p083f.a.a(context, p067e.c.f31279e);
            }
            if (i10 == p067e.e.f31302I) {
                return p083f.a.a(context, p067e.c.f31282h);
            }
            if (i10 == p067e.e.f31301H) {
                return k(context);
            }
            if (i10 == p067e.e.f31318f) {
                return j(context);
            }
            if (i10 == p067e.e.f31314b) {
                return g(context);
            }
            if (i10 == p067e.e.f31317e) {
                return i(context);
            }
            if (i10 == p067e.e.f31297D || i10 == p067e.e.f31298E) {
                return p083f.a.a(context, p067e.c.f31281g);
            }
            if (f(this.f14861b, i10)) {
                return c0.e(context, p067e.a.f31271x);
            }
            if (f(this.f14864e, i10)) {
                return p083f.a.a(context, p067e.c.f31278d);
            }
            if (f(this.f14865f, i10)) {
                return p083f.a.a(context, p067e.c.f31277c);
            }
            if (i10 == p067e.e.f31294A) {
                return p083f.a.a(context, p067e.c.f31280f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.X.c
        public boolean e(Context context, int i10, Drawable drawable) {
            if (i10 == p067e.e.f31296C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), c0.c(context, p067e.a.f31271x), C1356k.f14857b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), c0.c(context, p067e.a.f31271x), C1356k.f14857b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), c0.c(context, p067e.a.f31269v), C1356k.f14857b);
                return true;
            }
            if (i10 != p067e.e.f31337y && i10 != p067e.e.f31336x && i10 != p067e.e.f31338z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), c0.b(context, p067e.a.f31271x), C1356k.f14857b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), c0.c(context, p067e.a.f31269v), C1356k.f14857b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), c0.c(context, p067e.a.f31269v), C1356k.f14857b);
            return true;
        }
    }

    public static synchronized C1356k b() {
        try {
            if (f14858c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f14858c;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        return X.k(i10, mode);
    }

    public static synchronized void h() {
        if (f14858c == null) {
            C1356k c1356k = new C1356k();
            f14858c = c1356k;
            c1356k.f14859a = X.g();
            f14858c.f14859a.t(new a());
        }
    }

    static void i(Drawable drawable, f0 f0Var, int[] iArr) {
        X.v(drawable, f0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i10) {
        return this.f14859a.i(context, i10);
    }

    synchronized Drawable d(Context context, int i10, boolean z10) {
        return this.f14859a.j(context, i10, z10);
    }

    synchronized ColorStateList f(Context context, int i10) {
        return this.f14859a.l(context, i10);
    }

    public synchronized void g(Context context) {
        this.f14859a.r(context);
    }
}
