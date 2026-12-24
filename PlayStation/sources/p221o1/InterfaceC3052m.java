package p221o1;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import p131i1.b;

/* JADX INFO: renamed from: o1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DrmSession.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3052m {

    /* JADX INFO: renamed from: o1.m$a */
    /* JADX INFO: compiled from: DrmSession.java */
    public static class a extends IOException {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f41618q;

        public a(Throwable th, int i10) {
            super(th);
            this.f41618q = i10;
        }
    }

    static void e(InterfaceC3052m interfaceC3052m, InterfaceC3052m interfaceC3052m2) {
        if (interfaceC3052m == interfaceC3052m2) {
            return;
        }
        if (interfaceC3052m2 != null) {
            interfaceC3052m2.g(null);
        }
        if (interfaceC3052m != null) {
            interfaceC3052m.b(null);
        }
    }

    a a();

    void b(t.a aVar);

    UUID c();

    default boolean d() {
        return false;
    }

    Map<String, String> f();

    void g(t.a aVar);

    int getState();

    boolean h(String str);

    b i();
}
