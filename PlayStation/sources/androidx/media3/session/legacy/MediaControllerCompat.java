package androidx.media3.session.legacy;

import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p037c1.C1774a;

/* JADX INFO: loaded from: classes.dex */
public final class MediaControllerCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaSessionCompat.j f19309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Callback> f19310c;

    static class MediaControllerImplApi21 implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final MediaController f19318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f19319b = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<Callback> f19320c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private HashMap<Callback, ExtraCallback> f19321d = new HashMap<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final MediaSessionCompat.j f19322e;

        private static class ExtraCallback extends Callback.StubCompat {
            ExtraCallback(Callback callback) {
                super(callback);
            }

            @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback.StubCompat, androidx.media3.session.legacy.IMediaControllerCallback
            public void F(Bundle bundle) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback.StubCompat, androidx.media3.session.legacy.IMediaControllerCallback
            public void G(List<MediaSessionCompat.h> list) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback.StubCompat, androidx.media3.session.legacy.IMediaControllerCallback
            public void J2(j jVar) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback.StubCompat, androidx.media3.session.legacy.IMediaControllerCallback
            public void O3(q qVar) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback.StubCompat, androidx.media3.session.legacy.IMediaControllerCallback
            public void T(CharSequence charSequence) {
                throw new AssertionError();
            }

            @Override // androidx.media3.session.legacy.MediaControllerCompat.Callback.StubCompat, androidx.media3.session.legacy.IMediaControllerCallback
            public void V() {
                throw new AssertionError();
            }
        }

        private static class a extends ResultReceiver {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private WeakReference<MediaControllerImplApi21> f19323q;

            a(MediaControllerImplApi21 mediaControllerImplApi21) {
                super(null);
                this.f19323q = new WeakReference<>(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            protected void onReceiveResult(int i10, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = this.f19323q.get();
                if (mediaControllerImplApi21 == null || bundle == null) {
                    return;
                }
                synchronized (mediaControllerImplApi21.f19319b) {
                    mediaControllerImplApi21.f19322e.p(IMediaSession.Stub.Z(bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER")));
                    mediaControllerImplApi21.f19322e.r(D2.a.b(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                    mediaControllerImplApi21.u();
                }
            }
        }

        MediaControllerImplApi21(Context context, MediaSessionCompat.j jVar) {
            this.f19322e = jVar;
            this.f19318a = new MediaController(context, (MediaSession.Token) C1774a.f(jVar.i()));
            if (jVar.c() == null) {
                v();
            }
        }

        private void v() {
            f("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new a(this));
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public void X(i iVar) {
            if ((g() & 4) == 0) {
                throw new UnsupportedOperationException("This session doesn't support queue management operations");
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", androidx.media3.session.legacy.b.a(iVar, MediaDescriptionCompat.CREATOR));
            f("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM", bundle, null);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public c a() {
            MediaController.PlaybackInfo playbackInfo = this.f19318a.getPlaybackInfo();
            if (playbackInfo != null) {
                return new c(playbackInfo.getPlaybackType(), (androidx.media3.session.legacy.a) C1774a.f(androidx.media3.session.legacy.a.g(playbackInfo.getAudioAttributes())), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume());
            }
            return null;
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public r b() {
            IMediaSession iMediaSessionC = this.f19322e.c();
            if (iMediaSessionC != null) {
                try {
                    return iMediaSessionC.b();
                } catch (RemoteException e10) {
                    Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", e10);
                }
            }
            PlaybackState playbackState = this.f19318a.getPlaybackState();
            if (playbackState != null) {
                return r.a(playbackState);
            }
            return null;
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public void c(int i10, int i11) {
            this.f19318a.adjustVolume(i10, i11);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public boolean d(KeyEvent keyEvent) {
            return this.f19318a.dispatchMediaButtonEvent(keyEvent);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public void e(int i10, int i11) {
            this.f19318a.setVolumeTo(i10, i11);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public void f(String str, Bundle bundle, ResultReceiver resultReceiver) {
            this.f19318a.sendCommand(str, bundle, resultReceiver);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public long g() {
            return this.f19318a.getFlags();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public Bundle getExtras() {
            return this.f19318a.getExtras();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public j getMetadata() {
            MediaMetadata metadata = this.f19318a.getMetadata();
            if (metadata != null) {
                return j.b(metadata);
            }
            return null;
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public int h() {
            IMediaSession iMediaSessionC = this.f19322e.c();
            if (iMediaSessionC == null) {
                return -1;
            }
            try {
                return iMediaSessionC.h();
            } catch (RemoteException e10) {
                Log.e("MediaControllerCompat", "Dead object in getRepeatMode.", e10);
                return -1;
            }
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public String i() {
            return this.f19318a.getPackageName();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public boolean j() {
            return this.f19322e.c() != null;
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public final void k(Callback callback, Handler handler) {
            this.f19318a.registerCallback((MediaController.Callback) C1774a.f(callback.f19311a), handler);
            synchronized (this.f19319b) {
                IMediaSession iMediaSessionC = this.f19322e.c();
                if (iMediaSessionC != null) {
                    ExtraCallback extraCallback = new ExtraCallback(callback);
                    this.f19321d.put(callback, extraCallback);
                    callback.f19313c = extraCallback;
                    try {
                        iMediaSessionC.y4(extraCallback);
                        callback.m(13, null, null);
                    } catch (RemoteException e10) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e10);
                    }
                } else {
                    callback.f19313c = null;
                    this.f19320c.add(callback);
                }
            }
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public d l() {
            MediaController.TransportControls transportControls = this.f19318a.getTransportControls();
            return Build.VERSION.SDK_INT >= 29 ? new h(transportControls) : new g(transportControls);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public int m() {
            return this.f19318a.getRatingType();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public CharSequence n() {
            return this.f19318a.getQueueTitle();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public void o(i iVar, int i10) {
            if ((g() & 4) == 0) {
                throw new UnsupportedOperationException("This session doesn't support queue management operations");
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", androidx.media3.session.legacy.b.a(iVar, MediaDescriptionCompat.CREATOR));
            bundle.putInt("android.support.v4.media.session.command.ARGUMENT_INDEX", i10);
            f("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT", bundle, null);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public Object p() {
            return this.f19318a;
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public int q() {
            IMediaSession iMediaSessionC = this.f19322e.c();
            if (iMediaSessionC == null) {
                return -1;
            }
            try {
                return iMediaSessionC.q();
            } catch (RemoteException e10) {
                Log.e("MediaControllerCompat", "Dead object in getShuffleMode.", e10);
                return -1;
            }
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public boolean r() {
            IMediaSession iMediaSessionC = this.f19322e.c();
            if (iMediaSessionC == null) {
                return false;
            }
            try {
                return iMediaSessionC.r();
            } catch (RemoteException e10) {
                Log.e("MediaControllerCompat", "Dead object in isCaptioningEnabled.", e10);
                return false;
            }
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public List<MediaSessionCompat.h> s() {
            List<MediaSession.QueueItem> queue = this.f19318a.getQueue();
            if (queue != null) {
                return MediaSessionCompat.h.b(queue);
            }
            return null;
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.a
        public final void t(Callback callback) {
            this.f19318a.unregisterCallback((MediaController.Callback) C1774a.f(callback.f19311a));
            synchronized (this.f19319b) {
                IMediaSession iMediaSessionC = this.f19322e.c();
                if (iMediaSessionC != null) {
                    try {
                        ExtraCallback extraCallbackRemove = this.f19321d.remove(callback);
                        if (extraCallbackRemove != null) {
                            callback.f19313c = null;
                            iMediaSessionC.y2(extraCallbackRemove);
                        }
                    } catch (RemoteException e10) {
                        Log.e("MediaControllerCompat", "Dead object in unregisterCallback.", e10);
                    }
                } else {
                    this.f19320c.remove(callback);
                }
            }
        }

        void u() {
            IMediaSession iMediaSessionC = this.f19322e.c();
            if (iMediaSessionC == null) {
                return;
            }
            for (Callback callback : this.f19320c) {
                ExtraCallback extraCallback = new ExtraCallback(callback);
                this.f19321d.put(callback, extraCallback);
                callback.f19313c = extraCallback;
                try {
                    iMediaSessionC.y4(extraCallback);
                    callback.m(13, null, null);
                } catch (RemoteException e10) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e10);
                }
            }
            this.f19320c.clear();
        }
    }

    interface a {
        void X(i iVar);

        c a();

        r b();

        void c(int i10, int i11);

        boolean d(KeyEvent keyEvent);

        void e(int i10, int i11);

        void f(String str, Bundle bundle, ResultReceiver resultReceiver);

        long g();

        Bundle getExtras();

        j getMetadata();

        int h();

        String i();

        boolean j();

        void k(Callback callback, Handler handler);

        d l();

        int m();

        CharSequence n();

        void o(i iVar, int i10);

        Object p();

        int q();

        boolean r();

        List<MediaSessionCompat.h> s();

        void t(Callback callback);
    }

    static class b extends MediaControllerImplApi21 {
        b(Context context, MediaSessionCompat.j jVar) {
            super(context, jVar);
        }
    }

    public static abstract class d {
        d() {
        }

        public abstract void a();

        public abstract void b();

        public abstract void c();

        public abstract void d(String str, Bundle bundle);

        public abstract void e(String str, Bundle bundle);

        public abstract void f(Uri uri, Bundle bundle);

        public abstract void g();

        public abstract void h(String str, Bundle bundle);

        public abstract void i(String str, Bundle bundle);

        public abstract void j(Uri uri, Bundle bundle);

        public abstract void k();

        public abstract void l(long j10);

        public abstract void m(String str, Bundle bundle);

        public abstract void n(float f10);

        public abstract void o(int i10);

        public abstract void p(int i10);

        public abstract void q();

        public abstract void r();

        public abstract void s(long j10);

        public abstract void t();
    }

    static class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final MediaController.TransportControls f19329a;

        e(MediaController.TransportControls transportControls) {
            this.f19329a = transportControls;
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void a() {
            this.f19329a.fastForward();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void b() {
            this.f19329a.pause();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void c() {
            this.f19329a.play();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void d(String str, Bundle bundle) {
            this.f19329a.playFromMediaId(str, bundle);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void e(String str, Bundle bundle) {
            this.f19329a.playFromSearch(str, bundle);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void k() {
            this.f19329a.rewind();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void l(long j10) {
            this.f19329a.seekTo(j10);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void m(String str, Bundle bundle) {
            MediaControllerCompat.x(str, bundle);
            this.f19329a.sendCustomAction(str, bundle);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void n(float f10) {
            if (f10 == 0.0f) {
                throw new IllegalArgumentException("speed must not be zero");
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", f10);
            m("android.support.v4.media.session.action.SET_PLAYBACK_SPEED", bundle);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void o(int i10) {
            Bundle bundle = new Bundle();
            bundle.putInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE", i10);
            m("android.support.v4.media.session.action.SET_REPEAT_MODE", bundle);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void p(int i10) {
            Bundle bundle = new Bundle();
            bundle.putInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE", i10);
            m("android.support.v4.media.session.action.SET_SHUFFLE_MODE", bundle);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void q() {
            this.f19329a.skipToNext();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void r() {
            this.f19329a.skipToPrevious();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void s(long j10) {
            this.f19329a.skipToQueueItem(j10);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void t() {
            this.f19329a.stop();
        }
    }

    static class f extends e {
        f(MediaController.TransportControls transportControls) {
            super(transportControls);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void f(Uri uri, Bundle bundle) {
            this.f19329a.playFromUri(uri, bundle);
        }
    }

    static class g extends f {
        g(MediaController.TransportControls transportControls) {
            super(transportControls);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void g() {
            this.f19329a.prepare();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void h(String str, Bundle bundle) {
            this.f19329a.prepareFromMediaId(str, bundle);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void i(String str, Bundle bundle) {
            this.f19329a.prepareFromSearch(str, bundle);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.d
        public void j(Uri uri, Bundle bundle) {
            this.f19329a.prepareFromUri(uri, bundle);
        }
    }

    static class h extends g {
        h(MediaController.TransportControls transportControls) {
            super(transportControls);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.e, androidx.media3.session.legacy.MediaControllerCompat.d
        public void n(float f10) {
            if (f10 == 0.0f) {
                throw new IllegalArgumentException("speed must not be zero");
            }
            this.f19329a.setPlaybackSpeed(f10);
        }
    }

    public MediaControllerCompat(Context context, MediaSessionCompat mediaSessionCompat) {
        this(context, mediaSessionCompat.e());
    }

    static void x(String str, Bundle bundle) {
        if (str == null) {
            return;
        }
        if (str.equals("android.support.v4.media.session.action.FOLLOW") || str.equals("android.support.v4.media.session.action.UNFOLLOW")) {
            if (bundle == null || !bundle.containsKey("android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE")) {
                throw new IllegalArgumentException("An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action " + str + ".");
            }
        }
    }

    public void a(i iVar, int i10) {
        this.f19308a.o(iVar, i10);
    }

    public void b(int i10, int i11) {
        this.f19308a.c(i10, i11);
    }

    public boolean c(KeyEvent keyEvent) {
        if (keyEvent != null) {
            return this.f19308a.d(keyEvent);
        }
        throw new IllegalArgumentException("KeyEvent may not be null");
    }

    public Bundle d() {
        return this.f19308a.getExtras();
    }

    public long e() {
        return this.f19308a.g();
    }

    public Object f() {
        return this.f19308a.p();
    }

    public j g() {
        return this.f19308a.getMetadata();
    }

    public String h() {
        return this.f19308a.i();
    }

    public c i() {
        return this.f19308a.a();
    }

    public r j() {
        return this.f19308a.b();
    }

    public List<MediaSessionCompat.h> k() {
        return this.f19308a.s();
    }

    public CharSequence l() {
        return this.f19308a.n();
    }

    public int m() {
        return this.f19308a.m();
    }

    public int n() {
        return this.f19308a.h();
    }

    public int o() {
        return this.f19308a.q();
    }

    public d p() {
        return this.f19308a.l();
    }

    public boolean q() {
        return this.f19308a.r();
    }

    public boolean r() {
        return this.f19308a.j();
    }

    public void s(Callback callback, Handler handler) {
        if (callback == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (!this.f19310c.add(callback)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        callback.n(handler);
        this.f19308a.k(callback, handler);
    }

    public void t(i iVar) {
        this.f19308a.X(iVar);
    }

    public void u(String str, Bundle bundle, ResultReceiver resultReceiver) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command must neither be null nor empty");
        }
        this.f19308a.f(str, bundle, resultReceiver);
    }

    public void v(int i10, int i11) {
        this.f19308a.e(i10, i11);
    }

    public void w(Callback callback) {
        if (callback == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (!this.f19310c.remove(callback)) {
            Log.w("MediaControllerCompat", "the callback has never been registered");
            return;
        }
        try {
            this.f19308a.t(callback);
        } finally {
            callback.n(null);
        }
    }

    public MediaControllerCompat(Context context, MediaSessionCompat.j jVar) {
        if (jVar == null) {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
        this.f19310c = Collections.synchronizedSet(new HashSet());
        this.f19309b = jVar;
        if (Build.VERSION.SDK_INT >= 29) {
            this.f19308a = new b(context, jVar);
        } else {
            this.f19308a = new MediaControllerImplApi21(context, jVar);
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f19324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.session.legacy.a f19325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f19326c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f19327d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f19328e;

        c(int i10, int i11, int i12, int i13, int i14) {
            this(i10, new androidx.media3.session.legacy.a.e().d(i11).a(), i12, i13, i14);
        }

        public androidx.media3.session.legacy.a a() {
            return this.f19325b;
        }

        public int b() {
            return this.f19328e;
        }

        public int c() {
            return this.f19327d;
        }

        public int d() {
            return this.f19324a;
        }

        public int e() {
            return this.f19326c;
        }

        c(int i10, androidx.media3.session.legacy.a aVar, int i11, int i12, int i13) {
            this.f19324a = i10;
            this.f19325b = aVar;
            this.f19326c = i11;
            this.f19327d = i12;
            this.f19328e = i13;
        }
    }

    public static abstract class Callback implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MediaController.Callback f19311a = new a(this);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        b f19312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        IMediaControllerCallback f19313c;

        private static class a extends MediaController.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference<Callback> f19315a;

            a(Callback callback) {
                this.f19315a = new WeakReference<>(callback);
            }

            @Override // android.media.session.MediaController.Callback
            public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                Callback callback = this.f19315a.get();
                if (callback == null || playbackInfo == null) {
                    return;
                }
                callback.a(new c(playbackInfo.getPlaybackType(), (androidx.media3.session.legacy.a) C1774a.f(androidx.media3.session.legacy.a.g(playbackInfo.getAudioAttributes())), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
            }

            @Override // android.media.session.MediaController.Callback
            public void onExtrasChanged(Bundle bundle) {
                MediaSessionCompat.a(bundle);
                Callback callback = this.f19315a.get();
                if (callback != null) {
                    callback.c(bundle);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onMetadataChanged(MediaMetadata mediaMetadata) {
                Callback callback = this.f19315a.get();
                if (callback != null) {
                    callback.d(j.b(mediaMetadata));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onPlaybackStateChanged(PlaybackState playbackState) {
                Callback callback = this.f19315a.get();
                if (callback == null || callback.f19313c != null) {
                    return;
                }
                callback.e(r.a(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueChanged(List<MediaSession.QueueItem> list) {
                Callback callback = this.f19315a.get();
                if (callback != null) {
                    callback.f(MediaSessionCompat.h.b(list));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueTitleChanged(CharSequence charSequence) {
                Callback callback = this.f19315a.get();
                if (callback != null) {
                    callback.g(charSequence);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionDestroyed() {
                Callback callback = this.f19315a.get();
                if (callback != null) {
                    callback.i();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionEvent(String str, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                Callback callback = this.f19315a.get();
                if (callback != null) {
                    callback.j(str, bundle);
                }
            }
        }

        private class b extends Handler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            boolean f19316a;

            b(Looper looper) {
                super(looper);
                this.f19316a = false;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (this.f19316a) {
                    switch (message.what) {
                        case 1:
                            Bundle data = message.getData();
                            MediaSessionCompat.a(data);
                            Callback.this.j((String) message.obj, data);
                            break;
                        case 2:
                            Callback.this.e((r) message.obj);
                            break;
                        case 3:
                            Callback.this.d((j) message.obj);
                            break;
                        case 4:
                            Callback.this.a((c) message.obj);
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                            Callback.this.f((List) message.obj);
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                            Callback.this.g((CharSequence) message.obj);
                            break;
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                            Bundle bundle = (Bundle) message.obj;
                            MediaSessionCompat.a(bundle);
                            Callback.this.c(bundle);
                            break;
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                            Callback.this.i();
                            break;
                        case 9:
                            Callback.this.h(((Integer) message.obj).intValue());
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                            Callback.this.b(((Boolean) message.obj).booleanValue());
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                            Callback.this.l(((Integer) message.obj).intValue());
                            break;
                        case 13:
                            Callback.this.k();
                            break;
                    }
                }
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            m(8, null, null);
        }

        void m(int i10, Object obj, Bundle bundle) {
            b bVar = this.f19312b;
            if (bVar != null) {
                Message messageObtainMessage = bVar.obtainMessage(i10, obj);
                if (bundle != null) {
                    messageObtainMessage.setData(bundle);
                }
                messageObtainMessage.sendToTarget();
            }
        }

        void n(Handler handler) {
            if (handler != null) {
                b bVar = new b(handler.getLooper());
                this.f19312b = bVar;
                bVar.f19316a = true;
            } else {
                b bVar2 = this.f19312b;
                if (bVar2 != null) {
                    bVar2.f19316a = false;
                    bVar2.removeCallbacksAndMessages(null);
                    this.f19312b = null;
                }
            }
        }

        public void i() {
        }

        public void k() {
        }

        private static class StubCompat extends IMediaControllerCallback.Stub {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private final WeakReference<Callback> f19314q;

            StubCompat(Callback callback) {
                this.f19314q = new WeakReference<>(callback);
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void E() {
                Callback callback = this.f19314q.get();
                if (callback != null) {
                    callback.m(13, null, null);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void F(Bundle bundle) {
                Callback callback = this.f19314q.get();
                if (callback != null) {
                    callback.m(7, bundle, null);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void G(List<MediaSessionCompat.h> list) {
                Callback callback = this.f19314q.get();
                if (callback != null) {
                    callback.m(5, list, null);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void J2(j jVar) {
                Callback callback = this.f19314q.get();
                if (callback != null) {
                    callback.m(3, jVar, null);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void O3(q qVar) {
                Callback callback = this.f19314q.get();
                if (callback != null) {
                    callback.m(4, qVar != null ? new c(qVar.f19583q, qVar.f19584u, qVar.f19585v, qVar.f19586w, qVar.f19587x) : null, null);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void P(boolean z10) {
                Callback callback = this.f19314q.get();
                if (callback != null) {
                    callback.m(11, Boolean.valueOf(z10), null);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void T(CharSequence charSequence) {
                Callback callback = this.f19314q.get();
                if (callback != null) {
                    callback.m(6, charSequence, null);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void V() {
                Callback callback = this.f19314q.get();
                if (callback != null) {
                    callback.m(8, null, null);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void c0(int i10) {
                Callback callback = this.f19314q.get();
                if (callback != null) {
                    callback.m(12, Integer.valueOf(i10), null);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void g3(r rVar) {
                Callback callback = this.f19314q.get();
                if (callback != null) {
                    callback.m(2, rVar, null);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void n0(String str, Bundle bundle) {
                Callback callback = this.f19314q.get();
                if (callback != null) {
                    callback.m(1, str, bundle);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void p(int i10) {
                Callback callback = this.f19314q.get();
                if (callback != null) {
                    callback.m(9, Integer.valueOf(i10), null);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void S(boolean z10) {
            }
        }

        public void a(c cVar) {
        }

        public void b(boolean z10) {
        }

        public void c(Bundle bundle) {
        }

        public void d(j jVar) {
        }

        public void e(r rVar) {
        }

        public void f(List<MediaSessionCompat.h> list) {
        }

        public void g(CharSequence charSequence) {
        }

        public void h(int i10) {
        }

        public void l(int i10) {
        }

        public void j(String str, Bundle bundle) {
        }
    }
}
