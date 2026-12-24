package androidx.browser.customtabs;

import android.os.Binder;
import android.os.Bundle;
import android.support.customtabs.IEngagementSignalsCallback;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class CustomTabsSession$2 extends IEngagementSignalsCallback.Stub {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Executor f14976q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ l f14977u;

    @Override // android.support.customtabs.IEngagementSignalsCallback
    public void M(final boolean z10, final Bundle bundle) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Executor executor = this.f14976q;
            final l lVar = this.f14977u;
            executor.execute(new Runnable() { // from class: androidx.browser.customtabs.k
                @Override // java.lang.Runnable
                public final void run() {
                    lVar.M(z10, bundle);
                }
            });
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // android.support.customtabs.IEngagementSignalsCallback
    public void Q(final boolean z10, final Bundle bundle) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Executor executor = this.f14976q;
            final l lVar = this.f14977u;
            executor.execute(new Runnable() { // from class: androidx.browser.customtabs.i
                @Override // java.lang.Runnable
                public final void run() {
                    lVar.Q(z10, bundle);
                }
            });
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // android.support.customtabs.IEngagementSignalsCallback
    public void d0(final int i10, final Bundle bundle) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Executor executor = this.f14976q;
            final l lVar = this.f14977u;
            executor.execute(new Runnable() { // from class: androidx.browser.customtabs.j
                @Override // java.lang.Runnable
                public final void run() {
                    lVar.d0(i10, bundle);
                }
            });
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }
}
