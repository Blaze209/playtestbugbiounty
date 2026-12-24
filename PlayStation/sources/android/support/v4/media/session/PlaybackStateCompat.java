package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final long f13621A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    List<CustomAction> f13622B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final long f13623C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final Bundle f13624D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private PlaybackState f13625E;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f13626q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final long f13627u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final long f13628v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final float f13629w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final long f13630x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final int f13631y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final CharSequence f13632z;

    class a implements Parcelable.Creator<PlaybackStateCompat> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    private static class b {
        static void a(PlaybackState.Builder builder, PlaybackState.CustomAction customAction) {
            builder.addCustomAction(customAction);
        }

        static PlaybackState.CustomAction b(PlaybackState.CustomAction.Builder builder) {
            return builder.build();
        }

        static PlaybackState c(PlaybackState.Builder builder) {
            return builder.build();
        }

        static PlaybackState.Builder d() {
            return new PlaybackState.Builder();
        }

        static PlaybackState.CustomAction.Builder e(String str, CharSequence charSequence, int i10) {
            return new PlaybackState.CustomAction.Builder(str, charSequence, i10);
        }

        static String f(PlaybackState.CustomAction customAction) {
            return customAction.getAction();
        }

        static long g(PlaybackState playbackState) {
            return playbackState.getActions();
        }

        static long h(PlaybackState playbackState) {
            return playbackState.getActiveQueueItemId();
        }

        static long i(PlaybackState playbackState) {
            return playbackState.getBufferedPosition();
        }

        static List<PlaybackState.CustomAction> j(PlaybackState playbackState) {
            return playbackState.getCustomActions();
        }

        static CharSequence k(PlaybackState playbackState) {
            return playbackState.getErrorMessage();
        }

        static Bundle l(PlaybackState.CustomAction customAction) {
            return customAction.getExtras();
        }

        static int m(PlaybackState.CustomAction customAction) {
            return customAction.getIcon();
        }

        static long n(PlaybackState playbackState) {
            return playbackState.getLastPositionUpdateTime();
        }

        static CharSequence o(PlaybackState.CustomAction customAction) {
            return customAction.getName();
        }

        static float p(PlaybackState playbackState) {
            return playbackState.getPlaybackSpeed();
        }

        static long q(PlaybackState playbackState) {
            return playbackState.getPosition();
        }

        static int r(PlaybackState playbackState) {
            return playbackState.getState();
        }

        static void s(PlaybackState.Builder builder, long j10) {
            builder.setActions(j10);
        }

        static void t(PlaybackState.Builder builder, long j10) {
            builder.setActiveQueueItemId(j10);
        }

        static void u(PlaybackState.Builder builder, long j10) {
            builder.setBufferedPosition(j10);
        }

        static void v(PlaybackState.Builder builder, CharSequence charSequence) {
            builder.setErrorMessage(charSequence);
        }

        static void w(PlaybackState.CustomAction.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        static void x(PlaybackState.Builder builder, int i10, long j10, float f10, long j11) {
            builder.setState(i10, j10, f10, j11);
        }
    }

    private static class c {
        static Bundle a(PlaybackState playbackState) {
            return playbackState.getExtras();
        }

        static void b(PlaybackState.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<CustomAction> f13638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f13639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f13640c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f13641d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f13642e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f13643f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f13644g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f13645h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f13646i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f13647j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Bundle f13648k;

        public d(PlaybackStateCompat playbackStateCompat) {
            ArrayList arrayList = new ArrayList();
            this.f13638a = arrayList;
            this.f13647j = -1L;
            this.f13639b = playbackStateCompat.f13626q;
            this.f13640c = playbackStateCompat.f13627u;
            this.f13642e = playbackStateCompat.f13629w;
            this.f13646i = playbackStateCompat.f13621A;
            this.f13641d = playbackStateCompat.f13628v;
            this.f13643f = playbackStateCompat.f13630x;
            this.f13644g = playbackStateCompat.f13631y;
            this.f13645h = playbackStateCompat.f13632z;
            List<CustomAction> list = playbackStateCompat.f13622B;
            if (list != null) {
                arrayList.addAll(list);
            }
            this.f13647j = playbackStateCompat.f13623C;
            this.f13648k = playbackStateCompat.f13624D;
        }

        public PlaybackStateCompat a() {
            return new PlaybackStateCompat(this.f13639b, this.f13640c, this.f13641d, this.f13642e, this.f13643f, this.f13644g, this.f13645h, this.f13646i, this.f13638a, this.f13647j, this.f13648k);
        }

        public d b(int i10, long j10, float f10, long j11) {
            this.f13639b = i10;
            this.f13640c = j10;
            this.f13646i = j11;
            this.f13642e = f10;
            return this;
        }
    }

    PlaybackStateCompat(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, List<CustomAction> list, long j14, Bundle bundle) {
        this.f13626q = i10;
        this.f13627u = j10;
        this.f13628v = j11;
        this.f13629w = f10;
        this.f13630x = j12;
        this.f13631y = i11;
        this.f13632z = charSequence;
        this.f13621A = j13;
        this.f13622B = new ArrayList(list);
        this.f13623C = j14;
        this.f13624D = bundle;
    }

    public static PlaybackStateCompat a(Object obj) {
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        PlaybackState playbackState = (PlaybackState) obj;
        List<PlaybackState.CustomAction> listJ = b.j(playbackState);
        if (listJ != null) {
            arrayList = new ArrayList(listJ.size());
            Iterator<PlaybackState.CustomAction> it = listJ.iterator();
            while (it.hasNext()) {
                arrayList.add(CustomAction.a(it.next()));
            }
        }
        Bundle bundleA = c.a(playbackState);
        MediaSessionCompat.a(bundleA);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(b.r(playbackState), b.q(playbackState), b.i(playbackState), b.p(playbackState), b.g(playbackState), 0, b.k(playbackState), b.n(playbackState), arrayList, b.h(playbackState), bundleA);
        playbackStateCompat.f13625E = playbackState;
        return playbackStateCompat;
    }

    public long b() {
        return this.f13621A;
    }

    public float c() {
        return this.f13629w;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long g() {
        return this.f13627u;
    }

    public int i() {
        return this.f13626q;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f13626q + ", position=" + this.f13627u + ", buffered position=" + this.f13628v + ", speed=" + this.f13629w + ", updated=" + this.f13621A + ", actions=" + this.f13630x + ", error code=" + this.f13631y + ", error message=" + this.f13632z + ", custom actions=" + this.f13622B + ", active item id=" + this.f13623C + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f13626q);
        parcel.writeLong(this.f13627u);
        parcel.writeFloat(this.f13629w);
        parcel.writeLong(this.f13621A);
        parcel.writeLong(this.f13628v);
        parcel.writeLong(this.f13630x);
        TextUtils.writeToParcel(this.f13632z, parcel, i10);
        parcel.writeTypedList(this.f13622B);
        parcel.writeLong(this.f13623C);
        parcel.writeBundle(this.f13624D);
        parcel.writeInt(this.f13631y);
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f13633q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final CharSequence f13634u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f13635v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final Bundle f13636w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private PlaybackState.CustomAction f13637x;

        class a implements Parcelable.Creator<CustomAction> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        CustomAction(String str, CharSequence charSequence, int i10, Bundle bundle) {
            this.f13633q = str;
            this.f13634u = charSequence;
            this.f13635v = i10;
            this.f13636w = bundle;
        }

        public static CustomAction a(Object obj) {
            if (obj == null) {
                return null;
            }
            PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
            Bundle bundleL = b.l(customAction);
            MediaSessionCompat.a(bundleL);
            CustomAction customAction2 = new CustomAction(b.f(customAction), b.o(customAction), b.m(customAction), bundleL);
            customAction2.f13637x = customAction;
            return customAction2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f13634u) + ", mIcon=" + this.f13635v + ", mExtras=" + this.f13636w;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f13633q);
            TextUtils.writeToParcel(this.f13634u, parcel, i10);
            parcel.writeInt(this.f13635v);
            parcel.writeBundle(this.f13636w);
        }

        CustomAction(Parcel parcel) {
            this.f13633q = parcel.readString();
            this.f13634u = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f13635v = parcel.readInt();
            this.f13636w = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f13626q = parcel.readInt();
        this.f13627u = parcel.readLong();
        this.f13629w = parcel.readFloat();
        this.f13621A = parcel.readLong();
        this.f13628v = parcel.readLong();
        this.f13630x = parcel.readLong();
        this.f13632z = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f13622B = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f13623C = parcel.readLong();
        this.f13624D = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f13631y = parcel.readInt();
    }
}
