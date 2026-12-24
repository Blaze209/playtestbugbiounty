package androidx.media3.exoplayer;

import Z0.C1259c;
import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import p037c1.C1774a;

/* JADX INFO: renamed from: androidx.media3.exoplayer.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioFocusManager.java */
/* JADX INFO: loaded from: classes.dex */
final class C1452c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioManager f17575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f17576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f17577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C1259c f17578d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17580f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioFocusRequest f17582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17583i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f17581g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17579e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$a */
    /* JADX INFO: compiled from: AudioFocusManager.java */
    class a implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Handler f17584q;

        public a(Handler handler) {
            this.f17584q = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i10) {
            C1452c.this.h(i10);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i10) {
            this.f17584q.post(new Runnable() { // from class: androidx.media3.exoplayer.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17557q.b(i10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$b */
    /* JADX INFO: compiled from: AudioFocusManager.java */
    public interface b {
        void C(int i10);

        void r(float f10);
    }

    public C1452c(Context context, Handler handler, b bVar) {
        this.f17575a = (AudioManager) C1774a.f((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f17577c = bVar;
        this.f17576b = new a(handler);
    }

    private void a() {
        this.f17575a.abandonAudioFocus(this.f17576b);
    }

    private void b() {
        int i10 = this.f17579e;
        if (i10 == 1 || i10 == 0) {
            return;
        }
        if (p037c1.S.f22447a >= 26) {
            c();
        } else {
            a();
        }
    }

    private void c() {
        AudioFocusRequest audioFocusRequest = this.f17582h;
        if (audioFocusRequest != null) {
            this.f17575a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private static int e(C1259c c1259c) {
        if (c1259c == null) {
            return 0;
        }
        switch (c1259c.f12092c) {
            case 0:
                p037c1.r.i("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                if (c1259c.f12090a == 1) {
                    return 2;
                }
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
                return 3;
            case 15:
            default:
                p037c1.r.i("AudioFocusManager", "Unidentified audio usage: " + c1259c.f12092c);
                return 0;
            case 16:
                return 4;
        }
    }

    private void f(int i10) {
        b bVar = this.f17577c;
        if (bVar != null) {
            bVar.C(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2 && !q()) {
                n(4);
                return;
            } else {
                f(0);
                n(3);
                return;
            }
        }
        if (i10 == -1) {
            f(-1);
            b();
            n(1);
        } else if (i10 == 1) {
            n(2);
            f(1);
        } else {
            p037c1.r.i("AudioFocusManager", "Unknown focus change type: " + i10);
        }
    }

    private int j() {
        if (this.f17579e == 2) {
            return 1;
        }
        if ((p037c1.S.f22447a >= 26 ? l() : k()) == 1) {
            n(2);
            return 1;
        }
        n(1);
        return -1;
    }

    private int k() {
        return this.f17575a.requestAudioFocus(this.f17576b, p037c1.S.u0(((C1259c) C1774a.f(this.f17578d)).f12092c), this.f17580f);
    }

    private int l() {
        AudioFocusRequest audioFocusRequest = this.f17582h;
        if (audioFocusRequest == null || this.f17583i) {
            this.f17582h = (audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f17580f) : new AudioFocusRequest.Builder(this.f17582h)).setAudioAttributes(((C1259c) C1774a.f(this.f17578d)).b().f12096a).setWillPauseWhenDucked(q()).setOnAudioFocusChangeListener(this.f17576b).build();
            this.f17583i = false;
        }
        return this.f17575a.requestAudioFocus(this.f17582h);
    }

    private void n(int i10) {
        if (this.f17579e == i10) {
            return;
        }
        this.f17579e = i10;
        float f10 = i10 == 4 ? 0.2f : 1.0f;
        if (this.f17581g == f10) {
            return;
        }
        this.f17581g = f10;
        b bVar = this.f17577c;
        if (bVar != null) {
            bVar.r(f10);
        }
    }

    private boolean o(int i10) {
        return i10 != 1 && this.f17580f == 1;
    }

    private boolean q() {
        C1259c c1259c = this.f17578d;
        return c1259c != null && c1259c.f12090a == 1;
    }

    public float g() {
        return this.f17581g;
    }

    public void i() {
        this.f17577c = null;
        b();
        n(0);
    }

    public void m(C1259c c1259c) {
        if (p037c1.S.f(this.f17578d, c1259c)) {
            return;
        }
        this.f17578d = c1259c;
        int iE = e(c1259c);
        this.f17580f = iE;
        boolean z10 = true;
        if (iE != 1 && iE != 0) {
            z10 = false;
        }
        C1774a.b(z10, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int p(boolean z10, int i10) {
        if (!o(i10)) {
            b();
            n(0);
            return 1;
        }
        if (z10) {
            return j();
        }
        int i11 = this.f17579e;
        if (i11 != 1) {
            return i11 != 3 ? 1 : 0;
        }
        return -1;
    }
}
