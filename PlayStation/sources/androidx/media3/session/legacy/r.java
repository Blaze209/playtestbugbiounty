package androidx.media3.session.legacy;

import T8.AbstractC1093y;
import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p037c1.C1774a;

/* JADX INFO: compiled from: PlaybackStateCompat.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class r implements Parcelable {
    public static final Parcelable.Creator<r> CREATOR = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final long f19588A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    List<e> f19589B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final long f19590C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    final Bundle f19591D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private PlaybackState f19592E;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f19593q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final long f19594u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final long f19595v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final float f19596w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final long f19597x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final int f19598y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final CharSequence f19599z;

    /* JADX INFO: compiled from: PlaybackStateCompat.java */
    class a implements Parcelable.Creator<r> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public r createFromParcel(Parcel parcel) {
            return new r(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public r[] newArray(int i10) {
            return new r[i10];
        }
    }

    /* JADX INFO: compiled from: PlaybackStateCompat.java */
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

    /* JADX INFO: compiled from: PlaybackStateCompat.java */
    private static class c {
        static Bundle a(PlaybackState playbackState) {
            return playbackState.getExtras();
        }

        static void b(PlaybackState.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }
    }

    r(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, List<e> list, long j14, Bundle bundle) {
        this.f19593q = i10;
        this.f19594u = j10;
        this.f19595v = j11;
        this.f19596w = f10;
        this.f19597x = j12;
        this.f19598y = i11;
        this.f19599z = charSequence;
        this.f19588A = j13;
        this.f19589B = list == null ? AbstractC1093y.z() : new ArrayList(list);
        this.f19590C = j14;
        this.f19591D = bundle;
    }

    public static r a(Object obj) {
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        PlaybackState playbackState = (PlaybackState) obj;
        List<PlaybackState.CustomAction> listJ = b.j(playbackState);
        if (listJ != null) {
            arrayList = new ArrayList(listJ.size());
            for (PlaybackState.CustomAction customAction : listJ) {
                if (customAction != null) {
                    arrayList.add(e.a(customAction));
                }
            }
        }
        Bundle bundleA = c.a(playbackState);
        MediaSessionCompat.a(bundleA);
        r rVar = new r(b.r(playbackState), b.q(playbackState), b.i(playbackState), b.p(playbackState), b.g(playbackState), 0, b.k(playbackState), b.n(playbackState), arrayList, b.h(playbackState), bundleA);
        rVar.f19592E = playbackState;
        return rVar;
    }

    public int A() {
        return this.f19593q;
    }

    public long b() {
        return this.f19597x;
    }

    public long c() {
        return this.f19590C;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long g() {
        return this.f19595v;
    }

    public long i(Long l10) {
        return Math.max(0L, this.f19594u + ((long) (this.f19596w * (l10 != null ? l10.longValue() : SystemClock.elapsedRealtime() - this.f19588A))));
    }

    public List<e> p() {
        return this.f19589B;
    }

    public int r() {
        return this.f19598y;
    }

    public CharSequence s() {
        return this.f19599z;
    }

    public Bundle t() {
        return this.f19591D;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f19593q + ", position=" + this.f19594u + ", buffered position=" + this.f19595v + ", speed=" + this.f19596w + ", updated=" + this.f19588A + ", actions=" + this.f19597x + ", error code=" + this.f19598y + ", error message=" + this.f19599z + ", custom actions=" + this.f19589B + ", active item id=" + this.f19590C + "}";
    }

    public long w() {
        return this.f19588A;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f19593q);
        parcel.writeLong(this.f19594u);
        parcel.writeFloat(this.f19596w);
        parcel.writeLong(this.f19588A);
        parcel.writeLong(this.f19595v);
        parcel.writeLong(this.f19597x);
        TextUtils.writeToParcel(this.f19599z, parcel, i10);
        parcel.writeTypedList(this.f19589B);
        parcel.writeLong(this.f19590C);
        parcel.writeBundle(this.f19591D);
        parcel.writeInt(this.f19598y);
    }

    public float x() {
        return this.f19596w;
    }

    public Object y() {
        if (this.f19592E == null) {
            PlaybackState.Builder builderD = b.d();
            b.x(builderD, this.f19593q, this.f19594u, this.f19596w, this.f19588A);
            b.u(builderD, this.f19595v);
            b.s(builderD, this.f19597x);
            b.v(builderD, this.f19599z);
            Iterator<e> it = this.f19589B.iterator();
            while (it.hasNext()) {
                PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) it.next().c();
                if (customAction != null) {
                    b.a(builderD, customAction);
                }
            }
            b.t(builderD, this.f19590C);
            c.b(builderD, this.f19591D);
            this.f19592E = b.c(builderD);
        }
        return this.f19592E;
    }

    public long z() {
        return this.f19594u;
    }

    /* JADX INFO: compiled from: PlaybackStateCompat.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<e> f19600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f19602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f19603d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f19604e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f19605f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f19606g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f19607h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f19608i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f19609j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Bundle f19610k;

        public d() {
            this.f19600a = new ArrayList();
            this.f19609j = -1L;
        }

        public d a(e eVar) {
            if (eVar == null) {
                throw new IllegalArgumentException("You may not add a null CustomAction to PlaybackStateCompat");
            }
            this.f19600a.add(eVar);
            return this;
        }

        public r b() {
            return new r(this.f19601b, this.f19602c, this.f19603d, this.f19604e, this.f19605f, this.f19606g, this.f19607h, this.f19608i, this.f19600a, this.f19609j, this.f19610k);
        }

        public d c(long j10) {
            this.f19605f = j10;
            return this;
        }

        public d d(long j10) {
            this.f19609j = j10;
            return this;
        }

        public d e(long j10) {
            this.f19603d = j10;
            return this;
        }

        public d f(int i10, CharSequence charSequence) {
            this.f19606g = i10;
            this.f19607h = charSequence;
            return this;
        }

        public d g(Bundle bundle) {
            this.f19610k = bundle;
            return this;
        }

        public d h(int i10, long j10, float f10, long j11) {
            this.f19601b = i10;
            this.f19602c = j10;
            this.f19608i = j11;
            this.f19604e = f10;
            return this;
        }

        public d(r rVar) {
            ArrayList arrayList = new ArrayList();
            this.f19600a = arrayList;
            this.f19609j = -1L;
            this.f19601b = rVar.f19593q;
            this.f19602c = rVar.f19594u;
            this.f19604e = rVar.f19596w;
            this.f19608i = rVar.f19588A;
            this.f19603d = rVar.f19595v;
            this.f19605f = rVar.f19597x;
            this.f19606g = rVar.f19598y;
            this.f19607h = rVar.f19599z;
            List<e> list = rVar.f19589B;
            if (list != null) {
                arrayList.addAll(list);
            }
            this.f19609j = rVar.f19590C;
            this.f19610k = rVar.f19591D;
        }
    }

    /* JADX INFO: compiled from: PlaybackStateCompat.java */
    public static final class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f19611q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final CharSequence f19612u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f19613v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final Bundle f19614w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private PlaybackState.CustomAction f19615x;

        /* JADX INFO: compiled from: PlaybackStateCompat.java */
        class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        /* JADX INFO: compiled from: PlaybackStateCompat.java */
        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f19616a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final CharSequence f19617b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final int f19618c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Bundle f19619d;

            public b(String str, CharSequence charSequence, int i10) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(charSequence)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                if (i10 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f19616a = str;
                this.f19617b = charSequence;
                this.f19618c = i10;
            }

            public e a() {
                return new e(this.f19616a, this.f19617b, this.f19618c, this.f19619d);
            }

            public b b(Bundle bundle) {
                this.f19619d = bundle;
                return this;
            }
        }

        e(String str, CharSequence charSequence, int i10, Bundle bundle) {
            this.f19611q = str;
            this.f19612u = charSequence;
            this.f19613v = i10;
            this.f19614w = bundle;
        }

        public static e a(Object obj) {
            PlaybackState.CustomAction customAction = (PlaybackState.CustomAction) obj;
            Bundle bundleL = b.l(customAction);
            MediaSessionCompat.a(bundleL);
            e eVar = new e(b.f(customAction), b.o(customAction), b.m(customAction), bundleL);
            eVar.f19615x = customAction;
            return eVar;
        }

        public String b() {
            return this.f19611q;
        }

        public Object c() {
            PlaybackState.CustomAction customAction = this.f19615x;
            if (customAction != null) {
                return customAction;
            }
            PlaybackState.CustomAction.Builder builderE = b.e(this.f19611q, this.f19612u, this.f19613v);
            b.w(builderE, this.f19614w);
            return b.b(builderE);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Bundle g() {
            return this.f19614w;
        }

        public int i() {
            return this.f19613v;
        }

        public CharSequence p() {
            return this.f19612u;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f19612u) + ", mIcon=" + this.f19613v + ", mExtras=" + this.f19614w;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f19611q);
            TextUtils.writeToParcel(this.f19612u, parcel, i10);
            parcel.writeInt(this.f19613v);
            parcel.writeBundle(this.f19614w);
        }

        e(Parcel parcel) {
            this.f19611q = (String) C1774a.f(parcel.readString());
            this.f19612u = (CharSequence) C1774a.f((CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
            this.f19613v = parcel.readInt();
            this.f19614w = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    r(Parcel parcel) {
        this.f19593q = parcel.readInt();
        this.f19594u = parcel.readLong();
        this.f19596w = parcel.readFloat();
        this.f19588A = parcel.readLong();
        this.f19595v = parcel.readLong();
        this.f19597x = parcel.readLong();
        this.f19599z = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        List<e> listCreateTypedArrayList = parcel.createTypedArrayList(e.CREATOR);
        this.f19589B = listCreateTypedArrayList == null ? AbstractC1093y.z() : listCreateTypedArrayList;
        this.f19590C = parcel.readLong();
        this.f19591D = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f19598y = parcel.readInt();
    }
}
