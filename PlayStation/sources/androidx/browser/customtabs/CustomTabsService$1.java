package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class CustomTabsService$1 extends ICustomTabsService.Stub {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E4(CustomTabsSessionToken customTabsSessionToken) {
        throw null;
    }

    private boolean F4(ICustomTabsCallback iCustomTabsCallback, PendingIntent pendingIntent) {
        final CustomTabsSessionToken customTabsSessionToken = new CustomTabsSessionToken(iCustomTabsCallback, pendingIntent);
        try {
            new IBinder.DeathRecipient() { // from class: androidx.browser.customtabs.e
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    this.f15002a.E4(customTabsSessionToken);
                }
            };
            throw null;
        } catch (RemoteException unused) {
            return false;
        }
    }

    private PendingIntent h0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
        bundle.remove("android.support.customtabs.extra.SESSION_ID");
        return pendingIntent;
    }

    private Uri o0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 33 ? (Uri) a.a(bundle, "target_origin", Uri.class) : (Uri) bundle.getParcelable("target_origin");
    }

    @Override // android.support.customtabs.ICustomTabsService
    public Bundle B1(String str, Bundle bundle) {
        throw null;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public int I2(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) {
        new CustomTabsSessionToken(iCustomTabsCallback, h0(bundle));
        throw null;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean M0(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List<Bundle> list) {
        new CustomTabsSessionToken(iCustomTabsCallback, h0(bundle));
        throw null;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean Q2(ICustomTabsCallback iCustomTabsCallback) {
        return F4(iCustomTabsCallback, null);
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean R0(ICustomTabsCallback iCustomTabsCallback, int i10, Uri uri, Bundle bundle) {
        new CustomTabsSessionToken(iCustomTabsCallback, h0(bundle));
        throw null;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean S1(long j10) {
        throw null;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean S2(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle) {
        new CustomTabsSessionToken(iCustomTabsCallback, h0(bundle));
        o0(bundle);
        throw null;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean T2(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
        return F4(iCustomTabsCallback, h0(bundle));
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean c3(ICustomTabsCallback iCustomTabsCallback, IBinder iBinder, Bundle bundle) {
        m.a(iBinder);
        new CustomTabsSessionToken(iCustomTabsCallback, h0(bundle));
        throw null;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean f1(ICustomTabsCallback iCustomTabsCallback, Uri uri, int i10, Bundle bundle) {
        new CustomTabsSessionToken(iCustomTabsCallback, h0(bundle));
        throw null;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean i3(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
        new CustomTabsSessionToken(iCustomTabsCallback, h0(bundle));
        throw null;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean n4(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) {
        new CustomTabsSessionToken(iCustomTabsCallback, h0(bundle));
        throw null;
    }

    @Override // android.support.customtabs.ICustomTabsService
    public boolean w3(ICustomTabsCallback iCustomTabsCallback, Uri uri) {
        new CustomTabsSessionToken(iCustomTabsCallback, null);
        new Bundle();
        throw null;
    }
}
