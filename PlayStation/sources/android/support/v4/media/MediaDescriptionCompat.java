package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Uri f13538A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private MediaDescription f13539B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f13540q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final CharSequence f13541u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final CharSequence f13542v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final CharSequence f13543w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Bitmap f13544x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Uri f13545y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Bundle f13546z;

    class a implements Parcelable.Creator<MediaDescriptionCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    private static class b {
        static MediaDescription a(MediaDescription.Builder builder) {
            return builder.build();
        }

        static MediaDescription.Builder b() {
            return new MediaDescription.Builder();
        }

        static CharSequence c(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        static Bundle d(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        static Bitmap e(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        static Uri f(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        static String g(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        static CharSequence h(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        static CharSequence i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        static void j(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        static void k(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        static void l(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        static void m(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        static void n(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        static void o(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        static void p(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    private static class c {
        static Uri a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        static void b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f13547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f13548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f13549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f13550d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f13551e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f13552f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f13553g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f13554h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f13547a, this.f13548b, this.f13549c, this.f13550d, this.f13551e, this.f13552f, this.f13553g, this.f13554h);
        }

        public d b(CharSequence charSequence) {
            this.f13550d = charSequence;
            return this;
        }

        public d c(Bundle bundle) {
            this.f13553g = bundle;
            return this;
        }

        public d d(Bitmap bitmap) {
            this.f13551e = bitmap;
            return this;
        }

        public d e(Uri uri) {
            this.f13552f = uri;
            return this;
        }

        public d f(String str) {
            this.f13547a = str;
            return this;
        }

        public d g(Uri uri) {
            this.f13554h = uri;
            return this;
        }

        public d h(CharSequence charSequence) {
            this.f13549c = charSequence;
            return this;
        }

        public d i(CharSequence charSequence) {
            this.f13548b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f13540q = str;
        this.f13541u = charSequence;
        this.f13542v = charSequence2;
        this.f13543w = charSequence3;
        this.f13544x = bitmap;
        this.f13545y = uri;
        this.f13546z = bundle;
        this.f13538A = uri2;
    }

    public static MediaDescriptionCompat a(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        d dVar = new d();
        MediaDescription mediaDescription = (MediaDescription) obj;
        dVar.f(b.g(mediaDescription));
        dVar.i(b.i(mediaDescription));
        dVar.h(b.h(mediaDescription));
        dVar.b(b.c(mediaDescription));
        dVar.d(b.e(mediaDescription));
        dVar.e(b.f(mediaDescription));
        Bundle bundleD = b.d(mediaDescription);
        if (bundleD != null) {
            bundleD = MediaSessionCompat.c(bundleD);
        }
        Uri uri = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri == null) {
            bundle = bundleD;
        } else if (!bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleD.size() != 2) {
            bundleD.remove("android.support.v4.media.description.MEDIA_URI");
            bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleD;
        }
        dVar.c(bundle);
        if (uri != null) {
            dVar.g(uri);
        } else {
            dVar.g(c.a(mediaDescription));
        }
        MediaDescriptionCompat mediaDescriptionCompatA = dVar.a();
        mediaDescriptionCompatA.f13539B = mediaDescription;
        return mediaDescriptionCompatA;
    }

    public CharSequence b() {
        return this.f13543w;
    }

    public Bundle c() {
        return this.f13546z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bitmap g() {
        return this.f13544x;
    }

    public Uri i() {
        return this.f13545y;
    }

    public Object p() {
        MediaDescription mediaDescription = this.f13539B;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderB = b.b();
        b.n(builderB, this.f13540q);
        b.p(builderB, this.f13541u);
        b.o(builderB, this.f13542v);
        b.j(builderB, this.f13543w);
        b.l(builderB, this.f13544x);
        b.m(builderB, this.f13545y);
        b.k(builderB, this.f13546z);
        c.b(builderB, this.f13538A);
        MediaDescription mediaDescriptionA = b.a(builderB);
        this.f13539B = mediaDescriptionA;
        return mediaDescriptionA;
    }

    public String r() {
        return this.f13540q;
    }

    public Uri s() {
        return this.f13538A;
    }

    public CharSequence t() {
        return this.f13542v;
    }

    public String toString() {
        return ((Object) this.f13541u) + ", " + ((Object) this.f13542v) + ", " + ((Object) this.f13543w);
    }

    public CharSequence w() {
        return this.f13541u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ((MediaDescription) p()).writeToParcel(parcel, i10);
    }
}
