package com.google.firebase.messaging;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;
import p213n8.AbstractC3022l;
import p213n8.InterfaceC3013c;

/* JADX INFO: compiled from: RequestDeduplicator.java */
/* JADX INFO: loaded from: classes2.dex */
class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f28737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, AbstractC3022l<String>> f28738b = new p145j0.a();

    /* JADX INFO: compiled from: RequestDeduplicator.java */
    interface a {
        AbstractC3022l<String> start();
    }

    X(Executor executor) {
        this.f28737a = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC3022l c(String str, AbstractC3022l abstractC3022l) {
        synchronized (this) {
            this.f28738b.remove(str);
        }
        return abstractC3022l;
    }

    synchronized AbstractC3022l<String> b(final String str, a aVar) {
        AbstractC3022l<String> abstractC3022l = this.f28738b.get(str);
        if (abstractC3022l != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return abstractC3022l;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        AbstractC3022l abstractC3022lI = aVar.start().i(this.f28737a, new InterfaceC3013c() { // from class: com.google.firebase.messaging.W
            @Override // p213n8.InterfaceC3013c
            public final Object a(AbstractC3022l abstractC3022l2) {
                return this.f28734a.c(str, abstractC3022l2);
            }
        });
        this.f28738b.put(str, (AbstractC3022l<String>) abstractC3022lI);
        return abstractC3022lI;
    }
}
