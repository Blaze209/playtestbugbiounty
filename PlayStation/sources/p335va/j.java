package p335va;

import android.content.Context;
import com.facebook.react.bridge.ReadableMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: PSMFocusSoundManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0019R$\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0010¨\u0006 "}, d2 = {"Lva/j;", "", "<init>", "()V", "Lqc/E;", "a", "Landroid/content/Context;", "context", "Lcom/facebook/react/bridge/ReadableMap;", "soundConfig", "b", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;)V", "c", "", "key", "d", "(Ljava/lang/String;)V", "", "Z", "getEnabled", "()Z", "e", "(Z)V", "enabled", "Lva/j$a;", "Lva/j$a;", "audioPool", "Ljava/lang/String;", "getFocusMovedSound", "()Ljava/lang/String;", "f", "focusMovedSound", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f47867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static boolean enabled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static a audioPool;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static String focusMovedSound;

    /* JADX INFO: compiled from: PSMFocusSoundManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lva/j$a;", "", "Landroid/content/Context;", "context", "", "key", "filePath", "Lqc/E;", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;)V", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        void a(String key);

        void b(Context context, String key, String filePath);
    }

    static {
        j jVar = new j();
        f47867a = jVar;
        enabled = true;
        jVar.a();
    }

    private j() {
    }

    private final void a() {
        try {
            audioPool = new t();
        } catch (Exception unused) {
        }
    }

    public final void b(Context context, ReadableMap soundConfig) {
        l.g(context, "context");
        if (audioPool == null) {
            a();
        }
        if (soundConfig != null) {
            Iterator<Map.Entry<String, Object>> entryIterator = soundConfig.getEntryIterator();
            while (entryIterator.hasNext()) {
                Map.Entry<String, Object> next = entryIterator.next();
                String key = next.getKey();
                Object value = next.getValue();
                l.e(value, "null cannot be cast to non-null type kotlin.String");
                String str = (String) value;
                a aVar = audioPool;
                if (aVar != null) {
                    aVar.b(context, key, str);
                }
            }
        }
    }

    public final void c() {
        String str = focusMovedSound;
        if (str != null) {
            f47867a.d(str);
        }
    }

    public final void d(String key) {
        a aVar;
        l.g(key, "key");
        if (!enabled || (aVar = audioPool) == null) {
            return;
        }
        aVar.a(key);
    }

    public final void e(boolean z10) {
        enabled = z10;
    }

    public final void f(String str) {
        focusMovedSound = str;
    }
}
