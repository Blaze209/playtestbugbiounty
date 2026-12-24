package com.facebook.imagepipeline.datasource;

import O5.e;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: BaseBitmapDataSubscriber.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends com.facebook.datasource.b<P4.a<e>> {
    protected abstract void onNewResultImpl(Bitmap bitmap);

    @Override // com.facebook.datasource.b
    public void onNewResultImpl(com.facebook.datasource.c<P4.a<e>> cVar) {
        if (cVar.b()) {
            P4.a<e> result = cVar.getResult();
            try {
                onNewResultImpl((result == null || !(result.m0() instanceof O5.d)) ? null : ((O5.d) result.m0()).S0());
            } finally {
                P4.a.i0(result);
            }
        }
    }
}
