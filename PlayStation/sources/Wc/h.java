package Wc;

import java.util.Iterator;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface h extends Iterable<c>, Gc.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f10353d = a.f10354a;

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f10354a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final h f10355b = new C0150a();

        /* JADX INFO: renamed from: Wc.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Annotations.kt */
        public static final class C0150a implements h {
            C0150a() {
            }

            public Void b(p323ud.c fqName) {
                kotlin.jvm.internal.l.g(fqName, "fqName");
                return null;
            }

            @Override // Wc.h
            public /* bridge */ /* synthetic */ c e(p323ud.c cVar) {
                return (c) b(cVar);
            }

            @Override // Wc.h
            public boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public Iterator<c> iterator() {
                return C3181o.l().iterator();
            }

            @Override // Wc.h
            public boolean j(p323ud.c cVar) {
                return b.b(this, cVar);
            }

            public String toString() {
                return "EMPTY";
            }
        }

        private a() {
        }

        public final h a(List<? extends c> annotations) {
            kotlin.jvm.internal.l.g(annotations, "annotations");
            return annotations.isEmpty() ? f10355b : new i(annotations);
        }

        public final h b() {
            return f10355b;
        }
    }

    /* JADX INFO: compiled from: Annotations.kt */
    public static final class b {
        public static c a(h hVar, p323ud.c fqName) {
            c next;
            kotlin.jvm.internal.l.g(fqName, "fqName");
            Iterator<c> it = hVar.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (kotlin.jvm.internal.l.c(next.d(), fqName)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public static boolean b(h hVar, p323ud.c fqName) {
            kotlin.jvm.internal.l.g(fqName, "fqName");
            return hVar.e(fqName) != null;
        }
    }

    c e(p323ud.c cVar);

    boolean isEmpty();

    boolean j(p323ud.c cVar);
}
