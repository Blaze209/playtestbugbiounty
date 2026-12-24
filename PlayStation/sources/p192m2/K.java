package p192m2;

import G1.r;
import android.util.SparseArray;
import java.util.Collections;
import java.util.List;
import p037c1.C;
import p037c1.I;

/* JADX INFO: compiled from: TsPayloadReader.java */
/* JADX INFO: loaded from: classes.dex */
public interface K {

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f39866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f39867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f39868c;

        public a(String str, int i10, byte[] bArr) {
            this.f39866a = str;
            this.f39867b = i10;
            this.f39868c = bArr;
        }
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f39869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f39870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f39871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<a> f39872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f39873e;

        public b(int i10, String str, int i11, List<a> list, byte[] bArr) {
            this.f39869a = i10;
            this.f39870b = str;
            this.f39871c = i11;
            this.f39872d = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f39873e = bArr;
        }

        public int a() {
            int i10 = this.f39871c;
            if (i10 != 2) {
                return i10 != 3 ? 0 : 512;
            }
            return 2048;
        }
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public interface c {
        K a(int i10, b bVar);

        SparseArray<K> b();
    }

    /* JADX INFO: compiled from: TsPayloadReader.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f39875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f39876c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f39877d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f39878e;

        public d(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }

        private void d() {
            if (this.f39877d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void a() {
            int i10 = this.f39877d;
            this.f39877d = i10 == Integer.MIN_VALUE ? this.f39875b : i10 + this.f39876c;
            this.f39878e = this.f39874a + this.f39877d;
        }

        public String b() {
            d();
            return this.f39878e;
        }

        public int c() {
            d();
            return this.f39877d;
        }

        public d(int i10, int i11, int i12) {
            String str;
            if (i10 != Integer.MIN_VALUE) {
                str = i10 + "/";
            } else {
                str = "";
            }
            this.f39874a = str;
            this.f39875b = i11;
            this.f39876c = i12;
            this.f39877d = Integer.MIN_VALUE;
            this.f39878e = "";
        }
    }

    void a(I i10, r rVar, d dVar);

    void b(C c10, int i10);

    void c();
}
