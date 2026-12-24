package p054d2;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import p021b1.b;
import p037c1.C1774a;
import p037c1.C1777d;

/* JADX INFO: compiled from: CueDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public d a(long j10, byte[] bArr, int i10, int i11) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i10, i11);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new d(C1777d.d(new b(), (ArrayList) C1774a.f(bundle.getParcelableArrayList("c"))), j10, bundle.getLong("d"));
    }
}
