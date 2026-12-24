package androidx.media3.exoplayer;

import Z0.C1276u;
import android.annotation.SuppressLint;

/* JADX INFO: compiled from: RendererCapabilities.java */
/* JADX INFO: loaded from: classes.dex */
public interface v0 {

    /* JADX INFO: compiled from: RendererCapabilities.java */
    public interface a {
        void a(u0 u0Var);
    }

    @SuppressLint({"WrongConstant"})
    static int A(int i10) {
        return i10 & 24;
    }

    static int B(int i10) {
        return t(i10, 0, 0, 0);
    }

    @SuppressLint({"WrongConstant"})
    static int K(int i10) {
        return i10 & 3584;
    }

    @SuppressLint({"WrongConstant"})
    static int Q(int i10) {
        return i10 & 7;
    }

    @SuppressLint({"WrongConstant"})
    static int e(int i10, int i11, int i12, int i13, int i14, int i15) {
        return i10 | i11 | i12 | i13 | i14 | i15;
    }

    @SuppressLint({"WrongConstant"})
    static int l(int i10) {
        return i10 & 384;
    }

    static boolean o(int i10, boolean z10) {
        int iQ = Q(i10);
        return iQ == 4 || (z10 && iQ == 3);
    }

    static int q(int i10, int i11, int i12, int i13, int i14) {
        return e(i10, i11, i12, i13, i14, 0);
    }

    @SuppressLint({"WrongConstant"})
    static int s(int i10) {
        return i10 & 64;
    }

    static int t(int i10, int i11, int i12, int i13) {
        return e(i10, i11, i12, 0, 128, i13);
    }

    @SuppressLint({"WrongConstant"})
    static int u(int i10) {
        return i10 & 32;
    }

    int F();

    int a();

    int b(C1276u c1276u);

    String getName();

    default void d() {
    }

    default void w(a aVar) {
    }
}
