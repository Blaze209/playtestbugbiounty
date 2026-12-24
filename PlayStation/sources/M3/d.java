package M3;

import android.os.Bundle;

/* JADX INFO: compiled from: ReferrerDetails.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f5874a;

    public d(Bundle bundle) {
        this.f5874a = bundle;
    }

    public long a() {
        return this.f5874a.getLong("install_begin_timestamp_seconds");
    }

    public String b() {
        return this.f5874a.getString("install_referrer");
    }

    public long c() {
        return this.f5874a.getLong("referrer_click_timestamp_seconds");
    }
}
