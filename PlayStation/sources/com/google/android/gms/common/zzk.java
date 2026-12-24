package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzk extends zzj {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final byte[] f26879u;

    zzk(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f26879u = bArr;
    }

    @Override // com.google.android.gms.common.zzj
    final byte[] o0() {
        return this.f26879u;
    }
}
