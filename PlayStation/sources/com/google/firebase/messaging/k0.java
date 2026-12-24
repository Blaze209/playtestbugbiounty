package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;
import p213n8.AbstractC3022l;
import p213n8.InterfaceC3016f;

/* JADX INFO: compiled from: WakeLockHolder.java */
/* JADX INFO: loaded from: classes2.dex */
final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f28837a = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f28838b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static p198m8.a f28839c;

    private static void b(Context context) {
        if (f28839c == null) {
            p198m8.a aVar = new p198m8.a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f28839c = aVar;
            aVar.d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Intent intent) {
        synchronized (f28838b) {
            try {
                if (f28839c != null && d(intent)) {
                    g(intent, false);
                    f28839c.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static boolean d(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    @SuppressLint({"TaskMainThread"})
    static void f(Context context, o0 o0Var, final Intent intent) {
        synchronized (f28838b) {
            try {
                b(context);
                boolean zD = d(intent);
                g(intent, true);
                if (!zD) {
                    f28839c.a(f28837a);
                }
                o0Var.c(intent).c(new InterfaceC3016f() { // from class: com.google.firebase.messaging.j0
                    @Override // p213n8.InterfaceC3016f
                    public final void a(AbstractC3022l abstractC3022l) {
                        k0.c(intent);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void g(Intent intent, boolean z10) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z10);
    }

    static ComponentName h(Context context, Intent intent) {
        synchronized (f28838b) {
            try {
                b(context);
                boolean zD = d(intent);
                g(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zD) {
                    f28839c.a(f28837a);
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
