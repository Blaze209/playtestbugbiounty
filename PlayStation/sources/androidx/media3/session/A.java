package androidx.media3.session;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.session.C1658x;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MediaControllerHolder.java */
/* JADX INFO: loaded from: classes.dex */
class A<T extends C1658x> extends com.google.common.util.concurrent.a<T> implements C1658x.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Handler f18212A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private T f18213B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f18214C;

    public A(Looper looper) {
        this.f18212A = new Handler(looper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(C1658x c1658x) {
        if (isCancelled()) {
            c1658x.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(Runnable runnable) {
        p037c1.S.l1(this.f18212A, runnable);
    }

    private void M() {
        F(new SecurityException("Session rejected the connection request."));
    }

    private void N() {
        T t10 = this.f18213B;
        if (t10 == null || !this.f18214C) {
            return;
        }
        E(t10);
    }

    public void O(final T t10) {
        this.f18213B = t10;
        N();
        d(new Runnable() { // from class: androidx.media3.session.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f19891q.K(t10);
            }
        }, new Executor() { // from class: androidx.media3.session.z
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.f19901q.L(runnable);
            }
        });
    }

    @Override // androidx.media3.session.C1658x.b
    public void a() {
        this.f18214C = true;
        N();
    }

    @Override // androidx.media3.session.C1658x.b
    public void b() {
        M();
    }
}
