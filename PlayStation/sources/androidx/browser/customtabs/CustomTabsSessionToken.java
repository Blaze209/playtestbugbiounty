package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class CustomTabsSessionToken {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ICustomTabsCallback f14978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PendingIntent f14979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f14980c;

    class a extends c {
        a() {
        }

        @Override // androidx.browser.customtabs.c
        public void a(String str, Bundle bundle) {
            try {
                CustomTabsSessionToken.this.f14978a.Y2(str, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // androidx.browser.customtabs.c
        public Bundle b(String str, Bundle bundle) {
            try {
                return CustomTabsSessionToken.this.f14978a.z1(str, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                return null;
            }
        }

        @Override // androidx.browser.customtabs.c
        public void c(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
            try {
                CustomTabsSessionToken.this.f14978a.a1(i10, i11, i12, i13, i14, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // androidx.browser.customtabs.c
        public void d(int i10, int i11, Bundle bundle) {
            try {
                CustomTabsSessionToken.this.f14978a.v2(i10, i11, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // androidx.browser.customtabs.c
        public void e(Bundle bundle) {
            try {
                CustomTabsSessionToken.this.f14978a.c4(bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // androidx.browser.customtabs.c
        public void f(Bundle bundle) {
            try {
                CustomTabsSessionToken.this.f14978a.X1(bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // androidx.browser.customtabs.c
        public void g(int i10, Bundle bundle) {
            try {
                CustomTabsSessionToken.this.f14978a.m3(i10, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // androidx.browser.customtabs.c
        public void h(String str, Bundle bundle) {
            try {
                CustomTabsSessionToken.this.f14978a.R3(str, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // androidx.browser.customtabs.c
        public void i(int i10, Uri uri, boolean z10, Bundle bundle) {
            try {
                CustomTabsSessionToken.this.f14978a.f4(i10, uri, z10, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // androidx.browser.customtabs.c
        public void j(Bundle bundle) {
            try {
                CustomTabsSessionToken.this.f14978a.i2(bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // androidx.browser.customtabs.c
        public void k(Bundle bundle) {
            try {
                CustomTabsSessionToken.this.f14978a.h3(bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }
    }

    CustomTabsSessionToken(ICustomTabsCallback iCustomTabsCallback, PendingIntent pendingIntent) {
        if (iCustomTabsCallback == null && pendingIntent == null) {
            throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
        }
        this.f14978a = iCustomTabsCallback;
        this.f14979b = pendingIntent;
        this.f14980c = iCustomTabsCallback == null ? null : new a();
    }

    private IBinder a() {
        ICustomTabsCallback iCustomTabsCallback = this.f14978a;
        if (iCustomTabsCallback != null) {
            return iCustomTabsCallback.asBinder();
        }
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }

    PendingIntent b() {
        return this.f14979b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CustomTabsSessionToken)) {
            return false;
        }
        CustomTabsSessionToken customTabsSessionToken = (CustomTabsSessionToken) obj;
        PendingIntent pendingIntentB = customTabsSessionToken.b();
        PendingIntent pendingIntent = this.f14979b;
        if ((pendingIntent == null) != (pendingIntentB == null)) {
            return false;
        }
        return pendingIntent != null ? pendingIntent.equals(pendingIntentB) : a().equals(customTabsSessionToken.a());
    }

    public int hashCode() {
        PendingIntent pendingIntent = this.f14979b;
        return pendingIntent != null ? pendingIntent.hashCode() : a().hashCode();
    }

    static class MockCallback extends ICustomTabsCallback.Stub {
        MockCallback() {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public Bundle z1(String str, Bundle bundle) {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsCallback.Stub, android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void X1(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void c4(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void h3(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void i2(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void R3(String str, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void Y2(String str, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void m3(int i10, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void v2(int i10, int i11, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void f4(int i10, Uri uri, boolean z10, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void a1(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
        }
    }
}
