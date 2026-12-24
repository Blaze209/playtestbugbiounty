package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: AssetPathFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> implements d<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f23328q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AssetManager f23329u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private T f23330v;

    public b(AssetManager assetManager, String str) {
        this.f23329u = assetManager;
        this.f23328q = str;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        T t10 = this.f23330v;
        if (t10 == null) {
            return;
        }
        try {
            c(t10);
        } catch (IOException unused) {
        }
    }

    protected abstract void c(T t10);

    @Override // com.bumptech.glide.load.data.d
    public X3.a d() {
        return X3.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(com.bumptech.glide.h hVar, d.a<? super T> aVar) {
        try {
            T tF = f(this.f23329u, this.f23328q);
            this.f23330v = tF;
            aVar.f(tF);
        } catch (IOException e10) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e10);
            }
            aVar.c(e10);
        }
    }

    protected abstract T f(AssetManager assetManager, String str);

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
