package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.google.android.gms.internal.common.zzb;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import p028b8.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface IFragmentWrapper extends IInterface {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public static abstract class Stub extends zzb implements IFragmentWrapper {
        public Stub() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        @Override // com.google.android.gms.internal.common.zzb
        protected final boolean Z(int i10, Parcel parcel, Parcel parcel2, int i11) {
            switch (i10) {
                case 2:
                    IObjectWrapper iObjectWrapperY1 = Y1();
                    parcel2.writeNoException();
                    b.d(parcel2, iObjectWrapperY1);
                    return true;
                case 3:
                    Bundle bundleK = k();
                    parcel2.writeNoException();
                    b.c(parcel2, bundleK);
                    return true;
                case 4:
                    int iZzb = zzb();
                    parcel2.writeNoException();
                    parcel2.writeInt(iZzb);
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    IFragmentWrapper iFragmentWrapperE0 = e0();
                    parcel2.writeNoException();
                    b.d(parcel2, iFragmentWrapperE0);
                    return true;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    IObjectWrapper iObjectWrapperL0 = L0();
                    parcel2.writeNoException();
                    b.d(parcel2, iObjectWrapperL0);
                    return true;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    boolean zK3 = K3();
                    parcel2.writeNoException();
                    int i12 = b.f21953b;
                    parcel2.writeInt(zK3 ? 1 : 0);
                    return true;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    String strB3 = B3();
                    parcel2.writeNoException();
                    parcel2.writeString(strB3);
                    return true;
                case 9:
                    IFragmentWrapper iFragmentWrapperH1 = H1();
                    parcel2.writeNoException();
                    b.d(parcel2, iFragmentWrapperH1);
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    int iL = l();
                    parcel2.writeNoException();
                    parcel2.writeInt(iL);
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    boolean zC4 = C4();
                    parcel2.writeNoException();
                    int i13 = b.f21953b;
                    parcel2.writeInt(zC4 ? 1 : 0);
                    return true;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    IObjectWrapper iObjectWrapperJ1 = j1();
                    parcel2.writeNoException();
                    b.d(parcel2, iObjectWrapperJ1);
                    return true;
                case 13:
                    boolean zR2 = R2();
                    parcel2.writeNoException();
                    int i14 = b.f21953b;
                    parcel2.writeInt(zR2 ? 1 : 0);
                    return true;
                case 14:
                    boolean zB0 = b0();
                    parcel2.writeNoException();
                    int i15 = b.f21953b;
                    parcel2.writeInt(zB0 ? 1 : 0);
                    return true;
                case 15:
                    boolean zJ = J();
                    parcel2.writeNoException();
                    int i16 = b.f21953b;
                    parcel2.writeInt(zJ ? 1 : 0);
                    return true;
                case 16:
                    boolean zC2 = c2();
                    parcel2.writeNoException();
                    int i17 = b.f21953b;
                    parcel2.writeInt(zC2 ? 1 : 0);
                    return true;
                case 17:
                    boolean zH0 = H0();
                    parcel2.writeNoException();
                    int i18 = b.f21953b;
                    parcel2.writeInt(zH0 ? 1 : 0);
                    return true;
                case 18:
                    boolean zB1 = b1();
                    parcel2.writeNoException();
                    int i19 = b.f21953b;
                    parcel2.writeInt(zB1 ? 1 : 0);
                    return true;
                case 19:
                    boolean zX4 = x4();
                    parcel2.writeNoException();
                    int i20 = b.f21953b;
                    parcel2.writeInt(zX4 ? 1 : 0);
                    return true;
                case 20:
                    IObjectWrapper iObjectWrapperH0 = IObjectWrapper.Stub.h0(parcel.readStrongBinder());
                    b.b(parcel);
                    M2(iObjectWrapperH0);
                    parcel2.writeNoException();
                    return true;
                case 21:
                    boolean zE = b.e(parcel);
                    b.b(parcel);
                    s0(zE);
                    parcel2.writeNoException();
                    return true;
                case 22:
                    boolean zE2 = b.e(parcel);
                    b.b(parcel);
                    N0(zE2);
                    parcel2.writeNoException();
                    return true;
                case 23:
                    boolean zE3 = b.e(parcel);
                    b.b(parcel);
                    k1(zE3);
                    parcel2.writeNoException();
                    return true;
                case 24:
                    boolean zE4 = b.e(parcel);
                    b.b(parcel);
                    N3(zE4);
                    parcel2.writeNoException();
                    return true;
                case 25:
                    Intent intent = (Intent) b.a(parcel, Intent.CREATOR);
                    b.b(parcel);
                    A1(intent);
                    parcel2.writeNoException();
                    return true;
                case 26:
                    Intent intent2 = (Intent) b.a(parcel, Intent.CREATOR);
                    int i21 = parcel.readInt();
                    b.b(parcel);
                    F1(intent2, i21);
                    parcel2.writeNoException();
                    return true;
                case 27:
                    IObjectWrapper iObjectWrapperH1 = IObjectWrapper.Stub.h0(parcel.readStrongBinder());
                    b.b(parcel);
                    a3(iObjectWrapperH1);
                    parcel2.writeNoException();
                    return true;
                default:
                    return false;
            }
        }
    }

    void A1(Intent intent);

    String B3();

    boolean C4();

    void F1(Intent intent, int i10);

    boolean H0();

    IFragmentWrapper H1();

    boolean J();

    boolean K3();

    IObjectWrapper L0();

    void M2(IObjectWrapper iObjectWrapper);

    void N0(boolean z10);

    void N3(boolean z10);

    boolean R2();

    IObjectWrapper Y1();

    void a3(IObjectWrapper iObjectWrapper);

    boolean b0();

    boolean b1();

    boolean c2();

    IFragmentWrapper e0();

    IObjectWrapper j1();

    Bundle k();

    void k1(boolean z10);

    int l();

    void s0(boolean z10);

    boolean x4();

    int zzb();
}
