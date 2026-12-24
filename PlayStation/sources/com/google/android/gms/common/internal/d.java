package com.google.android.gms.common.internal;

import M7.O;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f26775a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static v f26776b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static HandlerThread f26777c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Executor f26778d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f26779e = false;

    public static int a() {
        return 4225;
    }

    public static d b(Context context) {
        synchronized (f26775a) {
            try {
                if (f26776b == null) {
                    f26776b = new v(context.getApplicationContext(), f26779e ? c().getLooper() : context.getMainLooper(), f26778d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f26776b;
    }

    public static HandlerThread c() {
        synchronized (f26775a) {
            try {
                HandlerThread handlerThread = f26777c;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                f26777c = handlerThread2;
                handlerThread2.start();
                return f26777c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract void d(O o10, ServiceConnection serviceConnection, String str);

    public final void e(String str, String str2, int i10, ServiceConnection serviceConnection, String str3, boolean z10) {
        d(new O(str, str2, 4225, z10), serviceConnection, str3);
    }

    protected abstract boolean f(O o10, ServiceConnection serviceConnection, String str, Executor executor);
}
