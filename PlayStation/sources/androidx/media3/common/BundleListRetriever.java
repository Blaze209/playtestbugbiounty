package androidx.media3.common;

import T8.AbstractC1093y;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: loaded from: classes.dex */
public final class BundleListRetriever extends Binder {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f17282u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC1093y<Bundle> f17283q;

    static {
        f17282u = S.f22447a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public BundleListRetriever(List<Bundle> list) {
        this.f17283q = AbstractC1093y.v(list);
    }

    public static AbstractC1093y<Bundle> a(IBinder iBinder) {
        return iBinder instanceof BundleListRetriever ? ((BundleListRetriever) iBinder).f17283q : b(iBinder);
    }

    static AbstractC1093y<Bundle> b(IBinder iBinder) {
        int i10;
        AbstractC1093y.a aVarS = AbstractC1093y.s();
        int i11 = 0;
        int i12 = 1;
        while (i12 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i11);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i10 = parcelObtain2.readInt();
                        if (i10 == 1) {
                            aVarS.a((Bundle) C1774a.f(parcelObtain2.readBundle()));
                            i11++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i12 = i10;
                } catch (RemoteException e10) {
                    throw new RuntimeException(e10);
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }
        return aVarS.k();
    }

    @Override // android.os.Binder
    protected boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.f17283q.size();
        int i12 = parcel.readInt();
        while (i12 < size && parcel2.dataSize() < f17282u) {
            parcel2.writeInt(1);
            parcel2.writeBundle(this.f17283q.get(i12));
            i12++;
        }
        parcel2.writeInt(i12 < size ? 2 : 0);
        return true;
    }
}
