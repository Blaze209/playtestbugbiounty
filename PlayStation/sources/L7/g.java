package L7;

import android.os.Looper;
import com.google.android.gms.common.api.internal.AbstractC2017d;
import com.google.android.gms.common.api.internal.InterfaceC2021f;
import com.google.android.gms.common.api.internal.InterfaceC2031m;
import com.google.android.gms.common.api.internal.InterfaceC2035q;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f5626a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    @Deprecated
    public interface a extends InterfaceC2021f {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    @Deprecated
    public interface b extends InterfaceC2031m {
    }

    public static Set<g> b() {
        Set<g> set = f5626a;
        synchronized (set) {
        }
        return set;
    }

    @ResultIgnorabilityUnspecified
    public <A extends L7.a.b, T extends AbstractC2017d<? extends m, A>> T a(T t10) {
        throw new UnsupportedOperationException();
    }

    public Looper c() {
        throw new UnsupportedOperationException();
    }

    public boolean d(InterfaceC2035q interfaceC2035q) {
        throw new UnsupportedOperationException();
    }

    public void e() {
        throw new UnsupportedOperationException();
    }
}
