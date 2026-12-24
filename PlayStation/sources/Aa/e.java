package Aa;

import Ba.g;
import java.util.HashMap;

/* JADX INFO: compiled from: EventEmissionWebAppHandlerFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<Integer, InterfaceC0003e> f541a;

    /* JADX INFO: compiled from: EventEmissionWebAppHandlerFactory.java */
    class a implements InterfaceC0003e {
        a() {
        }

        @Override // Aa.e.InterfaceC0003e
        public g a(p380ya.d dVar) {
            return new Aa.d(dVar);
        }
    }

    /* JADX INFO: compiled from: EventEmissionWebAppHandlerFactory.java */
    class b implements InterfaceC0003e {
        b() {
        }

        @Override // Aa.e.InterfaceC0003e
        public g a(p380ya.d dVar) {
            return new Aa.a(dVar);
        }
    }

    /* JADX INFO: compiled from: EventEmissionWebAppHandlerFactory.java */
    class c implements InterfaceC0003e {
        c() {
        }

        @Override // Aa.e.InterfaceC0003e
        public g a(p380ya.d dVar) {
            return new Aa.b(dVar);
        }
    }

    /* JADX INFO: compiled from: EventEmissionWebAppHandlerFactory.java */
    class d implements InterfaceC0003e {
        d() {
        }

        @Override // Aa.e.InterfaceC0003e
        public g a(p380ya.d dVar) {
            return new Aa.c(dVar);
        }
    }

    /* JADX INFO: renamed from: Aa.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventEmissionWebAppHandlerFactory.java */
    private interface InterfaceC0003e {
        g a(p380ya.d dVar);
    }

    static {
        HashMap<Integer, InterfaceC0003e> map = new HashMap<>();
        f541a = map;
        map.put(1, new a());
        map.put(2, new b());
        map.put(4, new c());
        map.put(5, new d());
    }

    public static g a(int i10, p380ya.d dVar) {
        InterfaceC0003e interfaceC0003e = f541a.get(Integer.valueOf(i10));
        if (interfaceC0003e != null) {
            return interfaceC0003e.a(dVar);
        }
        return null;
    }
}
