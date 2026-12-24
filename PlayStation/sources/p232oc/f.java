package p232oc;

import app.notifee.core.event.BlockStateEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p187lc.C2961j;

/* JADX INFO: compiled from: DependencyUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "className", "", "a", "(Ljava/lang/String;)Z", "Branch-SDK_release"}, k = 2, mv = {1, BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED, 0}, xi = 48)
public final class f {
    public static final boolean a(String className) {
        l.g(className, "className");
        try {
            Class.forName(className);
            return true;
        } catch (ClassNotFoundException unused) {
            C2961j.i("Could not find " + className + ". If expected, import the dependency into your app.");
            return false;
        }
    }
}
