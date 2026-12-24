package android.support.v4.media.session;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.MediaMetadataCompat;
import androidx.media.AudioAttributesCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediaControllerCompat$Callback implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final MediaController.Callback f13565a = new a(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IMediaControllerCallback f13566b;

    private static class a extends MediaController.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<MediaControllerCompat$Callback> f13568a;

        a(MediaControllerCompat$Callback mediaControllerCompat$Callback) {
            this.f13568a = new WeakReference<>(mediaControllerCompat$Callback);
        }

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13568a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.a(new android.support.v4.media.session.a(playbackInfo.getPlaybackType(), AudioAttributesCompat.c(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onExtrasChanged(Bundle bundle) {
            MediaSessionCompat.a(bundle);
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13568a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.b(bundle);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(MediaMetadata mediaMetadata) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13568a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.c(MediaMetadataCompat.b(mediaMetadata));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13568a.get();
            if (mediaControllerCompat$Callback == null || mediaControllerCompat$Callback.f13566b != null) {
                return;
            }
            mediaControllerCompat$Callback.d(PlaybackStateCompat.a(playbackState));
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueChanged(List<MediaSession.QueueItem> list) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13568a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.e(MediaSessionCompat.QueueItem.b(list));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13568a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.f(charSequence);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionDestroyed() {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13568a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.g();
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            MediaSessionCompat.a(bundle);
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13568a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.h(str, bundle);
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        i(8, null, null);
    }

    public void g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class StubCompat extends IMediaControllerCallback.Stub {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final WeakReference<MediaControllerCompat$Callback> f13567q;

        StubCompat(MediaControllerCompat$Callback mediaControllerCompat$Callback) {
            this.f13567q = new WeakReference<>(mediaControllerCompat$Callback);
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void B4(ParcelableVolumeInfo parcelableVolumeInfo) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13567q.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(4, parcelableVolumeInfo != null ? new android.support.v4.media.session.a(parcelableVolumeInfo.f13616q, parcelableVolumeInfo.f13617u, parcelableVolumeInfo.f13618v, parcelableVolumeInfo.f13619w, parcelableVolumeInfo.f13620x) : null, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void E() {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13567q.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(13, null, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void F(Bundle bundle) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13567q.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(7, bundle, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void F2(MediaMetadataCompat mediaMetadataCompat) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13567q.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(3, mediaMetadataCompat, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void G(List<MediaSessionCompat.QueueItem> list) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13567q.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(5, list, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void P(boolean z10) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13567q.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(11, Boolean.valueOf(z10), null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void T(CharSequence charSequence) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13567q.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(6, charSequence, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void V() {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13567q.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(8, null, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void c0(int i10) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13567q.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(12, Integer.valueOf(i10), null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void n0(String str, Bundle bundle) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13567q.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(1, str, bundle);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void p(int i10) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13567q.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(9, Integer.valueOf(i10), null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void t4(PlaybackStateCompat playbackStateCompat) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f13567q.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(2, playbackStateCompat, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void S(boolean z10) {
        }
    }

    public void a(android.support.v4.media.session.a aVar) {
    }

    public void b(Bundle bundle) {
    }

    public void c(MediaMetadataCompat mediaMetadataCompat) {
    }

    public void d(PlaybackStateCompat playbackStateCompat) {
    }

    public void e(List<MediaSessionCompat.QueueItem> list) {
    }

    public void f(CharSequence charSequence) {
    }

    public void h(String str, Bundle bundle) {
    }

    void i(int i10, Object obj, Bundle bundle) {
    }
}
