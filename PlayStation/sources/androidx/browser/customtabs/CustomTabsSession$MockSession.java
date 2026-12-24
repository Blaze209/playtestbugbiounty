package androidx.browser.customtabs;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class CustomTabsSession$MockSession extends ICustomTabsService.Stub {
    CustomTabsSession$MockSession() {
    }

    @Override // android.support.customtabs.ICustomTabsService
    public Bundle B1(String str, Bundle bundle) {
        return null;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public int I2(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) {
        return 0;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean M0(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List<Bundle> list) {
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean Q2(ICustomTabsCallback iCustomTabsCallback) {
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean R0(ICustomTabsCallback iCustomTabsCallback, int i10, Uri uri, Bundle bundle) {
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean S1(long j10) {
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean S2(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle) {
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean T2(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean c3(ICustomTabsCallback iCustomTabsCallback, IBinder iBinder, Bundle bundle) {
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean f1(ICustomTabsCallback iCustomTabsCallback, Uri uri, int i10, Bundle bundle) {
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean i3(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean n4(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
        return false;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean w3(ICustomTabsCallback iCustomTabsCallback, Uri uri) {
        return false;
    }
}
