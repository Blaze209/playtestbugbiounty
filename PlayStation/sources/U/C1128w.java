package U;

import android.content.Context;
import app.notifee.core.event.NotificationEvent;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: renamed from: U.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PendingRecording.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001b\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020\u00102\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010'R\u0014\u0010)\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(R\u001e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010*R\u0018\u0010!\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010,R\u0016\u0010.\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010-R\u0016\u0010/\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010-R\u0016\u00100\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010-¨\u00061"}, d2 = {"LU/w;", "", "Landroid/content/Context;", "context", "LU/U;", "recorder", "LU/u;", "outputOptions", "<init>", "(Landroid/content/Context;LU/U;LU/u;)V", "b", "()Landroid/content/Context;", "f", "()LU/U;", "e", "()LU/u;", "Ljava/util/concurrent/Executor;", "d", "()Ljava/util/concurrent/Executor;", "Lw0/a;", "LU/J0;", "c", "()Lw0/a;", "", "g", "()Z", "h", "i", "initialMuted", "k", "(Z)LU/w;", "a", "()LU/w;", "listenerExecutor", "listener", "LU/h0;", "j", "(Ljava/util/concurrent/Executor;Lw0/a;)LU/h0;", "LU/U;", "LU/u;", "Landroid/content/Context;", "applicationContext", "Lw0/a;", "eventListener", "Ljava/util/concurrent/Executor;", "Z", "isAudioEnabled", "isAudioInitialMuted", "isPersistent", "camera-video_release"}, k = 1, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class C1128w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final U recorder;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1126u outputOptions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context applicationContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private p340w0.a<J0> eventListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Executor listenerExecutor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isAudioEnabled;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isAudioInitialMuted;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isPersistent;

    public C1128w(Context context, U recorder, AbstractC1126u outputOptions) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(recorder, "recorder");
        kotlin.jvm.internal.l.g(outputOptions, "outputOptions");
        this.recorder = recorder;
        this.outputOptions = outputOptions;
        Context contextA = D.f.a(context);
        kotlin.jvm.internal.l.f(contextA, "getApplicationContext(context)");
        this.applicationContext = contextA;
    }

    public static /* synthetic */ C1128w l(C1128w c1128w, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return c1128w.k(z10);
    }

    public final C1128w a() {
        this.isPersistent = true;
        return this;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Context getApplicationContext() {
        return this.applicationContext;
    }

    public final p340w0.a<J0> c() {
        return this.eventListener;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Executor getListenerExecutor() {
        return this.listenerExecutor;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final AbstractC1126u getOutputOptions() {
        return this.outputOptions;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final U getRecorder() {
        return this.recorder;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsAudioEnabled() {
        return this.isAudioEnabled;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsAudioInitialMuted() {
        return this.isAudioInitialMuted;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsPersistent() {
        return this.isPersistent;
    }

    public final C1111h0 j(Executor listenerExecutor, p340w0.a<J0> listener) {
        kotlin.jvm.internal.l.g(listenerExecutor, "listenerExecutor");
        kotlin.jvm.internal.l.g(listener, "listener");
        p340w0.f.h(listenerExecutor, "Listener Executor can't be null.");
        p340w0.f.h(listener, "Event listener can't be null");
        this.listenerExecutor = listenerExecutor;
        this.eventListener = listener;
        C1111h0 c1111h0L0 = this.recorder.L0(this);
        kotlin.jvm.internal.l.f(c1111h0L0, "recorder.start(this)");
        return c1111h0L0;
    }

    public final C1128w k(boolean initialMuted) {
        if (androidx.core.content.f.b(this.applicationContext, "android.permission.RECORD_AUDIO") == -1) {
            throw new SecurityException("Attempted to enable audio for recording but application does not have RECORD_AUDIO permission granted.");
        }
        p340w0.f.j(this.recorder.P(), "The Recorder this recording is associated to doesn't support audio.");
        this.isAudioEnabled = true;
        this.isAudioInitialMuted = initialMuted;
        return this;
    }
}
