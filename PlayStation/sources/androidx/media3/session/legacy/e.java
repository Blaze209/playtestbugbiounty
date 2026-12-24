package androidx.media3.session.legacy;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p037c1.C1774a;

/* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends Service {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    static final boolean f19447B = Log.isLoggable("MBServiceCompat", 3);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    MediaSessionCompat.j f19448A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f19449q;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    f f19454y;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final n f19450u = new n();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final f f19451v = new f("android.media.session.MediaController", -1, -1, null, null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final ArrayList<f> f19452w = new ArrayList<>();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final p145j0.a<IBinder, f> f19453x = new p145j0.a<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final q f19455z = new q(this);

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    class a extends l<List<androidx.media3.session.legacy.c.i>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ f f19456f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f19457g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Bundle f19458h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Bundle f19459i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object obj, f fVar, String str, Bundle bundle, Bundle bundle2) {
            super(obj);
            this.f19456f = fVar;
            this.f19457g = str;
            this.f19458h = bundle;
            this.f19459i = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media3.session.legacy.e.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void e(List<androidx.media3.session.legacy.c.i> list) {
            if (e.this.f19453x.get(((o) C1774a.f(this.f19456f.f19474f)).asBinder()) != this.f19456f) {
                if (e.f19447B) {
                    Log.d("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + this.f19456f.f19469a + " id=" + this.f19457g);
                    return;
                }
                return;
            }
            if ((b() & 1) != 0) {
                list = e.this.b(list, this.f19458h);
            }
            try {
                this.f19456f.f19474f.a(this.f19457g, list, this.f19458h, this.f19459i);
            } catch (RemoteException unused) {
                Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + this.f19457g + " package=" + this.f19456f.f19469a);
            }
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    class b extends l<androidx.media3.session.legacy.c.i> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ResultReceiver f19461f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f19461f = resultReceiver;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media3.session.legacy.e.l
        @SuppressLint({"RestrictedApi"})
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void e(androidx.media3.session.legacy.c.i iVar) {
            if ((b() & 2) != 0) {
                this.f19461f.b(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("media_item", androidx.media3.session.legacy.b.a(iVar, MediaBrowserCompat$MediaItem.CREATOR));
            this.f19461f.b(0, bundle);
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    class c extends l<List<androidx.media3.session.legacy.c.i>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ResultReceiver f19463f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f19463f = resultReceiver;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media3.session.legacy.e.l
        @SuppressLint({"RestrictedApi"})
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void e(List<androidx.media3.session.legacy.c.i> list) {
            if ((b() & 4) != 0 || list == null) {
                this.f19463f.b(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("search_results", (Parcelable[]) androidx.media3.session.legacy.b.b(list, MediaBrowserCompat$MediaItem.CREATOR).toArray(new MediaBrowserCompat$MediaItem[0]));
            this.f19463f.b(0, bundle);
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    class d extends l<Bundle> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ResultReceiver f19465f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f19465f = resultReceiver;
        }

        @Override // androidx.media3.session.legacy.e.l
        void d(Bundle bundle) {
            this.f19465f.b(-1, bundle);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media3.session.legacy.e.l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void e(Bundle bundle) {
            this.f19465f.b(0, bundle);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.session.legacy.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    public static final class C0244e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f19467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f19468b;

        public C0244e(String str, Bundle bundle) {
            if (str == null) {
                throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
            }
            this.f19467a = str;
            this.f19468b = bundle;
        }

        public Bundle c() {
            return this.f19468b;
        }

        public String d() {
            return this.f19467a;
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    private class f implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f19469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.media3.session.legacy.m.e f19472d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f19473e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final o f19474f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final HashMap<String, List<p340w0.c<IBinder, Bundle>>> f19475g = new HashMap<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public C0244e f19476h;

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = f.this;
                e.this.f19453x.remove(((o) C1774a.f(fVar.f19474f)).asBinder());
            }
        }

        f(String str, int i10, int i11, Bundle bundle, o oVar) {
            this.f19469a = str;
            this.f19470b = i10;
            this.f19471c = i11;
            this.f19472d = new androidx.media3.session.legacy.m.e(str, i10, i11);
            this.f19473e = bundle;
            this.f19474f = oVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            e.this.f19455z.post(new a());
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    interface g {
        void a(MediaSessionCompat.j jVar);

        androidx.media3.session.legacy.m.e b();

        IBinder c(Intent intent);

        void onCreate();
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    class h implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Bundle> f19479a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        MediaBrowserService f19480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Messenger f19481c;

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ MediaSessionCompat.j f19483q;

            a(MediaSessionCompat.j jVar) {
                this.f19483q = jVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.f(this.f19483q);
            }
        }

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class b extends l<List<androidx.media3.session.legacy.c.i>> {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ m f19485f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Object obj, m mVar) {
                super(obj);
                this.f19485f = mVar;
            }

            @Override // androidx.media3.session.legacy.e.l
            public void a() {
                this.f19485f.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media3.session.legacy.e.l
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public void e(List<androidx.media3.session.legacy.c.i> list) {
                ArrayList arrayList;
                if (list == null) {
                    arrayList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    for (androidx.media3.session.legacy.c.i iVar : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        iVar.writeToParcel(parcelObtain, 0);
                        arrayList2.add(parcelObtain);
                    }
                    arrayList = arrayList2;
                }
                this.f19485f.c(arrayList);
            }
        }

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class c extends MediaBrowserService {
            c(Context context) {
                attachBaseContext(context);
            }

            @Override // android.service.media.MediaBrowserService
            public MediaBrowserService.BrowserRoot onGetRoot(String str, int i10, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                C0244e c0244eD = h.this.d(str, i10, bundle == null ? null : new Bundle(bundle));
                if (c0244eD == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(c0244eD.f19467a, c0244eD.f19468b);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
                h.this.e(str, new m<>(result));
            }
        }

        h() {
        }

        @Override // androidx.media3.session.legacy.e.g
        public void a(MediaSessionCompat.j jVar) {
            e.this.f19455z.a(new a(jVar));
        }

        @Override // androidx.media3.session.legacy.e.g
        public androidx.media3.session.legacy.m.e b() {
            f fVar = e.this.f19454y;
            if (fVar != null) {
                return fVar.f19472d;
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        @Override // androidx.media3.session.legacy.e.g
        public IBinder c(Intent intent) {
            return ((MediaBrowserService) C1774a.f(this.f19480b)).onBind(intent);
        }

        public C0244e d(String str, int i10, Bundle bundle) {
            Bundle bundle2;
            int i11 = -1;
            if (bundle == null || bundle.getInt("extra_client_version", 0) == 0) {
                bundle2 = null;
            } else {
                bundle.remove("extra_client_version");
                this.f19481c = new Messenger(e.this.f19455z);
                bundle2 = new Bundle();
                bundle2.putInt("extra_service_version", 2);
                bundle2.putBinder("extra_messenger", this.f19481c.getBinder());
                MediaSessionCompat.j jVar = e.this.f19448A;
                if (jVar != null) {
                    IMediaSession iMediaSessionC = jVar.c();
                    bundle2.putBinder("extra_session_binder", iMediaSessionC == null ? null : iMediaSessionC.asBinder());
                } else {
                    this.f19479a.add(bundle2);
                }
                i11 = bundle.getInt("extra_calling_pid", -1);
                bundle.remove("extra_calling_pid");
            }
            f fVar = e.this.new f(str, i11, i10, bundle, null);
            e eVar = e.this;
            eVar.f19454y = fVar;
            C0244e c0244eH = eVar.h(str, i10, bundle);
            e eVar2 = e.this;
            eVar2.f19454y = null;
            if (c0244eH == null) {
                return null;
            }
            if (this.f19481c != null) {
                eVar2.f19452w.add(fVar);
            }
            Bundle bundleC = c0244eH.c();
            if (bundle2 == null) {
                bundle2 = bundleC;
            } else if (bundleC != null) {
                bundle2.putAll(bundleC);
            }
            return new C0244e(c0244eH.d(), bundle2);
        }

        public void e(String str, m<List<Parcel>> mVar) {
            b bVar = new b(str, mVar);
            e eVar = e.this;
            eVar.f19454y = eVar.f19451v;
            eVar.i(str, bVar);
            e.this.f19454y = null;
        }

        void f(MediaSessionCompat.j jVar) {
            if (!this.f19479a.isEmpty()) {
                IMediaSession iMediaSessionC = jVar.c();
                if (iMediaSessionC != null) {
                    Iterator<Bundle> it = this.f19479a.iterator();
                    while (it.hasNext()) {
                        it.next().putBinder("extra_session_binder", iMediaSessionC.asBinder());
                    }
                }
                this.f19479a.clear();
            }
            ((MediaBrowserService) C1774a.f(this.f19480b)).setSessionToken((MediaSession.Token) C1774a.f((MediaSession.Token) jVar.i()));
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    class i extends h {

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class a extends l<androidx.media3.session.legacy.c.i> {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ m f19489f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, m mVar) {
                super(obj);
                this.f19489f = mVar;
            }

            @Override // androidx.media3.session.legacy.e.l
            public void a() {
                this.f19489f.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media3.session.legacy.e.l
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public void e(androidx.media3.session.legacy.c.i iVar) {
                if (iVar == null) {
                    this.f19489f.c(null);
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                iVar.writeToParcel(parcelObtain, 0);
                this.f19489f.c(parcelObtain);
            }
        }

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class b extends h.c {
            b(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
                i.this.g(str, new m<>(result));
            }
        }

        i() {
            super();
        }

        public void g(String str, m<Parcel> mVar) {
            a aVar = new a(str, mVar);
            e eVar = e.this;
            eVar.f19454y = eVar.f19451v;
            eVar.k(str, aVar);
            e.this.f19454y = null;
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    class j extends i {

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class a extends l<List<androidx.media3.session.legacy.c.i>> {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ m f19493f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Bundle f19494g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, m mVar, Bundle bundle) {
                super(obj);
                this.f19493f = mVar;
                this.f19494g = bundle;
            }

            @Override // androidx.media3.session.legacy.e.l
            public void a() {
                this.f19493f.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media3.session.legacy.e.l
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public void e(List<androidx.media3.session.legacy.c.i> list) {
                if (list == null) {
                    this.f19493f.c(null);
                    return;
                }
                if ((b() & 1) != 0) {
                    list = e.this.b(list, this.f19494g);
                }
                ArrayList arrayList = new ArrayList(list == null ? 0 : list.size());
                if (list != null) {
                    for (androidx.media3.session.legacy.c.i iVar : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        iVar.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                }
                this.f19493f.c(arrayList);
            }
        }

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class b extends i.b {
            b(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                j jVar = j.this;
                e eVar = e.this;
                eVar.f19454y = eVar.f19451v;
                jVar.h(str, new m<>(result), bundle);
                e.this.f19454y = null;
            }
        }

        j() {
            super();
        }

        public void h(String str, m<List<Parcel>> mVar, Bundle bundle) {
            a aVar = new a(str, mVar, bundle);
            e eVar = e.this;
            eVar.f19454y = eVar.f19451v;
            eVar.j(str, aVar, bundle);
            e.this.f19454y = null;
        }

        @Override // androidx.media3.session.legacy.e.g
        public void onCreate() {
            b bVar = new b(e.this);
            this.f19480b = bVar;
            bVar.onCreate();
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    class k extends j {
        k() {
            super();
        }

        @Override // androidx.media3.session.legacy.e.h, androidx.media3.session.legacy.e.g
        public androidx.media3.session.legacy.m.e b() {
            e eVar = e.this;
            f fVar = eVar.f19454y;
            if (fVar != null) {
                return fVar == eVar.f19451v ? new androidx.media3.session.legacy.m.e(((MediaBrowserService) C1774a.f(this.f19480b)).getCurrentBrowserInfo()) : fVar.f19472d;
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    public static class l<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f19498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f19499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f19500c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f19501d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f19502e;

        l(Object obj) {
            this.f19498a = obj;
        }

        public void a() {
            if (this.f19499b) {
                throw new IllegalStateException("detach() called when detach() had already been called for: " + this.f19498a);
            }
            if (this.f19500c) {
                throw new IllegalStateException("detach() called when sendResult() had already been called for: " + this.f19498a);
            }
            if (!this.f19501d) {
                this.f19499b = true;
                return;
            }
            throw new IllegalStateException("detach() called when sendError() had already been called for: " + this.f19498a);
        }

        int b() {
            return this.f19502e;
        }

        boolean c() {
            return this.f19499b || this.f19500c || this.f19501d;
        }

        void d(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f19498a);
        }

        void e(T t10) {
            throw null;
        }

        public void f(Bundle bundle) {
            if (!this.f19500c && !this.f19501d) {
                this.f19501d = true;
                d(bundle);
            } else {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f19498a);
            }
        }

        public void g(T t10) {
            if (!this.f19500c && !this.f19501d) {
                this.f19500c = true;
                e(t10);
            } else {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f19498a);
            }
        }

        void h(int i10) {
            this.f19502e = i10;
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    static class m<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        MediaBrowserService.Result f19503a;

        m(MediaBrowserService.Result result) {
            this.f19503a = result;
        }

        public void a() {
            this.f19503a.detach();
        }

        List<MediaBrowser.MediaItem> b(List<Parcel> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            for (Parcel parcel : list) {
                parcel.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void c(T t10) {
            if (t10 instanceof List) {
                this.f19503a.sendResult(b((List) t10));
                return;
            }
            if (!(t10 instanceof Parcel)) {
                this.f19503a.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) t10;
            parcel.setDataPosition(0);
            this.f19503a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    private class n {

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f19505q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ String f19506u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ int f19507v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ int f19508w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ Bundle f19509x;

            a(o oVar, String str, int i10, int i11, Bundle bundle) {
                this.f19505q = oVar;
                this.f19506u = str;
                this.f19507v = i10;
                this.f19508w = i11;
                this.f19509x = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.f19505q.asBinder();
                e.this.f19453x.remove(iBinderAsBinder);
                f fVar = e.this.new f(this.f19506u, this.f19507v, this.f19508w, this.f19509x, this.f19505q);
                e eVar = e.this;
                eVar.f19454y = fVar;
                C0244e c0244eH = eVar.h(this.f19506u, this.f19508w, this.f19509x);
                fVar.f19476h = c0244eH;
                e eVar2 = e.this;
                eVar2.f19454y = null;
                if (c0244eH != null) {
                    try {
                        eVar2.f19453x.put(iBinderAsBinder, fVar);
                        iBinderAsBinder.linkToDeath(fVar, 0);
                        if (e.this.f19448A != null) {
                            this.f19505q.b(c0244eH.d(), e.this.f19448A, c0244eH.c());
                            return;
                        }
                        return;
                    } catch (RemoteException unused) {
                        Log.w("MBServiceCompat", "Calling onConnect() failed. Dropping client. pkg=" + this.f19506u);
                        e.this.f19453x.remove(iBinderAsBinder);
                        return;
                    }
                }
                Log.i("MBServiceCompat", "No root for client " + this.f19506u + " from service " + getClass().getName());
                try {
                    this.f19505q.c();
                } catch (RemoteException unused2) {
                    Log.w("MBServiceCompat", "Calling onConnectFailed() failed. Ignoring. pkg=" + this.f19506u);
                }
            }
        }

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f19511q;

            b(o oVar) {
                this.f19511q = oVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVarRemove = e.this.f19453x.remove(this.f19511q.asBinder());
                if (fVarRemove != null) {
                    ((o) C1774a.f(fVarRemove.f19474f)).asBinder().unlinkToDeath(fVarRemove, 0);
                }
            }
        }

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class c implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f19513q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ String f19514u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ IBinder f19515v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ Bundle f19516w;

            c(o oVar, String str, IBinder iBinder, Bundle bundle) {
                this.f19513q = oVar;
                this.f19514u = str;
                this.f19515v = iBinder;
                this.f19516w = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = e.this.f19453x.get(this.f19513q.asBinder());
                if (fVar != null) {
                    e.this.a(this.f19514u, fVar, this.f19515v, this.f19516w);
                    return;
                }
                Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + this.f19514u);
            }
        }

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class d implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f19518q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ String f19519u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ IBinder f19520v;

            d(o oVar, String str, IBinder iBinder) {
                this.f19518q = oVar;
                this.f19519u = str;
                this.f19520v = iBinder;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = e.this.f19453x.get(this.f19518q.asBinder());
                if (fVar == null) {
                    Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + this.f19519u);
                    return;
                }
                if (e.this.s(this.f19519u, fVar, this.f19520v)) {
                    return;
                }
                Log.w("MBServiceCompat", "removeSubscription called for " + this.f19519u + " which is not subscribed");
            }
        }

        /* JADX INFO: renamed from: androidx.media3.session.legacy.e$n$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class RunnableC0245e implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f19522q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ String f19523u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ ResultReceiver f19524v;

            RunnableC0245e(o oVar, String str, ResultReceiver resultReceiver) {
                this.f19522q = oVar;
                this.f19523u = str;
                this.f19524v = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = e.this.f19453x.get(this.f19522q.asBinder());
                if (fVar != null) {
                    e.this.q(this.f19523u, fVar, this.f19524v);
                    return;
                }
                Log.w("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + this.f19523u);
            }
        }

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class f implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f19526q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ int f19527u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ String f19528v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ int f19529w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ Bundle f19530x;

            f(o oVar, int i10, String str, int i11, Bundle bundle) {
                this.f19526q = oVar;
                this.f19527u = i10;
                this.f19528v = str;
                this.f19529w = i11;
                this.f19530x = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar;
                IBinder iBinderAsBinder = this.f19526q.asBinder();
                e.this.f19453x.remove(iBinderAsBinder);
                Iterator<f> it = e.this.f19452w.iterator();
                while (true) {
                    fVar = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    f next = it.next();
                    if (next.f19471c == this.f19527u) {
                        fVar = (TextUtils.isEmpty(this.f19528v) || this.f19529w <= 0) ? e.this.new f(next.f19469a, next.f19470b, next.f19471c, this.f19530x, this.f19526q) : null;
                        it.remove();
                        break;
                    }
                }
                if (fVar == null) {
                    fVar = e.this.new f(this.f19528v, this.f19529w, this.f19527u, this.f19530x, this.f19526q);
                }
                e.this.f19453x.put(iBinderAsBinder, fVar);
                try {
                    iBinderAsBinder.linkToDeath(fVar, 0);
                } catch (RemoteException unused) {
                    Log.w("MBServiceCompat", "IBinder is already dead.");
                }
            }
        }

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class g implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f19532q;

            g(o oVar) {
                this.f19532q = oVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.f19532q.asBinder();
                f fVarRemove = e.this.f19453x.remove(iBinderAsBinder);
                if (fVarRemove != null) {
                    iBinderAsBinder.unlinkToDeath(fVarRemove, 0);
                }
            }
        }

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class h implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f19534q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ String f19535u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ Bundle f19536v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ ResultReceiver f19537w;

            h(o oVar, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f19534q = oVar;
                this.f19535u = str;
                this.f19536v = bundle;
                this.f19537w = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = e.this.f19453x.get(this.f19534q.asBinder());
                if (fVar != null) {
                    e.this.r(this.f19535u, this.f19536v, fVar, this.f19537w);
                    return;
                }
                Log.w("MBServiceCompat", "search for callback that isn't registered query=" + this.f19535u);
            }
        }

        /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
        class i implements Runnable {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o f19539q;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ String f19540u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ Bundle f19541v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ ResultReceiver f19542w;

            i(o oVar, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f19539q = oVar;
                this.f19540u = str;
                this.f19541v = bundle;
                this.f19542w = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = e.this.f19453x.get(this.f19539q.asBinder());
                if (fVar != null) {
                    e.this.o(this.f19540u, this.f19541v, fVar, this.f19542w);
                    return;
                }
                Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + this.f19540u + ", extras=" + this.f19541v);
            }
        }

        n() {
        }

        public void a(String str, IBinder iBinder, Bundle bundle, o oVar) {
            e.this.f19455z.a(new c(oVar, str, iBinder, bundle));
        }

        public void b(String str, int i10, int i11, Bundle bundle, o oVar) {
            if (e.this.f(str, i11)) {
                e.this.f19455z.a(new a(oVar, str, i10, i11, bundle));
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i11 + " package=" + str);
        }

        public void c(o oVar) {
            e.this.f19455z.a(new b(oVar));
        }

        public void d(String str, ResultReceiver resultReceiver, o oVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            e.this.f19455z.a(new RunnableC0245e(oVar, str, resultReceiver));
        }

        public void e(o oVar, String str, int i10, int i11, Bundle bundle) {
            e.this.f19455z.a(new f(oVar, i11, str, i10, bundle));
        }

        public void f(String str, IBinder iBinder, o oVar) {
            e.this.f19455z.a(new d(oVar, str, iBinder));
        }

        public void g(String str, Bundle bundle, ResultReceiver resultReceiver, o oVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            e.this.f19455z.a(new h(oVar, str, bundle, resultReceiver));
        }

        public void h(String str, Bundle bundle, ResultReceiver resultReceiver, o oVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            e.this.f19455z.a(new i(oVar, str, bundle, resultReceiver));
        }

        public void i(o oVar) {
            e.this.f19455z.a(new g(oVar));
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    private interface o {
        void a(String str, List<androidx.media3.session.legacy.c.i> list, Bundle bundle, Bundle bundle2);

        IBinder asBinder();

        void b(String str, MediaSessionCompat.j jVar, Bundle bundle);

        void c();
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    private static class p implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Messenger f19544a;

        p(Messenger messenger) {
            this.f19544a = messenger;
        }

        private void d(int i10, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = 2;
            if (bundle != null) {
                messageObtain.setData(bundle);
            }
            this.f19544a.send(messageObtain);
        }

        @Override // androidx.media3.session.legacy.e.o
        public void a(String str, List<androidx.media3.session.legacy.c.i> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", androidx.media3.session.legacy.b.b(list, MediaBrowserCompat$MediaItem.CREATOR));
            }
            d(3, bundle3);
        }

        @Override // androidx.media3.session.legacy.e.o
        public IBinder asBinder() {
            return this.f19544a.getBinder();
        }

        @Override // androidx.media3.session.legacy.e.o
        public void b(String str, MediaSessionCompat.j jVar, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("extra_service_version", 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            bundle2.putParcelable("data_media_session_token", androidx.media3.session.legacy.b.a(jVar, android.support.v4.media.session.MediaSessionCompat.Token.CREATOR));
            bundle2.putBundle("data_root_hints", bundle);
            d(1, bundle2);
        }

        @Override // androidx.media3.session.legacy.e.o
        public void c() throws RemoteException {
            d(2, null);
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompat.java */
    private static final class q extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f19545a;

        q(e eVar) {
            this.f19545a = eVar;
        }

        public void a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        public void b() {
            this.f19545a = null;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            e eVar = this.f19545a;
            if (eVar != null) {
                eVar.e(message);
            } else {
                removeCallbacksAndMessages(null);
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j10) {
            Bundle data = message.getData();
            data.setClassLoader((ClassLoader) C1774a.f(androidx.media3.session.legacy.c.class.getClassLoader()));
            data.putInt("data_calling_uid", Binder.getCallingUid());
            int callingPid = Binder.getCallingPid();
            if (callingPid > 0) {
                data.putInt("data_calling_pid", callingPid);
            } else if (!data.containsKey("data_calling_pid")) {
                data.putInt("data_calling_pid", -1);
            }
            return super.sendMessageAtTime(message, j10);
        }
    }

    void a(String str, f fVar, IBinder iBinder, Bundle bundle) {
        List<p340w0.c<IBinder, Bundle>> arrayList = fVar.f19475g.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        for (p340w0.c<IBinder, Bundle> cVar : arrayList) {
            if (iBinder == cVar.f47942a && androidx.media3.session.legacy.d.a(bundle, cVar.f47943b)) {
                return;
            }
        }
        arrayList.add(new p340w0.c<>(iBinder, bundle));
        fVar.f19475g.put(str, arrayList);
        p(str, fVar, bundle, null);
        this.f19454y = fVar;
        m(str, bundle);
        this.f19454y = null;
    }

    List<androidx.media3.session.legacy.c.i> b(List<androidx.media3.session.legacy.c.i> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        if (bundle == null) {
            return list;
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

    public void c(Context context) {
        attachBaseContext(context);
    }

    public final androidx.media3.session.legacy.m.e d() {
        return ((g) C1774a.f(this.f19449q)).b();
    }

    @SuppressLint({"RestrictedApi"})
    void e(Message message) {
        Bundle data = message.getData();
        switch (message.what) {
            case 1:
                Bundle bundle = data.getBundle("data_root_hints");
                MediaSessionCompat.a(bundle);
                this.f19450u.b(data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle, new p(message.replyTo));
                break;
            case 2:
                this.f19450u.c(new p(message.replyTo));
                break;
            case 3:
                Bundle bundle2 = data.getBundle("data_options");
                MediaSessionCompat.a(bundle2);
                this.f19450u.a(data.getString("data_media_item_id"), data.getBinder("data_callback_token"), bundle2, new p(message.replyTo));
                break;
            case 4:
                this.f19450u.f(data.getString("data_media_item_id"), data.getBinder("data_callback_token"), new p(message.replyTo));
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                this.f19450u.d(data.getString("data_media_item_id"), (ResultReceiver) data.getParcelable("data_result_receiver"), new p(message.replyTo));
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                Bundle bundle3 = data.getBundle("data_root_hints");
                MediaSessionCompat.a(bundle3);
                this.f19450u.e(new p(message.replyTo), data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle3);
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                this.f19450u.i(new p(message.replyTo));
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                Bundle bundle4 = data.getBundle("data_search_extras");
                MediaSessionCompat.a(bundle4);
                this.f19450u.g(data.getString("data_search_query"), bundle4, (ResultReceiver) data.getParcelable("data_result_receiver"), new p(message.replyTo));
                break;
            case 9:
                Bundle bundle5 = data.getBundle("data_custom_action_extras");
                MediaSessionCompat.a(bundle5);
                this.f19450u.h(data.getString("data_custom_action"), bundle5, (ResultReceiver) data.getParcelable("data_result_receiver"), new p(message.replyTo));
                break;
            default:
                Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                break;
        }
    }

    boolean f(String str, int i10) {
        String[] packagesForUid;
        if (str == null || (packagesForUid = getPackageManager().getPackagesForUid(i10)) == null) {
            return false;
        }
        for (String str2 : packagesForUid) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public void g(String str, Bundle bundle, l<Bundle> lVar) {
        lVar.f(null);
    }

    public abstract C0244e h(String str, int i10, Bundle bundle);

    public abstract void i(String str, l<List<androidx.media3.session.legacy.c.i>> lVar);

    public void j(String str, l<List<androidx.media3.session.legacy.c.i>> lVar, Bundle bundle) {
        lVar.h(1);
        i(str, lVar);
    }

    public void k(String str, l<androidx.media3.session.legacy.c.i> lVar) {
        lVar.h(2);
        lVar.g(null);
    }

    public void l(String str, Bundle bundle, l<List<androidx.media3.session.legacy.c.i>> lVar) {
        lVar.h(4);
        lVar.g(null);
    }

    void o(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        d dVar = new d(str, resultReceiver);
        this.f19454y = fVar;
        g(str, bundle == null ? Bundle.EMPTY : bundle, dVar);
        this.f19454y = null;
        if (dVar.c()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return ((g) C1774a.f(this.f19449q)).c(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 28) {
            this.f19449q = new k();
        } else {
            this.f19449q = new j();
        }
        this.f19449q.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f19455z.b();
    }

    void p(String str, f fVar, Bundle bundle, Bundle bundle2) {
        a aVar = new a(str, fVar, str, bundle, bundle2);
        this.f19454y = fVar;
        if (bundle == null) {
            i(str, aVar);
        } else {
            j(str, aVar, bundle);
        }
        this.f19454y = null;
        if (aVar.c()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + fVar.f19469a + " id=" + str);
    }

    void q(String str, f fVar, ResultReceiver resultReceiver) {
        b bVar = new b(str, resultReceiver);
        this.f19454y = fVar;
        k(str, bVar);
        this.f19454y = null;
        if (bVar.c()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
    }

    void r(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        c cVar = new c(str, resultReceiver);
        this.f19454y = fVar;
        l(str, bundle, cVar);
        this.f19454y = null;
        if (cVar.c()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
    }

    boolean s(String str, f fVar, IBinder iBinder) {
        boolean z10 = false;
        try {
            if (iBinder != null) {
                List<p340w0.c<IBinder, Bundle>> list = fVar.f19475g.get(str);
                if (list != null) {
                    Iterator<p340w0.c<IBinder, Bundle>> it = list.iterator();
                    while (it.hasNext()) {
                        if (iBinder == it.next().f47942a) {
                            it.remove();
                            z10 = true;
                        }
                    }
                    if (list.size() == 0) {
                        fVar.f19475g.remove(str);
                    }
                }
            } else if (fVar.f19475g.remove(str) != null) {
                z10 = true;
            }
            this.f19454y = fVar;
            n(str);
            this.f19454y = null;
            return z10;
        } catch (Throwable th) {
            this.f19454y = fVar;
            n(str);
            this.f19454y = null;
            throw th;
        }
    }

    public void t(MediaSessionCompat.j jVar) {
        if (jVar == null) {
            throw new IllegalArgumentException("Session token may not be null");
        }
        if (this.f19448A != null) {
            throw new IllegalStateException("The session token has already been set");
        }
        this.f19448A = jVar;
        ((g) C1774a.f(this.f19449q)).a(jVar);
    }

    public void n(String str) {
    }

    public void m(String str, Bundle bundle) {
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
