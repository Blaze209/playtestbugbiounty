package p020b0;

import android.util.Range;

/* JADX INFO: compiled from: VideoEncoderInfo.java */
/* JADX INFO: loaded from: classes.dex */
public interface r0 extends f0 {
    default boolean a(int i10, int i11) {
        return i(i10, i11) || (d() && i(i11, i10));
    }

    int b();

    Range<Integer> c();

    boolean d();

    Range<Integer> e(int i10);

    Range<Integer> f(int i10);

    int g();

    Range<Integer> h();

    boolean i(int i10, int i11);

    Range<Integer> j();
}
