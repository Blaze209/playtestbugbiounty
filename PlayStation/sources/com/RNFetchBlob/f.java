package com.RNFetchBlob;

/* JADX INFO: compiled from: RNFetchBlobProgressConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f22910a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22911b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f22915f;

    /* JADX INFO: compiled from: RNFetchBlobProgressConfig.java */
    enum a {
        Upload,
        Download
    }

    f(boolean z10, int i10, int i11, a aVar) {
        this.f22912c = -1;
        this.f22913d = -1;
        this.f22914e = false;
        a aVar2 = a.Upload;
        this.f22914e = z10;
        this.f22913d = i10;
        this.f22915f = aVar;
        this.f22912c = i11;
    }

    public boolean a(float f10) {
        int i10 = this.f22912c;
        boolean z10 = false;
        boolean z11 = i10 <= 0 || f10 <= 0.0f || Math.floor((double) (f10 * ((float) i10))) > ((double) this.f22911b);
        if (System.currentTimeMillis() - this.f22910a > this.f22913d && this.f22914e && z11) {
            z10 = true;
        }
        if (z10) {
            this.f22911b++;
            this.f22910a = System.currentTimeMillis();
        }
        return z10;
    }
}
