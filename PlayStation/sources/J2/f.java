package J2;

import G2.i;
import G2.j;
import I2.NetworkState;
import L2.u;
import app.notifee.core.event.NotificationEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ContraintControllers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"LJ2/f;", "LJ2/c;", "LI2/b;", "LK2/h;", "tracker", "<init>", "(LK2/h;)V", "LL2/u;", "workSpec", "", "b", "(LL2/u;)Z", "value", "i", "(LI2/b;)Z", "f", "a", "work-runtime_release"}, k = 1, mv = {1, NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED, 1}, xi = 48)
public final class f extends c<NetworkState> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f4150g;

    static {
        String strI = i.i("NetworkNotRoamingCtrlr");
        l.f(strI, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        f4150g = strI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(K2.h<NetworkState> tracker) {
        super(tracker);
        l.g(tracker, "tracker");
    }

    @Override // J2.c
    public boolean b(u workSpec) {
        l.g(workSpec, "workSpec");
        return workSpec.constraints.getRequiredNetworkType() == j.NOT_ROAMING;
    }

    @Override // J2.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean c(NetworkState value) {
        l.g(value, "value");
        return (value.getIsConnected() && value.getIsNotRoaming()) ? false : true;
    }
}
