package com.google.android.play.core.review.internal;

import P8.b;
import P8.c;
import P8.d;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends P8.a implements c {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // P8.c
    public final void t2(String str, Bundle bundle, d dVar) {
        Parcel parcelZ = Z();
        parcelZ.writeString(str);
        b.c(parcelZ, bundle);
        b.d(parcelZ, dVar);
        h0(2, parcelZ);
    }
}
