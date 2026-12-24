package Z0;

import android.os.Bundle;
import p037c1.C1774a;

/* JADX INFO: renamed from: Z0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1270n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1270n f12253e = new b(0).e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f12254f = p037c1.S.L0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f12255g = p037c1.S.L0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f12256h = p037c1.S.L0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f12257i = p037c1.S.L0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f12261d;

    /* JADX INFO: renamed from: Z0.n$b */
    /* JADX INFO: compiled from: DeviceInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f12262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f12264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f12265d;

        public b(int i10) {
            this.f12262a = i10;
        }

        public C1270n e() {
            C1774a.a(this.f12263b <= this.f12264c);
            return new C1270n(this);
        }

        public b f(int i10) {
            this.f12264c = i10;
            return this;
        }

        public b g(int i10) {
            this.f12263b = i10;
            return this;
        }

        public b h(String str) {
            C1774a.a(this.f12262a != 0 || str == null);
            this.f12265d = str;
            return this;
        }
    }

    public static C1270n a(Bundle bundle) {
        int i10 = bundle.getInt(f12254f, 0);
        int i11 = bundle.getInt(f12255g, 0);
        int i12 = bundle.getInt(f12256h, 0);
        return new b(i10).g(i11).f(i12).h(bundle.getString(f12257i)).e();
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        int i10 = this.f12258a;
        if (i10 != 0) {
            bundle.putInt(f12254f, i10);
        }
        int i11 = this.f12259b;
        if (i11 != 0) {
            bundle.putInt(f12255g, i11);
        }
        int i12 = this.f12260c;
        if (i12 != 0) {
            bundle.putInt(f12256h, i12);
        }
        String str = this.f12261d;
        if (str != null) {
            bundle.putString(f12257i, str);
        }
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1270n)) {
            return false;
        }
        C1270n c1270n = (C1270n) obj;
        return this.f12258a == c1270n.f12258a && this.f12259b == c1270n.f12259b && this.f12260c == c1270n.f12260c && p037c1.S.f(this.f12261d, c1270n.f12261d);
    }

    public int hashCode() {
        int i10 = (((((527 + this.f12258a) * 31) + this.f12259b) * 31) + this.f12260c) * 31;
        String str = this.f12261d;
        return i10 + (str == null ? 0 : str.hashCode());
    }

    private C1270n(b bVar) {
        this.f12258a = bVar.f12262a;
        this.f12259b = bVar.f12263b;
        this.f12260c = bVar.f12264c;
        this.f12261d = bVar.f12265d;
    }
}
