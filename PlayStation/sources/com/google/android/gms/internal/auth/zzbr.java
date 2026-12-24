package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
final class zzbr extends zzbd {
    @Override // com.google.android.gms.internal.auth.zzbd, com.google.android.gms.internal.auth.h
    public final void v0(String str) {
        if (str != null) {
            new l(str);
            throw null;
        }
        new l(new Status(3006));
        throw null;
    }
}
