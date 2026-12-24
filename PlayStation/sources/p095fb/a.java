package p095fb;

import android.os.Bundle;

/* JADX INFO: compiled from: ApiException.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Bundle f33623q;

    public a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        this.f33623q = bundle2;
        bundle2.putAll(bundle);
    }

    public Bundle a() {
        return this.f33623q;
    }
}
