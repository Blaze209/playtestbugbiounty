package com.dylanvann.fastimage;

import X3.f;
import X3.h;
import X3.m;
import Z3.j;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.k;
import com.bumptech.glide.l;
import com.bumptech.glide.request.g;
import java.io.File;
import java.net.URL;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class GlideRequest<TranscodeType> extends k<TranscodeType> implements Cloneable {
    GlideRequest(Class<TranscodeType> cls, k<?> kVar) {
        super(cls, kVar);
    }

    @Override // com.bumptech.glide.k, com.bumptech.glide.request.a
    public /* bridge */ /* synthetic */ k apply(com.bumptech.glide.request.a aVar) {
        return apply((com.bumptech.glide.request.a<?>) aVar);
    }

    @Override // com.bumptech.glide.request.a
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a decode(Class cls) {
        return decode((Class<?>) cls);
    }

    @Override // com.bumptech.glide.request.a
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a optionalTransform(m mVar) {
        return optionalTransform((m<Bitmap>) mVar);
    }

    @Override // com.bumptech.glide.request.a
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a set(h hVar, Object obj) {
        return set((h<Object>) hVar, obj);
    }

    @Override // com.bumptech.glide.request.a
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a transform(m mVar) {
        return transform((m<Bitmap>) mVar);
    }

    @Override // com.bumptech.glide.request.a
    @Deprecated
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a transforms(m[] mVarArr) {
        return transforms((m<Bitmap>[]) mVarArr);
    }

    GlideRequest(com.bumptech.glide.c cVar, l lVar, Class<TranscodeType> cls, Context context) {
        super(cVar, lVar, cls, context);
    }

    @Override // com.bumptech.glide.k
    public GlideRequest<TranscodeType> addListener(g<TranscodeType> gVar) {
        return (GlideRequest) super.addListener((g) gVar);
    }

    @Override // com.bumptech.glide.k, com.bumptech.glide.request.a
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a apply(com.bumptech.glide.request.a aVar) {
        return apply((com.bumptech.glide.request.a<?>) aVar);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> autoClone() {
        return (GlideRequest) super.autoClone();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> centerCrop() {
        return (GlideRequest) super.centerCrop();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> centerInside() {
        return (GlideRequest) super.centerInside();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> circleCrop() {
        return (GlideRequest) super.circleCrop();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> decode(Class<?> cls) {
        return (GlideRequest) super.decode(cls);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> disallowHardwareConfig() {
        return (GlideRequest) super.disallowHardwareConfig();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> diskCacheStrategy(j jVar) {
        return (GlideRequest) super.diskCacheStrategy(jVar);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> dontAnimate() {
        return (GlideRequest) super.dontAnimate();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> dontTransform() {
        return (GlideRequest) super.dontTransform();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> downsample(p104g4.m mVar) {
        return (GlideRequest) super.downsample(mVar);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> encodeFormat(Bitmap.CompressFormat compressFormat) {
        return (GlideRequest) super.encodeFormat(compressFormat);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> encodeQuality(int i10) {
        return (GlideRequest) super.encodeQuality(i10);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> fitCenter() {
        return (GlideRequest) super.fitCenter();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> format(X3.b bVar) {
        return (GlideRequest) super.format(bVar);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> frame(long j10) {
        return (GlideRequest) super.frame(j10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.k
    public GlideRequest<File> getDownloadOnlyRequest() {
        return new GlideRequest(File.class, this).apply((com.bumptech.glide.request.a<?>) k.DOWNLOAD_ONLY_OPTIONS);
    }

    @Override // com.bumptech.glide.k
    public GlideRequest<TranscodeType> listener(g<TranscodeType> gVar) {
        return (GlideRequest) super.listener((g) gVar);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> lock() {
        return (GlideRequest) super.lock();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> onlyRetrieveFromCache(boolean z10) {
        return (GlideRequest) super.onlyRetrieveFromCache(z10);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> optionalCenterCrop() {
        return (GlideRequest) super.optionalCenterCrop();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> optionalCenterInside() {
        return (GlideRequest) super.optionalCenterInside();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> optionalCircleCrop() {
        return (GlideRequest) super.optionalCircleCrop();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> optionalFitCenter() {
        return (GlideRequest) super.optionalFitCenter();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> priority(com.bumptech.glide.h hVar) {
        return (GlideRequest) super.priority(hVar);
    }

    @Override // com.bumptech.glide.request.a
    public <Y> GlideRequest<TranscodeType> set(h<Y> hVar, Y y10) {
        return (GlideRequest) super.set((h) hVar, (Object) y10);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> signature(f fVar) {
        return (GlideRequest) super.signature(fVar);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> sizeMultiplier(float f10) {
        return (GlideRequest) super.sizeMultiplier(f10);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> skipMemoryCache(boolean z10) {
        return (GlideRequest) super.skipMemoryCache(z10);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> theme(Resources.Theme theme) {
        return (GlideRequest) super.theme(theme);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> timeout(int i10) {
        return (GlideRequest) super.timeout(i10);
    }

    @Override // com.bumptech.glide.request.a
    @Deprecated
    public GlideRequest<TranscodeType> transforms(m<Bitmap>... mVarArr) {
        return (GlideRequest) super.transforms(mVarArr);
    }

    @Override // com.bumptech.glide.k
    public GlideRequest<TranscodeType> transition(com.bumptech.glide.m<?, ? super TranscodeType> mVar) {
        return (GlideRequest) super.transition((com.bumptech.glide.m) mVar);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> useAnimationPool(boolean z10) {
        return (GlideRequest) super.useAnimationPool(z10);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> useUnlimitedSourceGeneratorsPool(boolean z10) {
        return (GlideRequest) super.useUnlimitedSourceGeneratorsPool(z10);
    }

    @Override // com.bumptech.glide.k, com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> apply(com.bumptech.glide.request.a<?> aVar) {
        return (GlideRequest) super.apply(aVar);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> fallback(Drawable drawable) {
        return (GlideRequest) super.fallback(drawable);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> optionalTransform(m<Bitmap> mVar) {
        return (GlideRequest) super.optionalTransform(mVar);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> override(int i10, int i11) {
        return (GlideRequest) super.override(i10, i11);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> placeholder(Drawable drawable) {
        return (GlideRequest) super.placeholder(drawable);
    }

    @Override // com.bumptech.glide.request.a
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a transform(m[] mVarArr) {
        return transform((m<Bitmap>[]) mVarArr);
    }

    @Override // com.bumptech.glide.k, com.bumptech.glide.request.a
    /* JADX INFO: renamed from: clone */
    public GlideRequest<TranscodeType> mo28clone() {
        return (GlideRequest) super.mo28clone();
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> fallback(int i10) {
        return (GlideRequest) super.fallback(i10);
    }

    @Override // com.bumptech.glide.request.a
    public <Y> GlideRequest<TranscodeType> optionalTransform(Class<Y> cls, m<Y> mVar) {
        return (GlideRequest) super.optionalTransform((Class) cls, (m) mVar);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> override(int i10) {
        return (GlideRequest) super.override(i10);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> placeholder(int i10) {
        return (GlideRequest) super.placeholder(i10);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> transform(m<Bitmap> mVar) {
        return (GlideRequest) super.transform(mVar);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> error(Drawable drawable) {
        return (GlideRequest) super.error(drawable);
    }

    @Override // com.bumptech.glide.k
    public GlideRequest<TranscodeType> thumbnail(k<TranscodeType> kVar) {
        return (GlideRequest) super.thumbnail((k) kVar);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> transform(m<Bitmap>... mVarArr) {
        return (GlideRequest) super.transform(mVarArr);
    }

    @Override // com.bumptech.glide.request.a
    public GlideRequest<TranscodeType> error(int i10) {
        return (GlideRequest) super.error(i10);
    }

    @Override // com.bumptech.glide.k
    @SafeVarargs
    public final GlideRequest<TranscodeType> thumbnail(k<TranscodeType>... kVarArr) {
        return (GlideRequest) super.thumbnail((k[]) kVarArr);
    }

    @Override // com.bumptech.glide.request.a
    public <Y> GlideRequest<TranscodeType> transform(Class<Y> cls, m<Y> mVar) {
        return (GlideRequest) super.transform((Class) cls, (m) mVar);
    }

    @Override // com.bumptech.glide.k
    public GlideRequest<TranscodeType> error(k<TranscodeType> kVar) {
        return (GlideRequest) super.error((k) kVar);
    }

    @Override // com.bumptech.glide.k
    public GlideRequest<TranscodeType> thumbnail(List<k<TranscodeType>> list) {
        return (GlideRequest) super.thumbnail((List) list);
    }

    @Override // com.bumptech.glide.k
    public GlideRequest<TranscodeType> error(Object obj) {
        return (GlideRequest) super.error(obj);
    }

    @Override // com.bumptech.glide.k
    public GlideRequest<TranscodeType> thumbnail(float f10) {
        return (GlideRequest) super.thumbnail(f10);
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: load */
    public GlideRequest<TranscodeType> mo34load(Object obj) {
        return (GlideRequest) super.mo34load(obj);
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: load */
    public GlideRequest<TranscodeType> mo29load(Bitmap bitmap) {
        return (GlideRequest) super.mo29load(bitmap);
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: load */
    public GlideRequest<TranscodeType> mo30load(Drawable drawable) {
        return (GlideRequest) super.mo30load(drawable);
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: load */
    public GlideRequest<TranscodeType> mo35load(String str) {
        return (GlideRequest) super.mo35load(str);
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: load */
    public GlideRequest<TranscodeType> mo31load(Uri uri) {
        return (GlideRequest) super.mo31load(uri);
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: load */
    public GlideRequest<TranscodeType> mo32load(File file) {
        return (GlideRequest) super.mo32load(file);
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: load */
    public GlideRequest<TranscodeType> mo33load(Integer num) {
        return (GlideRequest) super.mo33load(num);
    }

    @Override // com.bumptech.glide.k
    @Deprecated
    /* JADX INFO: renamed from: load */
    public GlideRequest<TranscodeType> mo36load(URL url) {
        return (GlideRequest) super.mo36load(url);
    }

    @Override // com.bumptech.glide.k
    /* JADX INFO: renamed from: load */
    public GlideRequest<TranscodeType> mo37load(byte[] bArr) {
        return (GlideRequest) super.mo37load(bArr);
    }
}
