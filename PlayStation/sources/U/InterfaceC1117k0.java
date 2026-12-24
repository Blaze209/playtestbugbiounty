package U;

import android.util.Size;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: U.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VideoCapabilities.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1117k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final InterfaceC1117k0 f9257a = new a();

    /* JADX INFO: renamed from: U.k0$a */
    /* JADX INFO: compiled from: VideoCapabilities.java */
    class a implements InterfaceC1117k0 {
        a() {
        }

        @Override // U.InterfaceC1117k0
        public boolean a() {
            return false;
        }

        @Override // U.InterfaceC1117k0
        public Set<p354x.C> b() {
            return new HashSet();
        }

        @Override // U.InterfaceC1117k0
        public List<C1129x> d(p354x.C c10) {
            return new ArrayList();
        }
    }

    default boolean a() {
        return false;
    }

    Set<p354x.C> b();

    default W.i c(Size size, p354x.C c10) {
        return null;
    }

    List<C1129x> d(p354x.C c10);

    default W.i e(C1129x c1129x, p354x.C c10) {
        return null;
    }

    default C1129x f(Size size, p354x.C c10) {
        return C1129x.f9311g;
    }
}
