package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import p213n8.AbstractC3022l;
import p213n8.InterfaceC3016f;

/* JADX INFO: loaded from: classes2.dex */
class WithinAppServiceBinder extends Binder {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a f28736q;

    interface a {
        AbstractC3022l<Void> a(Intent intent);
    }

    WithinAppServiceBinder(a aVar) {
        this.f28736q = aVar;
    }

    void c(final o0.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f28736q.a(aVar.f28854a).b(new p267r2.b(), new InterfaceC3016f() { // from class: com.google.firebase.messaging.l0
            @Override // p213n8.InterfaceC3016f
            public final void a(AbstractC3022l abstractC3022l) {
                aVar.d();
            }
        });
    }
}
