package I3;

import android.graphics.Color;

/* JADX INFO: renamed from: I3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ColorParser.java */
/* JADX INFO: loaded from: classes.dex */
public class C0737g implements N<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0737g f3661a = new C0737g();

    private C0737g() {
    }

    @Override // I3.N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(J3.c cVar, float f10) {
        boolean z10 = cVar.j0() == J3.c.b.BEGIN_ARRAY;
        if (z10) {
            cVar.c();
        }
        double dS = cVar.S();
        double dS2 = cVar.S();
        double dS3 = cVar.S();
        double dS4 = cVar.j0() == J3.c.b.NUMBER ? cVar.S() : 1.0d;
        if (z10) {
            cVar.t();
        }
        if (dS <= 1.0d && dS2 <= 1.0d && dS3 <= 1.0d) {
            dS *= 255.0d;
            dS2 *= 255.0d;
            dS3 *= 255.0d;
            if (dS4 <= 1.0d) {
                dS4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dS4, (int) dS, (int) dS2, (int) dS3));
    }
}
