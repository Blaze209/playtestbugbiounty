package androidx.media3.session;

import T8.AbstractC1093y;
import android.os.Bundle;
import android.text.TextUtils;
import p037c1.C1774a;

/* JADX INFO: compiled from: SessionCommand.java */
/* JADX INFO: loaded from: classes.dex */
public final class W6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final AbstractC1093y<Integer> f18951d = AbstractC1093y.A(40010);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final AbstractC1093y<Integer> f18952e = AbstractC1093y.E(50000, 50001, 50002, 50003, 50004, 50005, 50006);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f18953f = p037c1.S.L0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f18954g = p037c1.S.L0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f18955h = p037c1.S.L0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f18958c;

    public W6(int i10) {
        C1774a.b(i10 != 0, "commandCode shouldn't be COMMAND_CODE_CUSTOM");
        this.f18956a = i10;
        this.f18957b = "";
        this.f18958c = Bundle.EMPTY;
    }

    public static W6 a(Bundle bundle) {
        int i10 = bundle.getInt(f18953f, 0);
        if (i10 != 0) {
            return new W6(i10);
        }
        String str = (String) C1774a.f(bundle.getString(f18954g));
        Bundle bundle2 = bundle.getBundle(f18955h);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new W6(str, bundle2);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f18953f, this.f18956a);
        bundle.putString(f18954g, this.f18957b);
        bundle.putBundle(f18955h, this.f18958c);
        return bundle;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof W6)) {
            return false;
        }
        W6 w10 = (W6) obj;
        return this.f18956a == w10.f18956a && TextUtils.equals(this.f18957b, w10.f18957b);
    }

    public int hashCode() {
        return S8.j.b(this.f18957b, Integer.valueOf(this.f18956a));
    }

    public W6(String str, Bundle bundle) {
        this.f18956a = 0;
        this.f18957b = (String) C1774a.f(str);
        this.f18958c = new Bundle((Bundle) C1774a.f(bundle));
    }
}
