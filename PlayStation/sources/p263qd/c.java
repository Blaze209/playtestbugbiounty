package p263qd;

import Cc.a;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.l;
import p248pd.m;
import p262qc.n;
import p262qc.t;
import p353wd.g;

/* JADX INFO: compiled from: readPackageFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final n<m, a> a(InputStream inputStream) throws IOException {
        m mVarY;
        l.g(inputStream, "<this>");
        try {
            a aVarA = a.f45298g.a(inputStream);
            if (aVarA.h()) {
                g gVarD = g.d();
                b.a(gVarD);
                mVarY = m.Y(inputStream, gVarD);
            } else {
                mVarY = null;
            }
            n<m, a> nVarA = t.a(mVarY, aVarA);
            a.a(inputStream, null);
            return nVarA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a.a(inputStream, th);
                throw th2;
            }
        }
    }
}
