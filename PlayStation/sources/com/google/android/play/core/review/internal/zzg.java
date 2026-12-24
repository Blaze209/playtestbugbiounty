package com.google.android.play.core.review.internal;

import P8.b;
import P8.d;
import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzg extends zzb implements d {
    public zzg() {
        super("com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
    }

    @Override // com.google.android.play.core.review.internal.zzb
    protected final boolean Z(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 2) {
            return false;
        }
        Bundle bundle = (Bundle) b.a(parcel, Bundle.CREATOR);
        b.b(parcel);
        Z2(bundle);
        return true;
    }
}
