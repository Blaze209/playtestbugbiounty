package androidx.browser.customtabs;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.IEngagementSignalsCallback;
import android.util.Log;

/* JADX INFO: compiled from: EngagementSignalsCallbackRemote.java */
/* JADX INFO: loaded from: classes.dex */
final class m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IEngagementSignalsCallback f15022a;

    private m(IEngagementSignalsCallback iEngagementSignalsCallback) {
        this.f15022a = iEngagementSignalsCallback;
    }

    static m a(IBinder iBinder) {
        return new m(IEngagementSignalsCallback.Stub.Z(iBinder));
    }

    @Override // androidx.browser.customtabs.l
    public void M(boolean z10, Bundle bundle) {
        try {
            this.f15022a.M(z10, bundle);
        } catch (RemoteException unused) {
            Log.e("EngagementSigsCallbkRmt", "RemoteException during IEngagementSignalsCallback transaction");
        }
    }

    @Override // androidx.browser.customtabs.l
    public void Q(boolean z10, Bundle bundle) {
        try {
            this.f15022a.Q(z10, bundle);
        } catch (RemoteException unused) {
            Log.e("EngagementSigsCallbkRmt", "RemoteException during IEngagementSignalsCallback transaction");
        }
    }

    @Override // androidx.browser.customtabs.l
    public void d0(int i10, Bundle bundle) {
        try {
            this.f15022a.d0(i10, bundle);
        } catch (RemoteException unused) {
            Log.e("EngagementSigsCallbkRmt", "RemoteException during IEngagementSignalsCallback transaction");
        }
    }
}
