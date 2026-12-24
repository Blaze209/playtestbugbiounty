package N7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static void A(Parcel parcel, Parcelable parcelable, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i10);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    public static int a(Parcel parcel) {
        return x(parcel, 20293);
    }

    public static void b(Parcel parcel, int i10) {
        y(parcel, i10);
    }

    public static void c(Parcel parcel, int i10, boolean z10) {
        z(parcel, i10, 4);
        parcel.writeInt(z10 ? 1 : 0);
    }

    public static void d(Parcel parcel, int i10, Boolean bool, boolean z10) {
        if (bool != null) {
            z(parcel, i10, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z10) {
            z(parcel, i10, 0);
        }
    }

    public static void e(Parcel parcel, int i10, Bundle bundle, boolean z10) {
        if (bundle == null) {
            if (z10) {
                z(parcel, i10, 0);
            }
        } else {
            int iX = x(parcel, i10);
            parcel.writeBundle(bundle);
            y(parcel, iX);
        }
    }

    public static void f(Parcel parcel, int i10, byte[] bArr, boolean z10) {
        if (bArr == null) {
            if (z10) {
                z(parcel, i10, 0);
            }
        } else {
            int iX = x(parcel, i10);
            parcel.writeByteArray(bArr);
            y(parcel, iX);
        }
    }

    public static void g(Parcel parcel, int i10, byte[][] bArr, boolean z10) {
        if (bArr == null) {
            if (z10) {
                z(parcel, i10, 0);
                return;
            }
            return;
        }
        int iX = x(parcel, i10);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        y(parcel, iX);
    }

    public static void h(Parcel parcel, int i10, double d10) {
        z(parcel, i10, 8);
        parcel.writeDouble(d10);
    }

    public static void i(Parcel parcel, int i10, Double d10, boolean z10) {
        if (d10 != null) {
            z(parcel, i10, 8);
            parcel.writeDouble(d10.doubleValue());
        } else if (z10) {
            z(parcel, i10, 0);
        }
    }

    public static void j(Parcel parcel, int i10, IBinder iBinder, boolean z10) {
        if (iBinder == null) {
            if (z10) {
                z(parcel, i10, 0);
            }
        } else {
            int iX = x(parcel, i10);
            parcel.writeStrongBinder(iBinder);
            y(parcel, iX);
        }
    }

    public static void k(Parcel parcel, int i10, int i11) {
        z(parcel, i10, 4);
        parcel.writeInt(i11);
    }

    public static void l(Parcel parcel, int i10, int[] iArr, boolean z10) {
        if (iArr == null) {
            if (z10) {
                z(parcel, i10, 0);
            }
        } else {
            int iX = x(parcel, i10);
            parcel.writeIntArray(iArr);
            y(parcel, iX);
        }
    }

    public static void m(Parcel parcel, int i10, Integer num, boolean z10) {
        if (num != null) {
            z(parcel, i10, 4);
            parcel.writeInt(num.intValue());
        } else if (z10) {
            z(parcel, i10, 0);
        }
    }

    public static void n(Parcel parcel, int i10, long j10) {
        z(parcel, i10, 8);
        parcel.writeLong(j10);
    }

    public static void o(Parcel parcel, int i10, Long l10, boolean z10) {
        if (l10 != null) {
            z(parcel, i10, 8);
            parcel.writeLong(l10.longValue());
        } else if (z10) {
            z(parcel, i10, 0);
        }
    }

    public static void p(Parcel parcel, int i10, Parcel parcel2, boolean z10) {
        if (parcel2 == null) {
            if (z10) {
                z(parcel, i10, 0);
            }
        } else {
            int iX = x(parcel, i10);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            y(parcel, iX);
        }
    }

    public static void q(Parcel parcel, int i10, Parcelable parcelable, int i11, boolean z10) {
        if (parcelable == null) {
            if (z10) {
                z(parcel, i10, 0);
            }
        } else {
            int iX = x(parcel, i10);
            parcelable.writeToParcel(parcel, i11);
            y(parcel, iX);
        }
    }

    public static void r(Parcel parcel, int i10, short s10) {
        z(parcel, i10, 4);
        parcel.writeInt(s10);
    }

    public static void s(Parcel parcel, int i10, String str, boolean z10) {
        if (str == null) {
            if (z10) {
                z(parcel, i10, 0);
            }
        } else {
            int iX = x(parcel, i10);
            parcel.writeString(str);
            y(parcel, iX);
        }
    }

    public static void t(Parcel parcel, int i10, String[] strArr, boolean z10) {
        if (strArr == null) {
            if (z10) {
                z(parcel, i10, 0);
            }
        } else {
            int iX = x(parcel, i10);
            parcel.writeStringArray(strArr);
            y(parcel, iX);
        }
    }

    public static void u(Parcel parcel, int i10, List<String> list, boolean z10) {
        if (list == null) {
            if (z10) {
                z(parcel, i10, 0);
            }
        } else {
            int iX = x(parcel, i10);
            parcel.writeStringList(list);
            y(parcel, iX);
        }
    }

    public static <T extends Parcelable> void v(Parcel parcel, int i10, T[] tArr, int i11, boolean z10) {
        if (tArr == null) {
            if (z10) {
                z(parcel, i10, 0);
                return;
            }
            return;
        }
        int iX = x(parcel, i10);
        parcel.writeInt(tArr.length);
        for (T t10 : tArr) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                A(parcel, t10, i11);
            }
        }
        y(parcel, iX);
    }

    public static <T extends Parcelable> void w(Parcel parcel, int i10, List<T> list, boolean z10) {
        if (list == null) {
            if (z10) {
                z(parcel, i10, 0);
                return;
            }
            return;
        }
        int iX = x(parcel, i10);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            T t10 = list.get(i11);
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                A(parcel, t10, 0);
            }
        }
        y(parcel, iX);
    }

    private static int x(Parcel parcel, int i10) {
        parcel.writeInt(i10 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void y(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i10 - 4);
        parcel.writeInt(iDataPosition - i10);
        parcel.setDataPosition(iDataPosition);
    }

    private static void z(Parcel parcel, int i10, int i11) {
        parcel.writeInt(i10 | (i11 << 16));
    }
}
