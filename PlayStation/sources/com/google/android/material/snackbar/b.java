package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: SnackbarManager.java */
/* JADX INFO: loaded from: classes2.dex */
class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static b f28145e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f28146a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f28147b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f28148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f28149d;

    /* JADX INFO: compiled from: SnackbarManager.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b.this.d((c) message.obj);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SnackbarManager.java */
    interface InterfaceC0338b {
        void b();

        void c(int i10);
    }

    /* JADX INFO: compiled from: SnackbarManager.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<InterfaceC0338b> f28151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f28152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f28153c;

        boolean a(InterfaceC0338b interfaceC0338b) {
            return interfaceC0338b != null && this.f28151a.get() == interfaceC0338b;
        }
    }

    private b() {
    }

    private boolean a(c cVar, int i10) {
        InterfaceC0338b interfaceC0338b = cVar.f28151a.get();
        if (interfaceC0338b == null) {
            return false;
        }
        this.f28147b.removeCallbacksAndMessages(cVar);
        interfaceC0338b.c(i10);
        return true;
    }

    static b c() {
        if (f28145e == null) {
            f28145e = new b();
        }
        return f28145e;
    }

    private boolean f(InterfaceC0338b interfaceC0338b) {
        c cVar = this.f28148c;
        return cVar != null && cVar.a(interfaceC0338b);
    }

    private boolean g(InterfaceC0338b interfaceC0338b) {
        c cVar = this.f28149d;
        return cVar != null && cVar.a(interfaceC0338b);
    }

    private void l(c cVar) {
        int i10 = cVar.f28152b;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            i10 = i10 == -1 ? 1500 : 2750;
        }
        this.f28147b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f28147b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i10);
    }

    private void m() {
        c cVar = this.f28149d;
        if (cVar != null) {
            this.f28148c = cVar;
            this.f28149d = null;
            InterfaceC0338b interfaceC0338b = cVar.f28151a.get();
            if (interfaceC0338b != null) {
                interfaceC0338b.b();
            } else {
                this.f28148c = null;
            }
        }
    }

    public void b(InterfaceC0338b interfaceC0338b, int i10) {
        synchronized (this.f28146a) {
            try {
                if (f(interfaceC0338b)) {
                    a(this.f28148c, i10);
                } else if (g(interfaceC0338b)) {
                    a(this.f28149d, i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void d(c cVar) {
        synchronized (this.f28146a) {
            try {
                if (this.f28148c == cVar || this.f28149d == cVar) {
                    a(cVar, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e(InterfaceC0338b interfaceC0338b) {
        boolean z10;
        synchronized (this.f28146a) {
            try {
                z10 = f(interfaceC0338b) || g(interfaceC0338b);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public void h(InterfaceC0338b interfaceC0338b) {
        synchronized (this.f28146a) {
            try {
                if (f(interfaceC0338b)) {
                    this.f28148c = null;
                    if (this.f28149d != null) {
                        m();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(InterfaceC0338b interfaceC0338b) {
        synchronized (this.f28146a) {
            try {
                if (f(interfaceC0338b)) {
                    l(this.f28148c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(InterfaceC0338b interfaceC0338b) {
        synchronized (this.f28146a) {
            try {
                if (f(interfaceC0338b)) {
                    c cVar = this.f28148c;
                    if (!cVar.f28153c) {
                        cVar.f28153c = true;
                        this.f28147b.removeCallbacksAndMessages(cVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(InterfaceC0338b interfaceC0338b) {
        synchronized (this.f28146a) {
            try {
                if (f(interfaceC0338b)) {
                    c cVar = this.f28148c;
                    if (cVar.f28153c) {
                        cVar.f28153c = false;
                        l(cVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
