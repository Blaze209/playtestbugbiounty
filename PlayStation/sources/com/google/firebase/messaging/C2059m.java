package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p213n8.AbstractC3022l;
import p213n8.C3025o;
import p213n8.InterfaceC3013c;

/* JADX INFO: renamed from: com.google.firebase.messaging.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FcmBroadcastProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public class C2059m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f28841c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static o0 f28842d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f28843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f28844b = new p267r2.b();

    public C2059m(Context context) {
        this.f28843a = context;
    }

    private static AbstractC3022l<Integer> e(Context context, Intent intent, boolean z10) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        o0 o0VarF = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z10) {
            return o0VarF.c(intent).h(new p267r2.b(), new InterfaceC3013c() { // from class: com.google.firebase.messaging.l
                @Override // p213n8.InterfaceC3013c
                public final Object a(AbstractC3022l abstractC3022l) {
                    return C2059m.g(abstractC3022l);
                }
            });
        }
        if (Z.b().e(context)) {
            k0.f(context, o0VarF, intent);
        } else {
            o0VarF.c(intent);
        }
        return C3025o.f(-1);
    }

    private static o0 f(Context context, String str) {
        o0 o0Var;
        synchronized (f28841c) {
            try {
                if (f28842d == null) {
                    f28842d = new o0(context, str);
                }
                o0Var = f28842d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer g(AbstractC3022l abstractC3022l) {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer h(Context context, Intent intent) {
        return Integer.valueOf(Z.b().g(context, intent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer i(AbstractC3022l abstractC3022l) {
        return 403;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC3022l j(Context context, Intent intent, boolean z10, AbstractC3022l abstractC3022l) {
        return (T7.l.h() && ((Integer) abstractC3022l.k()).intValue() == 402) ? e(context, intent, z10).h(new p267r2.b(), new InterfaceC3013c() { // from class: com.google.firebase.messaging.k
            @Override // p213n8.InterfaceC3013c
            public final Object a(AbstractC3022l abstractC3022l2) {
                return C2059m.i(abstractC3022l2);
            }
        }) : abstractC3022l;
    }

    public AbstractC3022l<Integer> k(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return l(this.f28843a, intent);
    }

    @SuppressLint({"InlinedApi"})
    public AbstractC3022l<Integer> l(final Context context, final Intent intent) {
        boolean z10 = T7.l.h() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z11 = (intent.getFlags() & 268435456) != 0;
        return (!z10 || z11) ? C3025o.c(this.f28844b, new Callable() { // from class: com.google.firebase.messaging.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C2059m.h(context, intent);
            }
        }).i(this.f28844b, new InterfaceC3013c() { // from class: com.google.firebase.messaging.j
            @Override // p213n8.InterfaceC3013c
            public final Object a(AbstractC3022l abstractC3022l) {
                return C2059m.j(context, intent, z11, abstractC3022l);
            }
        }) : e(context, intent, z11);
    }
}
