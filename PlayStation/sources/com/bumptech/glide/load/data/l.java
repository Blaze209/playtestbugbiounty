package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: LocalUriFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class l<T> implements d<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Uri f23352q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ContentResolver f23353u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private T f23354v;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f23353u = contentResolver;
        this.f23352q = uri;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        T t10 = this.f23354v;
        if (t10 != null) {
            try {
                c(t10);
            } catch (IOException unused) {
            }
        }
    }

    protected abstract void c(T t10);

    @Override // com.bumptech.glide.load.data.d
    public X3.a d() {
        return X3.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(com.bumptech.glide.h hVar, d.a<? super T> aVar) {
        try {
            T tF = f(this.f23352q, this.f23353u);
            this.f23354v = tF;
            aVar.f(tF);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e10);
            }
            aVar.c(e10);
        }
    }

    protected abstract T f(Uri uri, ContentResolver contentResolver);

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
