package p020b0;

import android.view.Surface;
import com.google.common.util.concurrent.q;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: b0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Encoder.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1722l {

    /* JADX INFO: renamed from: b0.l$a */
    /* JADX INFO: compiled from: Encoder.java */
    public interface a extends b, W.c<h0> {
    }

    /* JADX INFO: renamed from: b0.l$b */
    /* JADX INFO: compiled from: Encoder.java */
    public interface b {
    }

    /* JADX INFO: renamed from: b0.l$c */
    /* JADX INFO: compiled from: Encoder.java */
    public interface c extends b {

        /* JADX INFO: renamed from: b0.l$c$a */
        /* JADX INFO: compiled from: Encoder.java */
        public interface a {
            void a(Surface surface);
        }

        void d(Executor executor, a aVar);
    }

    void a();

    void b(long j10);

    b c();

    void d(InterfaceC1723m interfaceC1723m, Executor executor);

    f0 e();

    q<Void> f();

    void g();

    int h();

    void release();

    void start();
}
