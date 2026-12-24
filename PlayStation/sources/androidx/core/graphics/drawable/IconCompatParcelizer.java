package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(androidx.versionedparcelable.a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f16216a = aVar.p(iconCompat.f16216a, 1);
        iconCompat.f16218c = aVar.j(iconCompat.f16218c, 2);
        iconCompat.f16219d = aVar.r(iconCompat.f16219d, 3);
        iconCompat.f16220e = aVar.p(iconCompat.f16220e, 4);
        iconCompat.f16221f = aVar.p(iconCompat.f16221f, 5);
        iconCompat.f16222g = (ColorStateList) aVar.r(iconCompat.f16222g, 6);
        iconCompat.f16224i = aVar.t(iconCompat.f16224i, 7);
        iconCompat.f16225j = aVar.t(iconCompat.f16225j, 8);
        iconCompat.t();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(true, true);
        iconCompat.u(aVar.f());
        int i10 = iconCompat.f16216a;
        if (-1 != i10) {
            aVar.F(i10, 1);
        }
        byte[] bArr = iconCompat.f16218c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f16219d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i11 = iconCompat.f16220e;
        if (i11 != 0) {
            aVar.F(i11, 4);
        }
        int i12 = iconCompat.f16221f;
        if (i12 != 0) {
            aVar.F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f16222g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f16224i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f16225j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
