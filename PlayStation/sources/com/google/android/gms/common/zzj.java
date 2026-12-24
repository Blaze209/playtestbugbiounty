package com.google.android.gms.common;

import M7.C0860j;
import M7.H;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.zzz;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzj extends zzz {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f26878q;

    protected zzj(byte[] bArr) {
        C0860j.a(bArr.length == 25);
        this.f26878q = Arrays.hashCode(bArr);
    }

    protected static byte[] h0(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    public final boolean equals(Object obj) {
        IObjectWrapper iObjectWrapperK;
        if (obj != null && (obj instanceof H)) {
            try {
                H h10 = (H) obj;
                if (h10.l() == this.f26878q && (iObjectWrapperK = h10.k()) != null) {
                    return Arrays.equals(o0(), (byte[]) ObjectWrapper.o0(iObjectWrapperK));
                }
                return false;
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f26878q;
    }

    @Override // M7.H
    public final IObjectWrapper k() {
        return ObjectWrapper.E4(o0());
    }

    @Override // M7.H
    public final int l() {
        return this.f26878q;
    }

    abstract byte[] o0();
}
