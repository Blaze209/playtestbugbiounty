package androidx.media3.session;

import android.os.Bundle;
import android.os.SystemClock;
import p037c1.C1774a;

/* JADX INFO: compiled from: SessionResult.java */
/* JADX INFO: loaded from: classes.dex */
public final class a7 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f19054e = p037c1.S.L0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f19055f = p037c1.S.L0(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f19056g = p037c1.S.L0(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f19057h = p037c1.S.L0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f19059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y6 f19061d;

    public a7(int i10) {
        this(i10, Bundle.EMPTY);
    }

    public static a7 a(Bundle bundle) {
        Y6 y10;
        int i10 = bundle.getInt(f19054e, -1);
        Bundle bundle2 = bundle.getBundle(f19055f);
        long j10 = bundle.getLong(f19056g, SystemClock.elapsedRealtime());
        Bundle bundle3 = bundle.getBundle(f19057h);
        if (bundle3 != null) {
            y10 = Y6.a(bundle3);
        } else {
            y10 = i10 != 0 ? new Y6(i10, "no error message provided") : null;
        }
        Y6 y11 = y10;
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new a7(i10, bundle2, j10, y11);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f19054e, this.f19058a);
        bundle.putBundle(f19055f, this.f19059b);
        bundle.putLong(f19056g, this.f19060c);
        Y6 y10 = this.f19061d;
        if (y10 != null) {
            bundle.putBundle(f19057h, y10.b());
        }
        return bundle;
    }

    public a7(int i10, Bundle bundle) {
        this(i10, bundle, SystemClock.elapsedRealtime(), null);
    }

    private a7(int i10, Bundle bundle, long j10, Y6 y10) {
        C1774a.a(y10 == null || i10 < 0);
        this.f19058a = i10;
        this.f19059b = new Bundle(bundle);
        this.f19060c = j10;
        if (y10 == null && i10 < 0) {
            y10 = new Y6(i10, "no error message provided");
        }
        this.f19061d = y10;
    }
}
