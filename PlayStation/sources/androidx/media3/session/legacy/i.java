package androidx.media3.session.legacy;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p037c1.C1774a;

/* JADX INFO: compiled from: MediaDescriptionCompat.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Uri f19546A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private MediaDescription f19547B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f19548q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final CharSequence f19549u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final CharSequence f19550v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final CharSequence f19551w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Bitmap f19552x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Uri f19553y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Bundle f19554z;

    /* JADX INFO: compiled from: MediaDescriptionCompat.java */
    class a implements Parcelable.Creator<i> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i createFromParcel(Parcel parcel) {
            return (i) C1774a.f(i.a(MediaDescription.CREATOR.createFromParcel(parcel)));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i[] newArray(int i10) {
            return new i[i10];
        }
    }

    /* JADX INFO: compiled from: MediaDescriptionCompat.java */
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

    /* JADX INFO: compiled from: MediaDescriptionCompat.java */
    private static class c {
        static Uri a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        static void b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    /* JADX INFO: compiled from: MediaDescriptionCompat.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f19556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f19557c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f19558d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f19559e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f19560f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f19561g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f19562h;

        public i a() {
            return new i(this.f19555a, this.f19556b, this.f19557c, this.f19558d, this.f19559e, this.f19560f, this.f19561g, this.f19562h);
        }

        public d b(CharSequence charSequence) {
            this.f19558d = charSequence;
            return this;
        }

        public d c(Bundle bundle) {
            this.f19561g = bundle;
            return this;
        }

        public d d(Bitmap bitmap) {
            this.f19559e = bitmap;
            return this;
        }

        public d e(Uri uri) {
            this.f19560f = uri;
            return this;
        }

        public d f(String str) {
            this.f19555a = str;
            return this;
        }

        public d g(Uri uri) {
            this.f19562h = uri;
            return this;
        }

        public d h(CharSequence charSequence) {
            this.f19557c = charSequence;
            return this;
        }

        public d i(CharSequence charSequence) {
            this.f19556b = charSequence;
            return this;
        }
    }

    i(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f19548q = str;
        this.f19549u = charSequence;
        this.f19550v = charSequence2;
        this.f19551w = charSequence3;
        this.f19552x = bitmap;
        this.f19553y = uri;
        this.f19554z = bundle;
        this.f19546A = uri2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0073  */
    public static i a(Object obj) {
        Uri uri;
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
        Bundle bundleW = MediaSessionCompat.w(b.d(mediaDescription));
        if (bundleW != null) {
            bundleW = new Bundle(bundleW);
        }
        if (bundleW != null) {
            uri = (Uri) bundleW.getParcelable("android.support.v4.media.description.MEDIA_URI");
            if (uri != null) {
                if (!bundleW.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleW.size() != 2) {
                    bundleW.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleW.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                }
            }
            dVar.c(bundle);
            if (uri != null) {
                dVar.g(uri);
            } else {
                dVar.g(c.a(mediaDescription));
            }
            i iVarA = dVar.a();
            iVarA.f19547B = mediaDescription;
            return iVarA;
        }
        uri = null;
        bundle = bundleW;
        dVar.c(bundle);
        if (uri != null) {
            dVar.g(uri);
        } else {
            dVar.g(c.a(mediaDescription));
        }
        i iVarA2 = dVar.a();
        iVarA2.f19547B = mediaDescription;
        return iVarA2;
    }

    public CharSequence b() {
        return this.f19551w;
    }

    public Bundle c() {
        return this.f19554z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bitmap g() {
        return this.f19552x;
    }

    public Uri i() {
        return this.f19553y;
    }

    public Object p() {
        MediaDescription mediaDescription = this.f19547B;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderB = b.b();
        b.n(builderB, this.f19548q);
        b.p(builderB, this.f19549u);
        b.o(builderB, this.f19550v);
        b.j(builderB, this.f19551w);
        b.l(builderB, this.f19552x);
        b.m(builderB, this.f19553y);
        b.k(builderB, this.f19554z);
        c.b(builderB, this.f19546A);
        MediaDescription mediaDescriptionA = b.a(builderB);
        this.f19547B = mediaDescriptionA;
        return mediaDescriptionA;
    }

    public String r() {
        return this.f19548q;
    }

    public Uri s() {
        return this.f19546A;
    }

    public CharSequence t() {
        return this.f19550v;
    }

    public String toString() {
        return ((Object) this.f19549u) + ", " + ((Object) this.f19550v) + ", " + ((Object) this.f19551w);
    }

    public CharSequence w() {
        return this.f19549u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ((MediaDescription) p()).writeToParcel(parcel, i10);
    }
}
