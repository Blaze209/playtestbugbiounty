package androidx.media3.session;

import android.os.Bundle;
import p037c1.C1774a;

/* JADX INFO: renamed from: androidx.media3.session.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionRequest.java */
/* JADX INFO: loaded from: classes.dex */
class C1531h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f19200f = p037c1.S.L0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f19201g = p037c1.S.L0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f19202h = p037c1.S.L0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f19203i = p037c1.S.L0(3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f19204j = p037c1.S.L0(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f19209e;

    public C1531h(String str, int i10, Bundle bundle) {
        this(1004001300, 6, str, i10, new Bundle(bundle));
    }

    public static C1531h a(Bundle bundle) {
        int i10 = bundle.getInt(f19200f, 0);
        int i11 = bundle.getInt(f19204j, 0);
        String str = (String) C1774a.f(bundle.getString(f19201g));
        String str2 = f19202h;
        C1774a.a(bundle.containsKey(str2));
        int i12 = bundle.getInt(str2);
        Bundle bundle2 = bundle.getBundle(f19203i);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C1531h(i10, i11, str, i12, bundle2);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f19200f, this.f19205a);
        bundle.putString(f19201g, this.f19207c);
        bundle.putInt(f19202h, this.f19208d);
        bundle.putBundle(f19203i, this.f19209e);
        bundle.putInt(f19204j, this.f19206b);
        return bundle;
    }

    private C1531h(int i10, int i11, String str, int i12, Bundle bundle) {
        this.f19205a = i10;
        this.f19206b = i11;
        this.f19207c = str;
        this.f19208d = i12;
        this.f19209e = bundle;
    }
}
