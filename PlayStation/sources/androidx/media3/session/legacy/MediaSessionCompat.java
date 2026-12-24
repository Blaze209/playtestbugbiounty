package androidx.media3.session.legacy;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.RemoteControlClient;
import android.media.VolumeProvider;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p037c1.C1774a;

/* JADX INFO: loaded from: classes.dex */
public class MediaSessionCompat {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static int f19330d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f19331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaControllerCompat f19332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<g> f19333c;

    class a extends b {
        a() {
        }
    }

    interface c {
        void a(int i10);

        r b();

        boolean c();

        j d();

        String e();

        void f(int i10);

        void g(PendingIntent pendingIntent);

        void h(t tVar);

        void i(int i10);

        void j(CharSequence charSequence);

        b k();

        void l(PendingIntent pendingIntent);

        void m(r rVar);

        void n(int i10);

        void o(List<h> list);

        void p(androidx.media3.session.legacy.j jVar);

        void q(boolean z10);

        void r(b bVar, Handler handler);

        void release();

        Object s();

        void t(m.e eVar);

        void u(int i10);

        m.e v();
    }

    static class d extends MediaSessionImplApi21 {
        d(Context context, String str, D2.b bVar, Bundle bundle) {
            super(context, str, bVar, bundle);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.MediaSessionImplApi21, androidx.media3.session.legacy.MediaSessionCompat.c
        public void n(int i10) {
            this.f19334a.setRatingType(i10);
        }
    }

    static class f extends e {
        f(Context context, String str, D2.b bVar, Bundle bundle) {
            super(context, str, bVar, bundle);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.MediaSessionImplApi21
        public MediaSession w(Context context, String str, Bundle bundle) {
            return l.a(context, str, bundle);
        }
    }

    public interface g {
        void a();
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class h implements Parcelable {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final androidx.media3.session.legacy.i f19395q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final long f19396u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private MediaSession.QueueItem f19397v;

        class a implements Parcelable.Creator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i10) {
                return new h[i10];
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

        public h(androidx.media3.session.legacy.i iVar, long j10) {
            this(null, iVar, j10);
        }

        public static h a(Object obj) {
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
            return new h(queueItem, androidx.media3.session.legacy.i.a(b.b(queueItem)), b.c(queueItem));
        }

        public static List<h> b(List<? extends Object> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<? extends Object> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(a(it.next()));
            }
            return arrayList;
        }

