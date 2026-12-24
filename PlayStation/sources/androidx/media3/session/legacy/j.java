package androidx.media3.session.legacy;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import p037c1.C1774a;

/* JADX INFO: compiled from: MediaMetadataCompat.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class j implements Parcelable {
    public static final Parcelable.Creator<j> CREATOR;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final p145j0.a<String, Integer> f19563v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String[] f19564w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String[] f19565x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String[] f19566y;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Bundle f19567q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private MediaMetadata f19568u;

    /* JADX INFO: compiled from: MediaMetadataCompat.java */
    class a implements Parcelable.Creator<j> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j createFromParcel(Parcel parcel) {
            return new j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j[] newArray(int i10) {
            return new j[i10];
        }
    }

    static {
        p145j0.a<String, Integer> aVar = new p145j0.a<>();
        f19563v = aVar;
        aVar.put("android.media.metadata.TITLE", 1);
        aVar.put("android.media.metadata.ARTIST", 1);
        aVar.put("android.media.metadata.DURATION", 0);
        aVar.put("android.media.metadata.ALBUM", 1);
        aVar.put("android.media.metadata.AUTHOR", 1);
        aVar.put("android.media.metadata.WRITER", 1);
        aVar.put("android.media.metadata.COMPOSER", 1);
        aVar.put("android.media.metadata.COMPILATION", 1);
        aVar.put("android.media.metadata.DATE", 1);
        aVar.put("android.media.metadata.YEAR", 0);
        aVar.put("android.media.metadata.GENRE", 1);
        aVar.put("android.media.metadata.TRACK_NUMBER", 0);
        aVar.put("android.media.metadata.NUM_TRACKS", 0);
        aVar.put("android.media.metadata.DISC_NUMBER", 0);
        aVar.put("android.media.metadata.ALBUM_ARTIST", 1);
        aVar.put("android.media.metadata.ART", 2);
        aVar.put("android.media.metadata.ART_URI", 1);
        aVar.put("android.media.metadata.ALBUM_ART", 2);
        aVar.put("android.media.metadata.ALBUM_ART_URI", 1);
        aVar.put("android.media.metadata.USER_RATING", 3);
        aVar.put("android.media.metadata.RATING", 3);
        aVar.put("android.media.metadata.DISPLAY_TITLE", 1);
        aVar.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        aVar.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        aVar.put("android.media.metadata.DISPLAY_ICON", 2);
        aVar.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        aVar.put("android.media.metadata.MEDIA_ID", 1);
        aVar.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        aVar.put("android.media.metadata.MEDIA_URI", 1);
        aVar.put("android.media.metadata.ADVERTISEMENT", 0);
        aVar.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        f19564w = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        f19565x = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        f19566y = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        CREATOR = new a();
    }

    j(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.f19567q = bundle2;
        MediaSessionCompat.a(bundle2);
    }

    public static j b(Object obj) {
        if (obj == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        MediaMetadata mediaMetadata = (MediaMetadata) obj;
        mediaMetadata.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        j jVarCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        jVarCreateFromParcel.f19568u = mediaMetadata;
        return jVarCreateFromParcel;
    }

    public boolean a(String str) {
        return this.f19567q.containsKey(str);
    }

    public Bitmap c(String str) {
        try {
            return (Bitmap) this.f19567q.getParcelable(str);
        } catch (Exception e10) {
            Log.w("MediaMetadata", "Failed to retrieve a key as Bitmap.", e10);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bundle g() {
        return new Bundle(this.f19567q);
    }

    public long i(String str) {
        return this.f19567q.getLong(str, 0L);
    }

    public Object p() {
        MediaMetadata mediaMetadata = this.f19568u;
        if (mediaMetadata != null) {
            return mediaMetadata;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            MediaMetadata mediaMetadata2 = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(parcelObtain);
            this.f19568u = mediaMetadata2;
            return mediaMetadata2;
        } finally {
            parcelObtain.recycle();
        }
    }

    public s r(String str) {
        try {
            return s.a(this.f19567q.getParcelable(str));
        } catch (Exception e10) {
            Log.w("MediaMetadata", "Failed to retrieve a key as Rating.", e10);
            return null;
        }
    }

    public String s(String str) {
        CharSequence charSequence = this.f19567q.getCharSequence(str);
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public CharSequence t(String str) {
        return this.f19567q.getCharSequence(str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeBundle(this.f19567q);
    }

    /* JADX INFO: compiled from: MediaMetadataCompat.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bundle f19569a;

        public b() {
            this.f19569a = new Bundle();
        }

        private Bitmap g(Bitmap bitmap, int i10) {
            float f10 = i10;
            float fMin = Math.min(f10 / bitmap.getWidth(), f10 / bitmap.getHeight());
            return Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), true);
        }

        public j a() {
            return new j(this.f19569a);
        }

        public b b(String str, Bitmap bitmap) {
            Integer num = j.f19563v.get(str);
            if (num == null || num.intValue() == 2) {
                this.f19569a.putParcelable(str, bitmap);
                return this;
            }
            throw new IllegalArgumentException("The " + str + " key cannot be used to put a Bitmap");
        }

        public b c(String str, long j10) {
            Integer num = j.f19563v.get(str);
            if (num == null || num.intValue() == 0) {
                this.f19569a.putLong(str, j10);
                return this;
            }
            throw new IllegalArgumentException("The " + str + " key cannot be used to put a long");
        }

        public b d(String str, s sVar) {
            Integer num = j.f19563v.get(str);
            if (num == null || num.intValue() == 3) {
                this.f19569a.putParcelable(str, (Parcelable) sVar.c());
                return this;
            }
            throw new IllegalArgumentException("The " + str + " key cannot be used to put a Rating");
        }

        public b e(String str, String str2) {
            Integer num = j.f19563v.get(str);
            if (num == null || num.intValue() == 1) {
                this.f19569a.putCharSequence(str, str2);
                return this;
            }
            throw new IllegalArgumentException("The " + str + " key cannot be used to put a String");
        }

        public b f(String str, CharSequence charSequence) {
            Integer num = j.f19563v.get(str);
            if (num == null || num.intValue() == 1) {
                this.f19569a.putCharSequence(str, charSequence);
                return this;
            }
            throw new IllegalArgumentException("The " + str + " key cannot be used to put a CharSequence");
        }

        public b(j jVar) {
            Bundle bundle = new Bundle(jVar.f19567q);
            this.f19569a = bundle;
            MediaSessionCompat.a(bundle);
        }

        public b(j jVar, int i10) {
            this(jVar);
            for (String str : this.f19569a.keySet()) {
                Object obj = this.f19569a.get(str);
                if (obj instanceof Bitmap) {
                    Bitmap bitmap = (Bitmap) obj;
                    if (bitmap.getHeight() > i10 || bitmap.getWidth() > i10) {
                        b(str, g(bitmap, i10));
                    }
                }
            }
        }
    }

    j(Parcel parcel) {
        this.f19567q = (Bundle) C1774a.f(parcel.readBundle(MediaSessionCompat.class.getClassLoader()));
    }
}
