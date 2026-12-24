package com.dylanvann.fastimage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.l;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.h;
import java.io.File;
import java.net.URL;
import p194m4.q;

/* JADX INFO: loaded from: classes.dex */
public class GlideRequests extends l {
    public GlideRequests(com.bumptech.glide.c cVar, p194m4.l lVar, q qVar, Context context) {
        super(cVar, lVar, qVar, context);
    }

    @Override // com.bumptech.glide.l
    public /* bridge */ /* synthetic */ l addDefaultRequestListener(g gVar) {
        return addDefaultRequestListener((g<Object>) gVar);
    }

    @Override // com.bumptech.glide.l
    protected void setRequestOptions(h hVar) {
        if (hVar instanceof GlideOptions) {
            super.setRequestOptions(hVar);
        } else {
            super.setRequestOptions(new GlideOptions().apply((com.bumptech.glide.request.a<?>) hVar));
        }
    }

    @Override // com.bumptech.glide.l
    public GlideRequests addDefaultRequestListener(g<Object> gVar) {
        return (GlideRequests) super.addDefaultRequestListener(gVar);
    }

    @Override // com.bumptech.glide.l
    public synchronized GlideRequests applyDefaultRequestOptions(h hVar) {
        return (GlideRequests) super.applyDefaultRequestOptions(hVar);
    }

    @Override // com.bumptech.glide.l
    public <ResourceType> GlideRequest<ResourceType> as(Class<ResourceType> cls) {
        return new GlideRequest<>(this.glide, this, cls, this.context);
    }

    @Override // com.bumptech.glide.l
    public GlideRequest<Bitmap> asBitmap() {
        return (GlideRequest) super.asBitmap();
    }

    @Override // com.bumptech.glide.l
    public GlideRequest<Drawable> asDrawable() {
        return (GlideRequest) super.asDrawable();
    }

    @Override // com.bumptech.glide.l
    public GlideRequest<File> asFile() {
        return (GlideRequest) super.asFile();
    }

    @Override // com.bumptech.glide.l
    public GlideRequest<p164k4.c> asGif() {
        return (GlideRequest) super.asGif();
    }

    @Override // com.bumptech.glide.l
    public GlideRequest<File> download(Object obj) {
        return (GlideRequest) super.download(obj);
    }

    @Override // com.bumptech.glide.l
    public GlideRequest<File> downloadOnly() {
        return (GlideRequest) super.downloadOnly();
    }

    @Override // com.bumptech.glide.l
    public synchronized GlideRequests setDefaultRequestOptions(h hVar) {
        return (GlideRequests) super.setDefaultRequestOptions(hVar);
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo38load(Bitmap bitmap) {
        return (GlideRequest) super.mo38load(bitmap);
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo39load(Drawable drawable) {
        return (GlideRequest) super.mo39load(drawable);
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo44load(String str) {
        return (GlideRequest) super.mo44load(str);
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo40load(Uri uri) {
        return (GlideRequest) super.mo40load(uri);
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo41load(File file) {
        return (GlideRequest) super.mo41load(file);
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo42load(Integer num) {
        return (GlideRequest) super.mo42load(num);
    }

    @Override // com.bumptech.glide.l
    @Deprecated
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo45load(URL url) {
        return (GlideRequest) super.mo45load(url);
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo46load(byte[] bArr) {
        return (GlideRequest) super.mo46load(bArr);
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: load */
    public GlideRequest<Drawable> mo43load(Object obj) {
        return (GlideRequest) super.mo43load(obj);
    }
}
