package A;

import android.util.Size;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p354x.InterfaceC3250o;

/* JADX INFO: compiled from: SessionProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public interface b1 {
    void a();

    int b(i1 i1Var, a aVar);

    int c(boolean z10, i1 i1Var, a aVar);

    void d(Z z10);

    Z0 e(InterfaceC3250o interfaceC3250o, N0 n10);

    void f();

    void g();

    default Set<Integer> h() {
        return Collections.emptySet();
    }

    default int i(Z z10, i1 i1Var, a aVar) {
        return -1;
    }

    void j(V0 v10);

    default Map<Integer, List<Size>> k(Size size) {
        return Collections.emptyMap();
    }

    /* JADX INFO: compiled from: SessionProcessor.java */
    public interface a {
        default void a(int i10) {
        }

        default void b(int i10) {
        }

        default void c(int i10) {
        }

        default void onCaptureProcessProgressed(int i10) {
        }

        default void onCaptureSequenceAborted(int i10) {
        }

        default void d(int i10, long j10) {
        }

        default void e(long j10, int i10, InterfaceC0652z interfaceC0652z) {
        }
    }
}
