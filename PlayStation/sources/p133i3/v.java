package p133i3;

import W2.a;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewTargetRequestManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroid/view/View;", "Li3/u;", "a", "(Landroid/view/View;)Li3/u;", "requestManager", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class v {
    public static final u a(View view) {
        Object tag = view.getTag(a.f10267a);
        u uVar = tag instanceof u ? (u) tag : null;
        if (uVar == null) {
            synchronized (view) {
                try {
                    Object tag2 = view.getTag(a.f10267a);
                    u uVar2 = tag2 instanceof u ? (u) tag2 : null;
                    if (uVar2 != null) {
                        uVar = uVar2;
                    } else {
                        uVar = new u(view);
                        view.addOnAttachStateChangeListener(uVar);
                        view.setTag(a.f10267a, uVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return uVar;
    }
}
