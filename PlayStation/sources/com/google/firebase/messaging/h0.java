package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p213n8.AbstractC3022l;
import p213n8.C3023m;
import p213n8.C3025o;

/* JADX INFO: compiled from: TopicsSubscriber.java */
/* JADX INFO: loaded from: classes2.dex */
class h0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f28812i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f28813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f28814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F f28815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f28816d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f28818f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f0 f28820h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, ArrayDeque<C3023m<Void>>> f28817e = new p145j0.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f28819g = false;

    private h0(FirebaseMessaging firebaseMessaging, K k10, f0 f0Var, F f10, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f28816d = firebaseMessaging;
        this.f28814b = k10;
        this.f28820h = f0Var;
        this.f28815c = f10;
        this.f28813a = context;
        this.f28818f = scheduledExecutorService;
    }

    private void b(e0 e0Var, C3023m<Void> c3023m) {
        ArrayDeque<C3023m<Void>> arrayDeque;
        synchronized (this.f28817e) {
            try {
                String strE = e0Var.e();
                if (this.f28817e.containsKey(strE)) {
                    arrayDeque = this.f28817e.get(strE);
                } else {
                    ArrayDeque<C3023m<Void>> arrayDeque2 = new ArrayDeque<>();
                    this.f28817e.put(strE, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(c3023m);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static <T> void c(AbstractC3022l<T> abstractC3022l) throws IOException {
        try {
            C3025o.b(abstractC3022l, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            e = e10;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e11);
            }
            throw ((RuntimeException) cause);
        } catch (TimeoutException e12) {
            e = e12;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    private void d(String str) throws IOException {
        c(this.f28815c.n(this.f28816d.o(), str));
    }

    private void e(String str) throws IOException {
        c(this.f28815c.o(this.f28816d.o(), str));
    }

    static AbstractC3022l<h0> f(final FirebaseMessaging firebaseMessaging, final K k10, final F f10, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return C3025o.c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.g0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return h0.j(context, scheduledExecutorService, firebaseMessaging, k10, f10);
            }
        });
    }

    static boolean h() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h0 j(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, K k10, F f10) {
        return new h0(firebaseMessaging, k10, f0.b(context, scheduledExecutorService), f10, context, scheduledExecutorService);
    }

    private void k(e0 e0Var) {
        synchronized (this.f28817e) {
            try {
                String strE = e0Var.e();
                if (this.f28817e.containsKey(strE)) {
                    ArrayDeque<C3023m<Void>> arrayDeque = this.f28817e.get(strE);
                    C3023m<Void> c3023mPoll = arrayDeque.poll();
                    if (c3023mPoll != null) {
                        c3023mPoll.c(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f28817e.remove(strE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void p() {
        if (i()) {
            return;
        }
        t(0L);
    }

    boolean g() {
        return this.f28820h.c() != null;
    }

    synchronized boolean i() {
        return this.f28819g;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    boolean l(e0 e0Var) throws IOException {
        byte b10;
        try {
            String strB = e0Var.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strB.equals("U")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (strB.equals("S")) {
                b10 = 0;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                d(e0Var.c());
                if (h()) {
                    Log.d("FirebaseMessaging", "Subscribe to topic: " + e0Var.c() + " succeeded.");
                }
            } else if (b10 == 1) {
                e(e0Var.c());
                if (h()) {
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + e0Var.c() + " succeeded.");
                }
            } else if (h()) {
                Log.d("FirebaseMessaging", "Unknown topic operation" + e0Var + ".");
            }
            return true;
        } catch (IOException e10) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e10.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e10.getMessage()) && !"TOO_MANY_SUBSCRIBERS".equals(e10.getMessage())) {
                if (e10.getMessage() != null) {
                    throw e10;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e10.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    void m(Runnable runnable, long j10) {
        this.f28818f.schedule(runnable, j10, TimeUnit.SECONDS);
    }

    AbstractC3022l<Void> n(e0 e0Var) {
        this.f28820h.a(e0Var);
        C3023m<Void> c3023m = new C3023m<>();
        b(e0Var, c3023m);
        return c3023m.a();
    }

    synchronized void o(boolean z10) {
        this.f28819g = z10;
    }

    void q() {
        if (g()) {
            p();
        }
    }

    AbstractC3022l<Void> r(String str) {
        AbstractC3022l<Void> abstractC3022lN = n(e0.f(str));
        q();
        return abstractC3022lN;
    }

    boolean s() {
        while (true) {
            synchronized (this) {
                try {
                    e0 e0VarC = this.f28820h.c();
                    if (e0VarC == null) {
                        if (h()) {
                            Log.d("FirebaseMessaging", "topic sync succeeded");
                        }
                        return true;
                    }
                    if (!l(e0VarC)) {
                        return false;
                    }
                    this.f28820h.e(e0VarC);
                    k(e0VarC);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    void t(long j10) {
        m(new i0(this, this.f28813a, this.f28814b, Math.min(Math.max(30L, 2 * j10), f28812i)), j10);
        o(true);
    }

    AbstractC3022l<Void> u(String str) {
        AbstractC3022l<Void> abstractC3022lN = n(e0.g(str));
        q();
        return abstractC3022lN;
    }
}
