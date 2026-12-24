package android.support.v4.media.session;

import D2.b;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class MediaSessionCompat {

    @SuppressLint({"BanParcelableUsage"})
    static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        ResultReceiver f13611q;

        class a implements Parcelable.Creator<ResultReceiverWrapper> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper[] newArray(int i10) {
                return new ResultReceiverWrapper[i10];
            }
        }

        ResultReceiverWrapper(Parcel parcel) {
            this.f13611q = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.f13611q.writeToParcel(parcel, i10);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f13612q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final Object f13613u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private IMediaSession f13614v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private b f13615w;

        class a implements Parcelable.Creator<Token> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Token createFromParcel(Parcel parcel) {
                return new Token(parcel.readParcelable(null));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Token[] newArray(int i10) {
                return new Token[i10];
            }
        }

        Token(Object obj) {
            this(obj, null, null);
        }

        public IMediaSession a() {
            IMediaSession iMediaSession;
            synchronized (this.f13612q) {
                iMediaSession = this.f13614v;
            }
            return iMediaSession;
        }

        public void b(IMediaSession iMediaSession) {
            synchronized (this.f13612q) {
                this.f13614v = iMediaSession;
            }
        }

        public void c(b bVar) {
            synchronized (this.f13612q) {
                this.f13615w = bVar;
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            Object obj2 = this.f13613u;
            if (obj2 == null) {
                return token.f13613u == null;
            }
            Object obj3 = token.f13613u;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.f13613u;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable((Parcelable) this.f13613u, i10);
        }

        Token(Object obj, IMediaSession iMediaSession, b bVar) {
            this.f13612q = new Object();
            this.f13613u = obj;
            this.f13614v = iMediaSession;
            this.f13615w = bVar;
        }
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    static PlaybackStateCompat b(PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat) {
        long j10;
        if (playbackStateCompat == null) {
            return playbackStateCompat;
        }
        long jC = -1;
        if (playbackStateCompat.g() == -1) {
            return playbackStateCompat;
        }
        if (playbackStateCompat.i() != 3 && playbackStateCompat.i() != 4 && playbackStateCompat.i() != 5) {
            return playbackStateCompat;
        }
        long jB = playbackStateCompat.b();
        if (jB <= 0) {
            return playbackStateCompat;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jC2 = ((long) (playbackStateCompat.c() * (jElapsedRealtime - jB))) + playbackStateCompat.g();
        if (mediaMetadataCompat != null && mediaMetadataCompat.a("android.media.metadata.DURATION")) {
            jC = mediaMetadataCompat.c("android.media.metadata.DURATION");
        }
        if (jC < 0 || jC2 <= jC) {
            j10 = jC2 < 0 ? 0L : jC2;
        } else {
            j10 = jC;
        }
        return new PlaybackStateCompat.d(playbackStateCompat).b(playbackStateCompat.i(), j10, playbackStateCompat.c(), jElapsedRealtime).a();
    }

    public static Bundle c(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        a(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final MediaDescriptionCompat f13608q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final long f13609u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private MediaSession.QueueItem f13610v;

        class a implements Parcelable.Creator<QueueItem> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public QueueItem[] newArray(int i10) {
                return new QueueItem[i10];
            }
        }

        private static class b {
            static MediaSession.QueueItem a(MediaDescription mediaDescription, long j10) {
                return new MediaSession.QueueItem(mediaDescription, j10);
            }

            static MediaDescription b(MediaSession.QueueItem queueItem) {
                return queueItem.getDescription();
            }

            static long c(MediaSession.QueueItem queueItem) {
                return queueItem.getQueueId();
            }
        }

        private QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j10) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (j10 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.f13608q = mediaDescriptionCompat;
            this.f13609u = j10;
            this.f13610v = queueItem;
        }

        public static QueueItem a(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
            return new QueueItem(queueItem, MediaDescriptionCompat.a(b.b(queueItem)), b.c(queueItem));
        }

        public static List<QueueItem> b(List<?> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(a(it.next()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.f13608q + ", Id=" + this.f13609u + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.f13608q.writeToParcel(parcel, i10);
            parcel.writeLong(this.f13609u);
        }

        QueueItem(Parcel parcel) {
            this.f13608q = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.f13609u = parcel.readLong();
        }
    }

    static class MediaSessionImplApi21 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f13574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Bundle f13575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final RemoteCallbackList<IMediaControllerCallback> f13576c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        PlaybackStateCompat f13577d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        MediaMetadataCompat f13578e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f13579f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f13580g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f13581h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f13582i;

        private static class ExtraSession extends IMediaSession.Stub {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final AtomicReference<MediaSessionImplApi21> f13583q;

            @Override // android.support.v4.media.session.IMediaSession
            public boolean B() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void B2(RatingCompat ratingCompat, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PendingIntent C() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void C1(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f13583q.get();
                if (mediaSessionImplApi21 == null) {
                    return;
                }
                mediaSessionImplApi21.f13576c.unregister(iMediaControllerCallback);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (mediaSessionImplApi21.f13574a) {
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void D(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void E2(MediaDescriptionCompat mediaDescriptionCompat, int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void F0(RatingCompat ratingCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void H(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle I() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f13583q.get();
                if (mediaSessionImplApi21.f13575b == null) {
                    return null;
                }
                return new Bundle(mediaSessionImplApi21.f13575b);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void K(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void L(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void N() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void O(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean R(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void U(int i10, int i11, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void U0(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void W(boolean z10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void W0(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void a() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void a0(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat b() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f13583q.get();
                if (mediaSessionImplApi21 != null) {
                    return MediaSessionCompat.b(mediaSessionImplApi21.f13577d, mediaSessionImplApi21.f13578e);
                }
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void c() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void d(float f10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void e() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void f(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void f0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public long g() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle getExtras() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat getMetadata() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int h() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f13583q.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.f13581h;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String i() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void j(long j10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void j0(long j10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo l0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void l3(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int m() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f13583q.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.f13579f;
                }
                return 0;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public CharSequence n() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void next() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String o() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void previous() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int q() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f13583q.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.f13582i;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean r() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f13583q.get();
                return mediaSessionImplApi21 != null && mediaSessionImplApi21.f13580g;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public List<QueueItem> s() {
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void stop() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void u(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void w(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void w0(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f13583q.get();
                if (mediaSessionImplApi21 == null) {
                    return;
                }
                mediaSessionImplApi21.f13576c.register(iMediaControllerCallback, new Y0.a("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
                synchronized (mediaSessionImplApi21.f13574a) {
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean x() {
                return false;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void y(int i10, int i11, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void z(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void k0(boolean z10) {
            }
        }
    }

    static class MediaSessionImplBase {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f13584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f13585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AudioManager f13586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Object f13587d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final RemoteCallbackList<IMediaControllerCallback> f13588e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f13589f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        MediaMetadataCompat f13590g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PlaybackStateCompat f13591h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        PendingIntent f13592i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        List<QueueItem> f13593j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f13594k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f13595l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f13596m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f13597n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f13598o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Bundle f13599p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f13600q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f13601r;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f13605a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Bundle f13606b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final ResultReceiver f13607c;

            public a(String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f13605a = str;
                this.f13606b = bundle;
                this.f13607c = resultReceiver;
            }
        }

        void a(int i10, int i11) {
            if (this.f13600q == 2) {
                return;
            }
            this.f13586c.adjustStreamVolume(this.f13601r, i10, i11);
        }

        String b(int i10) {
            String nameForUid = this.f13584a.getPackageManager().getNameForUid(i10);
            return TextUtils.isEmpty(nameForUid) ? "android.media.session.MediaController" : nameForUid;
        }

        void c(int i10, int i11, int i12, Object obj, Bundle bundle) {
            synchronized (this.f13587d) {
            }
        }

        void d(int i10, int i11) {
            if (this.f13600q == 2) {
                return;
            }
            this.f13586c.setStreamVolume(this.f13601r, i10, i11);
        }

        static class MediaSessionStub extends IMediaSession.Stub {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final AtomicReference<MediaSessionImplBase> f13602q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private final String f13603u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private final String f13604v;

            @Override // android.support.v4.media.session.IMediaSession
            public boolean B() {
                return true;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void B2(RatingCompat ratingCompat, Bundle bundle) {
                G4(31, ratingCompat, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PendingIntent C() {
                PendingIntent pendingIntent;
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f13587d) {
                    pendingIntent = mediaSessionImplBase.f13592i;
                }
                return pendingIntent;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void C1(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase == null) {
                    return;
                }
                mediaSessionImplBase.f13588e.unregister(iMediaControllerCallback);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (mediaSessionImplBase.f13587d) {
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void D(String str, Bundle bundle) {
                G4(5, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void E2(MediaDescriptionCompat mediaDescriptionCompat, int i10) {
                F4(26, mediaDescriptionCompat, i10, null);
            }

            void E4(int i10, Object obj) {
                F4(i10, obj, 0, null);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void F0(RatingCompat ratingCompat) {
                E4(19, ratingCompat);
            }

            void F4(int i10, Object obj, int i11, Bundle bundle) {
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.c(i10, i11, 0, obj, bundle);
                }
            }

            void G4(int i10, Object obj, Bundle bundle) {
                F4(i10, obj, 0, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void H(String str, Bundle bundle) {
                G4(4, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle I() {
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase == null || mediaSessionImplBase.f13585b == null) {
                    return null;
                }
                return new Bundle(mediaSessionImplBase.f13585b);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void K(String str, Bundle bundle) {
                G4(8, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void L(String str, Bundle bundle) {
                G4(9, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void N() {
                h0(16);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void O(Uri uri, Bundle bundle) {
                G4(10, uri, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean R(KeyEvent keyEvent) {
                E4(21, keyEvent);
                return true;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void U(int i10, int i11, String str) {
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.a(i10, i11);
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void U0(MediaDescriptionCompat mediaDescriptionCompat) {
                E4(27, mediaDescriptionCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void W(boolean z10) {
                E4(29, Boolean.valueOf(z10));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void W0(MediaDescriptionCompat mediaDescriptionCompat) {
                E4(25, mediaDescriptionCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void a() {
                h0(12);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void a0(int i10) {
                o0(28, i10);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public PlaybackStateCompat b() {
                PlaybackStateCompat playbackStateCompat;
                MediaMetadataCompat mediaMetadataCompat;
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f13587d) {
                    playbackStateCompat = mediaSessionImplBase.f13591h;
                    mediaMetadataCompat = mediaSessionImplBase.f13590g;
                }
                return MediaSessionCompat.b(playbackStateCompat, mediaMetadataCompat);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void c() {
                h0(3);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void d(float f10) {
                E4(32, Float.valueOf(f10));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void e() {
                h0(7);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void f(int i10) {
                o0(23, i10);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void f0() {
                h0(17);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public long g() {
                long j10;
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase == null) {
                    return 0L;
                }
                synchronized (mediaSessionImplBase.f13587d) {
                    j10 = mediaSessionImplBase.f13589f;
                }
                return j10;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public Bundle getExtras() {
                Bundle bundle;
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f13587d) {
                    bundle = mediaSessionImplBase.f13599p;
                }
                return bundle;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public MediaMetadataCompat getMetadata() {
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f13590g;
                }
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int h() {
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f13597n;
                }
                return -1;
            }

            void h0(int i10) {
                F4(i10, null, 0, null);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String i() {
                return this.f13603u;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void j(long j10) {
                E4(18, Long.valueOf(j10));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void j0(long j10) {
                E4(11, Long.valueOf(j10));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public ParcelableVolumeInfo l0() {
                ParcelableVolumeInfo parcelableVolumeInfo;
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f13587d) {
                    try {
                        int i10 = mediaSessionImplBase.f13600q;
                        int i11 = mediaSessionImplBase.f13601r;
                        if (i10 == 2) {
                            throw null;
                        }
                        parcelableVolumeInfo = new ParcelableVolumeInfo(i10, i11, 2, mediaSessionImplBase.f13586c.getStreamMaxVolume(i11), mediaSessionImplBase.f13586c.getStreamVolume(i11));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return parcelableVolumeInfo;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void l3(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                E4(1, new a(str, bundle, resultReceiverWrapper == null ? null : resultReceiverWrapper.f13611q));
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int m() {
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f13595l;
                }
                return 0;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public CharSequence n() {
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f13594k;
                }
                return null;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void next() {
                h0(14);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public String o() {
                return this.f13604v;
            }

            void o0(int i10, int i11) {
                F4(i10, null, i11, null);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void previous() {
                h0(15);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public int q() {
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f13598o;
                }
                return -1;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean r() {
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                return mediaSessionImplBase != null && mediaSessionImplBase.f13596m;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public List<QueueItem> s() {
                List<QueueItem> list;
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f13587d) {
                    list = mediaSessionImplBase.f13593j;
                }
                return list;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void stop() {
                h0(13);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void u(int i10) {
                o0(30, i10);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void w(String str, Bundle bundle) {
                G4(20, str, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void w0(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase == null) {
                    try {
                        iMediaControllerCallback.V();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                int callingPid = Binder.getCallingPid();
                int callingUid = Binder.getCallingUid();
                mediaSessionImplBase.f13588e.register(iMediaControllerCallback, new Y0.a(mediaSessionImplBase.b(callingUid), callingPid, callingUid));
                synchronized (mediaSessionImplBase.f13587d) {
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public boolean x() {
                return false;
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void y(int i10, int i11, String str) {
                MediaSessionImplBase mediaSessionImplBase = this.f13602q.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.d(i10, i11);
                }
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void z(Uri uri, Bundle bundle) {
                G4(6, uri, bundle);
            }

            @Override // android.support.v4.media.session.IMediaSession
            public void k0(boolean z10) {
            }
        }
    }
}
