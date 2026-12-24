package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class l extends p028b8.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f26791b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(a aVar, Looper looper) {
        super(looper);
        this.f26791b = aVar;
    }

    private static final void a(Message message) {
        m mVar = (m) message.obj;
        mVar.b();
        mVar.e();
    }

    private static final boolean b(Message message) {
        int i10 = message.what;
        return i10 == 2 || i10 == 1 || i10 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f26791b.f26747V.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i10 = message.what;
        if ((i10 == 1 || i10 == 7 || ((i10 == 4 && !this.f26791b.f()) || message.what == 5)) && !this.f26791b.k()) {
            a(message);
            return;
        }
        int i11 = message.what;
        if (i11 == 4) {
            this.f26791b.f26744S = new com.google.android.gms.common.a(message.arg2);
            if (a.f0(this.f26791b)) {
                a aVar = this.f26791b;
                if (!aVar.f26745T) {
                    aVar.g0(3, null);
                    return;
                }
            }
            a aVar2 = this.f26791b;
            com.google.android.gms.common.a aVar3 = aVar2.f26744S != null ? aVar2.f26744S : new com.google.android.gms.common.a(8);
            this.f26791b.f26734I.a(aVar3);
            this.f26791b.K(aVar3);
            return;
        }
        if (i11 == 5) {
            a aVar4 = this.f26791b;
            com.google.android.gms.common.a aVar5 = aVar4.f26744S != null ? aVar4.f26744S : new com.google.android.gms.common.a(8);
            this.f26791b.f26734I.a(aVar5);
            this.f26791b.K(aVar5);
            return;
        }
        if (i11 == 3) {
            Object obj = message.obj;
            com.google.android.gms.common.a aVar6 = new com.google.android.gms.common.a(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.f26791b.f26734I.a(aVar6);
            this.f26791b.K(aVar6);
            return;
        }
        if (i11 == 6) {
            this.f26791b.g0(5, null);
            a aVar7 = this.f26791b;
            if (aVar7.f26739N != null) {
                aVar7.f26739N.Z(message.arg2);
            }
            this.f26791b.L(message.arg2);
            a.e0(this.f26791b, 5, 1, null);
            return;
        }
        if (i11 == 2 && !this.f26791b.g()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((m) message.obj).c();
            return;
        }
        Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
    }
}
