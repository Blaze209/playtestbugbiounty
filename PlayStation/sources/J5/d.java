package J5;

import J5.d;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;

/* JADX INFO: compiled from: ImageDecodeOptionsBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class d<T extends d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4214a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4215b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Bitmap.Config f4221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Bitmap.Config f4222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private M5.c f4223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorSpace f4224k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f4225l;

    public d() {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.f4221h = config;
        this.f4222i = config;
    }

    public c a() {
        return new c(this);
    }

    public Bitmap.Config b() {
        return this.f4222i;
    }

    public Bitmap.Config c() {
        return this.f4221h;
    }

    public X5.a d() {
        return null;
    }

    public ColorSpace e() {
        return this.f4224k;
    }

    public M5.c f() {
        return this.f4223j;
    }

    public boolean g() {
        return this.f4219f;
    }

    public boolean h() {
        return this.f4216c;
    }

    public boolean i() {
        return this.f4225l;
    }

    public boolean j() {
        return this.f4220g;
    }

    public int k() {
        return this.f4215b;
    }

    public int l() {
        return this.f4214a;
    }

    public boolean m() {
        return this.f4218e;
    }

    public boolean n() {
        return this.f4217d;
    }
}
