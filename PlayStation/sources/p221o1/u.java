package p221o1;

import Z0.C1276u;
import android.os.Looper;
import p161k1.B1;

/* JADX INFO: compiled from: DrmSessionManager.java */
/* JADX INFO: loaded from: classes.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f41638a = new a();

    void a(Looper looper, B1 b10);

    default b b(t.a aVar, C1276u c1276u) {
        return b.f41639a;
    }

    int d(C1276u c1276u);

    InterfaceC3052m e(t.a aVar, C1276u c1276u);

    /* JADX INFO: compiled from: DrmSessionManager.java */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f41639a = new b() { // from class: o1.v
            @Override // o1.u.b
            public final void release() {
                u.b.b();
            }
        };

        void release();

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void b() {
        }
    }

    default void c() {
    }

    default void release() {
    }

    /* JADX INFO: compiled from: DrmSessionManager.java */
    class a implements u {
        a() {
        }

        @Override // p221o1.u
        public int d(C1276u c1276u) {
            return c1276u.f12341r != null ? 1 : 0;
        }

        @Override // p221o1.u
        public InterfaceC3052m e(t.a aVar, C1276u c1276u) {
            if (c1276u.f12341r == null) {
                return null;
            }
            return new z(new InterfaceC3052m.a(new N(1), 6001));
        }

        @Override // p221o1.u
        public void a(Looper looper, B1 b10) {
        }
    }
}
