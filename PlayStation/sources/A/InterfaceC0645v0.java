package A;

import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: A.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImageReaderProxy.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0645v0 {

    /* JADX INFO: renamed from: A.v0$a */
    /* JADX INFO: compiled from: ImageReaderProxy.java */
    public interface a {
        void a(InterfaceC0645v0 interfaceC0645v0);
    }

    Surface a();

    androidx.camera.core.n b();

    void close();

    int d();

    void e();

    void f(a aVar, Executor executor);

    int g();

    int getHeight();

    int getWidth();

    androidx.camera.core.n h();
}
