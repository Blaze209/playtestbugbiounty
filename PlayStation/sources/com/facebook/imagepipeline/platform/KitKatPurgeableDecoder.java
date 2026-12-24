package com.facebook.imagepipeline.platform;

import L4.d;
import L4.k;
import O4.h;
import P4.a;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;

/* JADX INFO: loaded from: classes2.dex */
@d
@TargetApi(19)
public class KitKatPurgeableDecoder extends DalvikPurgeableDecoder {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.facebook.imagepipeline.memory.d f23779c;

    @d
    public KitKatPurgeableDecoder(com.facebook.imagepipeline.memory.d dVar) {
        this.f23779c = dVar;
    }

    private static void h(byte[] bArr, int i10) {
        bArr[i10] = -1;
        bArr[i10 + 1] = -39;
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    protected Bitmap c(a<h> aVar, BitmapFactory.Options options) {
        h hVarM0 = aVar.m0();
        int size = hVarM0.size();
        a<byte[]> aVarA = this.f23779c.a(size);
        try {
            byte[] bArrM0 = aVarA.m0();
            hVarM0.k(0, bArrM0, 0, size);
            return (Bitmap) k.h(BitmapFactory.decodeByteArray(bArrM0, 0, size, options), "BitmapFactory returned null");
        } finally {
            a.i0(aVarA);
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    protected Bitmap d(a<h> aVar, int i10, BitmapFactory.Options options) {
        byte[] bArr = DalvikPurgeableDecoder.e(aVar, i10) ? null : DalvikPurgeableDecoder.f23766b;
        h hVarM0 = aVar.m0();
        k.b(Boolean.valueOf(i10 <= hVarM0.size()));
        int i11 = i10 + 2;
        a<byte[]> aVarA = this.f23779c.a(i11);
        try {
            byte[] bArrM0 = aVarA.m0();
            hVarM0.k(0, bArrM0, 0, i10);
            if (bArr != null) {
                h(bArrM0, i10);
                i10 = i11;
            }
            return (Bitmap) k.h(BitmapFactory.decodeByteArray(bArrM0, 0, i10, options), "BitmapFactory returned null");
        } finally {
            a.i0(aVarA);
        }
    }
}
