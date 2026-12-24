package com.bumptech.glide.request;

import X3.m;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.a;
import java.util.Map;
import p104g4.C2336c;
import p104g4.D;
import p104g4.n;
import p104g4.p;
import p104g4.r;

/* JADX INFO: compiled from: BaseRequestOptions.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    private static final int DISK_CACHE_STRATEGY = 4;
    private static final int ERROR_ID = 32;
    private static final int ERROR_PLACEHOLDER = 16;
    private static final int FALLBACK = 8192;
    private static final int FALLBACK_ID = 16384;
    private static final int IS_CACHEABLE = 256;
    private static final int ONLY_RETRIEVE_FROM_CACHE = 524288;
    private static final int OVERRIDE = 512;
    private static final int PLACEHOLDER = 64;
    private static final int PLACEHOLDER_ID = 128;
    private static final int PRIORITY = 8;
    private static final int RESOURCE_CLASS = 4096;
    private static final int SIGNATURE = 1024;
    private static final int SIZE_MULTIPLIER = 2;
    private static final int THEME = 32768;
    private static final int TRANSFORMATION = 2048;
    private static final int TRANSFORMATION_ALLOWED = 65536;
    private static final int TRANSFORMATION_REQUIRED = 131072;
    private static final int UNSET = -1;
    private static final int USE_ANIMATION_POOL = 1048576;
    private static final int USE_UNLIMITED_SOURCE_GENERATORS_POOL = 262144;
    private int errorId;
    private Drawable errorPlaceholder;
    private Drawable fallbackDrawable;
    private int fallbackId;
    private int fields;
    private boolean isAutoCloneEnabled;
    private boolean isLocked;
    private boolean isTransformationRequired;
    private boolean onlyRetrieveFromCache;
    private Drawable placeholderDrawable;
    private int placeholderId;
    private Resources.Theme theme;
    private boolean useAnimationPool;
    private boolean useUnlimitedSourceGeneratorsPool;
    private float sizeMultiplier = 1.0f;
    private Z3.j diskCacheStrategy = Z3.j.f12593e;
    private com.bumptech.glide.h priority = com.bumptech.glide.h.NORMAL;
    private boolean isCacheable = true;
    private int overrideHeight = -1;
    private int overrideWidth = -1;
    private X3.f signature = p269r4.c.c();
    private boolean isTransformationAllowed = true;
    private X3.i options = new X3.i();
    private Map<Class<?>, m<?>> transformations = new p284s4.b();
    private Class<?> resourceClass = Object.class;
    private boolean isScaleOnlyOrNoTransform = true;

    private static boolean isSet(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    private T optionalScaleOnlyTransform(p104g4.m mVar, m<Bitmap> mVar2) {
        return (T) scaleOnlyTransform(mVar, mVar2, false);
    }

    private T scaleOnlyTransform(p104g4.m mVar, m<Bitmap> mVar2) {
        return (T) scaleOnlyTransform(mVar, mVar2, true);
    }

    public T apply(a<?> aVar) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().apply(aVar);
        }
        if (isSet(aVar.fields, 2)) {
            this.sizeMultiplier = aVar.sizeMultiplier;
        }
        if (isSet(aVar.fields, USE_UNLIMITED_SOURCE_GENERATORS_POOL)) {
            this.useUnlimitedSourceGeneratorsPool = aVar.useUnlimitedSourceGeneratorsPool;
        }
        if (isSet(aVar.fields, USE_ANIMATION_POOL)) {
            this.useAnimationPool = aVar.useAnimationPool;
        }
        if (isSet(aVar.fields, 4)) {
            this.diskCacheStrategy = aVar.diskCacheStrategy;
        }
        if (isSet(aVar.fields, 8)) {
            this.priority = aVar.priority;
        }
        if (isSet(aVar.fields, ERROR_PLACEHOLDER)) {
            this.errorPlaceholder = aVar.errorPlaceholder;
            this.errorId = 0;
            this.fields &= -33;
        }
        if (isSet(aVar.fields, 32)) {
            this.errorId = aVar.errorId;
            this.errorPlaceholder = null;
            this.fields &= -17;
        }
        if (isSet(aVar.fields, PLACEHOLDER)) {
            this.placeholderDrawable = aVar.placeholderDrawable;
            this.placeholderId = 0;
            this.fields &= -129;
        }
        if (isSet(aVar.fields, PLACEHOLDER_ID)) {
            this.placeholderId = aVar.placeholderId;
            this.placeholderDrawable = null;
            this.fields &= -65;
        }
        if (isSet(aVar.fields, IS_CACHEABLE)) {
            this.isCacheable = aVar.isCacheable;
        }
        if (isSet(aVar.fields, OVERRIDE)) {
            this.overrideWidth = aVar.overrideWidth;
            this.overrideHeight = aVar.overrideHeight;
        }
        if (isSet(aVar.fields, SIGNATURE)) {
            this.signature = aVar.signature;
        }
        if (isSet(aVar.fields, RESOURCE_CLASS)) {
            this.resourceClass = aVar.resourceClass;
        }
        if (isSet(aVar.fields, FALLBACK)) {
            this.fallbackDrawable = aVar.fallbackDrawable;
            this.fallbackId = 0;
            this.fields &= -16385;
        }
        if (isSet(aVar.fields, FALLBACK_ID)) {
            this.fallbackId = aVar.fallbackId;
            this.fallbackDrawable = null;
            this.fields &= -8193;
        }
        if (isSet(aVar.fields, THEME)) {
            this.theme = aVar.theme;
        }
        if (isSet(aVar.fields, TRANSFORMATION_ALLOWED)) {
            this.isTransformationAllowed = aVar.isTransformationAllowed;
        }
        if (isSet(aVar.fields, TRANSFORMATION_REQUIRED)) {
            this.isTransformationRequired = aVar.isTransformationRequired;
        }
        if (isSet(aVar.fields, TRANSFORMATION)) {
            this.transformations.putAll(aVar.transformations);
            this.isScaleOnlyOrNoTransform = aVar.isScaleOnlyOrNoTransform;
        }
        if (isSet(aVar.fields, ONLY_RETRIEVE_FROM_CACHE)) {
            this.onlyRetrieveFromCache = aVar.onlyRetrieveFromCache;
        }
        if (!this.isTransformationAllowed) {
            this.transformations.clear();
            int i10 = this.fields;
            this.isTransformationRequired = false;
            this.fields = i10 & (-133121);
            this.isScaleOnlyOrNoTransform = true;
        }
        this.fields |= aVar.fields;
        this.options.d(aVar.options);
        return (T) selfOrThrowIfLocked();
    }

    public T autoClone() {
        if (this.isLocked && !this.isAutoCloneEnabled) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.isAutoCloneEnabled = true;
        return (T) lock();
    }

    public T centerCrop() {
        return (T) transform(p104g4.m.f33842e, new p104g4.i());
    }

    public T centerInside() {
        return (T) scaleOnlyTransform(p104g4.m.f33841d, new p104g4.j());
    }

    public T circleCrop() {
        return (T) transform(p104g4.m.f33841d, new p104g4.k());
    }

    public T decode(Class<?> cls) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().decode(cls);
        }
        this.resourceClass = (Class) p284s4.j.d(cls);
        this.fields |= RESOURCE_CLASS;
        return (T) selfOrThrowIfLocked();
    }

    public T disallowHardwareConfig() {
        return (T) set(n.f33854j, Boolean.FALSE);
    }

    public T diskCacheStrategy(Z3.j jVar) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().diskCacheStrategy(jVar);
        }
        this.diskCacheStrategy = (Z3.j) p284s4.j.d(jVar);
        this.fields |= 4;
        return (T) selfOrThrowIfLocked();
    }

    public T dontAnimate() {
        return (T) set(p164k4.i.f38095b, Boolean.TRUE);
    }

    public T dontTransform() {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().dontTransform();
        }
        this.transformations.clear();
        int i10 = this.fields;
        this.isTransformationRequired = false;
        this.isTransformationAllowed = false;
        this.fields = (i10 & (-133121)) | TRANSFORMATION_ALLOWED;
        this.isScaleOnlyOrNoTransform = true;
        return (T) selfOrThrowIfLocked();
    }

    public T downsample(p104g4.m mVar) {
        return (T) set(p104g4.m.f33845h, p284s4.j.d(mVar));
    }

    public T encodeFormat(Bitmap.CompressFormat compressFormat) {
        return (T) set(C2336c.f33823c, p284s4.j.d(compressFormat));
    }

    public T encodeQuality(int i10) {
        return (T) set(C2336c.f33822b, Integer.valueOf(i10));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(aVar.sizeMultiplier, this.sizeMultiplier) == 0 && this.errorId == aVar.errorId && p284s4.k.d(this.errorPlaceholder, aVar.errorPlaceholder) && this.placeholderId == aVar.placeholderId && p284s4.k.d(this.placeholderDrawable, aVar.placeholderDrawable) && this.fallbackId == aVar.fallbackId && p284s4.k.d(this.fallbackDrawable, aVar.fallbackDrawable) && this.isCacheable == aVar.isCacheable && this.overrideHeight == aVar.overrideHeight && this.overrideWidth == aVar.overrideWidth && this.isTransformationRequired == aVar.isTransformationRequired && this.isTransformationAllowed == aVar.isTransformationAllowed && this.useUnlimitedSourceGeneratorsPool == aVar.useUnlimitedSourceGeneratorsPool && this.onlyRetrieveFromCache == aVar.onlyRetrieveFromCache && this.diskCacheStrategy.equals(aVar.diskCacheStrategy) && this.priority == aVar.priority && this.options.equals(aVar.options) && this.transformations.equals(aVar.transformations) && this.resourceClass.equals(aVar.resourceClass) && p284s4.k.d(this.signature, aVar.signature) && p284s4.k.d(this.theme, aVar.theme);
    }

    public T error(Drawable drawable) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().error(drawable);
        }
        this.errorPlaceholder = drawable;
        int i10 = this.fields | ERROR_PLACEHOLDER;
        this.errorId = 0;
        this.fields = i10 & (-33);
        return (T) selfOrThrowIfLocked();
    }

    public T fallback(Drawable drawable) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().fallback(drawable);
        }
        this.fallbackDrawable = drawable;
        int i10 = this.fields | FALLBACK;
        this.fallbackId = 0;
        this.fields = i10 & (-16385);
        return (T) selfOrThrowIfLocked();
    }

    public T fitCenter() {
        return (T) scaleOnlyTransform(p104g4.m.f33840c, new r());
    }

    public T format(X3.b bVar) {
        p284s4.j.d(bVar);
        return (T) set(n.f33850f, bVar).set(p164k4.i.f38094a, bVar);
    }

    public T frame(long j10) {
        return (T) set(D.f33808d, Long.valueOf(j10));
    }

    public final Z3.j getDiskCacheStrategy() {
        return this.diskCacheStrategy;
    }

    public final int getErrorId() {
        return this.errorId;
    }

    public final Drawable getErrorPlaceholder() {
        return this.errorPlaceholder;
    }

    public final Drawable getFallbackDrawable() {
        return this.fallbackDrawable;
    }

    public final int getFallbackId() {
        return this.fallbackId;
    }

    public final boolean getOnlyRetrieveFromCache() {
        return this.onlyRetrieveFromCache;
    }

    public final X3.i getOptions() {
        return this.options;
    }

    public final int getOverrideHeight() {
        return this.overrideHeight;
    }

    public final int getOverrideWidth() {
        return this.overrideWidth;
    }

    public final Drawable getPlaceholderDrawable() {
        return this.placeholderDrawable;
    }

    public final int getPlaceholderId() {
        return this.placeholderId;
    }

    public final com.bumptech.glide.h getPriority() {
        return this.priority;
    }

    public final Class<?> getResourceClass() {
        return this.resourceClass;
    }

    public final X3.f getSignature() {
        return this.signature;
    }

    public final float getSizeMultiplier() {
        return this.sizeMultiplier;
    }

    public final Resources.Theme getTheme() {
        return this.theme;
    }

    public final Map<Class<?>, m<?>> getTransformations() {
        return this.transformations;
    }

    public final boolean getUseAnimationPool() {
        return this.useAnimationPool;
    }

    public final boolean getUseUnlimitedSourceGeneratorsPool() {
        return this.useUnlimitedSourceGeneratorsPool;
    }

    public int hashCode() {
        return p284s4.k.o(this.theme, p284s4.k.o(this.signature, p284s4.k.o(this.resourceClass, p284s4.k.o(this.transformations, p284s4.k.o(this.options, p284s4.k.o(this.priority, p284s4.k.o(this.diskCacheStrategy, p284s4.k.p(this.onlyRetrieveFromCache, p284s4.k.p(this.useUnlimitedSourceGeneratorsPool, p284s4.k.p(this.isTransformationAllowed, p284s4.k.p(this.isTransformationRequired, p284s4.k.n(this.overrideWidth, p284s4.k.n(this.overrideHeight, p284s4.k.p(this.isCacheable, p284s4.k.o(this.fallbackDrawable, p284s4.k.n(this.fallbackId, p284s4.k.o(this.placeholderDrawable, p284s4.k.n(this.placeholderId, p284s4.k.o(this.errorPlaceholder, p284s4.k.n(this.errorId, p284s4.k.l(this.sizeMultiplier)))))))))))))))))))));
    }

    protected final boolean isAutoCloneEnabled() {
        return this.isAutoCloneEnabled;
    }

    public final boolean isDiskCacheStrategySet() {
        return isSet(4);
    }

    public final boolean isLocked() {
        return this.isLocked;
    }

    public final boolean isMemoryCacheable() {
        return this.isCacheable;
    }

    public final boolean isPrioritySet() {
        return isSet(8);
    }

    boolean isScaleOnlyOrNoTransform() {
        return this.isScaleOnlyOrNoTransform;
    }

    public final boolean isSkipMemoryCacheSet() {
        return isSet(IS_CACHEABLE);
    }

    public final boolean isTransformationAllowed() {
        return this.isTransformationAllowed;
    }

    public final boolean isTransformationRequired() {
        return this.isTransformationRequired;
    }

    public final boolean isTransformationSet() {
        return isSet(TRANSFORMATION);
    }

    public final boolean isValidOverride() {
        return p284s4.k.t(this.overrideWidth, this.overrideHeight);
    }

    public T lock() {
        this.isLocked = true;
        return (T) self();
    }

    public T onlyRetrieveFromCache(boolean z10) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().onlyRetrieveFromCache(z10);
        }
        this.onlyRetrieveFromCache = z10;
        this.fields |= ONLY_RETRIEVE_FROM_CACHE;
        return (T) selfOrThrowIfLocked();
    }

    public T optionalCenterCrop() {
        return (T) optionalTransform(p104g4.m.f33842e, new p104g4.i());
    }

    public T optionalCenterInside() {
        return (T) optionalScaleOnlyTransform(p104g4.m.f33841d, new p104g4.j());
    }

    public T optionalCircleCrop() {
        return (T) optionalTransform(p104g4.m.f33842e, new p104g4.k());
    }

    public T optionalFitCenter() {
        return (T) optionalScaleOnlyTransform(p104g4.m.f33840c, new r());
    }

    final T optionalTransform(p104g4.m mVar, m<Bitmap> mVar2) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().optionalTransform(mVar, mVar2);
        }
        downsample(mVar);
        return (T) transform(mVar2, false);
    }

    public T override(int i10, int i11) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().override(i10, i11);
        }
        this.overrideWidth = i10;
        this.overrideHeight = i11;
        this.fields |= OVERRIDE;
        return (T) selfOrThrowIfLocked();
    }

    public T placeholder(Drawable drawable) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().placeholder(drawable);
        }
        this.placeholderDrawable = drawable;
        int i10 = this.fields | PLACEHOLDER;
        this.placeholderId = 0;
        this.fields = i10 & (-129);
        return (T) selfOrThrowIfLocked();
    }

    public T priority(com.bumptech.glide.h hVar) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().priority(hVar);
        }
        this.priority = (com.bumptech.glide.h) p284s4.j.d(hVar);
        this.fields |= 8;
        return (T) selfOrThrowIfLocked();
    }

    protected final T selfOrThrowIfLocked() {
        if (this.isLocked) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) self();
    }

    public <Y> T set(X3.h<Y> hVar, Y y10) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().set(hVar, y10);
        }
        p284s4.j.d(hVar);
        p284s4.j.d(y10);
        this.options.e(hVar, y10);
        return (T) selfOrThrowIfLocked();
    }

    public T signature(X3.f fVar) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().signature(fVar);
        }
        this.signature = (X3.f) p284s4.j.d(fVar);
        this.fields |= SIGNATURE;
        return (T) selfOrThrowIfLocked();
    }

    public T sizeMultiplier(float f10) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().sizeMultiplier(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.sizeMultiplier = f10;
        this.fields |= 2;
        return (T) selfOrThrowIfLocked();
    }

    public T skipMemoryCache(boolean z10) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().skipMemoryCache(true);
        }
        this.isCacheable = !z10;
        this.fields |= IS_CACHEABLE;
        return (T) selfOrThrowIfLocked();
    }

    public T theme(Resources.Theme theme) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().theme(theme);
        }
        this.theme = theme;
        this.fields |= THEME;
        return (T) selfOrThrowIfLocked();
    }

    public T timeout(int i10) {
        return (T) set(p072e4.a.f31967b, Integer.valueOf(i10));
    }

    final T transform(p104g4.m mVar, m<Bitmap> mVar2) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().transform(mVar, mVar2);
        }
        downsample(mVar);
        return (T) transform(mVar2);
    }

    @Deprecated
    public T transforms(m<Bitmap>... mVarArr) {
        return (T) transform((m<Bitmap>) new X3.g(mVarArr), true);
    }

    public T useAnimationPool(boolean z10) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().useAnimationPool(z10);
        }
        this.useAnimationPool = z10;
        this.fields |= USE_ANIMATION_POOL;
        return (T) selfOrThrowIfLocked();
    }

    public T useUnlimitedSourceGeneratorsPool(boolean z10) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().useUnlimitedSourceGeneratorsPool(z10);
        }
        this.useUnlimitedSourceGeneratorsPool = z10;
        this.fields |= USE_UNLIMITED_SOURCE_GENERATORS_POOL;
        return (T) selfOrThrowIfLocked();
    }

    private boolean isSet(int i10) {
        return isSet(this.fields, i10);
    }

    private T scaleOnlyTransform(p104g4.m mVar, m<Bitmap> mVar2, boolean z10) {
        T t10 = z10 ? (T) transform(mVar, mVar2) : (T) optionalTransform(mVar, mVar2);
        t10.isScaleOnlyOrNoTransform = true;
        return t10;
    }

    @Override // 
    /* JADX INFO: renamed from: clone */
    public T mo28clone() {
        try {
            T t10 = (T) super.clone();
            X3.i iVar = new X3.i();
            t10.options = iVar;
            iVar.d(this.options);
            p284s4.b bVar = new p284s4.b();
            t10.transformations = bVar;
            bVar.putAll(this.transformations);
            t10.isLocked = false;
            t10.isAutoCloneEnabled = false;
            return t10;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public T optionalTransform(m<Bitmap> mVar) {
        return (T) transform(mVar, false);
    }

    public T transform(m<Bitmap> mVar) {
        return (T) transform(mVar, true);
    }

    public <Y> T optionalTransform(Class<Y> cls, m<Y> mVar) {
        return (T) transform(cls, mVar, false);
    }

    public T transform(m<Bitmap>... mVarArr) {
        if (mVarArr.length > 1) {
            return (T) transform((m<Bitmap>) new X3.g(mVarArr), true);
        }
        if (mVarArr.length == 1) {
            return (T) transform(mVarArr[0]);
        }
        return (T) selfOrThrowIfLocked();
    }

    public T override(int i10) {
        return (T) override(i10, i10);
    }

    public T error(int i10) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().error(i10);
        }
        this.errorId = i10;
        int i11 = this.fields | 32;
        this.errorPlaceholder = null;
        this.fields = i11 & (-17);
        return (T) selfOrThrowIfLocked();
    }

    public T fallback(int i10) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().fallback(i10);
        }
        this.fallbackId = i10;
        int i11 = this.fields | FALLBACK_ID;
        this.fallbackDrawable = null;
        this.fields = i11 & (-8193);
        return (T) selfOrThrowIfLocked();
    }

    public T placeholder(int i10) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().placeholder(i10);
        }
        this.placeholderId = i10;
        int i11 = this.fields | PLACEHOLDER_ID;
        this.placeholderDrawable = null;
        this.fields = i11 & (-65);
        return (T) selfOrThrowIfLocked();
    }

    /* JADX WARN: Multi-variable type inference failed */
    T transform(m<Bitmap> mVar, boolean z10) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().transform(mVar, z10);
        }
        p pVar = new p(mVar, z10);
        transform(Bitmap.class, mVar, z10);
        transform(Drawable.class, pVar, z10);
        transform(BitmapDrawable.class, pVar.c(), z10);
        transform(p164k4.c.class, new p164k4.f(mVar), z10);
        return (T) selfOrThrowIfLocked();
    }

    private T self() {
        return this;
    }

    <Y> T transform(Class<Y> cls, m<Y> mVar, boolean z10) {
        if (this.isAutoCloneEnabled) {
            return (T) mo28clone().transform(cls, mVar, z10);
        }
        p284s4.j.d(cls);
        p284s4.j.d(mVar);
        this.transformations.put(cls, mVar);
        int i10 = this.fields;
        this.isTransformationAllowed = true;
        this.fields = 67584 | i10;
        this.isScaleOnlyOrNoTransform = false;
        if (z10) {
            this.fields = i10 | 198656;
            this.isTransformationRequired = true;
        }
        return (T) selfOrThrowIfLocked();
    }

    public <Y> T transform(Class<Y> cls, m<Y> mVar) {
        return (T) transform(cls, mVar, true);
    }
}
