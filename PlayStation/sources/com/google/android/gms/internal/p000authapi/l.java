package com.google.android.gms.internal.p000authapi;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@21.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SecureRandom f26968a = new SecureRandom();

    public static String a() {
        byte[] bArr = new byte[16];
        f26968a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
