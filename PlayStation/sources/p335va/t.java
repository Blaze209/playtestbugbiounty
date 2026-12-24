package p335va;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: PSMSoundPool.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u001c\u0010\u0015\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\"\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001e"}, d2 = {"Lva/t;", "Lva/j$a;", "<init>", "()V", "Lqc/E;", "d", "Landroid/content/Context;", "context", "", "key", "filePath", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;)V", "", "Z", "loggingEnabled", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "backgroundExecutor", "", "", "c", "Ljava/util/Map;", "soundIds", "Landroid/media/SoundPool;", "Landroid/media/SoundPool;", "soundPool", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t implements j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean loggingEnabled = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ExecutorService backgroundExecutor = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Map<String, Integer> soundIds = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private SoundPool soundPool;

    public t() {
        d();
    }

    private final void d() {
        try {
            this.soundPool = new SoundPool.Builder().setMaxStreams(16).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).build()).build();
            if (this.loggingEnabled) {
                Log.d("PSMSoundPool", "SoundPool initialized successfully!");
            }
        } catch (Exception e10) {
            if (this.loggingEnabled) {
                Log.d("PSMSoundPool", "An exception occurred initializing the sound pool: \n " + e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(t tVar, Integer num, String str) {
        SoundPool soundPool = tVar.soundPool;
        if (soundPool != null) {
            soundPool.play(num.intValue(), 1.0f, 1.0f, 0, 0, 1.0f);
        }
        if (tVar.loggingEnabled) {
            Log.d("PSMSoundPool", "Played sound " + str + " on SoundPool");
        }
    }

    @Override // va.j.a
    public void a(final String key) {
        l.g(key, "key");
        final Integer num = this.soundIds.get(key);
        if (num != null) {
            this.backgroundExecutor.execute(new Runnable() { // from class: va.s
                @Override // java.lang.Runnable
                public final void run() {
                    t.e(this.f47879q, num, key);
                }
            });
        } else if (this.loggingEnabled) {
            Log.d("PSMSoundPool", "Attempted to play unknown sound: " + key);
        }
    }

    @Override // va.j.a
    @SuppressLint({"DiscouragedApi"})
    public void b(Context context, String key, String filePath) {
        l.g(context, "context");
        l.g(key, "key");
        l.g(filePath, "filePath");
        int identifier = context.getResources().getIdentifier(filePath, "raw", context.getPackageName());
        if (this.loggingEnabled) {
            Log.d("PSMSoundPool", "SoundResource: " + identifier + " for " + key + " " + filePath);
        }
        if (identifier > 0) {
            Integer num = this.soundIds.get(key);
            if (num != null) {
                SoundPool soundPool = this.soundPool;
                l.d(soundPool);
                soundPool.unload(num.intValue());
            }
            Map<String, Integer> map = this.soundIds;
            SoundPool soundPool2 = this.soundPool;
            l.d(soundPool2);
            map.put(key, Integer.valueOf(soundPool2.load(context, identifier, 1)));
        }
    }
}
