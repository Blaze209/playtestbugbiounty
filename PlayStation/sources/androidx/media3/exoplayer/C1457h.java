package androidx.media3.exoplayer;

import Z0.C1276u;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import p037c1.C1774a;

/* JADX INFO: renamed from: androidx.media3.exoplayer.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExoPlaybackException.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1457h extends Z0.L {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final String f17805J = p037c1.S.L0(1001);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final String f17806K = p037c1.S.L0(1002);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static final String f17807L = p037c1.S.L0(1003);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final String f17808M = p037c1.S.L0(1004);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private static final String f17809N = p037c1.S.L0(1005);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private static final String f17810O = p037c1.S.L0(1006);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f17811C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final String f17812D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final int f17813E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final C1276u f17814F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final int f17815G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final x1.D.b f17816H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    final boolean f17817I;

    private C1457h(int i10, Throwable th, int i11) {
        this(i10, th, null, i11, null, -1, null, 4, false);
    }

    public static C1457h k(Throwable th, String str, int i10, C1276u c1276u, int i11, boolean z10, int i12) {
        return new C1457h(1, th, null, i12, str, i10, c1276u, c1276u == null ? 4 : i11, z10);
    }

    public static C1457h l(IOException iOException, int i10) {
        return new C1457h(0, iOException, i10);
    }

    public static C1457h m(RuntimeException runtimeException, int i10) {
        return new C1457h(2, runtimeException, i10);
    }

    private static String n(int i10, String str, String str2, int i11, C1276u c1276u, int i12) {
        String str3;
        if (i10 == 0) {
            str3 = "Source error";
        } else if (i10 != 1) {
            str3 = i10 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i11 + ", format=" + c1276u + ", format_supported=" + p037c1.S.i0(i12);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    @Override // Z0.L
    public boolean c(Z0.L l10) {
        if (!super.c(l10)) {
            return false;
        }
        C1457h c1457h = (C1457h) p037c1.S.l(l10);
        return this.f17811C == c1457h.f17811C && p037c1.S.f(this.f17812D, c1457h.f17812D) && this.f17813E == c1457h.f17813E && p037c1.S.f(this.f17814F, c1457h.f17814F) && this.f17815G == c1457h.f17815G && p037c1.S.f(this.f17816H, c1457h.f17816H) && this.f17817I == c1457h.f17817I;
    }

    @Override // Z0.L
    public Bundle i() {
        Bundle bundleI = super.i();
        bundleI.putInt(f17805J, this.f17811C);
        bundleI.putString(f17806K, this.f17812D);
        bundleI.putInt(f17807L, this.f17813E);
        C1276u c1276u = this.f17814F;
        if (c1276u != null) {
            bundleI.putBundle(f17808M, c1276u.j(false));
        }
        bundleI.putInt(f17809N, this.f17815G);
        bundleI.putBoolean(f17810O, this.f17817I);
        return bundleI;
    }

    C1457h j(x1.D.b bVar) {
        return new C1457h((String) p037c1.S.l(getMessage()), getCause(), this.f11937q, this.f17811C, this.f17812D, this.f17813E, this.f17814F, this.f17815G, bVar, this.f11938u, this.f17817I);
    }

    private C1457h(int i10, Throwable th, String str, int i11, String str2, int i12, C1276u c1276u, int i13, boolean z10) {
        this(n(i10, str, str2, i12, c1276u, i13), th, i11, i10, str2, i12, c1276u, i13, null, SystemClock.elapsedRealtime(), z10);
    }

    private C1457h(String str, Throwable th, int i10, int i11, String str2, int i12, C1276u c1276u, int i13, x1.D.b bVar, long j10, boolean z10) {
        super(str, th, i10, Bundle.EMPTY, j10);
        C1774a.a(!z10 || i11 == 1);
        C1774a.a(th != null || i11 == 3);
        this.f17811C = i11;
        this.f17812D = str2;
        this.f17813E = i12;
        this.f17814F = c1276u;
        this.f17815G = i13;
        this.f17816H = bVar;
        this.f17817I = z10;
    }
}
