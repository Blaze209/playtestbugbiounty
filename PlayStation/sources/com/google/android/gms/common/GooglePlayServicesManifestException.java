package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepName
public class GooglePlayServicesManifestException extends IllegalStateException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f26474q;

    public GooglePlayServicesManifestException(int i10, String str) {
        super(str);
        this.f26474q = i10;
    }
}
