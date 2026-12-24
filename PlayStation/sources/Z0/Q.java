package Z0;

import android.os.Bundle;

/* JADX INFO: compiled from: Rating.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f11972a = p037c1.S.L0(0);

    Q() {
    }

    public static Q a(Bundle bundle) {
        int i10 = bundle.getInt(f11972a, -1);
        if (i10 == 0) {
            return C1279x.d(bundle);
        }
        if (i10 == 1) {
            return K.d(bundle);
        }
        if (i10 == 2) {
            return S.d(bundle);
        }
        if (i10 == 3) {
            return V.d(bundle);
        }
        throw new IllegalArgumentException("Unknown RatingType: " + i10);
    }

    public abstract boolean b();

    public abstract Bundle c();
}
