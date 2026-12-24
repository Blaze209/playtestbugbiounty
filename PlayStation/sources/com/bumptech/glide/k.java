package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import app.notifee.core.event.BlockStateEvent;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: RequestBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class k<TranscodeType> extends com.bumptech.glide.request.a<k<TranscodeType>> implements Cloneable {
    protected static final com.bumptech.glide.request.h DOWNLOAD_ONLY_OPTIONS = new com.bumptech.glide.request.h().diskCacheStrategy(Z3.j.f12591c).priority(h.LOW).skipMemoryCache(true);
    private final Context context;
    private k<TranscodeType> errorBuilder;
    private final c glide;
    private final e glideContext;
    private boolean isDefaultTransitionOptionsSet;
    private boolean isModelSet;
    private boolean isThumbnailBuilt;
    private Object model;
    private List<com.bumptech.glide.request.g<TranscodeType>> requestListeners;
    private final l requestManager;
    private Float thumbSizeMultiplier;
    private k<TranscodeType> thumbnailBuilder;
    private final Class<TranscodeType> transcodeClass;
    private m<?, ? super TranscodeType> transitionOptions;

    /* JADX INFO: compiled from: RequestBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f23313b;

        static {
            int[] iArr = new int[h.values().length];
            f23313b = iArr;
            try {
                iArr[h.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23313b[h.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23313b[h.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23313b[h.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f23312a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23312a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23312a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23312a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23312a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23312a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f23312a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f23312a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    protected k(c cVar, l lVar, Class<TranscodeType> cls, Context context) {
        this.isDefaultTransitionOptionsSet = true;
        this.glide = cVar;
        this.requestManager = lVar;
        this.transcodeClass = cls;
        this.context = context;
        this.transitionOptions = lVar.getDefaultTransitionOptions(cls);
        this.glideContext = cVar.k();
        initRequestListeners(lVar.getDefaultRequestListeners());
        apply((com.bumptech.glide.request.a<?>) lVar.getDefaultRequestOptions());
    }

    private com.bumptech.glide.request.d buildRequest(p239p4.j<TranscodeType> jVar, com.bumptech.glide.request.g<TranscodeType> gVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        return buildRequestRecursive(new Object(), jVar, gVar, null, this.transitionOptions, aVar.getPriority(), aVar.getOverrideWidth(), aVar.getOverrideHeight(), aVar, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.bumptech.glide.request.d buildRequestRecursive(Object obj, p239p4.j<TranscodeType> jVar, com.bumptech.glide.request.g<TranscodeType> gVar, com.bumptech.glide.request.e eVar, m<?, ? super TranscodeType> mVar, h hVar, int i10, int i11, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        com.bumptech.glide.request.e eVar2;
        com.bumptech.glide.request.e bVar;
        if (this.errorBuilder != null) {
            bVar = new com.bumptech.glide.request.b(obj, eVar);
            eVar2 = bVar;
        } else {
            eVar2 = null;
            bVar = eVar;
        }
        com.bumptech.glide.request.d dVarBuildThumbnailRequestRecursive = buildThumbnailRequestRecursive(obj, jVar, gVar, bVar, mVar, hVar, i10, i11, aVar, executor);
        if (eVar2 == null) {
            return dVarBuildThumbnailRequestRecursive;
        }
        int overrideWidth = this.errorBuilder.getOverrideWidth();
        int overrideHeight = this.errorBuilder.getOverrideHeight();
        if (p284s4.k.t(i10, i11) && !this.errorBuilder.isValidOverride()) {
            overrideWidth = aVar.getOverrideWidth();
            overrideHeight = aVar.getOverrideHeight();
        }
        k<TranscodeType> kVar = this.errorBuilder;
        com.bumptech.glide.request.b bVar2 = eVar2;
        bVar2.q(dVarBuildThumbnailRequestRecursive, kVar.buildRequestRecursive(obj, jVar, gVar, bVar2, kVar.transitionOptions, kVar.getPriority(), overrideWidth, overrideHeight, this.errorBuilder, executor));
        return bVar2;
    }

    private com.bumptech.glide.request.d buildThumbnailRequestRecursive(Object obj, p239p4.j<TranscodeType> jVar, com.bumptech.glide.request.g<TranscodeType> gVar, com.bumptech.glide.request.e eVar, m<?, ? super TranscodeType> mVar, h hVar, int i10, int i11, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        k<TranscodeType> kVar = this.thumbnailBuilder;
        if (kVar == null) {
            if (this.thumbSizeMultiplier == null) {
                return obtainRequest(obj, jVar, gVar, aVar, eVar, mVar, hVar, i10, i11, executor);
            }
            com.bumptech.glide.request.k kVar2 = new com.bumptech.glide.request.k(obj, eVar);
            kVar2.p(obtainRequest(obj, jVar, gVar, aVar, kVar2, mVar, hVar, i10, i11, executor), obtainRequest(obj, jVar, gVar, aVar.mo28clone().sizeMultiplier(this.thumbSizeMultiplier.floatValue()), kVar2, mVar, getThumbnailPriority(hVar), i10, i11, executor));
            return kVar2;
        }
        if (this.isThumbnailBuilt) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        m<?, ? super TranscodeType> mVar2 = kVar.isDefaultTransitionOptionsSet ? mVar : kVar.transitionOptions;
        h priority = kVar.isPrioritySet() ? this.thumbnailBuilder.getPriority() : getThumbnailPriority(hVar);
        int overrideWidth = this.thumbnailBuilder.getOverrideWidth();
        int overrideHeight = this.thumbnailBuilder.getOverrideHeight();
        if (p284s4.k.t(i10, i11) && !this.thumbnailBuilder.isValidOverride()) {
            overrideWidth = aVar.getOverrideWidth();
            overrideHeight = aVar.getOverrideHeight();
        }
        com.bumptech.glide.request.k kVar3 = new com.bumptech.glide.request.k(obj, eVar);
        com.bumptech.glide.request.d dVarObtainRequest = obtainRequest(obj, jVar, gVar, aVar, kVar3, mVar, hVar, i10, i11, executor);
        this.isThumbnailBuilt = true;
        k<TranscodeType> kVar4 = this.thumbnailBuilder;
        com.bumptech.glide.request.d dVarBuildRequestRecursive = kVar4.buildRequestRecursive(obj, jVar, gVar, kVar3, mVar2, priority, overrideWidth, overrideHeight, kVar4, executor);
        this.isThumbnailBuilt = false;
        kVar3.p(dVarObtainRequest, dVarBuildRequestRecursive);
        return kVar3;
    }

    private k<TranscodeType> cloneWithNullErrorAndThumbnail() {
        return mo28clone().error((k) null).thumbnail((k) null);
    }

    private h getThumbnailPriority(h hVar) {
        int i10 = a.f23313b[hVar.ordinal()];
        if (i10 == 1) {
            return h.NORMAL;
        }
        if (i10 == 2) {
            return h.HIGH;
        }
        if (i10 == 3 || i10 == 4) {
            return h.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + getPriority());
    }

    @SuppressLint({"CheckResult"})
    private void initRequestListeners(List<com.bumptech.glide.request.g<Object>> list) {
        Iterator<com.bumptech.glide.request.g<Object>> it = list.iterator();
        while (it.hasNext()) {
            addListener((com.bumptech.glide.request.g) it.next());
        }
    }

    private boolean isSkipMemoryCacheWithCompletePreviousRequest(com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.d dVar) {
        return !aVar.isMemoryCacheable() && dVar.k();
    }

    private k<TranscodeType> loadGeneric(Object obj) {
        if (isAutoCloneEnabled()) {
            return mo28clone().loadGeneric(obj);
        }
        this.model = obj;
        this.isModelSet = true;
        return selfOrThrowIfLocked();
    }

    private com.bumptech.glide.request.d obtainRequest(Object obj, p239p4.j<TranscodeType> jVar, com.bumptech.glide.request.g<TranscodeType> gVar, com.bumptech.glide.request.a<?> aVar, com.bumptech.glide.request.e eVar, m<?, ? super TranscodeType> mVar, h hVar, int i10, int i11, Executor executor) {
        Context context = this.context;
        e eVar2 = this.glideContext;
        return com.bumptech.glide.request.j.y(context, eVar2, obj, this.model, this.transcodeClass, aVar, i10, i11, hVar, jVar, gVar, this.requestListeners, eVar, eVar2.f(), mVar.d(), executor);
    }

    public k<TranscodeType> addListener(com.bumptech.glide.request.g<TranscodeType> gVar) {
        if (isAutoCloneEnabled()) {
            return mo28clone().addListener(gVar);
        }
        if (gVar != null) {
            if (this.requestListeners == null) {
                this.requestListeners = new ArrayList();
            }
            this.requestListeners.add(gVar);
        }
        return selfOrThrowIfLocked();
    }

    @Override // com.bumptech.glide.request.a
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a apply(com.bumptech.glide.request.a aVar) {
        return apply((com.bumptech.glide.request.a<?>) aVar);
    }

    @Deprecated
    public <Y extends p239p4.j<File>> Y downloadOnly(Y y10) {
        return (Y) getDownloadOnlyRequest().into(y10);
    }

    public k<TranscodeType> error(k<TranscodeType> kVar) {
        if (isAutoCloneEnabled()) {
            return mo28clone().error((k) kVar);
        }
        this.errorBuilder = kVar;
        return selfOrThrowIfLocked();
    }

    protected k<File> getDownloadOnlyRequest() {
        return new k(File.class, this).apply((com.bumptech.glide.request.a<?>) DOWNLOAD_ONLY_OPTIONS);
    }

    public <Y extends p239p4.j<TranscodeType>> Y into(Y y10) {
        return (Y) into(y10, null, p284s4.e.b());
    }

    public k<TranscodeType> listener(com.bumptech.glide.request.g<TranscodeType> gVar) {
        if (isAutoCloneEnabled()) {
            return mo28clone().listener(gVar);
        }
        this.requestListeners = null;
        return addListener(gVar);
    }

    public p239p4.j<TranscodeType> preload(int i10, int i11) {
        return into(p239p4.h.d(this.requestManager, i10, i11));
    }

    public com.bumptech.glide.request.c<TranscodeType> submit() {
        return submit(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public k<TranscodeType> thumbnail(k<TranscodeType> kVar) {
        if (isAutoCloneEnabled()) {
            return mo28clone().thumbnail(kVar);
        }
        this.thumbnailBuilder = kVar;
        return selfOrThrowIfLocked();
    }

    public k<TranscodeType> transition(m<?, ? super TranscodeType> mVar) {
        if (isAutoCloneEnabled()) {
            return mo28clone().transition(mVar);
        }
        this.transitionOptions = (m) p284s4.j.d(mVar);
        this.isDefaultTransitionOptionsSet = false;
        return selfOrThrowIfLocked();
    }

    @Override // com.bumptech.glide.request.a
    public k<TranscodeType> apply(com.bumptech.glide.request.a<?> aVar) {
        p284s4.j.d(aVar);
        return (k) super.apply(aVar);
    }

    @Deprecated
    public com.bumptech.glide.request.c<File> downloadOnly(int i10, int i11) {
        return getDownloadOnlyRequest().submit(i10, i11);
    }

    <Y extends p239p4.j<TranscodeType>> Y into(Y y10, com.bumptech.glide.request.g<TranscodeType> gVar, Executor executor) {
        return (Y) into(y10, gVar, this, executor);
    }

    public com.bumptech.glide.request.c<TranscodeType> submit(int i10, int i11) {
        com.bumptech.glide.request.f fVar = new com.bumptech.glide.request.f(i10, i11);
        return (com.bumptech.glide.request.c) into(fVar, fVar, p284s4.e.a());
    }

    private <Y extends p239p4.j<TranscodeType>> Y into(Y y10, com.bumptech.glide.request.g<TranscodeType> gVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        p284s4.j.d(y10);
        if (this.isModelSet) {
            com.bumptech.glide.request.d dVarBuildRequest = buildRequest(y10, gVar, aVar, executor);
            com.bumptech.glide.request.d dVarB = y10.b();
            if (dVarBuildRequest.e(dVarB) && !isSkipMemoryCacheWithCompletePreviousRequest(aVar, dVarB)) {
                if (!((com.bumptech.glide.request.d) p284s4.j.d(dVarB)).isRunning()) {
                    dVarB.i();
                }
                return y10;
            }
            this.requestManager.clear((p239p4.j<?>) y10);
            y10.e(dVarBuildRequest);
            this.requestManager.track(y10, dVarBuildRequest);
            return y10;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    @Override // com.bumptech.glide.request.a
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public k<TranscodeType> mo28clone() {
        k<TranscodeType> kVar = (k) super.mo28clone();
        kVar.transitionOptions = kVar.transitionOptions.clone();
        if (kVar.requestListeners != null) {
            kVar.requestListeners = new ArrayList(kVar.requestListeners);
        }
        k<TranscodeType> kVar2 = kVar.thumbnailBuilder;
        if (kVar2 != null) {
            kVar.thumbnailBuilder = kVar2.mo28clone();
        }
        k<TranscodeType> kVar3 = kVar.errorBuilder;
        if (kVar3 != null) {
            kVar.errorBuilder = kVar3.mo28clone();
        }
        return kVar;
    }

    public p239p4.j<TranscodeType> preload() {
        return preload(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public k<TranscodeType> error(Object obj) {
        if (obj == null) {
            return error((k) null);
        }
        return error((k) cloneWithNullErrorAndThumbnail().mo34load(obj));
    }

    public k<TranscodeType> thumbnail(k<TranscodeType>... kVarArr) {
        if (kVarArr != null && kVarArr.length != 0) {
            return thumbnail(Arrays.asList(kVarArr));
        }
        return thumbnail((k) null);
    }

    public k<TranscodeType> thumbnail(List<k<TranscodeType>> list) {
        k<TranscodeType> kVarThumbnail = null;
        if (list != null && !list.isEmpty()) {
            for (int size = list.size() - 1; size >= 0; size--) {
                k<TranscodeType> kVar = list.get(size);
                if (kVar != null) {
                    kVarThumbnail = kVarThumbnail == null ? kVar : kVar.thumbnail(kVarThumbnail);
                }
            }
            return thumbnail(kVarThumbnail);
        }
        return thumbnail((k) null);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<TranscodeType> mo34load(Object obj) {
        return loadGeneric(obj);
    }

    @SuppressLint({"CheckResult"})
    protected k(Class<TranscodeType> cls, k<?> kVar) {
        this(kVar.glide, kVar.requestManager, cls, kVar.context);
        this.model = kVar.model;
        this.isModelSet = kVar.isModelSet;
        apply((com.bumptech.glide.request.a<?>) kVar);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<TranscodeType> mo29load(Bitmap bitmap) {
        return loadGeneric(bitmap).apply((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.h.diskCacheStrategyOf(Z3.j.f12590b));
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<TranscodeType> mo30load(Drawable drawable) {
        return loadGeneric(drawable).apply((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.h.diskCacheStrategyOf(Z3.j.f12590b));
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<TranscodeType> mo35load(String str) {
        return loadGeneric(str);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<TranscodeType> mo31load(Uri uri) {
        return loadGeneric(uri);
    }

    public k<TranscodeType> thumbnail(float f10) {
        if (isAutoCloneEnabled()) {
            return mo28clone().thumbnail(f10);
        }
        if (f10 >= 0.0f && f10 <= 1.0f) {
            this.thumbSizeMultiplier = Float.valueOf(f10);
            return selfOrThrowIfLocked();
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    public p239p4.k<ImageView, TranscodeType> into(ImageView imageView) {
        com.bumptech.glide.request.a aVarOptionalCenterCrop;
        p284s4.k.b();
        p284s4.j.d(imageView);
        if (!isTransformationSet() && isTransformationAllowed() && imageView.getScaleType() != null) {
            switch (a.f23312a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarOptionalCenterCrop = mo28clone().optionalCenterCrop();
                    break;
                case 2:
                    aVarOptionalCenterCrop = mo28clone().optionalCenterInside();
                    break;
                case 3:
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    aVarOptionalCenterCrop = mo28clone().optionalFitCenter();
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    aVarOptionalCenterCrop = mo28clone().optionalCenterInside();
                    break;
                default:
                    aVarOptionalCenterCrop = this;
                    break;
            }
        } else {
            aVarOptionalCenterCrop = this;
        }
        return (p239p4.k) into(this.glideContext.a(imageView, this.transcodeClass), null, aVarOptionalCenterCrop, p284s4.e.b());
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<TranscodeType> mo32load(File file) {
        return loadGeneric(file);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<TranscodeType> mo33load(Integer num) {
        return loadGeneric(num).apply((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.h.signatureOf(p269r4.a.c(this.context)));
    }

    @Override // 
    @Deprecated
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<TranscodeType> mo36load(URL url) {
        return loadGeneric(url);
    }

    @Override // 
    /* JADX INFO: renamed from: load, reason: merged with bridge method [inline-methods] */
    public k<TranscodeType> mo37load(byte[] bArr) {
        k<TranscodeType> kVarLoadGeneric = loadGeneric(bArr);
        if (!kVarLoadGeneric.isDiskCacheStrategySet()) {
            kVarLoadGeneric = kVarLoadGeneric.apply((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.h.diskCacheStrategyOf(Z3.j.f12590b));
        }
        return !kVarLoadGeneric.isSkipMemoryCacheSet() ? kVarLoadGeneric.apply((com.bumptech.glide.request.a<?>) com.bumptech.glide.request.h.skipMemoryCacheOf(true)) : kVarLoadGeneric;
    }

    @Deprecated
    public com.bumptech.glide.request.c<TranscodeType> into(int i10, int i11) {
        return submit(i10, i11);
    }
}
