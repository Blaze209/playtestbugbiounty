package androidx.media3.ui;

import Z0.F;
import Z0.N;
import Z0.Y;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p037c1.C1774a;
import p037c1.D;
import p037c1.S;
import p237p2.m;

/* JADX INFO: compiled from: LegacyPlayerControlView.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends FrameLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final View f19995A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final ImageView f19996B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final ImageView f19997C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final View f19998D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final TextView f19999E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final TextView f20000F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final k f20001G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final StringBuilder f20002H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Formatter f20003I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Y.b f20004J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Y.d f20005K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final Runnable f20006L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Runnable f20007M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final Drawable f20008N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final Drawable f20009O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final Drawable f20010P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final String f20011Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final String f20012R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final String f20013S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final Drawable f20014T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final Drawable f20015U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final float f20016V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final float f20017W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final String f20018a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final String f20019b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private N f20020c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f20021d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f20022e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f20023f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f20024g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f20025h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f20026i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f20027j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f20028k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f20029l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f20030m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f20031n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f20032o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f20033p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ViewOnClickListenerC0247c f20034q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private long f20035q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private long[] f20036r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean[] f20037s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private long[] f20038t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final CopyOnWriteArrayList<e> f20039u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean[] f20040u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final View f20041v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private long f20042v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final View f20043w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private long f20044w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final View f20045x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private long f20046x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final View f20047y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final View f20048z;

    /* JADX INFO: compiled from: LegacyPlayerControlView.java */
    private static final class b {
        public static boolean a(View view) {
            return view.isAccessibilityFocused();
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LegacyPlayerControlView.java */
    private final class ViewOnClickListenerC0247c implements N.d, k.a, View.OnClickListener {
        private ViewOnClickListenerC0247c() {
        }

        @Override // androidx.media3.ui.k.a
        public void I(k kVar, long j10) {
            if (c.this.f20000F != null) {
                c.this.f20000F.setText(S.v0(c.this.f20002H, c.this.f20003I, j10));
            }
        }

        @Override // androidx.media3.ui.k.a
        public void Q(k kVar, long j10, boolean z10) {
            c.this.f20025h0 = false;
            if (z10 || c.this.f20020c0 == null) {
                return;
            }
            c cVar = c.this;
            cVar.H(cVar.f20020c0, j10);
        }

        @Override // Z0.N.d
        public void e0(N n10, N.c cVar) {
            if (cVar.b(4, 5)) {
                c.this.M();
            }
            if (cVar.b(4, 5, 7)) {
                c.this.N();
            }
            if (cVar.a(8)) {
                c.this.O();
            }
            if (cVar.a(9)) {
                c.this.P();
            }
            if (cVar.b(8, 9, 11, 0, 13)) {
                c.this.L();
            }
            if (cVar.b(11, 0)) {
                c.this.Q();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            N n10 = c.this.f20020c0;
            if (n10 == null) {
                return;
            }
            if (c.this.f20043w == view) {
                n10.D0();
                return;
            }
            if (c.this.f20041v == view) {
                n10.W();
                return;
            }
            if (c.this.f20048z == view) {
                if (n10.b() != 4) {
                    n10.E0();
                    return;
                }
                return;
            }
            if (c.this.f19995A == view) {
                n10.F0();
                return;
            }
            if (c.this.f20045x == view) {
                S.E0(n10);
                return;
            }
            if (c.this.f20047y == view) {
                S.D0(n10);
            } else if (c.this.f19996B == view) {
                n10.f(D.a(n10.h(), c.this.f20028k0));
            } else if (c.this.f19997C == view) {
                n10.y(!n10.z0());
            }
        }

        @Override // androidx.media3.ui.k.a
        public void s(k kVar, long j10) {
            c.this.f20025h0 = true;
            if (c.this.f20000F != null) {
                c.this.f20000F.setText(S.v0(c.this.f20002H, c.this.f20003I, j10));
            }
        }
    }

    /* JADX INFO: compiled from: LegacyPlayerControlView.java */
    public interface d {
    }

    /* JADX INFO: compiled from: LegacyPlayerControlView.java */
    public interface e {
        void a(int i10);
    }

    static {
        F.a("media3.ui");
    }

    public c(Context context) {
        this(context, null);
    }

    private void B() {
        removeCallbacks(this.f20007M);
        if (this.f20026i0 <= 0) {
            this.f20035q0 = -9223372036854775807L;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i10 = this.f20026i0;
        this.f20035q0 = jUptimeMillis + ((long) i10);
        if (this.f20021d0) {
            postDelayed(this.f20007M, i10);
        }
    }

    @SuppressLint({"InlinedApi"})
    private static boolean C(int i10) {
        return i10 == 90 || i10 == 89 || i10 == 85 || i10 == 79 || i10 == 126 || i10 == 127 || i10 == 87 || i10 == 88;
    }

    private void E() {
        View view;
        View view2;
        boolean zZ1 = S.z1(this.f20020c0, this.f20023f0);
        if (zZ1 && (view2 = this.f20045x) != null) {
            view2.sendAccessibilityEvent(8);
        } else {
            if (zZ1 || (view = this.f20047y) == null) {
                return;
            }
            view.sendAccessibilityEvent(8);
        }
    }

    private void F() {
        View view;
        View view2;
        boolean zZ1 = S.z1(this.f20020c0, this.f20023f0);
        if (zZ1 && (view2 = this.f20045x) != null) {
            view2.requestFocus();
        } else {
            if (zZ1 || (view = this.f20047y) == null) {
                return;
            }
            view.requestFocus();
        }
    }

    private void G(N n10, int i10, long j10) {
        n10.t(i10, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(N n10, long j10) {
        int iN0;
        Y yW0 = n10.w0();
        if (this.f20024g0 && !yW0.u()) {
            int iT = yW0.t();
            iN0 = 0;
            while (true) {
                long jE = yW0.r(iN0, this.f20005K).e();
                if (j10 < jE) {
                    break;
                }
                if (iN0 == iT - 1) {
                    j10 = jE;
                    break;
                } else {
                    j10 -= jE;
                    iN0++;
                }
            }
        } else {
            iN0 = n10.n0();
        }
        G(n10, iN0, j10);
        N();
    }

    private void J() {
        M();
        L();
        O();
        P();
        Q();
    }

    private void K(boolean z10, boolean z11, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z11);
        view.setAlpha(z11 ? this.f20016V : this.f20017W);
        view.setVisibility(z10 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        boolean zS0;
        boolean zS1;
        boolean zS2;
        boolean zS3;
        boolean zS4;
        if (D() && this.f20021d0) {
            N n10 = this.f20020c0;
            if (n10 != null) {
                zS0 = n10.S0(5);
                zS2 = n10.S0(7);
                zS3 = n10.S0(11);
                zS4 = n10.S0(12);
                zS1 = n10.S0(9);
            } else {
                zS0 = false;
                zS1 = false;
                zS2 = false;
                zS3 = false;
                zS4 = false;
            }
            K(this.f20031n0, zS2, this.f20041v);
            K(this.f20029l0, zS3, this.f19995A);
            K(this.f20030m0, zS4, this.f20048z);
            K(this.f20032o0, zS1, this.f20043w);
            k kVar = this.f20001G;
            if (kVar != null) {
                kVar.setEnabled(zS0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        boolean z10;
        boolean z11;
        if (D() && this.f20021d0) {
            boolean zZ1 = S.z1(this.f20020c0, this.f20023f0);
            View view = this.f20045x;
            boolean z12 = true;
            if (view != null) {
                z10 = !zZ1 && view.isFocused();
                if (S.f22447a < 21) {
                    z11 = z10;
                } else {
                    z11 = !zZ1 && b.a(this.f20045x);
                }
                this.f20045x.setVisibility(zZ1 ? 0 : 8);
            } else {
                z10 = false;
                z11 = false;
            }
            View view2 = this.f20047y;
            if (view2 != null) {
                z10 |= zZ1 && view2.isFocused();
                if (S.f22447a < 21) {
                    z12 = z10;
                } else if (!zZ1 || !b.a(this.f20047y)) {
                    z12 = false;
                }
                z11 |= z12;
                this.f20047y.setVisibility(zZ1 ? 8 : 0);
            }
            if (z10) {
                F();
            }
            if (z11) {
                E();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N() {
        long jC0;
        long jB0;
        if (D() && this.f20021d0) {
            N n10 = this.f20020c0;
            if (n10 != null) {
                jC0 = this.f20042v0 + n10.c0();
                jB0 = this.f20042v0 + n10.B0();
            } else {
                jC0 = 0;
                jB0 = 0;
            }
            boolean z10 = jC0 != this.f20044w0;
            this.f20044w0 = jC0;
            this.f20046x0 = jB0;
            TextView textView = this.f20000F;
            if (textView != null && !this.f20025h0 && z10) {
                textView.setText(S.v0(this.f20002H, this.f20003I, jC0));
            }
            k kVar = this.f20001G;
            if (kVar != null) {
                kVar.setPosition(jC0);
                this.f20001G.setBufferedPosition(jB0);
            }
            removeCallbacks(this.f20006L);
            int iB = n10 == null ? 1 : n10.b();
            if (n10 == null || !n10.k0()) {
                if (iB == 4 || iB == 1) {
                    return;
                }
                postDelayed(this.f20006L, 1000L);
                return;
            }
            k kVar2 = this.f20001G;
            long jMin = Math.min(kVar2 != null ? kVar2.getPreferredUpdateDelay() : 1000L, 1000 - (jC0 % 1000));
            float f10 = n10.m().f11943a;
            postDelayed(this.f20006L, S.t(f10 > 0.0f ? (long) (jMin / f10) : 1000L, this.f20027j0, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        ImageView imageView;
        if (D() && this.f20021d0 && (imageView = this.f19996B) != null) {
            if (this.f20028k0 == 0) {
                K(false, false, imageView);
                return;
            }
            N n10 = this.f20020c0;
            if (n10 == null) {
                K(true, false, imageView);
                this.f19996B.setImageDrawable(this.f20008N);
                this.f19996B.setContentDescription(this.f20011Q);
                return;
            }
            K(true, true, imageView);
            int iH = n10.h();
            if (iH == 0) {
                this.f19996B.setImageDrawable(this.f20008N);
                this.f19996B.setContentDescription(this.f20011Q);
            } else if (iH == 1) {
                this.f19996B.setImageDrawable(this.f20009O);
                this.f19996B.setContentDescription(this.f20012R);
            } else if (iH == 2) {
                this.f19996B.setImageDrawable(this.f20010P);
                this.f19996B.setContentDescription(this.f20013S);
            }
            this.f19996B.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        ImageView imageView;
        if (D() && this.f20021d0 && (imageView = this.f19997C) != null) {
            N n10 = this.f20020c0;
            if (!this.f20033p0) {
                K(false, false, imageView);
                return;
            }
            if (n10 == null) {
                K(true, false, imageView);
                this.f19997C.setImageDrawable(this.f20015U);
                this.f19997C.setContentDescription(this.f20019b0);
            } else {
                K(true, true, imageView);
                this.f19997C.setImageDrawable(n10.z0() ? this.f20014T : this.f20015U);
                this.f19997C.setContentDescription(n10.z0() ? this.f20018a0 : this.f20019b0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4 A[SYNTHETIC] */
    public void Q() {
        int i10;
        Y.d dVar;
        long jQ;
        long[] jArr;
        int length;
        N n10 = this.f20020c0;
        if (n10 == null) {
            return;
        }
        boolean z10 = true;
        this.f20024g0 = this.f20022e0 && x(n10.w0(), this.f20005K);
        long j10 = 0;
        this.f20042v0 = 0L;
        Y yW0 = n10.w0();
        if (yW0.u()) {
            i10 = 0;
        } else {
            int iN0 = n10.n0();
            boolean z11 = this.f20024g0;
            int i11 = z11 ? 0 : iN0;
            int iT = z11 ? yW0.t() - 1 : iN0;
            long j11 = 0;
            i10 = 0;
            while (i11 <= iT) {
                if (i11 == iN0) {
                    this.f20042v0 = S.M1(j11);
                }
                yW0.r(i11, this.f20005K);
                Y.d dVar2 = this.f20005K;
                if (dVar2.f12039m == -9223372036854775807L) {
                    C1774a.h(this.f20024g0 ^ z10);
                    break;
                }
                int i12 = dVar2.f12040n;
                while (true) {
                    dVar = this.f20005K;
                    if (i12 <= dVar.f12041o) {
                        yW0.j(i12, this.f20004J);
                        int iE = this.f20004J.e();
                        for (int iR = this.f20004J.r(); iR < iE; iR++) {
                            long jH = this.f20004J.h(iR);
                            if (jH == Long.MIN_VALUE) {
                                long j12 = this.f20004J.f12003d;
                                if (j12 != -9223372036854775807L) {
                                    jH = j12;
                                    jQ = jH + this.f20004J.q();
                                    if (jQ >= 0) {
                                        jArr = this.f20036r0;
                                        if (i10 == jArr.length) {
                                            if (jArr.length == 0) {
                                                length = 1;
                                            } else {
                                                length = jArr.length * 2;
                                            }
                                            this.f20036r0 = Arrays.copyOf(jArr, length);
                                            this.f20037s0 = Arrays.copyOf(this.f20037s0, length);
                                        }
                                        this.f20036r0[i10] = S.M1(j11 + jQ);
                                        this.f20037s0[i10] = this.f20004J.s(iR);
                                        i10++;
                                    }
                                }
                            } else {
                                jQ = jH + this.f20004J.q();
                                if (jQ >= 0) {
                                    jArr = this.f20036r0;
                                    if (i10 == jArr.length) {
                                        if (jArr.length == 0) {
                                            length = 1;
                                        } else {
                                            length = jArr.length * 2;
                                        }
                                        this.f20036r0 = Arrays.copyOf(jArr, length);
                                        this.f20037s0 = Arrays.copyOf(this.f20037s0, length);
                                    }
                                    this.f20036r0[i10] = S.M1(j11 + jQ);
                                    this.f20037s0[i10] = this.f20004J.s(iR);
                                    i10++;
                                }
                            }
                        }
                        i12++;
                    }
                }
                j11 += dVar.f12039m;
                i11++;
                z10 = true;
            }
            j10 = j11;
        }
        long jM1 = S.M1(j10);
        TextView textView = this.f19999E;
        if (textView != null) {
            textView.setText(S.v0(this.f20002H, this.f20003I, jM1));
        }
        k kVar = this.f20001G;
        if (kVar != null) {
            kVar.setDuration(jM1);
            int length2 = this.f20038t0.length;
            int i13 = i10 + length2;
            long[] jArr2 = this.f20036r0;
            if (i13 > jArr2.length) {
                this.f20036r0 = Arrays.copyOf(jArr2, i13);
                this.f20037s0 = Arrays.copyOf(this.f20037s0, i13);
            }
            System.arraycopy(this.f20038t0, 0, this.f20036r0, i10, length2);
            System.arraycopy(this.f20040u0, 0, this.f20037s0, i10, length2);
            this.f20001G.b(this.f20036r0, this.f20037s0, i13);
        }
        N();
    }

    private static boolean x(Y y10, Y.d dVar) {
        if (y10.t() > 100) {
            return false;
        }
        int iT = y10.t();
        for (int i10 = 0; i10 < iT; i10++) {
            if (y10.r(i10, dVar).f12039m == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    private static int z(TypedArray typedArray, int i10) {
        return typedArray.getInt(m.f42379z, i10);
    }

    public void A() {
        if (D()) {
            setVisibility(8);
            Iterator<e> it = this.f20039u.iterator();
            while (it.hasNext()) {
                it.next().a(getVisibility());
            }
            removeCallbacks(this.f20006L);
            removeCallbacks(this.f20007M);
            this.f20035q0 = -9223372036854775807L;
        }
    }

    public boolean D() {
        return getVisibility() == 0;
    }

    public void I() {
        if (!D()) {
            setVisibility(0);
            Iterator<e> it = this.f20039u.iterator();
            while (it.hasNext()) {
                it.next().a(getVisibility());
            }
            J();
            F();
            E();
        }
        B();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return y(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.f20007M);
        } else if (motionEvent.getAction() == 1) {
            B();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public N getPlayer() {
        return this.f20020c0;
    }

    public int getRepeatToggleModes() {
        return this.f20028k0;
    }

    public boolean getShowShuffleButton() {
        return this.f20033p0;
    }

    public int getShowTimeoutMs() {
        return this.f20026i0;
    }

    public boolean getShowVrButton() {
        View view = this.f19998D;
        return view != null && view.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f20021d0 = true;
        long j10 = this.f20035q0;
        if (j10 != -9223372036854775807L) {
            long jUptimeMillis = j10 - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                A();
            } else {
                postDelayed(this.f20007M, jUptimeMillis);
            }
        } else if (D()) {
            B();
        }
        J();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f20021d0 = false;
        removeCallbacks(this.f20006L);
        removeCallbacks(this.f20007M);
    }

    public void setPlayer(N n10) {
        C1774a.h(Looper.myLooper() == Looper.getMainLooper());
        C1774a.a(n10 == null || n10.V0() == Looper.getMainLooper());
        N n11 = this.f20020c0;
        if (n11 == n10) {
            return;
        }
        if (n11 != null) {
            n11.s0(this.f20034q);
        }
        this.f20020c0 = n10;
        if (n10 != null) {
            n10.F(this.f20034q);
        }
        J();
    }

    public void setRepeatToggleModes(int i10) {
        this.f20028k0 = i10;
        N n10 = this.f20020c0;
        if (n10 != null) {
            int iH = n10.h();
            if (i10 == 0 && iH != 0) {
                this.f20020c0.f(0);
            } else if (i10 == 1 && iH == 2) {
                this.f20020c0.f(1);
            } else if (i10 == 2 && iH == 1) {
                this.f20020c0.f(2);
            }
        }
        O();
    }

    public void setShowFastForwardButton(boolean z10) {
        this.f20030m0 = z10;
        L();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z10) {
        this.f20022e0 = z10;
        Q();
    }

    public void setShowNextButton(boolean z10) {
        this.f20032o0 = z10;
        L();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z10) {
        this.f20023f0 = z10;
        M();
    }

    public void setShowPreviousButton(boolean z10) {
        this.f20031n0 = z10;
        L();
    }

    public void setShowRewindButton(boolean z10) {
        this.f20029l0 = z10;
        L();
    }

    public void setShowShuffleButton(boolean z10) {
        this.f20033p0 = z10;
        P();
    }

    public void setShowTimeoutMs(int i10) {
        this.f20026i0 = i10;
        if (D()) {
            B();
        }
    }

    public void setShowVrButton(boolean z10) {
        View view = this.f19998D;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i10) {
        this.f20027j0 = S.s(i10, 16, 1000);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.f19998D;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            K(getShowVrButton(), onClickListener != null, this.f19998D);
        }
    }

    public void w(e eVar) {
        C1774a.f(eVar);
        this.f20039u.add(eVar);
    }

    public boolean y(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        N n10 = this.f20020c0;
        if (n10 == null || !C(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (n10.b() == 4) {
                return true;
            }
            n10.E0();
            return true;
        }
        if (keyCode == 89) {
            n10.F0();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            S.F0(n10, this.f20023f0);
            return true;
        }
        if (keyCode == 87) {
            n10.D0();
            return true;
        }
        if (keyCode == 88) {
            n10.W();
            return true;
        }
        if (keyCode == 126) {
            S.E0(n10);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        S.D0(n10);
        return true;
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public c(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    public c(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2) {
        super(context, attributeSet, i10);
        int resourceId = p237p2.k.f42319a;
        this.f20023f0 = true;
        this.f20026i0 = 5000;
        this.f20028k0 = 0;
        this.f20027j0 = 200;
        this.f20035q0 = -9223372036854775807L;
        this.f20029l0 = true;
        this.f20030m0 = true;
        this.f20031n0 = true;
        this.f20032o0 = true;
        this.f20033p0 = false;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, m.f42377x, i10, 0);
            try {
                this.f20026i0 = typedArrayObtainStyledAttributes.getInt(m.f42349F, this.f20026i0);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(m.f42378y, resourceId);
                this.f20028k0 = z(typedArrayObtainStyledAttributes, this.f20028k0);
                this.f20029l0 = typedArrayObtainStyledAttributes.getBoolean(m.f42347D, this.f20029l0);
                this.f20030m0 = typedArrayObtainStyledAttributes.getBoolean(m.f42344A, this.f20030m0);
                this.f20031n0 = typedArrayObtainStyledAttributes.getBoolean(m.f42346C, this.f20031n0);
                this.f20032o0 = typedArrayObtainStyledAttributes.getBoolean(m.f42345B, this.f20032o0);
                this.f20033p0 = typedArrayObtainStyledAttributes.getBoolean(m.f42348E, this.f20033p0);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(m.f42350G, this.f20027j0));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f20039u = new CopyOnWriteArrayList<>();
        this.f20004J = new Y.b();
        this.f20005K = new Y.d();
        StringBuilder sb2 = new StringBuilder();
        this.f20002H = sb2;
        this.f20003I = new Formatter(sb2, Locale.getDefault());
        this.f20036r0 = new long[0];
        this.f20037s0 = new boolean[0];
        this.f20038t0 = new long[0];
        this.f20040u0 = new boolean[0];
        ViewOnClickListenerC0247c viewOnClickListenerC0247c = new ViewOnClickListenerC0247c();
        this.f20034q = viewOnClickListenerC0247c;
        this.f20006L = new Runnable() { // from class: p2.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f42291q.N();
            }
        };
        this.f20007M = new Runnable() { // from class: p2.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f42292q.A();
            }
        };
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        k kVar = (k) findViewById(p237p2.i.f42311h);
        View viewFindViewById = findViewById(p237p2.i.f42312i);
        if (kVar != null) {
            this.f20001G = kVar;
        } else if (viewFindViewById != null) {
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2);
            defaultTimeBar.setId(p237p2.i.f42311h);
            defaultTimeBar.setLayoutParams(viewFindViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
            viewGroup.removeView(viewFindViewById);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.f20001G = defaultTimeBar;
        } else {
            this.f20001G = null;
        }
        this.f19999E = (TextView) findViewById(p237p2.i.f42304a);
        this.f20000F = (TextView) findViewById(p237p2.i.f42309f);
        k kVar2 = this.f20001G;
        if (kVar2 != null) {
            kVar2.a(viewOnClickListenerC0247c);
        }
        View viewFindViewById2 = findViewById(p237p2.i.f42308e);
        this.f20045x = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(viewOnClickListenerC0247c);
        }
        View viewFindViewById3 = findViewById(p237p2.i.f42307d);
        this.f20047y = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(viewOnClickListenerC0247c);
        }
        View viewFindViewById4 = findViewById(p237p2.i.f42310g);
        this.f20041v = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(viewOnClickListenerC0247c);
        }
        View viewFindViewById5 = findViewById(p237p2.i.f42306c);
        this.f20043w = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(viewOnClickListenerC0247c);
        }
        View viewFindViewById6 = findViewById(p237p2.i.f42314k);
        this.f19995A = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(viewOnClickListenerC0247c);
        }
        View viewFindViewById7 = findViewById(p237p2.i.f42305b);
        this.f20048z = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(viewOnClickListenerC0247c);
        }
        ImageView imageView = (ImageView) findViewById(p237p2.i.f42313j);
        this.f19996B = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(viewOnClickListenerC0247c);
        }
        ImageView imageView2 = (ImageView) findViewById(p237p2.i.f42315l);
        this.f19997C = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(viewOnClickListenerC0247c);
        }
        View viewFindViewById8 = findViewById(p237p2.i.f42316m);
        this.f19998D = viewFindViewById8;
        setShowVrButton(false);
        K(false, false, viewFindViewById8);
        Resources resources = context.getResources();
        this.f20016V = resources.getInteger(p237p2.j.f42318b) / 100.0f;
        this.f20017W = resources.getInteger(p237p2.j.f42317a) / 100.0f;
        this.f20008N = S.e0(context, resources, p237p2.h.f42298f);
        this.f20009O = S.e0(context, resources, p237p2.h.f42299g);
        this.f20010P = S.e0(context, resources, p237p2.h.f42297e);
        this.f20014T = S.e0(context, resources, p237p2.h.f42301i);
        this.f20015U = S.e0(context, resources, p237p2.h.f42300h);
        this.f20011Q = resources.getString(p237p2.l.f42324d);
        this.f20012R = resources.getString(p237p2.l.f42325e);
        this.f20013S = resources.getString(p237p2.l.f42323c);
        this.f20018a0 = resources.getString(p237p2.l.f42327g);
        this.f20019b0 = resources.getString(p237p2.l.f42326f);
        this.f20044w0 = -9223372036854775807L;
        this.f20046x0 = -9223372036854775807L;
    }

    public void setProgressUpdateListener(d dVar) {
    }
}
