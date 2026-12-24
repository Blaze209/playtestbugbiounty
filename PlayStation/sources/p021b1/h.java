package p021b1;

import android.os.Bundle;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: RubySpan.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f21790c = S.L0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f21791d = S.L0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21793b;

    public h(String str, int i10) {
        this.f21792a = str;
        this.f21793b = i10;
    }

    public static h a(Bundle bundle) {
        return new h((String) C1774a.f(bundle.getString(f21790c)), bundle.getInt(f21791d));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(f21790c, this.f21792a);
        bundle.putInt(f21791d, this.f21793b);
        return bundle;
    }
}
