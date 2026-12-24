package com.facebook.yoga;

/* JADX INFO: compiled from: YogaConfigJNIBase.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f26219a;

    private e(long j10) {
        if (j10 == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.f26219a = j10;
    }

    @Override // com.facebook.yoga.c
    public void a(k kVar) {
        YogaNative.jni_YGConfigSetErrataJNI(this.f26219a, kVar.d());
    }

    @Override // com.facebook.yoga.c
    public void b(float f10) {
        YogaNative.jni_YGConfigSetPointScaleFactorJNI(this.f26219a, f10);
    }

    e() {
        this(YogaNative.jni_YGConfigNewJNI());
    }
}
