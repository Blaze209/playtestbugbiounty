package androidx.media3.session;

import android.os.Bundle;
import java.util.Objects;
import p037c1.C1774a;

/* JADX INFO: compiled from: SessionError.java */
/* JADX INFO: loaded from: classes.dex */
public final class Y6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f18989d = p037c1.S.L0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f18990e = p037c1.S.L0(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f18991f = p037c1.S.L0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f18994c;

    public Y6(int i10, String str) {
        this(i10, str, Bundle.EMPTY);
    }

    public static Y6 a(Bundle bundle) {
        int i10 = bundle.getInt(f18989d, 1000);
        String string = bundle.getString(f18990e, "");
        Bundle bundle2 = bundle.getBundle(f18991f);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new Y6(i10, string, bundle2);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f18989d, this.f18992a);
        bundle.putString(f18990e, this.f18993b);
        if (!this.f18994c.isEmpty()) {
            bundle.putBundle(f18991f, this.f18994c);
        }
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y6)) {
            return false;
        }
        Y6 y10 = (Y6) obj;
        return this.f18992a == y10.f18992a && Objects.equals(this.f18993b, y10.f18993b);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f18992a), this.f18993b);
    }

    public Y6(int i10, String str, Bundle bundle) {
        boolean z10 = true;
        if (i10 >= 0 && i10 != 1) {
            z10 = false;
        }
        C1774a.a(z10);
        this.f18992a = i10;
        this.f18993b = str;
        this.f18994c = bundle;
    }
}
