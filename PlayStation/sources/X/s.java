package X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.os.Build;
import androidx.camera.video.internal.compat.quirk.AudioTimestampFramePositionIncorrectQuirk;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p354x.C3236g0;

/* JADX INFO: compiled from: AudioStreamImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class s implements p {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f10551m = TimeUnit.MILLISECONDS.toNanos(500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AudioRecord f10552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1187a f10553b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f10558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p.a f10559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Executor f10560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f10561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AudioManager.AudioRecordingCallback f10562k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f10554c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f10555d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicReference<Boolean> f10556e = new AtomicReference<>(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f10563l = false;

    /* JADX INFO: compiled from: AudioStreamImpl.java */
    class a extends AudioManager.AudioRecordingCallback {
        a() {
        }

        @Override // android.media.AudioManager.AudioRecordingCallback
        public void onRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
            for (AudioRecordingConfiguration audioRecordingConfiguration : list) {
                if (Y.b.a(audioRecordingConfiguration) == s.this.f10552a.getAudioSessionId()) {
                    s.this.m(Y.d.b(audioRecordingConfiguration));
                    return;
                }
            }
        }
    }

    public s(AbstractC1187a abstractC1187a, Context context) throws p.b {
        if (!k(abstractC1187a.f(), abstractC1187a.e(), abstractC1187a.b())) {
            throw new UnsupportedOperationException(String.format("The combination of sample rate %d, channel count %d and audio format %d is not supported.", Integer.valueOf(abstractC1187a.f()), Integer.valueOf(abstractC1187a.e()), Integer.valueOf(abstractC1187a.b())));
        }
        this.f10553b = abstractC1187a;
        this.f10558g = abstractC1187a.d();
        int i10 = i(abstractC1187a.f(), abstractC1187a.e(), abstractC1187a.b());
        p340w0.f.i(i10 > 0);
        int i11 = i10 * 2;
        this.f10557f = i11;
        AudioRecord audioRecordG = g(i11, abstractC1187a, context);
        this.f10552a = audioRecordG;
        d(audioRecordG);
    }

    private static void d(AudioRecord audioRecord) throws p.b {
        if (audioRecord.getState() == 1) {
            return;
        }
        audioRecord.release();
        throw new p.b("Unable to initialize AudioRecord");
    }

    private void e() {
        p340w0.f.j(!this.f10554c.get(), "AudioStream has been released.");
    }

    private void f() {
        p340w0.f.j(this.f10555d.get(), "AudioStream has not been started.");
    }

    private static AudioRecord g(int i10, AbstractC1187a abstractC1187a, Context context) {
        int i11 = Build.VERSION.SDK_INT;
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(abstractC1187a.f()).setChannelMask(t.b(abstractC1187a.e())).setEncoding(abstractC1187a.b()).build();
        AudioRecord.Builder builderB = Y.a.b();
        if (i11 >= 31 && context != null) {
            Y.e.a(builderB, context);
        }
        Y.a.d(builderB, abstractC1187a.c());
        Y.a.c(builderB, audioFormatBuild);
        Y.a.e(builderB, i10);
        return Y.a.a(builderB);
    }

    private long h() {
        long jC;
        if (this.f10563l) {
            jC = -1;
        } else {
            AudioTimestamp audioTimestamp = new AudioTimestamp();
            if (Y.b.b(this.f10552a, audioTimestamp, 0) == 0) {
                jC = t.c(this.f10553b.f(), this.f10561j, audioTimestamp);
                if (Math.abs(jC - System.nanoTime()) > f10551m) {
                    this.f10563l = true;
                }
            } else {
                C3236g0.l("AudioStreamImpl", "Unable to get audio timestamp");
            }
            jC = -1;
        }
        return jC == -1 ? System.nanoTime() : jC;
    }

    private static int i(int i10, int i11, int i12) {
        return AudioRecord.getMinBufferSize(i10, t.a(i11), i12);
    }

    private static boolean j() {
        return androidx.camera.video.internal.compat.quirk.a.b(AudioTimestampFramePositionIncorrectQuirk.class) != null;
    }

    public static boolean k(int i10, int i11, int i12) {
        return i10 > 0 && i11 > 0 && i(i10, i11, i12) > 0;
    }

    @Override // X.p
    public void a(p.a aVar, Executor executor) {
        boolean z10 = true;
        p340w0.f.j(!this.f10555d.get(), "AudioStream can not be started when setCallback.");
        e();
        if (aVar != null && executor == null) {
            z10 = false;
        }
        p340w0.f.b(z10, "executor can't be null with non-null callback.");
        this.f10559h = aVar;
        this.f10560i = executor;
        if (Build.VERSION.SDK_INT >= 29) {
            AudioManager.AudioRecordingCallback audioRecordingCallback = this.f10562k;
            if (audioRecordingCallback != null) {
                Y.d.d(this.f10552a, audioRecordingCallback);
            }
            if (aVar == null) {
                return;
            }
            if (this.f10562k == null) {
                this.f10562k = new a();
            }
            Y.d.c(this.f10552a, executor, this.f10562k);
        }
    }

    void m(final boolean z10) {
        Executor executor = this.f10560i;
        final p.a aVar = this.f10559h;
        if (executor == null || aVar == null || Objects.equals(this.f10556e.getAndSet(Boolean.valueOf(z10)), Boolean.valueOf(z10))) {
            return;
        }
        executor.execute(new Runnable() { // from class: X.r
            @Override // java.lang.Runnable
            public final void run() {
                aVar.a(z10);
            }
        });
    }

    @Override // X.p
    public p.c read(ByteBuffer byteBuffer) {
        long jH;
        e();
        f();
        int i10 = this.f10552a.read(byteBuffer, this.f10557f);
        if (i10 > 0) {
            byteBuffer.limit(i10);
            jH = h();
            this.f10561j += t.g(i10, this.f10558g);
        } else {
            jH = 0;
        }
        return p.c.c(i10, jH);
    }

    @Override // X.p
    public void release() {
        AudioManager.AudioRecordingCallback audioRecordingCallback;
        if (this.f10554c.getAndSet(true)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 29 && (audioRecordingCallback = this.f10562k) != null) {
            Y.d.d(this.f10552a, audioRecordingCallback);
        }
        this.f10552a.release();
    }

    @Override // X.p
    public void start() throws p.b {
        e();
        if (this.f10555d.getAndSet(true)) {
            return;
        }
        if (j()) {
            d(this.f10552a);
        }
        this.f10552a.startRecording();
        boolean z10 = false;
        if (this.f10552a.getRecordingState() != 3) {
            this.f10555d.set(false);
            throw new p.b("Unable to start AudioRecord with state: " + this.f10552a.getRecordingState());
        }
        this.f10561j = 0L;
        this.f10563l = false;
        this.f10556e.set(null);
        if (Build.VERSION.SDK_INT >= 29) {
            AudioRecordingConfiguration audioRecordingConfigurationA = Y.d.a(this.f10552a);
            z10 = audioRecordingConfigurationA != null && Y.d.b(audioRecordingConfigurationA);
        }
        m(z10);
    }

    @Override // X.p
    @SuppressLint({"MissingPermission"})
    public void stop() {
        e();
        if (this.f10555d.getAndSet(false)) {
            this.f10552a.stop();
            if (this.f10552a.getRecordingState() != 1) {
                C3236g0.l("AudioStreamImpl", "Failed to stop AudioRecord with state: " + this.f10552a.getRecordingState());
            }
            if (j()) {
                this.f10552a.release();
                this.f10552a = g(this.f10557f, this.f10553b, null);
            }
        }
    }
}
