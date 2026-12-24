package com.sony.sie.mps.rn.account.ls.module;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: LandspeederWebViewChecker.java */
/* JADX INFO: loaded from: classes2.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f30023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Ya.b f30024b;

    b(Context context) {
        this.f30023a = context;
    }

    private void b() {
        PackageInfo packageInfo;
        try {
            packageInfo = this.f30023a.getPackageManager().getPackageInfo("com.android.chrome", 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            return;
        }
        if (packageInfo.versionName.startsWith("53.") || packageInfo.versionName.startsWith("54.")) {
            this.f30024b = a.e(packageInfo.applicationInfo.loadLabel(this.f30023a.getPackageManager()).toString());
        }
    }

    Ya.b a() {
        b();
        return this.f30024b;
    }
}
