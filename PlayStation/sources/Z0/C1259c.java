package Z0;

import android.media.AudioAttributes;
import android.os.Bundle;

/* JADX INFO: renamed from: Z0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioAttributes.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1259c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1259c f12084g = new e().a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f12085h = p037c1.S.L0(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f12086i = p037c1.S.L0(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f12087j = p037c1.S.L0(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f12088k = p037c1.S.L0(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f12089l = p037c1.S.L0(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f12095f;

    /* JADX INFO: renamed from: Z0.c$b */
    /* JADX INFO: compiled from: AudioAttributes.java */
    private static final class b {
        public static void a(AudioAttributes.Builder builder, int i10) {
            builder.setAllowedCapturePolicy(i10);
        }
    }

    /* JADX INFO: renamed from: Z0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioAttributes.java */
    private static final class C0169c {
        public static void a(AudioAttributes.Builder builder, int i10) {
            builder.setSpatializationBehavior(i10);
        }
    }

    /* JADX INFO: renamed from: Z0.c$d */
    /* JADX INFO: compiled from: AudioAttributes.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioAttributes f12096a;

        private d(C1259c c1259c) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c1259c.f12090a).setFlags(c1259c.f12091b).setUsage(c1259c.f12092c);
            int i10 = p037c1.S.f22447a;
            if (i10 >= 29) {
                b.a(usage, c1259c.f12093d);
            }
            if (i10 >= 32) {
                C0169c.a(usage, c1259c.f12094e);
            }
            this.f12096a = usage.build();
        }
    }

    /* JADX INFO: renamed from: Z0.c$e */
    /* JADX INFO: compiled from: AudioAttributes.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12097a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12098b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f12099c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f12100d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f12101e = 0;

        public C1259c a() {
            return new C1259c(this.f12097a, this.f12098b, this.f12099c, this.f12100d, this.f12101e);
        }

        public e b(int i10) {
            this.f12100d = i10;
            return this;
        }

        public e c(int i10) {
            this.f12097a = i10;
            return this;
        }

        public e d(int i10) {
            this.f12098b = i10;
            return this;
        }

        public e e(int i10) {
            this.f12101e = i10;
            return this;
        }

        public e f(int i10) {
            this.f12099c = i10;
            return this;
        }
    }

    public static C1259c a(Bundle bundle) {
        e eVar = new e();
        String str = f12085h;
        if (bundle.containsKey(str)) {
            eVar.c(bundle.getInt(str));
        }
        String str2 = f12086i;
        if (bundle.containsKey(str2)) {
            eVar.d(bundle.getInt(str2));
        }
        String str3 = f12087j;
        if (bundle.containsKey(str3)) {
            eVar.f(bundle.getInt(str3));
        }
        String str4 = f12088k;
        if (bundle.containsKey(str4)) {
            eVar.b(bundle.getInt(str4));
        }
        String str5 = f12089l;
        if (bundle.containsKey(str5)) {
            eVar.e(bundle.getInt(str5));
        }
        return eVar.a();
    }

    public d b() {
        if (this.f12095f == null) {
            this.f12095f = new d();
        }
        return this.f12095f;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(f12085h, this.f12090a);
        bundle.putInt(f12086i, this.f12091b);
        bundle.putInt(f12087j, this.f12092c);
        bundle.putInt(f12088k, this.f12093d);
        bundle.putInt(f12089l, this.f12094e);
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1259c.class != obj.getClass()) {
            return false;
        }
        C1259c c1259c = (C1259c) obj;
        return this.f12090a == c1259c.f12090a && this.f12091b == c1259c.f12091b && this.f12092c == c1259c.f12092c && this.f12093d == c1259c.f12093d && this.f12094e == c1259c.f12094e;
    }

    public int hashCode() {
        return ((((((((527 + this.f12090a) * 31) + this.f12091b) * 31) + this.f12092c) * 31) + this.f12093d) * 31) + this.f12094e;
    }

    private C1259c(int i10, int i11, int i12, int i13, int i14) {
        this.f12090a = i10;
        this.f12091b = i11;
        this.f12092c = i12;
        this.f12093d = i13;
        this.f12094e = i14;
    }
}
