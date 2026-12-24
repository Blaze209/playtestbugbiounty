package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final boolean f13657q = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Handler f13658u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    IResultReceiver f13659v;

    class MyResultReceiver extends IResultReceiver.Stub {
        MyResultReceiver() {
        }

        @Override // android.support.v4.os.IResultReceiver
        public void p0(int i10, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.f13658u;
            if (handler != null) {
                handler.post(resultReceiver.new b(i10, bundle));
            } else {
                resultReceiver.a(i10, bundle);
            }
        }
    }

    class a implements Parcelable.Creator<ResultReceiver> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResultReceiver[] newArray(int i10) {
            return new ResultReceiver[i10];
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final int f13661q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final Bundle f13662u;

        b(int i10, Bundle bundle) {
            this.f13661q = i10;
            this.f13662u = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.a(this.f13661q, this.f13662u);
        }
    }

    ResultReceiver(Parcel parcel) {
        this.f13659v = IResultReceiver.Stub.Z(parcel.readStrongBinder());
    }

    public void b(int i10, Bundle bundle) {
        if (this.f13657q) {
            Handler handler = this.f13658u;
            if (handler != null) {
                handler.post(new b(i10, bundle));
                return;
            } else {
                a(i10, bundle);
                return;
            }
        }
        IResultReceiver iResultReceiver = this.f13659v;
        if (iResultReceiver != null) {
            try {
                iResultReceiver.p0(i10, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        synchronized (this) {
            try {
                if (this.f13659v == null) {
                    this.f13659v = new MyResultReceiver();
                }
                parcel.writeStrongBinder(this.f13659v.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void a(int i10, Bundle bundle) {
    }
}
