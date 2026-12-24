package p358x3;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: LottieImageAsset.java */
/* JADX INFO: loaded from: classes.dex */
public class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f49288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f49289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f49290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f49291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f49292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f49293f;

    public O(int i10, int i11, String str, String str2, String str3) {
        this.f49288a = i10;
        this.f49289b = i11;
        this.f49290c = str;
        this.f49291d = str2;
        this.f49292e = str3;
    }

    public O a(float f10) {
        O o10 = new O((int) (this.f49288a * f10), (int) (this.f49289b * f10), this.f49290c, this.f49291d, this.f49292e);
        Bitmap bitmap = this.f49293f;
        if (bitmap != null) {
            o10.g(Bitmap.createScaledBitmap(bitmap, o10.f49288a, o10.f49289b, true));
        }
        return o10;
    }

    public Bitmap b() {
        return this.f49293f;
    }

    public String c() {
        return this.f49291d;
    }

    public int d() {
        return this.f49289b;
    }

    public String e() {
        return this.f49290c;
    }

    public int f() {
        return this.f49288a;
    }

    public void g(Bitmap bitmap) {
        this.f49293f = bitmap;
    }
}
