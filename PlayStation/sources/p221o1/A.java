package p221o1;

import Z0.C1271o;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p161k1.B1;

/* JADX INFO: compiled from: ExoMediaDrm.java */
/* JADX INFO: loaded from: classes.dex */
public interface A {

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f41507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f41508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f41509c;

        public a(byte[] bArr, String str, int i10) {
            this.f41507a = bArr;
            this.f41508b = str;
            this.f41509c = i10;
        }

        public byte[] a() {
            return this.f41507a;
        }

        public String b() {
            return this.f41508b;
        }
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public interface b {
        void a(A a10, byte[] bArr, int i10, int i11, byte[] bArr2);
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public interface c {
        A a(UUID uuid);
    }

    /* JADX INFO: compiled from: ExoMediaDrm.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f41510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f41511b;

        public d(byte[] bArr, String str) {
            this.f41510a = bArr;
            this.f41511b = str;
        }

        public byte[] a() {
            return this.f41510a;
        }

        public String b() {
            return this.f41511b;
        }
    }

    Map<String, String> a(byte[] bArr);

    d b();

    p131i1.b d(byte[] bArr);

    byte[] e();

    boolean f(byte[] bArr, String str);

    void g(byte[] bArr, byte[] bArr2);

    void h(byte[] bArr);

    void i(b bVar);

    byte[] j(byte[] bArr, byte[] bArr2);

    void k(byte[] bArr);

    a l(byte[] bArr, List<C1271o.b> list, int i10, HashMap<String, String> map);

    int m();

    void release();

    default void c(byte[] bArr, B1 b10) {
    }
}
