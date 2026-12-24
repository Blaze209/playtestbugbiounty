package androidx.media3.session;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import p037c1.C1774a;

/* JADX INFO: compiled from: SequencedFutureManager.java */
/* JADX INFO: loaded from: classes.dex */
final class V6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18936b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f18938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f18939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18940f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f18935a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p145j0.a<Integer, a<?>> f18937c = new p145j0.a<>();

    /* JADX INFO: compiled from: SequencedFutureManager.java */
    public static final class a<T> extends com.google.common.util.concurrent.a<T> {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private final int f18941A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private final T f18942B;

        private a(int i10, T t10) {
            this.f18941A = i10;
            this.f18942B = t10;
        }

        public static <T> a<T> I(int i10, T t10) {
            return new a<>(i10, t10);
        }

        @Override // com.google.common.util.concurrent.a
        public boolean E(T t10) {
            return super.E(t10);
        }

        public T J() {
            return this.f18942B;
        }

        public int K() {
            return this.f18941A;
        }

        public void L() {
            E(this.f18942B);
        }
    }

    public <T> a<T> a(T t10) {
        a<T> aVarI;
        synchronized (this.f18935a) {
            try {
                int iC = c();
                aVarI = a.I(iC, t10);
                if (this.f18940f) {
                    aVarI.L();
                } else {
                    this.f18937c.put(Integer.valueOf(iC), aVarI);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVarI;
    }

    public void b(long j10, Runnable runnable) {
        synchronized (this.f18935a) {
            try {
                Handler handlerD = p037c1.S.D();
                this.f18939e = handlerD;
                this.f18938d = runnable;
                if (this.f18937c.isEmpty()) {
                    d();
                } else {
                    handlerD.postDelayed(new Runnable() { // from class: androidx.media3.session.U6
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f18921q.d();
                        }
                    }, j10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int c() {
        int i10;
        synchronized (this.f18935a) {
            i10 = this.f18936b;
            this.f18936b = i10 + 1;
        }
        return i10;
    }

    public void d() {
        ArrayList arrayList;
        synchronized (this.f18935a) {
            try {
                this.f18940f = true;
                arrayList = new ArrayList(this.f18937c.values());
                this.f18937c.clear();
                if (this.f18938d != null) {
                    ((Handler) C1774a.f(this.f18939e)).post(this.f18938d);
                    this.f18938d = null;
                    this.f18939e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).L();
        }
    }

    public <T> void e(int i10, T t10) {
        synchronized (this.f18935a) {
            try {
                a<?> aVarRemove = this.f18937c.remove(Integer.valueOf(i10));
                if (aVarRemove != null) {
                    if (aVarRemove.J().getClass() == t10.getClass()) {
                        aVarRemove.E(t10);
                    } else {
                        p037c1.r.i("SequencedFutureManager", "Type mismatch, expected " + aVarRemove.J().getClass() + ", but was " + t10.getClass());
                    }
                }
                if (this.f18938d != null && this.f18937c.isEmpty()) {
                    d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
