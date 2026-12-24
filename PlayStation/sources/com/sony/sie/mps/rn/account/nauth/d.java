package com.sony.sie.mps.rn.account.nauth;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: compiled from: NativeAuthSignInParam.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f30046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Activity f30047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Jb.b f30048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f30049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Bundle f30050e;

    public d(boolean z10, Activity activity, String str, String str2, String str3, String str4, String str5, Bundle bundle) {
        this.f30046a = z10;
        this.f30047b = activity;
        this.f30048c = new Jb.b(str, str2, str3, str4);
        this.f30049d = str5;
        this.f30050e = a(bundle);
    }

    private static Bundle a(Bundle bundle) {
        if (bundle == null || bundle.isEmpty()) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        if (bundle.containsKey("duid")) {
            String string = bundle.getString("duid");
            bundle.remove("duid");
            bundle2.putString("DRm", string);
        }
        bundle2.putBundle("k0m", bundle);
        return bundle2;
    }
}
