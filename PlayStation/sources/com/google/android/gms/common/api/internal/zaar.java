package com.google.android.gms.common.api.internal;

import com.google.android.gms.signin.internal.zac;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zaar extends zac {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final WeakReference f26694q;

    @Override // com.google.android.gms.signin.internal.zac, p183l8.d
    public final void n3(p183l8.j jVar) {
        D d10 = (D) this.f26694q.get();
        if (d10 == null) {
            return;
        }
        D.a(d10);
        new C(this, d10, d10, jVar);
        throw null;
    }
}
