package p054d2;

import S8.f;
import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import p021b1.a;
import p037c1.C1777d;

/* JADX INFO: compiled from: CueEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public byte[] a(List<a> list, long j10) {
        ArrayList<Bundle> arrayListH = C1777d.h(list, new f() { // from class: d2.b
            @Override // S8.f
            public final Object apply(Object obj) {
                return ((a) obj).e();
            }
        });
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayListH);
        bundle.putLong("d", j10);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
