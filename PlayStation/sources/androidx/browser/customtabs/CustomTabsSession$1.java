package androidx.browser.customtabs;

import android.os.Bundle;
import android.os.Handler;
import android.support.customtabs.IEngagementSignalsCallback;

/* JADX INFO: loaded from: classes.dex */
class CustomTabsSession$1 extends IEngagementSignalsCallback.Stub {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Handler f14974q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ l f14975u;

    @Override // android.support.customtabs.IEngagementSignalsCallback
    public void M(final boolean z10, final Bundle bundle) {
        Handler handler = this.f14974q;
        final l lVar = this.f14975u;
        handler.post(new Runnable() { // from class: androidx.browser.customtabs.f
            @Override // java.lang.Runnable
            public final void run() {
                lVar.M(z10, bundle);
            }
        });
    }

    @Override // android.support.customtabs.IEngagementSignalsCallback
    public void Q(final boolean z10, final Bundle bundle) {
        Handler handler = this.f14974q;
        final l lVar = this.f14975u;
        handler.post(new Runnable() { // from class: androidx.browser.customtabs.h
            @Override // java.lang.Runnable
            public final void run() {
                lVar.Q(z10, bundle);
            }
        });
    }

    @Override // android.support.customtabs.IEngagementSignalsCallback
    public void d0(final int i10, final Bundle bundle) {
        Handler handler = this.f14974q;
        final l lVar = this.f14975u;
        handler.post(new Runnable() { // from class: androidx.browser.customtabs.g
            @Override // java.lang.Runnable
            public final void run() {
                lVar.d0(i10, bundle);
            }
        });
    }
}
