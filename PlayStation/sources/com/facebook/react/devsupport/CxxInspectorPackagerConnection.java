package com.facebook.react.devsupport;

import android.os.Handler;
import android.os.Looper;
import com.facebook.jni.HybridData;
import java.io.Closeable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class CxxInspectorPackagerConnection implements E {

    @p042c6.a
    private final HybridData mHybridData;

    private static class DelegateImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ke.z f24535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f24536b;

        class a extends ke.I {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ WebSocketDelegate f24537a;

            /* JADX INFO: renamed from: com.facebook.react.devsupport.CxxInspectorPackagerConnection$DelegateImpl$a$a, reason: collision with other inner class name */
            class RunnableC0308a implements Runnable {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ Throwable f24539q;

                RunnableC0308a(Throwable th) {
                    this.f24539q = th;
                }

                @Override // java.lang.Runnable
                public void run() {
                    String message = this.f24539q.getMessage();
                    WebSocketDelegate webSocketDelegate = a.this.f24537a;
                    if (message == null) {
                        message = "<Unknown error>";
                    }
                    webSocketDelegate.didFailWithError(null, message);
                    a.this.f24537a.close();
                }
            }

            class b implements Runnable {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ String f24541q;

                b(String str) {
                    this.f24541q = str;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.f24537a.didReceiveMessage(this.f24541q);
                }
            }

            class c implements Runnable {
                c() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.f24537a.didClose();
                    a.this.f24537a.close();
                }
            }

            a(WebSocketDelegate webSocketDelegate) {
                this.f24537a = webSocketDelegate;
            }

            @Override // ke.I
            public void a(ke.H h10, int i10, String str) {
                DelegateImpl.this.scheduleCallback(new c(), 0L);
            }

            @Override // ke.I
            public void c(ke.H h10, Throwable th, ke.D d10) {
                DelegateImpl.this.scheduleCallback(new RunnableC0308a(th), 0L);
            }

            @Override // ke.I
            public void d(ke.H h10, String str) {
                DelegateImpl.this.scheduleCallback(new b(str), 0L);
            }
        }

        class b implements a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ ke.H f24544q;

            b(ke.H h10) {
                this.f24544q = h10;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.f24544q.e(1000, "End of session");
            }
        }

        @p042c6.a
        public a connectWebSocket(String str, WebSocketDelegate webSocketDelegate) {
            return new b(this.f24535a.E(new ke.B.a().l(str).b(), new a(webSocketDelegate)));
        }

        @p042c6.a
        public void scheduleCallback(Runnable runnable, long j10) {
            this.f24536b.postDelayed(runnable, j10);
        }

        private DelegateImpl() {
            ke.z.a aVar = new ke.z.a();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.f24535a = aVar.f(10L, timeUnit).W(10L, timeUnit).S(0L, TimeUnit.MINUTES).c();
            this.f24536b = new Handler(Looper.getMainLooper());
        }
    }

    @p042c6.a
    private static class WebSocketDelegate implements Closeable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final HybridData f24546q;

        @p042c6.a
        private WebSocketDelegate(HybridData hybridData) {
            this.f24546q = hybridData;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f24546q.resetNative();
        }

        public native void didClose();

        public native void didFailWithError(Integer num, String str);

        public native void didReceiveMessage(String str);
    }

    private interface a extends Closeable {
    }

    static {
        A.a();
    }

    public CxxInspectorPackagerConnection(String str, String str2, String str3) {
        this.mHybridData = initHybrid(str, str2, str3, new DelegateImpl());
    }

    private static native HybridData initHybrid(String str, String str2, String str3, DelegateImpl delegateImpl);

    @Override // com.facebook.react.devsupport.E
    public native void closeQuietly();

    @Override // com.facebook.react.devsupport.E
    public native void connect();

    @Override // com.facebook.react.devsupport.E
    public native void sendEventToAllConnections(String str);
}
