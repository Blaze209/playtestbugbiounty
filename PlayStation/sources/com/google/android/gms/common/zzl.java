package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzl extends zzj {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final WeakReference f26880v = new WeakReference(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private WeakReference f26881u;

    zzl(byte[] bArr) {
        super(bArr);
        this.f26881u = f26880v;
    }

    protected abstract byte[] E4();

    @Override // com.google.android.gms.common.zzj
    final byte[] o0() {
        byte[] bArrE4;
        synchronized (this) {
            try {
                bArrE4 = (byte[]) this.f26881u.get();
                if (bArrE4 == null) {
                    bArrE4 = E4();
                    this.f26881u = new WeakReference(bArrE4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrE4;
    }
}
