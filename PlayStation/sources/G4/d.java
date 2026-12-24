package G4;

import L4.n;
import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: DiskCacheConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n<File> f3140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f3141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f3142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f3143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f3144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final F4.a f3145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final F4.c f3146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final I4.b f3147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Context f3148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f3149l;

    /* JADX INFO: compiled from: DiskCacheConfig.java */
    class a implements n<File> {
        a() {
        }

        @Override // L4.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public File get() {
            L4.k.g(d.this.f3148k);
            return d.this.f3148k.getApplicationContext().getCacheDir();
        }
    }

    /* JADX INFO: compiled from: DiskCacheConfig.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n<File> f3153c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f3154d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f3155e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f3156f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private j f3157g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private F4.a f3158h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private F4.c f3159i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private I4.b f3160j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f3161k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Context f3162l;

        public d n() {
            return new d(this);
        }

        private b(Context context) {
            this.f3151a = 1;
            this.f3152b = "image_cache";
            this.f3154d = 41943040L;
            this.f3155e = 10485760L;
            this.f3156f = 2097152L;
            this.f3157g = new c();
            this.f3162l = context;
        }
    }

    protected d(b bVar) {
        Context context = bVar.f3162l;
        this.f3148k = context;
        L4.k.j((bVar.f3153c == null && context == null) ? false : true, "Either a non-null context or a base directory path or supplier must be provided.");
        if (bVar.f3153c == null && context != null) {
            bVar.f3153c = new a();
        }
        this.f3138a = bVar.f3151a;
        this.f3139b = (String) L4.k.g(bVar.f3152b);
        this.f3140c = (n) L4.k.g(bVar.f3153c);
        this.f3141d = bVar.f3154d;
        this.f3142e = bVar.f3155e;
        this.f3143f = bVar.f3156f;
        this.f3144g = (j) L4.k.g(bVar.f3157g);
        this.f3145h = bVar.f3158h == null ? F4.g.b() : bVar.f3158h;
        this.f3146i = bVar.f3159i == null ? F4.h.i() : bVar.f3159i;
        this.f3147j = bVar.f3160j == null ? I4.c.b() : bVar.f3160j;
        this.f3149l = bVar.f3161k;
    }

    public static b m(Context context) {
        return new b(context);
    }

    public String b() {
        return this.f3139b;
    }

    public n<File> c() {
        return this.f3140c;
    }

    public F4.a d() {
        return this.f3145h;
    }

    public F4.c e() {
        return this.f3146i;
    }

    public long f() {
        return this.f3141d;
    }

    public I4.b g() {
        return this.f3147j;
    }

    public j h() {
        return this.f3144g;
    }

    public boolean i() {
        return this.f3149l;
    }

    public long j() {
        return this.f3142e;
    }

    public long k() {
        return this.f3143f;
    }

    public int l() {
        return this.f3138a;
    }
}
