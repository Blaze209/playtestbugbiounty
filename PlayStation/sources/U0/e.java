package U0;

import androidx.p018lifecycle.P;
import androidx.p018lifecycle.Q;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ViewModelProviderImpl.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/lifecycle/P;", "VM", "Landroidx/lifecycle/Q$c;", "factory", "LMc/d;", "modelClass", "LU0/a;", "extras", "a", "(Landroidx/lifecycle/Q$c;LMc/d;LU0/a;)Landroidx/lifecycle/P;", "lifecycle-viewmodel_release"}, k = 2, mv = {1, NotificationEvent.TYPE_FG_ALREADY_EXIST, 0}, xi = 48)
public final class e {
    public static final <VM extends P> VM a(Q.c factory, Mc.d<VM> modelClass, a extras) {
        l.g(factory, "factory");
        l.g(modelClass, "modelClass");
        l.g(extras, "extras");
        try {
            try {
                return (VM) factory.b(modelClass, extras);
            } catch (AbstractMethodError unused) {
                return (VM) factory.a(Ec.a.b(modelClass));
            }
        } catch (AbstractMethodError unused2) {
            return (VM) factory.c(Ec.a.b(modelClass), extras);
        }
    }
}
