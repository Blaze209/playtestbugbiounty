package androidx.media3.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public interface IMediaSession extends IInterface {

    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void d(Parcel parcel, T t10, int i10) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t10.writeToParcel(parcel, i10);
            }
        }
    }

    void A0(IMediaController iMediaController, int i10);

    void A2(IMediaController iMediaController, int i10, IBinder iBinder);

    void B0(IMediaController iMediaController, int i10, boolean z10);

    void C0(IMediaController iMediaController, int i10, String str);

    void C3(IMediaController iMediaController, int i10);

    void D0(IMediaController iMediaController, int i10, String str);

    void D1(IMediaController iMediaController, int i10, Bundle bundle);

    void D3(IMediaController iMediaController, int i10);

    void E0(IMediaController iMediaController, int i10);

    void G3(IMediaController iMediaController, int i10, String str, Bundle bundle);

    void I1(IMediaController iMediaController, int i10);

    void I3(IMediaController iMediaController, int i10, int i11);

    void J0(IMediaController iMediaController, int i10, int i11);

    void L1(IMediaController iMediaController, int i10, boolean z10);

    void L3(IMediaController iMediaController, int i10, Bundle bundle, long j10);

    void P0(IMediaController iMediaController, int i10, int i11, long j10);

    void P1(IMediaController iMediaController, int i10);

    void S0(IMediaController iMediaController, int i10, int i11);

    void T3(IMediaController iMediaController, int i10, int i11);

    void U2(IMediaController iMediaController, int i10, Bundle bundle, boolean z10);

    void U3(IMediaController iMediaController, int i10);

    void V3(IMediaController iMediaController, int i10, Bundle bundle);

    void W2(IMediaController iMediaController, int i10);

    void W3(IMediaController iMediaController, int i10, long j10);

    void X2(IMediaController iMediaController, int i10, String str, Bundle bundle);

    void X3(IMediaController iMediaController, int i10);

    void Z1(IMediaController iMediaController, int i10, Bundle bundle, boolean z10);

    void e1(IMediaController iMediaController, int i10);

    void e3(IMediaController iMediaController, int i10, Bundle bundle);

    void g2(IMediaController iMediaController, int i10, int i11);

    void h2(IMediaController iMediaController, int i10, String str, int i11, int i12, Bundle bundle);

    void h4(IMediaController iMediaController, int i10, boolean z10, int i11);

    void j4(IMediaController iMediaController, int i10, float f10);

    void k2(IMediaController iMediaController);

    void k3(IMediaController iMediaController, int i10);

    void k4(IMediaController iMediaController, int i10, Bundle bundle);

    void l2(IMediaController iMediaController, int i10, IBinder iBinder, boolean z10);

    void l4(IMediaController iMediaController, int i10, int i11, int i12);

    void m1(IMediaController iMediaController, int i10, Bundle bundle);

    void n2(IMediaController iMediaController, int i10, int i11, int i12);

    void o1(IMediaController iMediaController, int i10, int i11, int i12, int i13);

    void o2(IMediaController iMediaController, int i10);

    void o3(IMediaController iMediaController, int i10);

    void p1(IMediaController iMediaController, int i10, Bundle bundle);

    void p3(IMediaController iMediaController, int i10, int i11, int i12, IBinder iBinder);

    void p4(IMediaController iMediaController, int i10, Bundle bundle, Bundle bundle2);

    void q2(IMediaController iMediaController, int i10);

    void r0(IMediaController iMediaController, int i10, IBinder iBinder);

    void r3(IMediaController iMediaController, int i10);

    void r4(IMediaController iMediaController, int i10, IBinder iBinder, int i11, long j10);

    void s3(IMediaController iMediaController, int i10, boolean z10);

    void s4(IMediaController iMediaController, int i10, float f10);

    void u4(IMediaController iMediaController, int i10, int i11, Bundle bundle);

    void v1(IMediaController iMediaController, int i10, Surface surface);

    void v3(IMediaController iMediaController, int i10, Bundle bundle);

    void w1(IMediaController iMediaController, int i10, Bundle bundle);

    void x1(IMediaController iMediaController, int i10, int i11, IBinder iBinder);

    void y0(IMediaController iMediaController, int i10, int i11, Bundle bundle);

    void y3(IMediaController iMediaController, int i10, int i11);

    void z0(IMediaController iMediaController, int i10, int i11, int i12);

    void z2(IMediaController iMediaController, int i10, String str, int i11, int i12, Bundle bundle);

    void z3(IMediaController iMediaController, int i10, String str, Bundle bundle);

    void z4(IMediaController iMediaController, int i10, Bundle bundle);

    public static abstract class Stub extends Binder implements IMediaSession {

        private static class a implements IMediaSession {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private IBinder f18420q;

            a(IBinder iBinder) {
                this.f18420q = iBinder;
            }

            @Override // androidx.media3.session.IMediaSession
            public void A0(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3004, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void B0(IMediaController iMediaController, int i10, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f18420q.transact(3006, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void C3(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3036, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void D1(IMediaController iMediaController, int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    this.f18420q.transact(3033, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void D3(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3040, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void E0(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3025, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void I1(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3035, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void I3(IMediaController iMediaController, int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f18420q.transact(3053, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void J0(IMediaController iMediaController, int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f18420q.transact(3037, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void L1(IMediaController iMediaController, int i10, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f18420q.transact(3018, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void L3(IMediaController iMediaController, int i10, Bundle bundle, long j10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    parcelObtain.writeLong(j10);
                    this.f18420q.transact(3008, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void P0(IMediaController iMediaController, int i10, int i11, long j10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeLong(j10);
                    this.f18420q.transact(3039, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void P1(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3026, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void S0(IMediaController iMediaController, int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f18420q.transact(3017, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void T3(IMediaController iMediaController, int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f18420q.transact(3019, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void U2(IMediaController iMediaController, int i10, Bundle bundle, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f18420q.transact(3009, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void U3(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3043, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void W2(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3034, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void W3(IMediaController iMediaController, int i10, long j10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeLong(j10);
                    this.f18420q.transact(3038, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void X3(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3005, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void Z1(IMediaController iMediaController, int i10, Bundle bundle, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f18420q.transact(3057, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f18420q;
            }

            @Override // androidx.media3.session.IMediaSession
            public void e1(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3021, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void e3(IMediaController iMediaController, int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    this.f18420q.transact(3015, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void g2(IMediaController iMediaController, int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f18420q.transact(3003, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void h4(IMediaController iMediaController, int i10, boolean z10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    parcelObtain.writeInt(i11);
                    this.f18420q.transact(3054, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void j4(IMediaController iMediaController, int i10, float f10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeFloat(f10);
                    this.f18420q.transact(3002, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void k2(IMediaController iMediaController) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    this.f18420q.transact(3045, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void k3(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3041, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void k4(IMediaController iMediaController, int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    this.f18420q.transact(3014, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void l2(IMediaController iMediaController, int i10, IBinder iBinder, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f18420q.transact(3011, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void l4(IMediaController iMediaController, int i10, int i11, int i12) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f18420q.transact(3022, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void m1(IMediaController iMediaController, int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    this.f18420q.transact(3027, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void n2(IMediaController iMediaController, int i10, int i11, int i12) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f18420q.transact(3020, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void o1(IMediaController iMediaController, int i10, int i11, int i12, int i13) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    parcelObtain.writeInt(i13);
                    this.f18420q.transact(3023, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void o2(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3042, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void o3(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3046, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void p3(IMediaController iMediaController, int i10, int i11, int i12, IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.f18420q.transact(3056, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void p4(IMediaController iMediaController, int i10, Bundle bundle, Bundle bundle2) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    a.d(parcelObtain, bundle2, 0);
                    this.f18420q.transact(3016, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void q2(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3047, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void r0(IMediaController iMediaController, int i10, IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.f18420q.transact(3031, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void r3(IMediaController iMediaController, int i10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    this.f18420q.transact(3024, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void r4(IMediaController iMediaController, int i10, IBinder iBinder, int i11, long j10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeLong(j10);
                    this.f18420q.transact(3012, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void s3(IMediaController iMediaController, int i10, boolean z10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f18420q.transact(3013, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void s4(IMediaController iMediaController, int i10, float f10) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeFloat(f10);
                    this.f18420q.transact(3028, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void u4(IMediaController iMediaController, int i10, int i11, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    a.d(parcelObtain, bundle, 0);
                    this.f18420q.transact(3055, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void v1(IMediaController iMediaController, int i10, Surface surface) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, surface, 0);
                    this.f18420q.transact(3044, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void x1(IMediaController iMediaController, int i10, int i11, IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.f18420q.transact(3032, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void y0(IMediaController iMediaController, int i10, int i11, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    a.d(parcelObtain, bundle, 0);
                    this.f18420q.transact(3030, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void y3(IMediaController iMediaController, int i10, int i11) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f18420q.transact(3052, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void z0(IMediaController iMediaController, int i10, int i11, int i12) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f18420q.transact(3051, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void z4(IMediaController iMediaController, int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(iMediaController);
                    parcelObtain.writeInt(i10);
                    a.d(parcelObtain, bundle, 0);
                    this.f18420q.transact(3048, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "androidx.media3.session.IMediaSession");
        }

        public static IMediaSession Z(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMediaSession)) ? new a(iBinder) : (IMediaSession) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("androidx.media3.session.IMediaSession");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("androidx.media3.session.IMediaSession");
                return true;
            }
            switch (i10) {
                case 3002:
                    j4(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                    return true;
                case 3003:
                    g2(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3004:
                    A0(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3005:
                    X3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3006:
                    B0(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3007:
                    w1(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    return true;
                case 3008:
                    L3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR), parcel.readLong());
                    return true;
                case 3009:
                    U2(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    return true;
                case 3010:
                    A2(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3011:
                    l2(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                    return true;
                case 3012:
                    r4(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                    return true;
                case 3013:
                    s3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3014:
                    k4(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    return true;
                case 3015:
                    e3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    return true;
                case 3016:
                    IMediaController iMediaControllerZ = IMediaController.Stub.Z(parcel.readStrongBinder());
                    int i12 = parcel.readInt();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    p4(iMediaControllerZ, i12, (Bundle) a.c(parcel, creator), (Bundle) a.c(parcel, creator));
                    return true;
                case 3017:
                    S0(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3018:
                    L1(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3019:
                    T3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3020:
                    n2(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3021:
                    e1(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3022:
                    l4(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3023:
                    o1(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3024:
                    r3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3025:
                    E0(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3026:
                    P1(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3027:
                    m1(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    return true;
                case 3028:
                    s4(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                    return true;
                case 3029:
                    v3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    return true;
                case 3030:
                    y0(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    return true;
                case 3031:
                    r0(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3032:
                    x1(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3033:
                    D1(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    return true;
                case 3034:
                    W2(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3035:
                    I1(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3036:
                    C3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3037:
                    J0(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3038:
                    W3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readLong());
                    return true;
                case 3039:
                    P0(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readLong());
                    return true;
                case 3040:
                    D3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3041:
                    k3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3042:
                    o2(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3043:
                    U3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3044:
                    v1(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Surface) a.c(parcel, Surface.CREATOR));
                    return true;
                case 3045:
                    k2(IMediaController.Stub.Z(parcel.readStrongBinder()));
                    return true;
                case 3046:
                    o3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3047:
                    q2(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3048:
                    z4(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    return true;
                case 3049:
                    X2(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readString(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    return true;
                case 3050:
                    V3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    return true;
                case 3051:
                    z0(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3052:
                    y3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3053:
                    I3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3054:
                    h4(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt());
                    return true;
                case 3055:
                    u4(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                    return true;
                case 3056:
                    p3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3057:
                    Z1(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    return true;
                default:
                    switch (i10) {
                        case 4001:
                            p1(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                            return true;
                        case 4002:
                            D0(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readString());
                            return true;
                        case 4003:
                            h2(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                            return true;
                        case 4004:
                            z3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readString(), (Bundle) a.c(parcel, Bundle.CREATOR));
                            return true;
                        case 4005:
                            z2(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), (Bundle) a.c(parcel, Bundle.CREATOR));
                            return true;
                        case 4006:
                            G3(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readString(), (Bundle) a.c(parcel, Bundle.CREATOR));
                            return true;
                        case 4007:
                            C0(IMediaController.Stub.Z(parcel.readStrongBinder()), parcel.readInt(), parcel.readString());
                            return true;
                        default:
                            return super.onTransact(i10, parcel, parcel2, i11);
                    }
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
