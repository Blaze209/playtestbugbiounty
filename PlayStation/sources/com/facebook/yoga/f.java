package com.facebook.yoga;

/* JADX INFO: compiled from: YogaConfigJNIFinalizer.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends e {
    public void c() {
        long j10 = this.f26219a;
        if (j10 != 0) {
            this.f26219a = 0L;
            YogaNative.jni_YGConfigFreeJNI(j10);
        }
    }

    protected void finalize() throws Throwable {
        try {
            c();
        } finally {
            super.finalize();
        }
    }
}
