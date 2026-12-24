package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.api.internal.InterfaceC2035q;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends W0.a implements InterfaceC2035q {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Semaphore f26460o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Set f26461p;

    public f(Context context, Set set) {
        super(context);
        this.f26460o = new Semaphore(0);
        this.f26461p = set;
    }

    @Override // W0.a
    public final /* bridge */ /* synthetic */ Object G() {
        Iterator it = this.f26461p.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (((L7.g) it.next()).d(this)) {
                i10++;
            }
        }
        try {
            this.f26460o.tryAcquire(i10, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException e10) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e10);
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // W0.c
    protected final void r() {
        this.f26460o.drainPermits();
        h();
    }
}
