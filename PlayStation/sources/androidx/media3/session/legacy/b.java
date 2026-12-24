package androidx.media3.session.legacy;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import java.util.ArrayList;
import java.util.List;
import p037c1.S;

/* JADX INFO: compiled from: LegacyParcelableUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static <T extends Parcelable, U extends Parcelable> T a(U u10, Parcelable.Creator<T> creator) {
        if (u10 == null) {
            return null;
        }
        Parcelable parcelable = (Parcelable) c(u10);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            return (T) c(creator.createFromParcel(parcelObtain));
        } finally {
            parcelObtain.recycle();
        }
    }

    public static <T extends Parcelable, U extends Parcelable> ArrayList<T> b(List<U> list, Parcelable.Creator<T> creator) {
        if (list == null) {
            return null;
        }
        Qd.a aVar = (ArrayList<T>) new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVar.add(a(list.get(i10), creator));
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T c(T t10) {
        int i10 = S.f22447a;
        if (i10 < 21 || i10 >= 23) {
            return t10;
        }
        if (!(t10 instanceof MediaBrowserCompat$MediaItem)) {
            return t10 instanceof MediaDescriptionCompat ? (T) d((MediaDescriptionCompat) t10) : t10;
        }
        MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem = (MediaBrowserCompat$MediaItem) t10;
        return (T) new MediaBrowserCompat$MediaItem(d(mediaBrowserCompat$MediaItem.a()), mediaBrowserCompat$MediaItem.b());
    }

    private static MediaDescriptionCompat d(MediaDescriptionCompat mediaDescriptionCompat) {
        return new MediaDescriptionCompat.d().f(mediaDescriptionCompat.r()).i(mediaDescriptionCompat.w()).h(mediaDescriptionCompat.t()).b(mediaDescriptionCompat.b()).d(mediaDescriptionCompat.g()).e(mediaDescriptionCompat.i()).c(mediaDescriptionCompat.c()).g(mediaDescriptionCompat.s()).a();
    }
}