        public androidx.media3.session.legacy.i c() {
            return this.f19395q;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public long g() {
            return this.f19396u;
        }

        public Object i() {
            MediaSession.QueueItem queueItem = this.f19397v;
            if (queueItem != null) {
                return queueItem;
            }
            MediaSession.QueueItem queueItemA = b.a((MediaDescription) this.f19395q.p(), this.f19396u);
            this.f19397v = queueItemA;
            return queueItemA;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.f19395q + ", Id=" + this.f19396u + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.f19395q.writeToParcel(parcel, i10);
            parcel.writeLong(this.f19396u);
        }

        private h(MediaSession.QueueItem queueItem, androidx.media3.session.legacy.i iVar, long j10) {
            if (iVar == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (j10 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.f19395q = iVar;
            this.f19396u = j10;
            this.f19397v = queueItem;
        }

        h(Parcel parcel) {
            this.f19395q = androidx.media3.session.legacy.i.CREATOR.createFromParcel(parcel);
            this.f19396u = parcel.readLong();
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    static final class i implements Parcelable {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        ResultReceiver f19398q;

        class a implements Parcelable.Creator<i> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        i(Parcel parcel) {
            this.f19398q = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.f19398q.writeToParcel(parcel, i10);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class j implements Parcelable {
        public static final Parcelable.Creator<j> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f19399q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final Object f19400u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private IMediaSession f19401v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private D2.b f19402w;

        class a implements Parcelable.Creator<j> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public j createFromParcel(Parcel parcel) {
                return new j(C1774a.f(parcel.readParcelable(null)));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public j[] newArray(int i10) {
                return new j[i10];
            }
        }

        j(Object obj) {
            this(obj, null, null);
        }

        public static j a(Object obj) {
            return b(obj, null);
        }

        static j b(Object obj, IMediaSession iMediaSession) {
            C1774a.h(obj != null);
            if (obj instanceof MediaSession.Token) {
                return new j(obj, iMediaSession);
            }
            throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
        }

        IMediaSession c() {
            IMediaSession iMediaSession;
            synchronized (this.f19399q) {
                iMediaSession = this.f19401v;
            }
            return iMediaSession;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            Object obj2 = this.f19400u;
            if (obj2 == null) {
                return jVar.f19400u == null;
            }
            Object obj3 = jVar.f19400u;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public D2.b g() {
            D2.b bVar;
            synchronized (this.f19399q) {
                bVar = this.f19402w;
            }
            return bVar;
        }

        public int hashCode() {
            Object obj = this.f19400u;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public Object i() {
            return this.f19400u;
        }

        void p(IMediaSession iMediaSession) {
            synchronized (this.f19399q) {
                this.f19401v = iMediaSession;
            }
        }

        public void r(D2.b bVar) {
            synchronized (this.f19399q) {
                this.f19402w = bVar;
            }
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable((Parcelable) this.f19400u, i10);
        }

        j(Object obj, IMediaSession iMediaSession) {
            this(obj, iMediaSession, null);
        }

        j(Object obj, IMediaSession iMediaSession, D2.b bVar) {
            this.f19399q = new Object();
            this.f19400u = obj;
            this.f19401v = iMediaSession;
            this.f19402w = bVar;
        }
    }

    public MediaSessionCompat(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        this(context, str, componentName, pendingIntent, bundle, null);
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) C1774a.f(MediaSessionCompat.class.getClassLoader()));
        }
    }

    static r f(r rVar, androidx.media3.session.legacy.j jVar) {
        long j10;
        if (rVar == null) {
            return rVar;
        }
        long jI = -1;
        if (rVar.z() == -1) {
            return rVar;
        }
        if (rVar.A() != 3 && rVar.A() != 4 && rVar.A() != 5) {
            return rVar;
        }
        long jW = rVar.w();
        if (jW <= 0) {
            return rVar;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jX = ((long) (rVar.x() * (jElapsedRealtime - jW))) + rVar.z();
        if (jVar != null && jVar.a("android.media.metadata.DURATION")) {
            jI = jVar.i("android.media.metadata.DURATION");
        }
        if (jI < 0 || jX <= jI) {
            j10 = jX < 0 ? 0L : jX;
        } else {
            j10 = jI;
        }
        return new r.d(rVar).h(rVar.A(), j10, rVar.x(), jElapsedRealtime).b();
    }

    public static Bundle w(Bundle bundle) {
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

    public MediaControllerCompat b() {
        return this.f19332b;
    }

    public final m.e c() {
        return this.f19331a.v();
    }

    public Object d() {
        return this.f19331a.s();
    }

    public j e() {
        return this.f19331a.d();
    }

    public boolean g() {
        return this.f19331a.c();
    }

    public void h() {
        this.f19331a.release();
    }

    public void i(boolean z10) {
        this.f19331a.q(z10);
        Iterator<g> it = this.f19333c.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public void j(b bVar, Handler handler) {
        if (bVar == null) {
            this.f19331a.r(null, null);
            return;
        }
        c cVar = this.f19331a;
        if (handler == null) {
            handler = new Handler();
        }
        cVar.r(bVar, handler);
    }

    public void k(int i10) {
        this.f19331a.a(i10);
    }

    public void l(PendingIntent pendingIntent) {
        this.f19331a.l(pendingIntent);
    }

    public void m(androidx.media3.session.legacy.j jVar) {
        this.f19331a.p(jVar);
    }

    public void n(r rVar) {
        this.f19331a.m(rVar);
    }

    public void o(int i10) {
        this.f19331a.i(i10);
    }

    public void p(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("volumeProvider may not be null!");
        }
        this.f19331a.h(tVar);
    }

    public void q(List<h> list) {
        if (list != null) {
            HashSet hashSet = new HashSet();
            for (h hVar : list) {
                if (hVar == null) {
                    throw new IllegalArgumentException("queue shouldn't have null items");
                }
                if (hashSet.contains(Long.valueOf(hVar.g()))) {
                    Log.e("MediaSessionCompat", "Found duplicate queue id: " + hVar.g(), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(hVar.g()));
            }
        }
        this.f19331a.o(list);
    }

    public void r(CharSequence charSequence) {
        this.f19331a.j(charSequence);
    }

    public void s(int i10) {
        this.f19331a.n(i10);
    }

    public void t(int i10) {
        this.f19331a.f(i10);
    }

    public void u(PendingIntent pendingIntent) {
        this.f19331a.g(pendingIntent);
    }

    public void v(int i10) {
        this.f19331a.u(i10);
    }

    public MediaSessionCompat(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle, D2.b bVar) {
        this.f19333c = new ArrayList<>();
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        if (componentName == null && (componentName = androidx.media3.session.legacy.g.a(context)) == null) {
            Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            this.f19331a = new f(context, str, bVar, bundle);
        } else if (i10 >= 28) {
            this.f19331a = new e(context, str, bVar, bundle);
        } else {
            this.f19331a = new d(context, str, bVar, bundle);
        }
        Looper looperMyLooper = Looper.myLooper();
        j(new a(), new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper));
        this.f19331a.l(pendingIntent);
        this.f19332b = new MediaControllerCompat(context, this);
        if (f19330d == 0) {
            f19330d = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static abstract class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f19390c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        a f19392e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f19388a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final MediaSession.Callback f19389b = new C0237b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        WeakReference<c> f19391d = new WeakReference<>(null);

        private class a extends Handler {
            a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                c cVar;
                b bVar;
                a aVar;
                if (message.what == 1) {
                    synchronized (b.this.f19388a) {
                        cVar = b.this.f19391d.get();
                        bVar = b.this;
                        aVar = bVar.f19392e;
                    }
                    if (cVar == null || bVar != cVar.k() || aVar == null) {
                        return;
                    }
                    cVar.t((m.e) message.obj);
                    b.this.a(cVar, aVar);
                    cVar.t(null);
                }
            }
        }

        /* JADX INFO: renamed from: androidx.media3.session.legacy.MediaSessionCompat$b$b, reason: collision with other inner class name */
        private class C0237b extends MediaSession.Callback {
            C0237b() {
            }

            private void a(c cVar) {
                cVar.t(null);
            }

            private MediaSessionImplApi21 b() {
                MediaSessionImplApi21 mediaSessionImplApi21;
                synchronized (b.this.f19388a) {
                    mediaSessionImplApi21 = (MediaSessionImplApi21) b.this.f19391d.get();
                }
                if (mediaSessionImplApi21 == null || b.this != mediaSessionImplApi21.k()) {
                    return null;
                }
                return mediaSessionImplApi21;
            }

            private void c(c cVar) {
                if (Build.VERSION.SDK_INT >= 28) {
                    return;
                }
                String strE = cVar.e();
                if (TextUtils.isEmpty(strE)) {
                    strE = "android.media.session.MediaController";
                }
                cVar.t(new m.e(strE, -1, -1));
            }

            @Override // android.media.session.MediaSession.Callback
            public void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(mediaSessionImplApi21B);
                try {
                    h hVar = null;
                    IBinder iBinderAsBinder = null;
                    hVar = null;
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        if (resultReceiver != null) {
                            Bundle bundle2 = new Bundle();
                            j jVarD = mediaSessionImplApi21B.d();
                            IMediaSession iMediaSessionC = jVarD.c();
                            if (iMediaSessionC != null) {
                                iBinderAsBinder = iMediaSessionC.asBinder();
                            }
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", iBinderAsBinder);
                            D2.a.c(bundle2, "android.support.v4.media.session.SESSION_TOKEN2", jVarD.g());
                            resultReceiver.send(0, bundle2);
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        if (bundle != null) {
                            b.this.b((androidx.media3.session.legacy.i) androidx.media3.session.legacy.b.a(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), androidx.media3.session.legacy.i.CREATOR));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        if (bundle != null) {
                            b.this.c((androidx.media3.session.legacy.i) androidx.media3.session.legacy.b.a(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), androidx.media3.session.legacy.i.CREATOR), bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        if (bundle != null) {
                            b.this.q((androidx.media3.session.legacy.i) androidx.media3.session.legacy.b.a(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), androidx.media3.session.legacy.i.CREATOR));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                        List<h> list = mediaSessionImplApi21B.f19342i;
                        if (list != null && bundle != null) {
                            int i10 = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                            if (i10 >= 0 && i10 < list.size()) {
                                hVar = list.get(i10);
                            }
                            if (hVar != null) {
                                b.this.q(hVar.c());
                            }
                        }
                    } else {
                        b.this.d(str, bundle, resultReceiver);
                    }
                } catch (BadParcelableException unused) {
                    Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
                }
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onCustomAction(String str, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(mediaSessionImplApi21B);
                try {
                    if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                        if (bundle != null) {
                            Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            MediaSessionCompat.a(bundle2);
                            b.this.l(uri, bundle2);
                        }
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                        b.this.m();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                        if (bundle != null) {
                            String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                            Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            MediaSessionCompat.a(bundle3);
                            b.this.n(string, bundle3);
                        }
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                        if (bundle != null) {
                            String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                            Bundle bundle4 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            MediaSessionCompat.a(bundle4);
                            b.this.o(string2, bundle4);
                        }
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                        if (bundle != null) {
                            Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            Bundle bundle5 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            MediaSessionCompat.a(bundle5);
                            b.this.p(uri2, bundle5);
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                        if (bundle != null) {
                            b.this.t(bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED"));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                        if (bundle != null) {
                            b.this.x(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                        if (bundle != null) {
                            b.this.y(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                        if (bundle != null) {
                            s sVar = (s) androidx.media3.session.legacy.b.a(bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), s.CREATOR);
                            Bundle bundle6 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            MediaSessionCompat.a(bundle6);
                            b.this.w(sVar, bundle6);
                        }
                    } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                        b.this.e(str, bundle);
                    } else if (bundle != null) {
                        b.this.u(bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                    }
                } catch (BadParcelableException unused) {
                    Log.e("MediaSessionCompat", "Could not unparcel the data.");
                }
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onFastForward() {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                c(mediaSessionImplApi21B);
                b.this.f();
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public boolean onMediaButtonEvent(Intent intent) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return false;
                }
                c(mediaSessionImplApi21B);
                boolean zG = b.this.g(intent);
                a(mediaSessionImplApi21B);
                return zG || super.onMediaButtonEvent(intent);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPause() {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                c(mediaSessionImplApi21B);
                b.this.h();
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlay() {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                c(mediaSessionImplApi21B);
                b.this.i();
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromMediaId(String str, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(mediaSessionImplApi21B);
                b.this.j(str, bundle);
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromSearch(String str, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(mediaSessionImplApi21B);
                b.this.k(str, bundle);
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromUri(Uri uri, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(mediaSessionImplApi21B);
                b.this.l(uri, bundle);
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepare() {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                c(mediaSessionImplApi21B);
                b.this.m();
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepareFromMediaId(String str, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(mediaSessionImplApi21B);
                b.this.n(str, bundle);
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepareFromSearch(String str, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(mediaSessionImplApi21B);
                b.this.o(str, bundle);
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepareFromUri(Uri uri, Bundle bundle) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(mediaSessionImplApi21B);
                b.this.p(uri, bundle);
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onRewind() {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                c(mediaSessionImplApi21B);
                b.this.r();
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSeekTo(long j10) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                c(mediaSessionImplApi21B);
                b.this.s(j10);
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSetPlaybackSpeed(float f10) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                c(mediaSessionImplApi21B);
                b.this.u(f10);
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSetRating(Rating rating) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                c(mediaSessionImplApi21B);
                b.this.v(s.a(rating));
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToNext() {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                c(mediaSessionImplApi21B);
                b.this.z();
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToPrevious() {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                c(mediaSessionImplApi21B);
                b.this.A();
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToQueueItem(long j10) {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                c(mediaSessionImplApi21B);
                b.this.B(j10);
                a(mediaSessionImplApi21B);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onStop() {
                MediaSessionImplApi21 mediaSessionImplApi21B = b();
                if (mediaSessionImplApi21B == null) {
                    return;
                }
                c(mediaSessionImplApi21B);
                b.this.C();
                a(mediaSessionImplApi21B);
            }
        }

        void D(c cVar, Handler handler) {
            synchronized (this.f19388a) {
                try {
                    this.f19391d = new WeakReference<>(cVar);
                    a aVar = this.f19392e;
                    a aVar2 = null;
                    if (aVar != null) {
                        aVar.removeCallbacksAndMessages(null);
                    }
                    if (cVar != null && handler != null) {
                        aVar2 = new a(handler.getLooper());
                    }
                    this.f19392e = aVar2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void a(c cVar, Handler handler) {
            if (this.f19390c) {
                this.f19390c = false;
                handler.removeMessages(1);
                r rVarB = cVar.b();
                long jB = rVarB == null ? 0L : rVarB.b();
                boolean z10 = rVarB != null && rVarB.A() == 3;
                boolean z11 = (516 & jB) != 0;
                boolean z12 = (jB & 514) != 0;
                if (z10 && z12) {
                    h();
                } else {
                    if (z10 || !z11) {
                        return;
                    }
                    i();
                }
            }
        }

        public boolean g(Intent intent) {
            c cVar;
            a aVar;
            KeyEvent keyEvent;
            if (Build.VERSION.SDK_INT >= 27) {
                return false;
            }
            synchronized (this.f19388a) {
                cVar = this.f19391d.get();
                aVar = this.f19392e;
            }
            if (cVar == null || aVar == null || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
                return false;
            }
            m.e eVarV = cVar.v();
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 79 && keyCode != 85) {
                a(cVar, aVar);
                return false;
            }
            if (keyEvent.getRepeatCount() != 0) {
                a(cVar, aVar);
            } else if (this.f19390c) {
                aVar.removeMessages(1);
                this.f19390c = false;
                r rVarB = cVar.b();
                if (((rVarB == null ? 0L : rVarB.b()) & 32) != 0) {
                    z();
                }
            } else {
                this.f19390c = true;
                aVar.sendMessageDelayed(aVar.obtainMessage(1, eVarV), ViewConfiguration.getDoubleTapTimeout());
            }
            return true;
        }

        public void A() {
        }

        public void C() {
        }

        public void f() {
        }

        public void h() {
        }

        public void i() {
        }

        public void m() {
        }

        public void r() {
        }

        public void z() {
        }

        public void B(long j10) {
        }

        public void b(androidx.media3.session.legacy.i iVar) {
        }

        public void q(androidx.media3.session.legacy.i iVar) {
        }

        public void s(long j10) {
        }

        public void t(boolean z10) {
        }

        public void u(float f10) {
        }

        public void v(s sVar) {
        }

        public void x(int i10) {
        }

        public void y(int i10) {
        }

        public void c(androidx.media3.session.legacy.i iVar, int i10) {
        }

        public void e(String str, Bundle bundle) {
        }

        public void j(String str, Bundle bundle) {
        }

        public void k(String str, Bundle bundle) {
        }

        public void l(Uri uri, Bundle bundle) {
        }

        public void n(String str, Bundle bundle) {
        }

        public void o(String str, Bundle bundle) {
        }

        public void p(Uri uri, Bundle bundle) {
        }

        public void w(s sVar, Bundle bundle) {
        }

        public void d(String str, Bundle bundle, ResultReceiver resultReceiver) {
        }
    }

    static class MediaSessionImplApi21 implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MediaSession f19334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ExtraSession f19335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final j f19336c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f19338e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        r f19341h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        List<h> f19342i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.media3.session.legacy.j f19343j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f19344k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f19345l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f19346m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f19347n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        b f19348o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        m.e f19349p;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Object f19337d = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f19339f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final RemoteCallbackList<IMediaControllerCallback> f19340g = new RemoteCallbackList<>();

        MediaSessionImplApi21(Context context, String str, D2.b bVar, Bundle bundle) {
            MediaSession mediaSessionW = w(context, str, bundle);
            this.f19334a = mediaSessionW;
            ExtraSession extraSession = new ExtraSession(this);
            this.f19335b = extraSession;
            this.f19336c = new j(mediaSessionW.getSessionToken(), extraSession, bVar);
            this.f19338e = bundle;
            a(3);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        @SuppressLint({"WrongConstant"})
        public void a(int i10) {
            this.f19334a.setFlags(i10 | 3);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public r b() {
            return this.f19341h;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public boolean c() {
            return this.f19334a.isActive();
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public j d() {
            return this.f19336c;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public String e() {
            try {
                return (String) this.f19334a.getClass().getMethod("getCallingPackage", new Class[0]).invoke(this.f19334a, new Object[0]);
            } catch (Exception e10) {
                Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e10);
                return null;
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void f(int i10) {
            if (this.f19346m != i10) {
                this.f19346m = i10;
                synchronized (this.f19337d) {
                    for (int iBeginBroadcast = this.f19340g.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                        try {
                            ((IMediaControllerCallback) this.f19340g.getBroadcastItem(iBeginBroadcast)).p(i10);
                        } catch (RemoteException unused) {
                        }
                    }
                    this.f19340g.finishBroadcast();
                }
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void g(PendingIntent pendingIntent) {
            this.f19334a.setSessionActivity(pendingIntent);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void h(t tVar) {
            this.f19334a.setPlaybackToRemote((VolumeProvider) tVar.d());
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void i(int i10) {
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i10);
            this.f19334a.setPlaybackToLocal(builder.build());
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void j(CharSequence charSequence) {
            this.f19334a.setQueueTitle(charSequence);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public b k() {
            b bVar;
            synchronized (this.f19337d) {
                bVar = this.f19348o;
            }
            return bVar;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void l(PendingIntent pendingIntent) {
            this.f19334a.setMediaButtonReceiver(pendingIntent);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void m(r rVar) {
            this.f19341h = rVar;
            synchronized (this.f19337d) {
                for (int iBeginBroadcast = this.f19340g.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((IMediaControllerCallback) this.f19340g.getBroadcastItem(iBeginBroadcast)).g3(rVar);
                    } catch (RemoteException unused) {
                    }
                }
                this.f19340g.finishBroadcast();
            }
            this.f19334a.setPlaybackState(rVar == null ? null : (PlaybackState) rVar.y());
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void n(int i10) {
            this.f19344k = i10;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void o(List<h> list) {
            this.f19342i = list;
            if (list == null) {
                this.f19334a.setQueue(null);
                return;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<h> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((MediaSession.QueueItem) C1774a.f(it.next().i()));
            }
            this.f19334a.setQueue(arrayList);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void p(androidx.media3.session.legacy.j jVar) {
            this.f19343j = jVar;
            this.f19334a.setMetadata(jVar == null ? null : (MediaMetadata) jVar.p());
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void q(boolean z10) {
            this.f19334a.setActive(z10);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void r(b bVar, Handler handler) {
            synchronized (this.f19337d) {
                try {
                    this.f19348o = bVar;
                    this.f19334a.setCallback(bVar == null ? null : bVar.f19389b, handler);
                    if (bVar != null) {
                        bVar.D(this, handler);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void release() {
            this.f19339f = true;
            this.f19340g.kill();
            if (Build.VERSION.SDK_INT == 27) {
                try {
                    Field declaredField = this.f19334a.getClass().getDeclaredField("mCallback");
                    declaredField.setAccessible(true);
                    Handler handler = (Handler) declaredField.get(this.f19334a);
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                } catch (Exception e10) {
                    Log.w("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e10);
                }
            }
            this.f19334a.setCallback(null);
            this.f19335b.o0();
            this.f19334a.release();
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public Object s() {
            return this.f19334a;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void t(m.e eVar) {
            synchronized (this.f19337d) {
                this.f19349p = eVar;
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void u(int i10) {
            if (this.f19347n != i10) {
                this.f19347n = i10;
                synchronized (this.f19337d) {
                    for (int iBeginBroadcast = this.f19340g.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                        try {
                            ((IMediaControllerCallback) this.f19340g.getBroadcastItem(iBeginBroadcast)).c0(i10);
                        } catch (RemoteException unused) {
                        }
                    }
                    this.f19340g.finishBroadcast();
                }
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public m.e v() {
            m.e eVar;
            synchronized (this.f19337d) {
                eVar = this.f19349p;
            }
            return eVar;
        }

        public MediaSession w(Context context, String str, Bundle bundle) {
            return new MediaSession(context, str);
        }

        private static class ExtraSession extends IMediaSession.Stub {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final AtomicReference<MediaSessionImplApi21> f19350q;

            ExtraSession(MediaSessionImplApi21 mediaSessionImplApi21) {
                this.f19350q = new AtomicReference<>(mediaSessionImplApi21);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public boolean B() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public PendingIntent C() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void D(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void H(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public Bundle I() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f19350q.get();
                if (mediaSessionImplApi21 == null || mediaSessionImplApi21.f19338e == null) {
                    return null;
                }
                return new Bundle(mediaSessionImplApi21.f19338e);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void K(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void K0(s sVar) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void L(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void N() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void O(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public boolean R(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void T0(androidx.media3.session.legacy.i iVar, int i10) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void U(int i10, int i11, String str) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void V0(s sVar, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void W(boolean z10) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void X(androidx.media3.session.legacy.i iVar) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void a() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void a0(int i10) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public r b() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f19350q.get();
                if (mediaSessionImplApi21 != null) {
                    return MediaSessionCompat.f(mediaSessionImplApi21.f19341h, mediaSessionImplApi21.f19343j);
                }
                return null;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void b2(androidx.media3.session.legacy.i iVar) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void c() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void d(float f10) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void e() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void f(int i10) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void f0() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public long g() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public Bundle getExtras() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public androidx.media3.session.legacy.j getMetadata() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public int h() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f19350q.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.f19346m;
                }
                return -1;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public String i() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void j(long j10) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void j0(long j10) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public q l0() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public int m() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f19350q.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.f19344k;
                }
                return 0;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public CharSequence n() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void next() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public String o() {
                throw new AssertionError();
            }

            public void o0() {
                this.f19350q.set(null);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void previous() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public int q() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f19350q.get();
                if (mediaSessionImplApi21 != null) {
                    return mediaSessionImplApi21.f19347n;
                }
                return -1;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public boolean r() {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f19350q.get();
                return mediaSessionImplApi21 != null && mediaSessionImplApi21.f19345l;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public List<h> s() {
                return null;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void stop() {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void u(int i10) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void u0(String str, Bundle bundle, i iVar) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void w(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public boolean x() {
                return false;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void y(int i10, int i11, String str) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void y2(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f19350q.get();
                if (mediaSessionImplApi21 == null || iMediaControllerCallback == null) {
                    return;
                }
                mediaSessionImplApi21.f19340g.unregister(iMediaControllerCallback);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (mediaSessionImplApi21.f19337d) {
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void y4(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplApi21 mediaSessionImplApi21 = this.f19350q.get();
                if (mediaSessionImplApi21 == null || iMediaControllerCallback == null) {
                    return;
                }
                mediaSessionImplApi21.f19340g.register(iMediaControllerCallback, new m.e("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
                synchronized (mediaSessionImplApi21.f19337d) {
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void z(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void k0(boolean z10) {
            }
        }
    }

    static class MediaSessionImplBase implements c {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        int f19351A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        t f19352B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private t.d f19353C;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f19354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ComponentName f19355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PendingIntent f19356c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final j f19357d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Bundle f19358e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AudioManager f19359f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final RemoteControlClient f19360g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Object f19361h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final RemoteCallbackList<IMediaControllerCallback> f19362i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private b f19363j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f19364k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f19365l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        volatile b f19366m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private m.e f19367n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f19368o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        androidx.media3.session.legacy.j f19369p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        r f19370q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        PendingIntent f19371r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        List<h> f19372s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        CharSequence f19373t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f19374u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f19375v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f19376w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f19377x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Bundle f19378y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f19379z;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f19383a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Bundle f19384b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final ResultReceiver f19385c;

            public a(String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f19383a = str;
                this.f19384b = bundle;
                this.f19385c = resultReceiver;
            }
        }

        class b extends Handler {
            public b(Looper looper) {
                super(looper);
            }

            private void a(KeyEvent keyEvent, b bVar) {
                if (keyEvent == null || keyEvent.getAction() != 0) {
                    return;
                }
                r rVar = MediaSessionImplBase.this.f19370q;
                long jB = rVar == null ? 0L : rVar.b();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79) {
                    if (keyCode == 126) {
                        if ((jB & 4) != 0) {
                            bVar.i();
                            return;
                        }
                        return;
                    }
                    if (keyCode == 127) {
                        if ((jB & 2) != 0) {
                            bVar.h();
                            return;
                        }
                        return;
                    }
                    switch (keyCode) {
                        case 86:
                            if ((jB & 1) != 0) {
                                bVar.C();
                            }
                            break;
                        case 87:
                            if ((jB & 32) != 0) {
                                bVar.z();
                            }
                            break;
                        case 88:
                            if ((jB & 16) != 0) {
                                bVar.A();
                            }
                            break;
                        case 89:
                            if ((jB & 8) != 0) {
                                bVar.r();
                            }
                            break;
                        case 90:
                            if ((jB & 64) != 0) {
                                bVar.f();
                            }
                            break;
                    }
                }
                Log.w("MediaSessionCompat", "KEYCODE_MEDIA_PLAY_PAUSE and KEYCODE_HEADSETHOOK are handled already");
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                b bVar = MediaSessionImplBase.this.f19366m;
                if (bVar == null) {
                    return;
                }
                Bundle data = message.getData();
                MediaSessionCompat.a(data);
                MediaSessionImplBase.this.t(new m.e(data.getString("data_calling_pkg"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid")));
                Bundle bundle = data.getBundle("data_extras");
                MediaSessionCompat.a(bundle);
                try {
                    switch (message.what) {
                        case 1:
                            a aVar = (a) message.obj;
                            bVar.d(aVar.f19383a, aVar.f19384b, aVar.f19385c);
                            break;
                        case 2:
                            MediaSessionImplBase.this.w(message.arg1, 0);
                            break;
                        case 3:
                            bVar.m();
                            break;
                        case 4:
                            bVar.n((String) message.obj, bundle);
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                            bVar.o((String) message.obj, bundle);
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                            bVar.p((Uri) message.obj, bundle);
                            break;
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                            bVar.i();
                            break;
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                            bVar.j((String) message.obj, bundle);
                            break;
                        case 9:
                            bVar.k((String) message.obj, bundle);
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                            bVar.l((Uri) message.obj, bundle);
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                            bVar.B(((Long) message.obj).longValue());
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                            bVar.h();
                            break;
                        case 13:
                            bVar.C();
                            break;
                        case 14:
                            bVar.z();
                            break;
                        case 15:
                            bVar.A();
                            break;
                        case 16:
                            bVar.f();
                            break;
                        case 17:
                            bVar.r();
                            break;
                        case 18:
                            bVar.s(((Long) message.obj).longValue());
                            break;
                        case 19:
                            bVar.v((s) message.obj);
                            break;
                        case 20:
                            bVar.e((String) message.obj, bundle);
                            break;
                        case 21:
                            KeyEvent keyEvent = (KeyEvent) message.obj;
                            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                            intent.putExtra("android.intent.extra.KEY_EVENT", keyEvent);
                            if (!bVar.g(intent)) {
                                a(keyEvent, bVar);
                            }
                            break;
                        case 22:
                            MediaSessionImplBase.this.M(message.arg1, 0);
                            break;
                        case 23:
                            bVar.x(message.arg1);
                            break;
                        case 25:
                            bVar.b((androidx.media3.session.legacy.i) message.obj);
                            break;
                        case 26:
                            bVar.c((androidx.media3.session.legacy.i) message.obj, message.arg1);
                            break;
                        case 27:
                            bVar.q((androidx.media3.session.legacy.i) message.obj);
                            break;
                        case 28:
                            List<h> list = MediaSessionImplBase.this.f19372s;
                            if (list != null) {
                                int i10 = message.arg1;
                                h hVar = (i10 < 0 || i10 >= list.size()) ? null : MediaSessionImplBase.this.f19372s.get(message.arg1);
                                if (hVar != null) {
                                    bVar.q(hVar.c());
                                }
                            }
                            break;
                        case 29:
                            bVar.t(((Boolean) message.obj).booleanValue());
                            break;
                        case 30:
                            bVar.y(message.arg1);
                            break;
                        case 31:
                            bVar.w((s) message.obj, bundle);
                            break;
                        case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                            bVar.u(((Float) message.obj).floatValue());
                            break;
                    }
                } finally {
                    MediaSessionImplBase.this.t(null);
                }
            }
        }

        private void D(androidx.media3.session.legacy.j jVar) {
            synchronized (this.f19361h) {
                for (int iBeginBroadcast = this.f19362i.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((IMediaControllerCallback) this.f19362i.getBroadcastItem(iBeginBroadcast)).J2(jVar);
                    } catch (RemoteException unused) {
                    }
                }
                this.f19362i.finishBroadcast();
            }
        }

        private void E(List<h> list) {
            synchronized (this.f19361h) {
                for (int iBeginBroadcast = this.f19362i.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((IMediaControllerCallback) this.f19362i.getBroadcastItem(iBeginBroadcast)).G(list);
                    } catch (RemoteException unused) {
                    }
                }
                this.f19362i.finishBroadcast();
            }
        }

        private void F(CharSequence charSequence) {
            synchronized (this.f19361h) {
                for (int iBeginBroadcast = this.f19362i.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((IMediaControllerCallback) this.f19362i.getBroadcastItem(iBeginBroadcast)).T(charSequence);
                    } catch (RemoteException unused) {
                    }
                }
                this.f19362i.finishBroadcast();
            }
        }

        private void G(int i10) {
            synchronized (this.f19361h) {
                for (int iBeginBroadcast = this.f19362i.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((IMediaControllerCallback) this.f19362i.getBroadcastItem(iBeginBroadcast)).p(i10);
                    } catch (RemoteException unused) {
                    }
                }
                this.f19362i.finishBroadcast();
            }
        }

        private void H() {
            synchronized (this.f19361h) {
                for (int iBeginBroadcast = this.f19362i.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((IMediaControllerCallback) this.f19362i.getBroadcastItem(iBeginBroadcast)).V();
                    } catch (RemoteException unused) {
                    }
                }
                this.f19362i.finishBroadcast();
                this.f19362i.kill();
            }
        }

        private void I(int i10) {
            synchronized (this.f19361h) {
                for (int iBeginBroadcast = this.f19362i.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((IMediaControllerCallback) this.f19362i.getBroadcastItem(iBeginBroadcast)).c0(i10);
                    } catch (RemoteException unused) {
                    }
                }
                this.f19362i.finishBroadcast();
            }
        }

        private void J(r rVar) {
            synchronized (this.f19361h) {
                for (int iBeginBroadcast = this.f19362i.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((IMediaControllerCallback) this.f19362i.getBroadcastItem(iBeginBroadcast)).g3(rVar);
                    } catch (RemoteException unused) {
                    }
                }
                this.f19362i.finishBroadcast();
            }
        }

        int A(long j10) {
            int i10 = (1 & j10) != 0 ? 32 : 0;
            if ((2 & j10) != 0) {
                i10 |= 16;
            }
            if ((4 & j10) != 0) {
                i10 |= 4;
            }
            if ((8 & j10) != 0) {
                i10 |= 2;
            }
            if ((16 & j10) != 0) {
                i10 |= 1;
            }
            if ((32 & j10) != 0) {
                i10 |= 128;
            }
            if ((64 & j10) != 0) {
                i10 |= 64;
            }
            return (j10 & 512) != 0 ? i10 | 8 : i10;
        }

        void B(int i10, int i11, int i12, Object obj, Bundle bundle) {
            synchronized (this.f19361h) {
                try {
                    b bVar = this.f19363j;
                    if (bVar != null) {
                        Message messageObtainMessage = bVar.obtainMessage(i10, i11, i12, obj);
                        Bundle bundle2 = new Bundle();
                        int callingUid = Binder.getCallingUid();
                        bundle2.putInt("data_calling_uid", callingUid);
                        bundle2.putString("data_calling_pkg", y(callingUid));
                        int callingPid = Binder.getCallingPid();
                        if (callingPid > 0) {
                            bundle2.putInt("data_calling_pid", callingPid);
                        } else {
                            bundle2.putInt("data_calling_pid", -1);
                        }
                        if (bundle != null) {
                            bundle2.putBundle("data_extras", bundle);
                        }
                        messageObtainMessage.setData(bundle2);
                        messageObtainMessage.sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void C(PendingIntent pendingIntent, ComponentName componentName) {
            this.f19359f.registerMediaButtonEventReceiver(componentName);
        }

        void K(q qVar) {
            synchronized (this.f19361h) {
                for (int iBeginBroadcast = this.f19362i.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((IMediaControllerCallback) this.f19362i.getBroadcastItem(iBeginBroadcast)).O3(qVar);
                    } catch (RemoteException unused) {
                    }
                }
                this.f19362i.finishBroadcast();
            }
        }

        void L(r rVar) {
            this.f19360g.setPlaybackState(z(rVar.A()));
        }

        void M(int i10, int i11) {
            if (this.f19379z != 2) {
                this.f19359f.setStreamVolume(this.f19351A, i10, i11);
                return;
            }
            t tVar = this.f19352B;
            if (tVar != null) {
                tVar.f(i10);
            }
        }

        void N(PendingIntent pendingIntent, ComponentName componentName) {
            this.f19359f.unregisterMediaButtonEventReceiver(componentName);
        }

        void O() {
            if (!this.f19365l) {
                N(this.f19356c, this.f19355b);
                this.f19360g.setPlaybackState(0);
                this.f19359f.unregisterRemoteControlClient(this.f19360g);
            } else {
                C(this.f19356c, this.f19355b);
                this.f19359f.registerRemoteControlClient(this.f19360g);
                p(this.f19369p);
                m(this.f19370q);
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void a(int i10) {
            synchronized (this.f19361h) {
                this.f19368o = i10 | 3;
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public r b() {
            r rVar;
            synchronized (this.f19361h) {
                rVar = this.f19370q;
            }
            return rVar;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public boolean c() {
            return this.f19365l;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public j d() {
            return this.f19357d;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public String e() {
            return null;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void f(int i10) {
            if (this.f19376w != i10) {
                this.f19376w = i10;
                G(i10);
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void g(PendingIntent pendingIntent) {
            synchronized (this.f19361h) {
                this.f19371r = pendingIntent;
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void h(t tVar) {
            if (tVar == null) {
                throw new IllegalArgumentException("volumeProvider may not be null");
            }
            t tVar2 = this.f19352B;
            if (tVar2 != null) {
                tVar2.g(null);
            }
            this.f19379z = 2;
            this.f19352B = tVar;
            K(new q(this.f19379z, this.f19351A, this.f19352B.c(), this.f19352B.b(), this.f19352B.a()));
            tVar.g(this.f19353C);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void i(int i10) {
            t tVar = this.f19352B;
            if (tVar != null) {
                tVar.g(null);
            }
            this.f19351A = i10;
            this.f19379z = 1;
            int i11 = this.f19379z;
            int i12 = this.f19351A;
            K(new q(i11, i12, 2, this.f19359f.getStreamMaxVolume(i12), this.f19359f.getStreamVolume(this.f19351A)));
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void j(CharSequence charSequence) {
            this.f19373t = charSequence;
            F(charSequence);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public b k() {
            b bVar;
            synchronized (this.f19361h) {
                bVar = this.f19366m;
            }
            return bVar;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void m(r rVar) {
            synchronized (this.f19361h) {
                this.f19370q = rVar;
            }
            J(rVar);
            if (this.f19365l) {
                if (rVar == null) {
                    this.f19360g.setPlaybackState(0);
                    this.f19360g.setTransportControlFlags(0);
                } else {
                    L((r) C1774a.f(rVar));
                    this.f19360g.setTransportControlFlags(A(rVar.b()));
                }
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void n(int i10) {
            this.f19374u = i10;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void o(List<h> list) {
            this.f19372s = list;
            E(list);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void p(androidx.media3.session.legacy.j jVar) {
            if (jVar != null) {
                jVar = new androidx.media3.session.legacy.j.b(jVar, MediaSessionCompat.f19330d).a();
            }
            synchronized (this.f19361h) {
                this.f19369p = jVar;
            }
            D(jVar);
            if (this.f19365l) {
                x(jVar == null ? null : jVar.g()).apply();
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void q(boolean z10) {
            if (z10 == this.f19365l) {
                return;
            }
            this.f19365l = z10;
            O();
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void r(b bVar, Handler handler) {
            synchronized (this.f19361h) {
                try {
                    b bVar2 = this.f19363j;
                    if (bVar2 != null) {
                        bVar2.removeCallbacksAndMessages(null);
                    }
                    this.f19363j = (bVar == null || handler == null) ? null : new b(handler.getLooper());
                    if (this.f19366m != bVar && this.f19366m != null) {
                        this.f19366m.D(null, null);
                    }
                    this.f19366m = bVar;
                    if (this.f19366m != null) {
                        this.f19366m.D(this, handler);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void release() {
            this.f19365l = false;
            this.f19364k = true;
            O();
            H();
            r(null, null);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public Object s() {
            return null;
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void t(m.e eVar) {
            synchronized (this.f19361h) {
                this.f19367n = eVar;
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void u(int i10) {
            if (this.f19377x != i10) {
                this.f19377x = i10;
                I(i10);
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public m.e v() {
            m.e eVar;
            synchronized (this.f19361h) {
                eVar = this.f19367n;
            }
            return eVar;
        }

        void w(int i10, int i11) {
            if (this.f19379z != 2) {
                this.f19359f.adjustStreamVolume(this.f19351A, i10, i11);
                return;
            }
            t tVar = this.f19352B;
            if (tVar != null) {
                tVar.e(i10);
            }
        }

        RemoteControlClient.MetadataEditor x(Bundle bundle) {
            RemoteControlClient.MetadataEditor metadataEditorEditMetadata = this.f19360g.editMetadata(true);
            if (bundle == null) {
                return metadataEditorEditMetadata;
            }
            if (bundle.containsKey("android.media.metadata.ART")) {
                Bitmap bitmapCopy = (Bitmap) bundle.getParcelable("android.media.metadata.ART");
                if (bitmapCopy != null) {
                    bitmapCopy = bitmapCopy.copy(bitmapCopy.getConfig(), false);
                }
                metadataEditorEditMetadata.putBitmap(100, bitmapCopy);
            } else if (bundle.containsKey("android.media.metadata.ALBUM_ART")) {
                Bitmap bitmapCopy2 = (Bitmap) bundle.getParcelable("android.media.metadata.ALBUM_ART");
                if (bitmapCopy2 != null) {
                    bitmapCopy2 = bitmapCopy2.copy(bitmapCopy2.getConfig(), false);
                }
                metadataEditorEditMetadata.putBitmap(100, bitmapCopy2);
            }
            if (bundle.containsKey("android.media.metadata.ALBUM")) {
                metadataEditorEditMetadata.putString(1, bundle.getString("android.media.metadata.ALBUM"));
            }
            if (bundle.containsKey("android.media.metadata.ALBUM_ARTIST")) {
                metadataEditorEditMetadata.putString(13, bundle.getString("android.media.metadata.ALBUM_ARTIST"));
            }
            if (bundle.containsKey("android.media.metadata.ARTIST")) {
                metadataEditorEditMetadata.putString(2, bundle.getString("android.media.metadata.ARTIST"));
            }
            if (bundle.containsKey("android.media.metadata.AUTHOR")) {
                metadataEditorEditMetadata.putString(3, bundle.getString("android.media.metadata.AUTHOR"));
            }
            if (bundle.containsKey("android.media.metadata.COMPILATION")) {
                metadataEditorEditMetadata.putString(15, bundle.getString("android.media.metadata.COMPILATION"));
            }
            if (bundle.containsKey("android.media.metadata.COMPOSER")) {
                metadataEditorEditMetadata.putString(4, bundle.getString("android.media.metadata.COMPOSER"));
            }
            if (bundle.containsKey("android.media.metadata.DATE")) {
                metadataEditorEditMetadata.putString(5, bundle.getString("android.media.metadata.DATE"));
            }
            if (bundle.containsKey("android.media.metadata.DISC_NUMBER")) {
                metadataEditorEditMetadata.putLong(14, bundle.getLong("android.media.metadata.DISC_NUMBER"));
            }
            if (bundle.containsKey("android.media.metadata.DURATION")) {
                metadataEditorEditMetadata.putLong(9, bundle.getLong("android.media.metadata.DURATION"));
            }
            if (bundle.containsKey("android.media.metadata.GENRE")) {
                metadataEditorEditMetadata.putString(6, bundle.getString("android.media.metadata.GENRE"));
            }
            if (bundle.containsKey("android.media.metadata.TITLE")) {
                metadataEditorEditMetadata.putString(7, bundle.getString("android.media.metadata.TITLE"));
            }
            if (bundle.containsKey("android.media.metadata.TRACK_NUMBER")) {
                metadataEditorEditMetadata.putLong(0, bundle.getLong("android.media.metadata.TRACK_NUMBER"));
            }
            if (bundle.containsKey("android.media.metadata.WRITER")) {
                metadataEditorEditMetadata.putString(11, bundle.getString("android.media.metadata.WRITER"));
            }
            return metadataEditorEditMetadata;
        }

        String y(int i10) {
            String nameForUid = this.f19354a.getPackageManager().getNameForUid(i10);
            return TextUtils.isEmpty(nameForUid) ? "android.media.session.MediaController" : nameForUid;
        }

        int z(int i10) {
            switch (i10) {
                case 0:
                    return 0;
                case 1:
                    return 1;
                case 2:
                    return 2;
                case 3:
                    return 3;
                case 4:
                    return 4;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    return 5;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    return 8;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    return 9;
                case 9:
                    return 7;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    return 6;
                default:
                    return -1;
            }
        }

        static class MediaSessionStub extends IMediaSession.Stub {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final AtomicReference<MediaSessionImplBase> f19380q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private final String f19381u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private final String f19382v;

            @Override // androidx.media3.session.legacy.IMediaSession
            public boolean B() {
                return true;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public PendingIntent C() {
                PendingIntent pendingIntent;
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f19361h) {
                    pendingIntent = mediaSessionImplBase.f19371r;
                }
                return pendingIntent;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void D(String str, Bundle bundle) {
                H4(5, str, bundle);
            }

            void E4(int i10, int i11) {
                G4(i10, null, i11, null);
            }

            void F4(int i10, Object obj) {
                G4(i10, obj, 0, null);
            }

            void G4(int i10, Object obj, int i11, Bundle bundle) {
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.B(i10, i11, 0, obj, bundle);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void H(String str, Bundle bundle) {
                H4(4, str, bundle);
            }

            void H4(int i10, Object obj, Bundle bundle) {
                G4(i10, obj, 0, bundle);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public Bundle I() {
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase == null || mediaSessionImplBase.f19358e == null) {
                    return null;
                }
                return new Bundle(mediaSessionImplBase.f19358e);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void K(String str, Bundle bundle) {
                H4(8, str, bundle);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void K0(s sVar) {
                F4(19, sVar);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void L(String str, Bundle bundle) {
                H4(9, str, bundle);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void N() {
                o0(16);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void O(Uri uri, Bundle bundle) {
                H4(10, uri, bundle);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public boolean R(KeyEvent keyEvent) {
                F4(21, keyEvent);
                return true;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void T0(androidx.media3.session.legacy.i iVar, int i10) {
                G4(26, iVar, i10, null);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void U(int i10, int i11, String str) {
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.w(i10, i11);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void V0(s sVar, Bundle bundle) {
                H4(31, sVar, bundle);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void W(boolean z10) {
                F4(29, Boolean.valueOf(z10));
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void X(androidx.media3.session.legacy.i iVar) {
                F4(27, iVar);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void a() {
                o0(12);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void a0(int i10) {
                E4(28, i10);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public r b() {
                r rVar;
                androidx.media3.session.legacy.j jVar;
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f19361h) {
                    rVar = mediaSessionImplBase.f19370q;
                    jVar = mediaSessionImplBase.f19369p;
                }
                return MediaSessionCompat.f(rVar, jVar);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void b2(androidx.media3.session.legacy.i iVar) {
                F4(25, iVar);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void c() {
                o0(3);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void d(float f10) {
                F4(32, Float.valueOf(f10));
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void e() {
                o0(7);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void f(int i10) {
                E4(23, i10);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void f0() {
                o0(17);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public long g() {
                long j10;
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase == null) {
                    return 0L;
                }
                synchronized (mediaSessionImplBase.f19361h) {
                    j10 = mediaSessionImplBase.f19368o;
                }
                return j10;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public Bundle getExtras() {
                Bundle bundle;
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f19361h) {
                    bundle = mediaSessionImplBase.f19378y;
                }
                return bundle;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public androidx.media3.session.legacy.j getMetadata() {
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f19369p;
                }
                return null;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public int h() {
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f19376w;
                }
                return -1;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public String i() {
                return this.f19381u;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void j(long j10) {
                F4(18, Long.valueOf(j10));
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void j0(long j10) {
                F4(11, Long.valueOf(j10));
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public q l0() {
                int streamVolume;
                int i10;
                q qVar;
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f19361h) {
                    try {
                        int i11 = mediaSessionImplBase.f19379z;
                        int i12 = mediaSessionImplBase.f19351A;
                        t tVar = mediaSessionImplBase.f19352B;
                        int i13 = 2;
                        if (i11 == 2) {
                            C1774a.f(tVar);
                            int iC = tVar.c();
                            int iB = tVar.b();
                            streamVolume = tVar.a();
                            i10 = iB;
                            i13 = iC;
                        } else {
                            int streamMaxVolume = mediaSessionImplBase.f19359f.getStreamMaxVolume(i12);
                            streamVolume = mediaSessionImplBase.f19359f.getStreamVolume(i12);
                            i10 = streamMaxVolume;
                        }
                        qVar = new q(i11, i12, i13, i10, streamVolume);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return qVar;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public int m() {
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f19374u;
                }
                return 0;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public CharSequence n() {
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f19373t;
                }
                return null;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void next() {
                o0(14);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public String o() {
                return this.f19382v;
            }

            void o0(int i10) {
                G4(i10, null, 0, null);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void previous() {
                o0(15);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public int q() {
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase != null) {
                    return mediaSessionImplBase.f19377x;
                }
                return -1;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public boolean r() {
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                return mediaSessionImplBase != null && mediaSessionImplBase.f19375v;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public List<h> s() {
                List<h> list;
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase == null) {
                    return null;
                }
                synchronized (mediaSessionImplBase.f19361h) {
                    list = mediaSessionImplBase.f19372s;
                }
                return list;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void stop() {
                o0(13);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void u(int i10) {
                E4(30, i10);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void u0(String str, Bundle bundle, i iVar) {
                if (str == null) {
                    return;
                }
                F4(1, new a(str, bundle, iVar == null ? null : iVar.f19398q));
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void w(String str, Bundle bundle) {
                H4(20, str, bundle);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public boolean x() {
                return false;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void y(int i10, int i11, String str) {
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
                if (mediaSessionImplBase != null) {
                    mediaSessionImplBase.M(i10, i11);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void y2(IMediaControllerCallback iMediaControllerCallback) {
                MediaSessionImplBase mediaSessionImplBase;
                if (iMediaControllerCallback == null || (mediaSessionImplBase = this.f19380q.get()) == null) {
                    return;
                }
                mediaSessionImplBase.f19362i.unregister(iMediaControllerCallback);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (mediaSessionImplBase.f19361h) {
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void y4(IMediaControllerCallback iMediaControllerCallback) {
                if (iMediaControllerCallback == null) {
                    return;
                }
                MediaSessionImplBase mediaSessionImplBase = this.f19380q.get();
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
                mediaSessionImplBase.f19362i.register(iMediaControllerCallback, new m.e(mediaSessionImplBase.y(callingUid), callingPid, callingUid));
                synchronized (mediaSessionImplBase.f19361h) {
                }
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void z(Uri uri, Bundle bundle) {
                H4(6, uri, bundle);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void k0(boolean z10) {
            }
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.c
        public void l(PendingIntent pendingIntent) {
        }
    }

    static class e extends d {
        e(Context context, String str, D2.b bVar, Bundle bundle) {
            super(context, str, bVar, bundle);
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.MediaSessionImplApi21, androidx.media3.session.legacy.MediaSessionCompat.c
        public final m.e v() {
            return new m.e(this.f19334a.getCurrentControllerInfo());
        }

        @Override // androidx.media3.session.legacy.MediaSessionCompat.MediaSessionImplApi21, androidx.media3.session.legacy.MediaSessionCompat.c
        public void t(m.e eVar) {
        }
    }
}
