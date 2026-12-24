package p021b1;

import android.os.Bundle;
import p037c1.S;

/* JADX INFO: compiled from: TextEmphasisSpan.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f21794d = S.L0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f21795e = S.L0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f21796f = S.L0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21799c;

    public j(int i10, int i11, int i12) {
        this.f21797a = i10;
        this.f21798b = i11;
        this.f21799c = i12;
    }

    public static j a(Bundle bundle) {
        return new j(bundle.getInt(f21794d), bundle.getInt(f21795e), bundle.getInt(f21796f));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f21794d, this.f21797a);
        bundle.putInt(f21795e, this.f21798b);
        bundle.putInt(f21796f, this.f21799c);
        return bundle;
    }
}
