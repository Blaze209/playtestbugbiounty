package p105g5;

import L4.k;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.Arrays;
import p345w5.m;

/* JADX INFO: renamed from: g5.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FadeDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class C2343f extends C2338a {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Drawable[] f33925B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final boolean f33926C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final int f33927D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final int f33928E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    int f33929F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    int f33930G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    long f33931H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    int[] f33932I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    int[] f33933J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    int f33934K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    boolean[] f33935L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    int f33936M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private m f33937N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f33938O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f33939P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f33940Q;

    public C2343f(Drawable[] drawableArr, boolean z10, int i10) {
        super(drawableArr);
        this.f33940Q = true;
        k.j(drawableArr.length >= 1, "At least one layer required!");
        this.f33925B = drawableArr;
        this.f33932I = new int[drawableArr.length];
        this.f33933J = new int[drawableArr.length];
        this.f33934K = 255;
        this.f33935L = new boolean[drawableArr.length];
        this.f33936M = 0;
        this.f33926C = z10;
        this.f33927D = z10 ? 255 : 0;
        this.f33928E = i10;
        t();
    }

    private void g(Canvas canvas, Drawable drawable, int i10) {
        if (drawable == null || i10 <= 0) {
            return;
        }
        this.f33936M++;
        if (this.f33940Q) {
            drawable.mutate();
        }
        drawable.setAlpha(i10);
        this.f33936M--;
        drawable.draw(canvas);
    }

    private void q() {
        if (this.f33938O) {
            this.f33938O = false;
            m mVar = this.f33937N;
            if (mVar != null) {
                mVar.c();
            }
        }
    }

    private void r() {
        int i10;
        if (!this.f33938O && (i10 = this.f33928E) >= 0) {
            boolean[] zArr = this.f33935L;
            if (i10 < zArr.length && zArr[i10]) {
                this.f33938O = true;
                m mVar = this.f33937N;
                if (mVar != null) {
                    mVar.a();
                }
            }
        }
    }

    private void s() {
        if (this.f33939P && this.f33929F == 2 && this.f33935L[this.f33928E]) {
            m mVar = this.f33937N;
            if (mVar != null) {
                mVar.b();
            }
            this.f33939P = false;
        }
    }

    private void t() {
        this.f33929F = 2;
        Arrays.fill(this.f33932I, this.f33927D);
        this.f33932I[0] = 255;
        Arrays.fill(this.f33933J, this.f33927D);
        this.f33933J[0] = 255;
        Arrays.fill(this.f33935L, this.f33926C);
        this.f33935L[0] = true;
    }

    private boolean v(float f10) {
        boolean z10 = true;
        for (int i10 = 0; i10 < this.f33925B.length; i10++) {
            boolean z11 = this.f33935L[i10];
            int i11 = z11 ? 1 : -1;
            int[] iArr = this.f33933J;
            int i12 = (int) (this.f33932I[i10] + (i11 * 255 * f10));
            iArr[i10] = i12;
            if (i12 < 0) {
                iArr[i10] = 0;
            }
            if (iArr[i10] > 255) {
                iArr[i10] = 255;
            }
            if (z11 && iArr[i10] < 255) {
                z10 = false;
            }
            if (!z11 && iArr[i10] > 0) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057 A[LOOP:0: B:25:0x0052->B:27:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[EDGE_INSN: B:32:0x0072->B:28:0x0072 BREAK  A[LOOP:0: B:25:0x0052->B:27:0x0057], SYNTHETIC] */
    @Override // p105g5.C2338a, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean zV;
        Drawable[] drawableArr;
        int i10 = this.f33929F;
        int i11 = 0;
        boolean z10 = true;
        if (i10 != 0) {
            if (i10 == 1) {
                k.i(this.f33930G > 0);
                zV = v((p() - this.f33931H) / this.f33930G);
                this.f33929F = zV ? 2 : 1;
            }
            while (true) {
                drawableArr = this.f33925B;
                if (i11 < drawableArr.length) {
                    break;
                }
                g(canvas, drawableArr[i11], (int) Math.ceil(((double) (this.f33933J[i11] * this.f33934K)) / 255.0d));
                i11++;
            }
            if (z10) {
                invalidateSelf();
            } else {
                q();
                s();
            }
        }
        System.arraycopy(this.f33933J, 0, this.f33932I, 0, this.f33925B.length);
        this.f33931H = p();
        zV = v(this.f33930G == 0 ? 1.0f : 0.0f);
        r();
        this.f33929F = zV ? 2 : 1;
        z10 = zV;
        while (true) {
            drawableArr = this.f33925B;
            if (i11 < drawableArr.length) {
                break;
                break;
            } else {
                g(canvas, drawableArr[i11], (int) Math.ceil(((double) (this.f33933J[i11] * this.f33934K)) / 255.0d));
                i11++;
            }
        }
        if (z10) {
            invalidateSelf();
        } else {
            q();
            s();
        }
    }

    public void f() {
        this.f33936M++;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f33934K;
    }

    public void i() {
        this.f33936M--;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f33936M == 0) {
            super.invalidateSelf();
        }
    }

    public void k() {
        this.f33929F = 0;
        Arrays.fill(this.f33935L, true);
        invalidateSelf();
    }

    public void l(int i10) {
        this.f33929F = 0;
        this.f33935L[i10] = true;
        invalidateSelf();
    }

    public void m(int i10) {
        this.f33929F = 0;
        this.f33935L[i10] = false;
        invalidateSelf();
    }

    public void o() {
        this.f33929F = 2;
        for (int i10 = 0; i10 < this.f33925B.length; i10++) {
            this.f33933J[i10] = this.f33935L[i10] ? 255 : 0;
        }
        invalidateSelf();
    }

    protected long p() {
        return SystemClock.uptimeMillis();
    }

    @Override // p105g5.C2338a, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f33934K != i10) {
            this.f33934K = i10;
            invalidateSelf();
        }
    }

    public void u(int i10) {
        this.f33930G = i10;
        if (this.f33929F == 1) {
            this.f33929F = 0;
        }
    }
}
