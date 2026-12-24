package androidx.media3.session.legacy;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p037c1.C1774a;

/* JADX INFO: compiled from: MediaBrowserCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final boolean f19419b = Log.isLoggable("MediaBrowserCompat", 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f19420a;

    /* JADX INFO: compiled from: MediaBrowserCompat.java */
    private static class a {
        static MediaDescription a(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getDescription();
        }

        static int b(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getFlags();
        }
    }

    /* JADX INFO: compiled from: MediaBrowserCompat.java */
    private static class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<h> f19421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakReference<Messenger> f19422b;

        b(h hVar) {
            this.f19421a = new WeakReference<>(hVar);
        }

        void a(Messenger messenger) {
            this.f19422b = new WeakReference<>(messenger);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<Messenger> weakReference = this.f19422b;
            if (weakReference == null) {
                return;
            }
            Messenger messenger = weakReference.get();
            h hVar = this.f19421a.get();
            if (messenger == null || hVar == null) {
                return;
            }
            Bundle data = message.getData();
            MediaSessionCompat.a(data);
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.a(bundle);
                    hVar.f(messenger, data.getString("data_media_item_id"), (MediaSessionCompat.j) androidx.media3.session.legacy.b.a(data.getParcelable("data_media_session_token"), MediaSessionCompat.j.CREATOR), bundle);
                } else if (i10 == 2) {
                    hVar.e(messenger);
                } else if (i10 != 3) {
                    Log.w("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                } else {
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.a(bundle2);
                    Bundle bundle3 = data.getBundle("data_notify_children_changed_options");
                    MediaSessionCompat.a(bundle3);
                    hVar.b(messenger, data.getString("data_media_item_id"), androidx.media3.session.legacy.b.b(data.getParcelableArrayList("data_media_item_list"), i.CREATOR), bundle2, bundle3);
                }
            } catch (BadParcelableException unused) {
                Log.e("MediaBrowserCompat", "Could not unparcel the data.");
                if (message.what == 1) {
                    hVar.e(messenger);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.legacy.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaBrowserCompat.java */
    public static class C0243c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MediaBrowser.ConnectionCallback f19423a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        b f19424b;

        /* JADX INFO: renamed from: androidx.media3.session.legacy.c$c$a */
        /* JADX INFO: compiled from: MediaBrowserCompat.java */
        private class a extends MediaBrowser.ConnectionCallback {
            a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnected() {
                b bVar = C0243c.this.f19424b;
                if (bVar != null) {
                    bVar.onConnected();
                }
                C0243c.this.a();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionFailed() {
                b bVar = C0243c.this.f19424b;
                if (bVar != null) {
                    bVar.g();
                }
                C0243c.this.b();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionSuspended() {
                b bVar = C0243c.this.f19424b;
                if (bVar != null) {
                    bVar.c();
                }
                C0243c.this.c();
            }
        }

        /* JADX INFO: renamed from: androidx.media3.session.legacy.c$c$b */
        /* JADX INFO: compiled from: MediaBrowserCompat.java */
        interface b {
            void c();

            void g();

            void onConnected();
        }

        public void a() {
            throw null;
        }

        public void b() {
            throw null;
        }

        public void c() {
            throw null;
        }

        void d(b bVar) {
            this.f19424b = bVar;
        }
    }

    /* JADX INFO: compiled from: MediaBrowserCompat.java */
    interface d {
        void a();

        void connect();

        MediaSessionCompat.j d();
    }

    /* JADX INFO: compiled from: MediaBrowserCompat.java */
    static class f extends e {
        f(Context context, ComponentName componentName, C0243c c0243c, Bundle bundle) {
            super(context, componentName, c0243c, bundle);
        }
    }

    /* JADX INFO: compiled from: MediaBrowserCompat.java */
    static class g extends f {
        g(Context context, ComponentName componentName, C0243c c0243c, Bundle bundle) {
            super(context, componentName, c0243c, bundle);
        }
    }

    /* JADX INFO: compiled from: MediaBrowserCompat.java */
    interface h {
        void b(Messenger messenger, String str, List<i> list, Bundle bundle, Bundle bundle2);

        void e(Messenger messenger);

        void f(Messenger messenger, String str, MediaSessionCompat.j jVar, Bundle bundle);
    }

    /* JADX INFO: compiled from: MediaBrowserCompat.java */
    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Messenger f19438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bundle f19439b;

        public j(IBinder iBinder, Bundle bundle) {
            this.f19438a = new Messenger(iBinder);
            this.f19439b = bundle;
        }

        private void b(int i10, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = 1;
            if (bundle != null) {
                messageObtain.setData(bundle);
            }
            messageObtain.replyTo = messenger;
            this.f19438a.send(messageObtain);
        }

        void a(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putInt("data_calling_pid", Process.myPid());
            bundle.putBundle("data_root_hints", this.f19439b);
            b(6, bundle, messenger);
        }

        void c(Messenger messenger) throws RemoteException {
            b(7, null, messenger);
        }
    }

    /* JADX INFO: compiled from: MediaBrowserCompat.java */
    private static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<l> f19440a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<Bundle> f19441b = new ArrayList();

        public l a(Bundle bundle) {
            for (int i10 = 0; i10 < this.f19441b.size(); i10++) {
                if (androidx.media3.session.legacy.d.a(this.f19441b.get(i10), bundle)) {
                    return this.f19440a.get(i10);
                }
            }
            return null;
        }

        public List<l> b() {
            return this.f19440a;
        }

        public List<Bundle> c() {
            return this.f19441b;
        }
    }

    public c(Context context, ComponentName componentName, C0243c c0243c, Bundle bundle) {
        this.f19420a = new g(context, componentName, c0243c, bundle);
    }

    public void a() {
        Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
        this.f19420a.connect();
    }

    public void b() {
        this.f19420a.a();
    }

    public MediaSessionCompat.j c() {
        return this.f19420a.d();
    }

    /* JADX INFO: compiled from: MediaBrowserCompat.java */
    @SuppressLint({"BanParcelableUsage"})
    public static class i implements Parcelable {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f19436q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final androidx.media3.session.legacy.i f19437u;

        /* JADX INFO: compiled from: MediaBrowserCompat.java */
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

        public i(androidx.media3.session.legacy.i iVar, int i10) {
            if (iVar == null) {
                throw new IllegalArgumentException("description cannot be null");
            }
            if (TextUtils.isEmpty(iVar.r())) {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            this.f19436q = i10;
            this.f19437u = iVar;
        }

        public static i a(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaBrowser.MediaItem mediaItem = (MediaBrowser.MediaItem) obj;
            return new i(androidx.media3.session.legacy.i.a(a.a(mediaItem)), a.b(mediaItem));
        }

        public static List<i> b(List<?> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                i iVarA = a(it.next());
                if (iVarA != null) {
                    arrayList.add(iVarA);
                }
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaItem{mFlags=" + this.f19436q + ", mDescription=" + this.f19437u + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f19436q);
            this.f19437u.writeToParcel(parcel, i10);
        }

        i(Parcel parcel) {
            this.f19436q = parcel.readInt();
            this.f19437u = androidx.media3.session.legacy.i.CREATOR.createFromParcel(parcel);
        }
    }

    /* JADX INFO: compiled from: MediaBrowserCompat.java */
    static class e implements d, h, C0243c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f19426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final MediaBrowser f19427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final Bundle f19428c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final b f19429d = new b(this);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p145j0.a<String, k> f19430e = new p145j0.a<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f19431f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected j f19432g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected Messenger f19433h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private MediaSessionCompat.j f19434i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Bundle f19435j;

        e(Context context, ComponentName componentName, C0243c c0243c, Bundle bundle) {
            this.f19426a = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.f19428c = bundle2;
            bundle2.putInt("extra_client_version", 1);
            bundle2.putInt("extra_calling_pid", Process.myPid());
            c0243c.d(this);
            this.f19427b = new MediaBrowser(context, componentName, (MediaBrowser.ConnectionCallback) C1774a.f(c0243c.f19423a), bundle2);
        }

        @Override // androidx.media3.session.legacy.c.d
        public void a() {
            Messenger messenger;
            j jVar = this.f19432g;
            if (jVar != null && (messenger = this.f19433h) != null) {
                try {
                    jVar.c(messenger);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            this.f19427b.disconnect();
        }

        @Override // androidx.media3.session.legacy.c.h
        public void b(Messenger messenger, String str, List<i> list, Bundle bundle, Bundle bundle2) {
            if (this.f19433h != messenger) {
                return;
            }
            k kVar = str == null ? null : this.f19430e.get(str);
            if (kVar == null) {
                if (c.f19419b) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
                    return;
                }
                return;
            }
            l lVarA = kVar.a(bundle);
            if (lVarA != null) {
                if (bundle == null) {
                    if (list == null) {
                        lVarA.c(str);
                        return;
                    }
                    this.f19435j = bundle2;
                    lVarA.a(str, list);
                    this.f19435j = null;
                    return;
                }
                if (list == null) {
                    lVarA.d(str, bundle);
                    return;
                }
                this.f19435j = bundle2;
                lVarA.b(str, list, bundle);
                this.f19435j = null;
            }
        }

        @Override // androidx.media3.session.legacy.c.C0243c.b
        public void c() {
            this.f19432g = null;
            this.f19433h = null;
            this.f19434i = null;
            this.f19429d.a(null);
        }

        @Override // androidx.media3.session.legacy.c.d
        public void connect() {
            this.f19427b.connect();
        }

        @Override // androidx.media3.session.legacy.c.d
        public MediaSessionCompat.j d() {
            if (this.f19434i == null) {
                this.f19434i = MediaSessionCompat.j.a(this.f19427b.getSessionToken());
            }
            return this.f19434i;
        }

        @Override // androidx.media3.session.legacy.c.C0243c.b
        public void onConnected() {
            try {
                Bundle extras = this.f19427b.getExtras();
                if (extras == null) {
                    return;
                }
                this.f19431f = extras.getInt("extra_service_version", 0);
                IBinder binder = extras.getBinder("extra_messenger");
                if (binder != null) {
                    j jVar = new j(binder, this.f19428c);
                    this.f19432g = jVar;
                    Messenger messenger = new Messenger(this.f19429d);
                    this.f19433h = messenger;
                    this.f19429d.a(messenger);
                    try {
                        jVar.a(this.f19426a, messenger);
                    } catch (RemoteException unused) {
                        Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                    }
                }
                IMediaSession iMediaSessionZ = IMediaSession.Stub.Z(extras.getBinder("extra_session_binder"));
                if (iMediaSessionZ != null) {
                    this.f19434i = MediaSessionCompat.j.b(this.f19427b.getSessionToken(), iMediaSessionZ);
                }
            } catch (IllegalStateException e10) {
                Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e10);
            }
        }

        @Override // androidx.media3.session.legacy.c.C0243c.b
        public void g() {
        }

        @Override // androidx.media3.session.legacy.c.h
        public void e(Messenger messenger) {
        }

        @Override // androidx.media3.session.legacy.c.h
        public void f(Messenger messenger, String str, MediaSessionCompat.j jVar, Bundle bundle) {
        }
    }

    /* JADX INFO: compiled from: MediaBrowserCompat.java */
    public static abstract class l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        WeakReference<k> f19444c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final IBinder f19443b = new Binder();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MediaBrowser.SubscriptionCallback f19442a = new b();

        /* JADX INFO: compiled from: MediaBrowserCompat.java */
        private class a extends MediaBrowser.SubscriptionCallback {
            a() {
            }

            List<i> a(List<i> list, Bundle bundle) {
                if (list == null) {
                    return null;
                }
                int i10 = bundle.getInt("android.media.browse.extra.PAGE", -1);
                int i11 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                if (i10 == -1 && i11 == -1) {
                    return list;
                }
                int i12 = i11 * i10;
                int size = i12 + i11;
                if (i10 < 0 || i11 < 1 || i12 >= list.size()) {
                    return Collections.emptyList();
                }
                if (size > list.size()) {
                    size = list.size();
                }
                return list.subList(i12, size);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list) {
                WeakReference<k> weakReference = l.this.f19444c;
                k kVar = weakReference == null ? null : weakReference.get();
                if (kVar == null) {
                    l.this.a(str, i.b(list));
                    return;
                }
                List<i> list2 = (List) C1774a.f(i.b(list));
                List<l> listB = kVar.b();
                List<Bundle> listC = kVar.c();
                for (int i10 = 0; i10 < listB.size(); i10++) {
                    Bundle bundle = listC.get(i10);
                    if (bundle == null) {
                        l.this.a(str, list2);
                    } else {
                        l.this.b(str, a(list2, bundle), bundle);
                    }
                }
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(String str) {
                l.this.c(str);
            }
        }

        /* JADX INFO: compiled from: MediaBrowserCompat.java */
        private class b extends a {
            b() {
                super();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                l.this.b(str, i.b(list), bundle);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(String str, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                l.this.d(str, bundle);
            }
        }

        public void c(String str) {
        }

        public void a(String str, List<i> list) {
        }

        public void d(String str, Bundle bundle) {
        }

        public void b(String str, List<i> list, Bundle bundle) {
        }
    }
}
