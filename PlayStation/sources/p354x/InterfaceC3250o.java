package p354x;

import android.util.Range;
import androidx.p018lifecycle.AbstractC1449t;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: renamed from: x.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3250o {
    int a();

    AbstractC1449t<r> c();

    AbstractC1449t<Integer> f();

    D j();

    default int k() {
        return -1;
    }

    default Set<Range<Integer>> l() {
        return Collections.emptySet();
    }

    String n();

    int p(int i10);

    boolean r();

    AbstractC1449t<M0> v();

    default boolean w(F f10) {
        return false;
    }
}
